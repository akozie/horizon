package com.horizonpay.sample.activity;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.MyApplication;
import com.horizonpay.sample.R;
import com.horizonpay.sample.utils.AppLog;
import com.horizonpay.smartpossdk.aidl.sys.AidlLocationListener;
import com.horizonpay.smartpossdk.aidl.sys.IAidlSys;
import com.horizonpay.smartpossdk.aidl.sys.SysActionListener;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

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
        Log.d(TAG, "onCreate: " + symAlgorithm.KEY_ALG_3DES.value + " " + symAlgorithm.KEY_ALG_AES.value);

    }

    enum symAlgorithm {
        KEY_ALG_3DES(0),
        KEY_ALG_AES(0x10);
        private int value;

        symAlgorithm(int i) {
            value = i;
        }
    }


    @OnClick({R.id.sn, R.id.model, R.id.firmware, R.id.app0, R.id.app1,
            R.id.gpsoff, R.id.gpson, R.id.updatefm, R.id.reboot, R.id.launcher1,
             R.id.recovery, R.id.isfore, R.id.isnotfore, R.id.install,
            R.id.uninstall, R.id.launcher2, R.id.sim, R.id.appstore, R.id.settings,
             R.id.b_location, R.id.usb_device, R.id.usb_host,
            R.id.enableKioskMode, R.id.disableKiosk,R.id.enableStartApp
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
                installApp();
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
                setLauncher("com.nairapoint.app", "com.nairapoint.app.nairapoint.activity.ui.DashboardActivity");
                break;
            case R.id.launcher2:
                setLauncher("com.android.test", "com.android.horizon.Launcher");
                break;
            case R.id.sim:
                switcdSim();
                break;
            case R.id.appstore:
                startActivity("com.horizonpay.mdm", "com.horizonpay.mdm.activity.main.MainActivity");
                break;
            case R.id.settings:
                startActivity("com.android.settings", "com.android.settings.Settings");
                break;

            case R.id.b_location:
                getLocation();
                break;
            case R.id.usb_device:
                switchUsbToDevice();
                break;
            case R.id.usb_host:
                switchUsbToHost();
                break;
            case R.id.enableKioskMode:
                enableKioskMode();
                break;
            case R.id.disableKiosk:
                disableKioskMode();
                break;
            case R.id.enableStartApp:
                setAutoStartApp();
                break;

        }
    }

    public void enableUsb(String value) {
        Log.d(TAG, "otgCtrl value " + value);
        Intent idleIntent = new Intent("com.morefun.otgctrl");
        idleIntent.putExtra("status", value);
        sendBroadcast(idleIntent);

    }

    private void getsn() {

        try {
            String sn = system.getSn();
            showResult(textView, "SN: " + sn);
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
                    String path = "//sdcard/app-debug.apk"; /// ///sdcard/Download/test.apk
                    System.out.println("install->" + path + " ");
                    Log.d(TAG, "run: install");

                    system.newInstallApp(path, new SysActionListener.Stub() {
                        @Override
                        public void onError(int errorCode) throws RemoteException {
                            Log.d(TAG, "install onError: ");
                            showResult(textView, "install App: " + errorCode);
                        }
                        @Override
                        public void onSuccess() throws RemoteException {
                            Log.d(TAG, "install onSuccess: ");
                            showResult(textView, "install App: Successful");
                        }
                    });
                    Log.d(TAG, "waiting the call back ");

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
                    final String ret = system.unInstallApp("com.dothantech.android.weida");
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
                    Log.d(TAG, "onError: ");
                    showResult(textView, "Location  Error");
                }

                @Override
                public void onSuccess(String s, String s1) throws RemoteException {
                    Log.d("location", "Location  Longitude:" + s + "  Latitude:" + s1);
                    showResult(textView, "Location  Longitude:" + s + "  Latitude:" + s1);

                }
            });


        } catch (RemoteException e) {
            e.printStackTrace();
            showResult(textView, e.getMessage());
        }
    }

    private void setDateTime() {
        try {
            system.setDateTime("20210618121212");  //Format: YYYYMMDDhhmmss
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void setButtonName() {

    }

    /**
     * switch the usb to host (base dock)
     */
    private void switchUsbToHost(){
        try {
            system.switchUsbToHost();
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * switch the usb to device
     */
    private void switchUsbToDevice(){
        try {
            system.switchUsbToDevice();
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * set enable kiosk mode
     */
    private void enableKioskMode(){
        try {
            system.enableSetKioskMode("com.horizonpay.sample","123456");
            restartApp();
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * restart app
     */
    private void restartApp() {
        final Intent intent = MyApplication.getINSTANCE().getPackageManager().getLaunchIntentForPackage(MyApplication.getINSTANCE().getPackageName());
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        MyApplication.getINSTANCE().startActivity(intent);
        System.exit(0);
    }

    /**
     * disable kiosk mode
     */
    private void disableKioskMode(){
        try {
            system.disableSetKioskMode("com.horizonpay.sample");
            finish();
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    private void openWifi(){
        try {
            system.setWifiSwitch(1);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    private void closeWifi(){
        try {
            system.setWifiSwitch(0);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    private void openNFC(){
        try {
            system.SetNFCSwitch(true);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    private void closeNFC(){
        try {
            system.SetNFCSwitch(false);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    private void setNaviBar(Boolean flag){
        try {
            system.setNaviBar(flag);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }

    }

    private void setFullKeyMode(Boolean flag){
        try {
          int ret =  system.setFullKeyMode(flag);
            Log.d(TAG, "setFullKeyMode: " + ret);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    private void setHomekey(boolean flag){
        try {
            system.setHomeKey(flag);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * set the app auto start when reboot terminal
     */
    private void setAutoStartApp(){
        try {
            system.setAutoStartApp(true,"com.horizonpay.paymentsample");
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }




}
