package com.horizonpay.sample.activity;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.MyApplication;
import com.horizonpay.sample.R;
import com.horizonpay.sample.utils.AppLog;
import com.horizonpay.smartpossdk.SdkResult;
import com.horizonpay.smartpossdk.aidl.sys.AidlLocationListener;
import com.horizonpay.smartpossdk.aidl.sys.IAidlSys;
import com.horizonpay.smartpossdk.aidl.sys.SysActionListener;
import com.horizonpay.smartpossdk.data.SysConst;
import com.horizonpay.utils.BaseUtils;


import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

import static androidx.core.content.ContextCompat.startActivity;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class SysActivity extends BaseActivity {
    IAidlSys system;
    private static final String TAG = "SysActivity";
    private static final String Model_T2 = "T2";
    private static final String Model_K11 = "K11";

    @BindView(R.id.textView)
    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_apitest);
        ButterKnife.bind(this);
        setButtonName();
        try {
            system = DeviceHelper.getSysHandle();
            Log.d(TAG, "onCreate: " + system);
        } catch (RemoteException e) {
            AppLog.d(TAG, e.getMessage());
        }


    }


    @OnClick({R.id.sn, R.id.model, R.id.firmware, R.id.app0, R.id.app1,
            R.id.gpsoff, R.id.gpson, R.id.updatefm, R.id.reboot, R.id.launcher1,
            R.id.log, R.id.recovery, R.id.isfore, R.id.isnotfore, R.id.install,
            R.id.uninstall, R.id.launcher2, R.id.sim, R.id.appstore, R.id.settings,
            R.id.enableUsb,R.id.disableUsb
    })
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.sn:
                getsn();
                break;
            case R.id.model:
                getmodel();
                break;
            case R.id.firmware:
                getfm();
                break;
            case R.id.install:
//                installApp();
                newInstallApp();
                break;
            case R.id.uninstall:
                uninstallApp();
                break;
            case R.id.app0:
                switchApp("com.centerm.cpaysdksample", false);
                break;
            case R.id.app1:
                switchApp("com.centerm.cpaysdksample", true);
                break;
            case R.id.isfore:
                isForeground("com.horizonpay.sample");
                break;
            case R.id.isnotfore:
                isForeground("com.horizon.helper");
                break;
            case R.id.log:
                getlog();
                break;
            case R.id.gpson:
                switchGps(true);
                break;
            case R.id.gpsoff:
                switchGps(false);
                break;
            case R.id.reboot:
                reboot();
                break;
            case R.id.recovery:
                recovery();
                break;
            case R.id.updatefm:
                updatefm();
                break;
            case R.id.launcher1:
                setLauncher("com.android.horizonlauncher", "com.android.horizon.Launcher");
                break;
            case R.id.launcher2:
                setLauncher("com.android.test", "com.android.horizon.Launcher");
                break;
            case R.id.sim:
                switcdSim();
                break;
            case R.id.appstore:
                startActivity("com.horizonpay.mdm","com.horizonpay.mdm.activity.main.MainActivity");
                break;
            case R.id.settings:
                startActivity("com.android.settings","com.android.settings.Settings");
                break;
            case R.id.enableUsb:
//                switcdSim();
                Log.d(TAG, "onClick: enable");
                enableUsb("0");
                break;
            case R.id.disableUsb:
//                switcdSim();
                Log.d(TAG, "onClick: enable");
                enableUsb("1");
                break;
        }
    }

    public  void enableUsb(String value) {
        Log.d(TAG, "otgCtrl value " + value);
        Intent idleIntent = new Intent("com.morefun.otgctrl");
        idleIntent.putExtra("status", value);
        sendBroadcast(idleIntent);
    }

    private void getsn() {
        try {
            String sn = system.getSn();
            showResult(textView, "SN: " + sn);
            showResult(textView, "Serial: " + Build.SERIAL);
        } catch (RemoteException e) {
            e.printStackTrace();
            showResult(textView, e.getMessage());
        }
//        setDateTime();
    }

    private String getmodel() {
        String model = null;
        try {
            Log.d(TAG, "getmodel: " + system);
            model = system.getModel();
            showResult(textView, "Model: " + model);
        } catch (RemoteException e) {
            e.printStackTrace();
            showResult(textView, e.getMessage());
        }

        return model;

    }

    private void getfm() {
        try {
            String fm = system.getFiremware();
            showResult(textView, "Fm: " + fm);
        } catch (RemoteException e) {
            e.printStackTrace();
            showResult(textView, e.getMessage());
        }
    }

    private void installApp() {
        new Thread() {
            @Override
            public void run() {
                super.run();
                try {
//                    try {
//                        String fileName = "//sdcard/app-debug.apk";
//                        execCommand("chmod 777 "+fileName);
//                    } catch (IOException e) {
//                        e.printStackTrace();
//                    }

                    String path = "//sdcard/app-debug.apk"; /// ///sdcard/Download/test.apk
                    final String ret = system.installApp(path);
                    System.out.println("install->" + path + " " + ret);
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (ret == null) {
                                showResult(textView, "install App: Successful");
                            } else {
                                showResult(textView, "install App: " + ret);
                            }
                        }
                    });
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }.start();
    }

    private void newInstallApp() {
        new Thread() {
            @Override
            public void run() {
                super.run();
                try {
//                    try {
//                        String fileName = "//sdcard/app-debug.apk";
//                        execCommand("chmod 777 "+fileName);
//                    } catch (IOException e) {
//                        e.printStackTrace();
//                    }

                    String path = "//sdcard/app-debug.apk"; /// ///sdcard/Download/test.apk
                    System.out.println("install->" + path + " " );
                    Log.d(TAG, "run: install");
                     system.newInstallApp(path, new SysActionListener.Stub() {
                        @Override
                        public void onError(int errorCode) throws RemoteException {
                            showResult(textView, "install App: " + errorCode);
                        }

                        @Override
                        public void onSuccess() throws RemoteException {
                            showResult(textView, "install App: Successful");
                        }
                    });


                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }.start();
    }

    private void uninstallApp() {
        new Thread() {
            @Override
            public void run() {
                super.run();
                try {
                    final String ret = system.unInstallApp("com.basic.pay");
                    System.out.println("unInstallApp->" + ret);
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (ret == null) {
                                showResult(textView, "unInstall App: Successful");
                            } else {
                                showResult(textView, "unInstall App: " + ret);
                            }

                        }
                    });
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }.start();
    }

    private void reboot() {
        try {
            boolean ret = system.reboot();
            showResult(textView, "Reboot: " + ret);
        } catch (RemoteException e) {
            e.printStackTrace();
            showResult(textView, e.getMessage());
        }
    }

    private void recovery() {
        showResult(textView, "Recovery: " + false);

        //Be careful use this API.
//        try {
//            boolean ret = system.recovery();
//            showResult(textView, "Recovery: " + ret);
//        } catch (RemoteException e) {
//            e.printStackTrace();
//            showResult(textView, e.getMessage());
//        }
    }

    public boolean startActivity(String pkgName, String clsName) {
        Intent intent = new Intent();
        ComponentName comp = new ComponentName(pkgName, clsName);
        intent.setComponent(comp);

        if (getPackageManager().resolveActivity(intent, 0) == null) {
            return false;
        }

        try {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    private void updatefm() {
        try {
            String path = "//sdcard/Horizonpay-alpha/apks/DriverUpdate.zip";//"//sdcard/d0111_kozen_combo_base_20231121-OTA.zip"; //"/mnt/usb_storage/update.img"
            String ret = system.updateFirmware(path);
            showResult(textView, "updateFirmware: " + ret);
        } catch (RemoteException e) {
            e.printStackTrace();
            showResult(textView, e.getMessage());
        }
    }

    private void getlog() {
        try {
            String ret = system.getLogcat();
            showResult(textView, "Log Path: " + ret);
        } catch (RemoteException e) {
            e.printStackTrace();
            showResult(textView, e.getMessage());
        }
    }

    private void isForeground(String pkgName) {
        try {
            boolean ret = system.isForeground(pkgName);
            showResult(textView, pkgName + (ret ? " is Foreground" : " is not Foreground"));
        } catch (RemoteException e) {
            e.printStackTrace();
            showResult(textView, e.getMessage());
        }
    }

    private void switchApp(String pck, boolean siwtch) {
        try {
            boolean ret = system.switchAppEnable(pck, siwtch);
            showResult(textView, pck + (siwtch ? " Enable:" : " Disable") + (ret ? " Scuccess" : " Failed"));
        } catch (RemoteException e) {
            e.printStackTrace();
            showResult(textView, e.getMessage());
        }
    }


    private void setLauncher(String pckID, String activity) {
        try {
            boolean ret = system.setLauncherApp(pckID, activity);
            showResult(textView, pckID + " set as default Launcher:" + (ret ? " Scuccess" : " Failed"));
        } catch (RemoteException e) {
            e.printStackTrace();
            showResult(textView, e.getMessage());
        }
    }


    private void switchGps(boolean sw) {
        try {
            boolean ret = system.switchGPS(sw);
            showResult(textView, (sw ? "Enable GPS:" : "Disable GPS") + (ret ? " Scuccess" : " Failed"));
        } catch (RemoteException e) {
            e.printStackTrace();
            showResult(textView, e.getMessage());
        }
    }

    private void switcdSim() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(
                "com.android.settings",
                "com.android.settings.Settings$SimSettingsActivity"));
        startActivity(intent);
    }

    private void getLocation() {
        try {
            system.getLocation(new AidlLocationListener.Stub() {
                @Override
                public void onError(int i) throws RemoteException {
                    showResult(textView, "Location  Error");
                }

                @Override
                public void onSuccess(String s, String s1) throws RemoteException {
                    showResult(textView, "Location  Longitude:" + s + "  Latitude:" + s1);

                }
            });

        } catch (RemoteException e) {
            e.printStackTrace();
            showResult(textView, e.getMessage());
        }
    }

    private void setDateTime(){
        try {
            system.setDateTime("20210618121212");  //Format: YYYYMMDDhhmmss
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void setButtonName() {

    }

    public static void execCommand(String command) throws IOException {
        Runtime runtime = Runtime.getRuntime();
        Process proc = runtime.exec(command);        //这句话就是shell与高级语言间的调用
        //如果有参数的话可以用另外一个被重载的exec方法
        //实际上这样执行时启动了一个子进程,它没有父进程的控制台
        //也就看不到输出,所以我们需要用输出流来得到shell执行后的输出
        InputStream inputstream = proc.getInputStream();
        InputStreamReader inputstreamreader = new InputStreamReader(inputstream);
        BufferedReader bufferedreader = new BufferedReader(inputstreamreader);
        // read the ls output
        String line = "";
        StringBuilder sb = new StringBuilder(line);
        while ((line = bufferedreader.readLine()) != null) {
            //System.out.println(line);
            sb.append(line);
            sb.append('\n');
        }
        //tv.setText(sb.toString());
        //使用exec执行不会等执行成功以后才返回,它会立即返回
        //所以在某些情况下是很要命的(比如复制文件的时候)
        //使用wairFor()可以等待命令执行完成以后才返回
        try {
            if (proc.waitFor() != 0) {
                System.err.println("exit value = " + proc.exitValue());
            }
        }
        catch (InterruptedException e) {
            System.err.println(e);
        }
    }


}
