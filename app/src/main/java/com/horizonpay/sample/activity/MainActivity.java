package com.horizonpay.sample.activity;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.AppOpsManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.horizonpay.sample.R;
import com.horizonpay.sample.model.Catalog;
import com.horizonpay.sample.utils.PowerBroadcastReceiver;
import com.horizonpay.sample.utils.TerminalModel;
import com.horizonpay.utils.BaseUtils;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import butterknife.ButterKnife;
import pub.devrel.easypermissions.EasyPermissions;

/***************************************************************************************************
 *                          Copyright (C),  Shenzhen Horizon Technology Limited                    *
 *                                   http://www.horizonpay.cn                                      *
 ***************************************************************************************************
 * usage           :
 * Version         : 1
 * Author          : Ashur Liu
 * Date            : 2017/12/18
 * Modify          : create file
 **************************************************************************************************/

public class MainActivity extends AppCompatActivity {

    private ListView lvCatalog;
    private List<Catalog> catalogs;
    private ArrayAdapter<Catalog> adapter;
    private static final boolean LOG_ENABLE = true;
    private static final String LOG_TAG = MainActivity.class.getSimpleName();
    private PowerBroadcastReceiver powerBroadcastReceiver;

    public final static String[] REQUEST_PERMISSION = {Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE,
            Manifest.permission.ACCESS_NETWORK_STATE, Manifest.permission.ACCESS_WIFI_STATE, Manifest.permission.CHANGE_WIFI_STATE,
            Manifest.permission.ACCESS_COARSE_LOCATION, Manifest.permission.ACCESS_FINE_LOCATION,Manifest.permission.ACCESS_LOCATION_EXTRA_COMMANDS,
            Manifest.permission.READ_PHONE_STATE};
    private final int REQUEST_CODE = 60;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu);
        ButterKnife.bind(this);
        lvCatalog = (ListView) findViewById(R.id.lvCatalog);
        init();
        setTitle();
        initPowerBroadReceiver();
        openTheNotice();

        // FIXME: 2025/1/10 check the permissions
        checkPermissions();

    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override
    protected void onResume() {
        // TODO Auto-generated method stub
        super.onResume();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        return super.onOptionsItemSelected(item);
    }

    private void setTitle() {
        this.setTitle(getString(R.string.activity_title_mid));
    }

    private void init() {
        addCatalog();
        adapter = new ArrayAdapter<Catalog>(this, R.layout.menu_list_item, catalogs) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {

                LayoutInflater inflater = getLayoutInflater();
                View view = inflater.inflate(R.layout.menu_list_item, null);

                Catalog catalog = getItem(position);
                TextView name = (TextView) view.findViewById(R.id.value);
                TextView index = (TextView) view.findViewById(R.id.index);

                name.setText(catalog.name);
                index.setText(position + 1 + ".");
                return view;
            }

            @Override
            public int getCount() {
                return catalogs.size();
            }

        };

        lvCatalog.setAdapter(adapter);

        lvCatalog.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {


                if (catalogs.get(position).cls != null) {
                    startActivity(new Intent(MainActivity.this, catalogs.get(position).cls));
                }
            }
        });

    }


    private void addCatalog() {
        String model = Build.MODEL;
        Log.d("TAG", "addCatalog: " + model);

        catalogs = new ArrayList<Catalog>();

        catalogs.add(new Catalog(getString(R.string.menu_magcard_reader), MagCardReaderActivity.class));
        catalogs.add(new Catalog(getString(R.string.menu_icccard_reader), IccCardReaderActivity.class));
        catalogs.add(new Catalog(getString(R.string.menu_payment), EmvActivity.class));
        catalogs.add(new Catalog(getString(R.string.menu_pinkeybord_dukpt), DukptActivity.class));
        catalogs.add(new Catalog(getString(R.string.menu_pinkeybord_3des), PinPad3DesActivity.class));
        catalogs.add(new Catalog(getString(R.string.aid_manager), AidManagerActivity.class));
        catalogs.add(new Catalog(getString(R.string.puk_manager), CapkManagerActivity.class));
        catalogs.add(new Catalog(getString(R.string.menu_led), LedActivity.class));
        catalogs.add(new Catalog(getString(R.string.menu_print), PrintActivity.class));
        catalogs.add(new Catalog(getString(R.string.device_info), DeviceInfoActivity.class));
        catalogs.add(new Catalog(getString(R.string.menu_apdu), CpuCardActivity.class));
        catalogs.add(new Catalog(getString(R.string.cpurfcard), CpuRfActivity.class));
        catalogs.add(new Catalog(getString(R.string.menu_mifare), MifareCardActivity.class));
        catalogs.add(new Catalog(getString(R.string.menu_scanner), ScannerActivity.class));
        catalogs.add(new Catalog(getString(R.string.menu_sign), SignActivity.class));
        catalogs.add(new Catalog(getString(R.string.menu_beep), BeepActivity.class));
        catalogs.add(new Catalog(getString(R.string.pressure_test_print), PressurePrintActivity.class));
        catalogs.add(new Catalog(getString(R.string.serialport_test), SerialPortActivity.class));
        catalogs.add(new Catalog(getString(R.string.key_test), keyActivity.class));
        catalogs.add(new Catalog(getString(R.string.camera), CameraTestActivity.class));
        catalogs.add(new Catalog(getString(R.string.mifareultrac), MifareUltraCActivity.class));
        catalogs.add(new Catalog(getString(R.string.mifareultraev1), MifareUltraEv1Activity.class));
        catalogs.add(new Catalog(getString(R.string.mifareultrantag), MifareNTAGActivity.class));
        catalogs.add(new Catalog(getString(R.string.api_test), SysActivity.class));
        if (model.equals(TerminalModel.D1)) {
            catalogs.add(new Catalog(getString(R.string.subLcd_test), SubLcdActivity.class));
        }
        Log.d("TAG", "addCatalog: test data");


    }

    private void initPowerBroadReceiver() {
        powerBroadcastReceiver = new PowerBroadcastReceiver();
        Log.d("TAG", "initPowerBroadReceiver: ");
        IntentFilter powerFliter = new IntentFilter();
        powerFliter.addAction(Intent.ACTION_POWER_DISCONNECTED);
        powerFliter.addAction(Intent.ACTION_POWER_CONNECTED);
        BaseUtils.getApp().getApplicationContext().registerReceiver(powerBroadcastReceiver, powerFliter);

    }

    private void openTheNotice(){
        Log.d("TAG", "openTheNotice: " + checkNotifySetting(this));
        NotificationManager notificationManager = (NotificationManager) this.getSystemService(NOTIFICATION_SERVICE);
        NotificationCompat.Builder builder;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {//Android 8.0版本适配
            NotificationChannel channel = new NotificationChannel("default", "default", NotificationManager.IMPORTANCE_HIGH);
            notificationManager.createNotificationChannel(channel);
            // FIXME: 2024/10/21
            if (!notificationManager.areNotificationsEnabled()){
                Intent intent = new Intent();
                intent.setAction(Settings.ACTION_APP_NOTIFICATION_SETTINGS);
                intent.putExtra(Settings.EXTRA_APP_PACKAGE,getPackageName());
                startActivity(intent);
            }
        }



    }

    public static class NotificationsUtils {

        private static final String CHECK_OP_NO_THROW = "checkOpNoThrow";
        private static final String OP_POST_NOTIFICATION = "OP_POST_NOTIFICATION";

        @SuppressLint("NewApi")
        public static boolean isNotificationEnabled(Context context) {

            AppOpsManager mAppOps =
                    (AppOpsManager) context.getSystemService(Context.APP_OPS_SERVICE);

            ApplicationInfo appInfo = context.getApplicationInfo();
            String pkg = context.getApplicationContext().getPackageName();
            int uid = appInfo.uid;
            Class appOpsClass = null;

            /* Context.APP_OPS_MANAGER */
            try {
                appOpsClass = Class.forName(AppOpsManager.class.getName());

                Method checkOpNoThrowMethod =
                        appOpsClass.getMethod(CHECK_OP_NO_THROW,
                                Integer.TYPE, Integer.TYPE, String.class);

                Field opPostNotificationValue = appOpsClass.getDeclaredField(OP_POST_NOTIFICATION);
                int value = (Integer) opPostNotificationValue.get(Integer.class);

                return ((Integer) checkOpNoThrowMethod.invoke(mAppOps, value, uid, pkg) ==
                        AppOpsManager.MODE_ALLOWED);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return false;
        }
    }

    /**
     * 功用：检查是否已经开启了通知权限
     * 说明：
     */
    public static boolean  checkNotifySetting(Context context) {
        NotificationManagerCompat manager = NotificationManagerCompat.from(context);
        // areNotificationsEnabled方法的有效性官方只最低支持到API 19，低于19的仍可调用此方法不过只会返回true，即默认为用户已经开启了通知。
        boolean isOpened = manager.areNotificationsEnabled();
        return isOpened;
    }


    public static void goToSetting(Context context) {
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 26) {// android 8.0引导
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        } else if (Build.VERSION.SDK_INT >= 21) { // android 5.0-7.0
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package",  context.getPackageName());
            intent.putExtra("app_uid",  context.getApplicationInfo().uid);
        } else {//其它
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package",  context.getPackageName(), null));
        }
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intent);
    }

    private void checkPermissions(){
        if (EasyPermissions.hasPermissions(this,REQUEST_PERMISSION)){
            Log.d("TAG", "checkPermissions  success");
        }else {
            EasyPermissions.requestPermissions(this, "Pls agree these permission.", REQUEST_CODE, REQUEST_PERMISSION);
            Log.d("TAG", "checkPermissions failed");
        }
    }


}