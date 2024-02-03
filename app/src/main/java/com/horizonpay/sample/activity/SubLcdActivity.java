package com.horizonpay.sample.activity;

import static com.horizonpay.smartpossdk.data.SubLcdConst.CMD_PROTOCOL_START_SCAN;
import static com.horizonpay.smartpossdk.data.SubLcdConst.CMD_PROTOCOL_UPDATE;
import static com.horizonpay.smartpossdk.data.SubLcdConst.CMD_PROTOCOL_VERSION;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.R;
import com.horizonpay.smartpossdk.aidl.subLcd.AidlSubLcdListener;
import com.horizonpay.smartpossdk.aidl.subLcd.IAidSubLcd;
import com.horizonpay.smartpossdk.aidl.subLcd.SubLcdDataVuleCallBack;
import com.horizonpay.utils.BaseUtils;
import com.horizonpay.utils.ConvertUtils;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/**
 * @Author : huangruitao
 * @Time : On 2023/7/13
 * @Description : SubLcdActivity
 */
public class SubLcdActivity extends Activity {

    private String TAG = "SubLcdActivity";
    private IAidSubLcd aidSubLcd;

    private static final int PERMISSIONS_REQUEST = 1;
    private static final String PERMISSION_WRITE_STORAGE = Manifest.permission.WRITE_EXTERNAL_STORAGE;
    private static final String PERMISSION_READ_STORAGE = Manifest.permission.READ_EXTERNAL_STORAGE;
    private final String[] Permission = new String[]{PERMISSION_WRITE_STORAGE, PERMISSION_READ_STORAGE};

    private Toast toast;

    private int cmdflag;
    private static final int MSG_REFRESH_SHOWRESULT = 0x11;
    private static final int MSG_REFRESH_NO_SHOWRESULT = 0x12;
    private static final int MSG_REFRESH_UPGRADING_SYSTEM = 0x13;
    private boolean isShowResult = false;



    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sublcd);
        initView();
        if (!hasPermission()) {
            requestPermission();
        }
    }

    private void initView() {
        try {
            aidSubLcd = DeviceHelper.getSubLcd();
            aidSubLcd.subLcdInit(new SubLcdDataVuleCallBack.Stub() {
                @Override
                public void dataBack(String str, int cmd) throws RemoteException {
                    Log.d(TAG, "dataBack: " + "cmd: " + cmd + " msg: " + str);
                    if (!TextUtils.isEmpty(str)) {

                        if (cmd == cmdflag) {
                            if (cmd == CMD_PROTOCOL_UPDATE && str.equals(" data is incorrect")) {
//                                closeLoading();
                                mHandler.removeMessages(MSG_REFRESH_SHOWRESULT);
                                mHandler.removeMessages(MSG_REFRESH_NO_SHOWRESULT);
                                Log.i(TAG, "datatrigger result=" + str);
                                Log.i(TAG, "datatrigger cmd=" + cmd);
                                if (isShowResult) {
                                    Log.i(TAG, "pdate successed");
                                }
                            } else if (cmd == CMD_PROTOCOL_UPDATE && (str.equals("updatalogo") || str.equals("updatafilenameok") || str.equals("updatauImage") || str.equals("updataok"))) {
                                Log.i(TAG, "neglect");
                            } else if (cmd == CMD_PROTOCOL_UPDATE && (str.equals("Same_version"))) {
//                                closeLoading();
                                mHandler.removeMessages(MSG_REFRESH_SHOWRESULT);
                                mHandler.removeMessages(MSG_REFRESH_NO_SHOWRESULT);
                                Log.i(TAG, "datatrigger result=" + str);
                                Log.i(TAG, "datatrigger cmd=" + cmd);
                                if (isShowResult) {
                                    Log.i(TAG, "Same version, no need to upgrade");
                                }
                            } else {
                                mHandler.removeMessages(MSG_REFRESH_SHOWRESULT);
                                mHandler.removeMessages(MSG_REFRESH_NO_SHOWRESULT);
                                Log.i(TAG, "result=" + str);
                                Log.i(TAG, "cmd=" + cmd);

                                if (isShowResult) {
                                  showTextCenterAlignment(str);
                                }
                            }
                        }
                    }
                }
            });
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * type 0  ALIGN NORMAL,1 ALIGN_OPPOSITE,2 ALIGN_CENTER ,3 ALIGN_LEFT,4 ALIGN_RIGHT
     */
    public void showText_centerAlignment(View view) {
        AsyncTask.execute(new Runnable() {
            @Override
            public void run() {
                String text = "This is customer screen!\nWelcome!";
                try {
                    aidSubLcd.showText(text, 28, 2);
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            }
        });

    }

    /**
     * type 0  ALIGN NORMAL,1 ALIGN_OPPOSITE,2 ALIGN_CENTER ,3 ALIGN_LEFT,4 ALIGN_RIGHT
     */
    public void showreceipt(View view) {
        AsyncTask.execute(new Runnable() {
            @Override
            public void run() {
                String text = "***************#order for goods****************\n" +
                        "XXXXXXX\n" +
                        "Ordering time:      2022-09-27   17:42\n" +
                        "Name          Number     unit-price     amount of mone\n" +
                        "XXXXXXX          2           6.00          12.00\n" +
                        "XXXXXXX          4           12.00         48.00\n" +
                        "XXXXXXX          10          10.00         100.00\n" +
                        "XXXXXXX          10          12.00         120.00\n" +
                        "total:1800.00";
                try {
                    aidSubLcd.showText(text, 30, 2);
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            }
        });

    }

    /**
     * type 0  ALIGN NORMAL,1 ALIGN_OPPOSITE,2 ALIGN_CENTER ,3 ALIGN_LEFT,4 ALIGN_RIGHT
     */
    public void showText_leftAlign(View view) {
        AsyncTask.execute(new Runnable() {
            @Override
            public void run() {
                String text = "This is customer screen!\nWelcome!";
                try {
                    aidSubLcd.showText(text, 28, 3);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        });

    }

    /**
     * type 0  ALIGN NORMAL,1 ALIGN_OPPOSITE,2 ALIGN_CENTER ,3 ALIGN_LEFT,4 ALIGN_RIGHT
     */
    public void showText_rightAlign(View view) {
        AsyncTask.execute(new Runnable() {
            @Override
            public void run() {
                String text = "This is customer screen!\nWelcome!";
                try {
                    aidSubLcd.showText(text, 28, 4);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        });

    }

    public void showBitmap(View view) {
        AsyncTask.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    Resources res = getResources();
                    Bitmap bm = BitmapFactory.decodeResource(getResources(), R.drawable.test);
//                    Log.d(TAG, "run: ");
//                    bm = getBitmapFromFile("d1_welco.png");
                    aidSubLcd.showBitmap(bm);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void showScan(View view) {
        AsyncTask.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    aidSubLcd.showScan(new AidlSubLcdListener.Stub() {
                        public void onError(int errorCode) throws RemoteException {

                        }

                        @Override
                        public void onSubLodSuccess(String content) throws RemoteException {
//                            System.out.println("ceshi***扫描结果" + content);
                            Log.d(TAG, "onSubLodSuccess: " + content);
                            showTextCenterAlignment(content);
                        }

                    });
                    cmdflag = CMD_PROTOCOL_START_SCAN;
                    mHandler.sendEmptyMessageDelayed(MSG_REFRESH_SHOWRESULT, 300);

                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void showTextCenterAlignment(String str) {
        AsyncTask.execute(new Runnable() {
            @Override
            public void run() {
                String text = "Success!\n" + str;
                try {
                    aidSubLcd.showText(text, 28, 2);
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

    public void showQRcode(View view) {
        AsyncTask.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    aidSubLcd.showQRcode("123456789");
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void openBacklight(View view) {
        AsyncTask.execute(() -> {
            try {
                aidSubLcd.openBackLight();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        });
    }

    public void closeBacklight(View view) {
        AsyncTask.execute(() -> {
            try {
                aidSubLcd.closeBackLight();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        });
    }

    public void showVersion(View view) {
        AsyncTask.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    aidSubLcd.showVersion();
                    cmdflag = CMD_PROTOCOL_VERSION;
                    mHandler.sendEmptyMessageDelayed(MSG_REFRESH_SHOWRESULT, 300);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void updateFirmware2(View view) {
        System.out.println("ceshi***updateFirmware2");
        AsyncTask.execute(new Runnable() {
            @Override
            public void run() {

                String path = Environment.getExternalStorageDirectory().toString() + "/anyka_logo.rgb";
                System.out.println("ceshi***updateFirmware2"+fileIsExists(path));
                if (fileIsExists(path)) {
                    try {
                        aidSubLcd.updateDialog("anyka_logo.rgb", path, new AidlSubLcdListener.Stub() {
                            @Override
                            public void onError(int errorCode) throws RemoteException {

                            }

                            @Override
                            public void onSubLodSuccess(String content) throws RemoteException {

                            }
                        });
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    showtoast(getString(R.string.filenotexist));
                }

            }
        });
    }


    public void updateFirmware3(View view) {
        System.out.println("ceshi***updateFirmware3");
        AsyncTask.execute(new Runnable() {
            @Override
            public void run() {

                String path = Environment.getExternalStorageDirectory().toString() + "/new_socket.txt";
                System.out.println("ceshi***updateFirmware3"+fileIsExists(path));
                if (fileIsExists(path)) {
                    try {
                        aidSubLcd.updateDialog("new_socket.txt", path, new AidlSubLcdListener.Stub() {
                            @Override
                            public void onError(int errorCode) throws RemoteException {

                            }

                            @Override
                            public void onSubLodSuccess(String content) throws RemoteException {

                            }
                        });
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    showtoast(getString(R.string.filenotexist));
                }

            }
        });
    }

    public void updateFirmware4(View view) {
        System.out.println("ceshi***updateFirmware4");
        AsyncTask.execute(new Runnable() {
            @Override
            public void run() {
                String path = Environment.getExternalStorageDirectory().toString() + "/new_uImage.txt";
                System.out.println("ceshi***updateFirmware4"+fileIsExists(path));
                if (fileIsExists(path)) {
                    try {
                        aidSubLcd.updateDialog("new_uImage.txt", path, new AidlSubLcdListener.Stub() {
                            @Override
                            public void onError(int errorCode) throws RemoteException {

                            }

                            @Override
                            public void onSubLodSuccess(String content) throws RemoteException {

                            }
                        });
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    showtoast(getString(R.string.filenotexist));
                }
            }
        });
    }

    public void updateFirmware5(View view) {
        System.out.println("ceshi***updateFirmware5");
        AsyncTask.execute(() -> {
            String path = Environment.getExternalStorageDirectory().toString() + "/new_uImage_forceupdate.txt";
            System.out.println("ceshi***updateFirmware5"+fileIsExists(path));
            if (fileIsExists(path)) {
                try {
                    aidSubLcd.updateDialog("new_uImage_forceupdate.txt", path, new AidlSubLcdListener.Stub() {
                        @Override
                        public void onError(int errorCode) throws RemoteException {

                        }

                        @Override
                        public void onSubLodSuccess(String content) throws RemoteException {

                        }
                    });
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            } else {
                showtoast(getString(R.string.filenotexist));
            }
        });
    }

    private void showtoast(String s) {
        runOnUiThread(() -> {
            if (toast != null) {
                toast.cancel();
                toast = Toast.makeText(this, s, Toast.LENGTH_SHORT);
                toast.show();
            } else {
                toast = Toast.makeText(this, s, Toast.LENGTH_SHORT);
                toast.show();
            }
        });
    }

    public boolean fileIsExists(String strFile) {
        try {
            File f = new File(strFile);
            if (!f.exists()) {
                return false;
            }
        } catch (Exception e) {
            return false;
        }
        return true;

    }

    private boolean hasPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            return checkSelfPermission(PERMISSION_READ_STORAGE) == PackageManager.PERMISSION_GRANTED &&
                    checkSelfPermission(PERMISSION_WRITE_STORAGE) == PackageManager.PERMISSION_GRANTED;
        } else {
            return true;
        }
    }

    private void requestPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            requestPermissions(Permission, PERMISSIONS_REQUEST);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSIONS_REQUEST) {
            boolean granted = true;
            for (int result : grantResults) {
                if (result != PackageManager.PERMISSION_GRANTED)
                    granted = false;
            }
            if (!granted) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M)
                    if (!shouldShowRequestPermissionRationale(PERMISSION_READ_STORAGE)
                            || !shouldShowRequestPermissionRationale(PERMISSION_WRITE_STORAGE)) {
                        Toast.makeText(getApplicationContext(), getString(R.string.permissiontip), Toast.LENGTH_SHORT).show();
                    }
            }
        }
    }

    public static Bitmap getBitmapFromFile(String filename) {
        Bitmap bitmap = null;
        InputStream is = null;
        String logoFile = Environment.getExternalStorageDirectory().getPath() + "/" + BaseUtils.getApp().getPackageName() +
                "/" + filename;

        try {
            File file = new File(filename);
            is = BaseUtils.getApp().getAssets().open(filename);

//            byte[] bytes = new byte[(int)file.length()];
//            is.read(bytes);
//            is.close();
//            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
//                String encodedImage = Base64.getEncoder().encodeToString(bytes);
//                Log.d("TAG", "getBitmapFromFile string: " + encodedImage);
//            }
//            Log.d("TAG", "getBitmapFromFile: " + bytes.toString() + is.toString());



            if (is == null) {
                return null;
            }
            InputStreamToByte(is);
            bitmap = BitmapFactory.decodeStream(is);

        } catch (IOException e) {
            e.printStackTrace();
        }

        return bitmap;
    }



    public static byte[] InputStreamToByte(InputStream is) throws IOException {
            ByteArrayOutputStream bytestream = new ByteArrayOutputStream();
            int ch;
            while ((ch = is.read()) != -1) {
                bytestream.write(ch);
            }
            byte imgdata[] = bytestream.toByteArray();
            bytestream.close();
        Log.d("TAG", "InputStreamToByte: " + ConvertUtils.bytes2HexString(imgdata) + "Base64: " + Base64.encodeToString(imgdata, Base64.DEFAULT));

            return imgdata;
    }

    private Handler mHandler = new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(Message msg) {
            switch (msg.what) {
                case MSG_REFRESH_SHOWRESULT:
                    isShowResult = true;
                    try {
                        aidSubLcd.subLcdReadData();
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                    mHandler.removeMessages(MSG_REFRESH_SHOWRESULT);
                    mHandler.sendEmptyMessageDelayed(MSG_REFRESH_SHOWRESULT, 100);
                    break;
                case MSG_REFRESH_NO_SHOWRESULT:
                    isShowResult = false;
                    try {
                        aidSubLcd.subLcdReadData();
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }                    mHandler.removeMessages(MSG_REFRESH_NO_SHOWRESULT);
                    mHandler.sendEmptyMessageDelayed(MSG_REFRESH_NO_SHOWRESULT, 100);
                    break;
                case MSG_REFRESH_UPGRADING_SYSTEM:
//                    showLoading();
                    mHandler.sendEmptyMessage(MSG_REFRESH_SHOWRESULT);
                    break;
            }
            return false;
        }
    });

}
