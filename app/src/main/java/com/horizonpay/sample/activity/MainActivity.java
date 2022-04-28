package com.horizonpay.sample.activity;

import android.content.Intent;
import android.os.Bundle;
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
import com.horizonpay.sample.R;
import com.horizonpay.sample.model.Catalog;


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
        catalogs.add(new Catalog(getString(R.string.serialport_test), PressurePrintActivity.class));
        catalogs.add(new Catalog(getString(R.string.fingerprint_test), PressurePrintActivity.class));
        catalogs.add(new Catalog(getString(R.string.api_test), SysActivity.class));

    }

}