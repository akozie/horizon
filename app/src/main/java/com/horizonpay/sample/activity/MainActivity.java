package com.horizonpay.sample.activity;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.RemoteException;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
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
import androidx.core.content.ContextCompat;

import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.R;
import com.horizonpay.sample.model.Catalog;
import com.horizonpay.sample.utils.EmvUtil;
import com.horizonpay.sample.utils.HexUtil;
import com.horizonpay.sample.utils.TerminalModel;
import com.horizonpay.smartpossdk.aidl.IAidlDevice;
import com.horizonpay.smartpossdk.aidl.cpucard.PApduEntity;
import com.horizonpay.smartpossdk.aidl.emv.AidEntity;
import com.horizonpay.smartpossdk.aidl.emv.CapkEntity;
import com.horizonpay.smartpossdk.aidl.emv.IAidlEmvL2;
import com.horizonpay.utils.BaseUtils;
import com.horizonpay.utils.ConvertUtils;


import java.io.File;
import java.util.ArrayList;
import java.util.List;
import butterknife.ButterKnife;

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
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu);
        ButterKnife.bind(this);
        lvCatalog = (ListView) findViewById(R.id.lvCatalog);
        init();
        setTitle();
        Log.d(LOG_TAG, "onCreate: ");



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
        catalogs.add(new Catalog(getString(R.string.menu_mifare), MifareCardActivity.class));
        catalogs.add(new Catalog(getString(R.string.menu_scanner), ScannerActivity.class));
        catalogs.add(new Catalog(getString(R.string.menu_sign), SignActivity.class));
        catalogs.add(new Catalog(getString(R.string.menu_beep), BeepActivity.class));
        catalogs.add(new Catalog(getString(R.string.pressure_test_print), PressurePrintActivity.class));
        catalogs.add(new Catalog(getString(R.string.serialport_test), SerialPortActivity.class));
        if (model.equals(TerminalModel.D1)){
            catalogs.add(new Catalog(getString(R.string.subLcd_test),SubLcdActivity.class));
        }
        catalogs.add(new Catalog(getString(R.string.api_test), SysActivity.class));

        String cmd = "00A40400";
        String data = "325041592E5359532E4444463031";
        byte le = 0x06;

        byte[] cmdBytes = ConvertUtils.hexString2Bytes(cmd);
        byte[] dataArray = ConvertUtils.hexString2Bytes(data);
        byte[] temp = new byte[1];

        byte[] tmp = new byte[256];
        System.arraycopy(dataArray, 0, tmp, 0, dataArray.length);

        PApduEntity apduEntity = new PApduEntity();

        apduEntity.setCla(cmdBytes[0]);
        apduEntity.setIns(cmdBytes[1]);
        apduEntity.setP1(cmdBytes[2]);
        apduEntity.setP2(cmdBytes[3]);
        apduEntity.setLc(dataArray.length);
        apduEntity.setLe(le);
        apduEntity.setDataIn(dataArray);

        Log.d("MainActivity", "addCatalog: " + ConvertUtils.bytes2HexString(cmdBytes) +" len: " + cmdBytes.length);
        StringBuilder sb = new StringBuilder();

        temp[0] = apduEntity.getCla();
        sb.append(ConvertUtils.bytes2HexString(temp));
        temp[0] = apduEntity.getIns();
        sb.append(ConvertUtils.bytes2HexString(temp));

        temp[0] = apduEntity.getP1();
        sb.append(ConvertUtils.bytes2HexString(temp));
        temp[0] = apduEntity.getP2();
        sb.append(ConvertUtils.bytes2HexString(temp));
        temp = ConvertUtils.long2BytesHex(apduEntity.getLc(),1) ;
        sb.append(ConvertUtils.bytes2HexString(temp));


        sb.append(ConvertUtils.bytes2HexString(apduEntity.getDataIn()));
        temp = ConvertUtils.long2BytesHex(apduEntity.getLe(),1) ;
        sb.append(ConvertUtils.bytes2HexString(temp));

//       byte[] tmp = ConvertUtils.long2BytesHex(255,1);
//       temp[0] = cmdBytes[0];
        Log.d("MainActivity","one cmd ni: " + sb.toString());

    }

}