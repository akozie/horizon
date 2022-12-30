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
import com.horizonpay.smartpossdk.data.SysConst;


import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

import static androidx.core.content.ContextCompat.startActivity;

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
        } catch (RemoteException e) {
            AppLog.d(TAG, e.getMessage());
        }


    }


    @OnClick({R.id.sn, R.id.model, R.id.firmware, R.id.app0, R.id.app1,
            R.id.gpsoff, R.id.gpson, R.id.updatefm, R.id.reboot, R.id.launcher1,
            R.id.log, R.id.recovery, R.id.isfore, R.id.isnotfore, R.id.install,
            R.id.uninstall, R.id.launcher2, R.id.sim, R.id.appstore, R.id.settings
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
                switchApp("com.horizon.helper", false);
                break;
            case R.id.app1:
                switchApp("com.horizon.helper", true);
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
        }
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
                    String path = "//sdcard/Download/test.apk"; /// ///sdcard/Download/test.apk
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

    private void uninstallApp() {
        new Thread() {
            @Override
            public void run() {
                super.run();
                try {
                    final String ret = system.unInstallApp("com.horizon.helper");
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
            String ret = system.updateFirmware("/mnt/usb_storage/update.img");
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


}
