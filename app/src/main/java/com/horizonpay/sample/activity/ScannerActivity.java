package com.horizonpay.sample.activity;

import android.os.Bundle;
import android.os.RemoteException;
import android.widget.Button;
import android.widget.TextView;

import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.MyApplication;
import com.horizonpay.sample.R;
import com.horizonpay.sample.utils.ScannerZebraParam;
import com.horizonpay.smartpossdk.aidl.camera.AidlScanListener;
import com.horizonpay.smartpossdk.aidl.camera.IAidlCamera;
import com.horizonpay.smartpossdk.data.ScannerConstant;

import java.util.ArrayList;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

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
public class ScannerActivity extends BaseActivity {

    @BindView(R.id.textView)
    TextView textView;

    @BindView(R.id.button)
    Button button;

    IAidlCamera scanner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_with_button);
        ButterKnife.bind(this);

        setButtonName();

        try {
            scanner = DeviceHelper.getCamera();

        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
        initScanner();
    }

    @OnClick({R.id.button})
    public void onClick() {
        scanner();
    }

    private void scanner() {
        try {

            scanner.scan(true, true, true, new AidlScanListener.Stub() {
                @Override
                public void onScanSuccess(String s, int i) throws RemoteException {
                    System.out.println("type " + i);
                    showResult(textView, "type:" + i + "\n" + "result:" + s);
                }

                @Override
                public void onError(int i) throws RemoteException {
                    showResult(textView, "type:" + i + "\n");
                }
            });


        } catch (RemoteException e) {
            e.printStackTrace();
        }

    }

    /**
     *
     */
    private void  initScanner(){
        Bundle bundle = new Bundle();

        int scannerType = 1;
//        if (rb_camera.isChecked()) {
//            scannerType = 1;
//        } else if (rb_infrared.isChecked()) {
//            scannerType = 3;
//        } else if (rb_zebra.isChecked()) {
//            scannerType = 0;
//
//            ArrayList<ScannerZebraParam> list = new ArrayList<>();
//
//            list.add(new ScannerZebraParam((short) 15, (byte) 1));
//            list.add(new ScannerZebraParam((short) 277, (byte) 1));
//
//            bundle.putParcelableArrayList(ScannerConstant.ZEBRA_PARAM, list);
//        }
        bundle.putInt(ScannerConstant.COMM_SCANNER_TYPE, 1);
        bundle.putBoolean(ScannerConstant.KEEP_SCAN, true);

        try {
            scanner.initScan(bundle);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void setButtonName() {
        button.setText(getString(R.string.menu_scanner));
    }


}