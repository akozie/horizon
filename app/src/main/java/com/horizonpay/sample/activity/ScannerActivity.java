package com.horizonpay.sample.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;
import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.MyApplication;
import com.horizonpay.sample.R;
import com.horizonpay.sample.utils.ScannerZebraParam;
import com.horizonpay.sample.utils.SweetDialogUtil;
import com.horizonpay.smartpossdk.aidl.camera.AidlScanListener;
import com.horizonpay.smartpossdk.aidl.camera.IAidlCamera;
import com.horizonpay.smartpossdk.data.ScannerConstant;
import com.journeyapps.barcodescanner.CaptureActivity;

import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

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

    private String TAG = "ScannerActivity";
    @BindView(R.id.rb_deke_camera)
    RadioButton rb_deke_camera;

    @BindView(R.id.rb_zxing)
    RadioButton rb_zxing;
    @BindView(R.id.textView)
    TextView textView;

    @BindView(R.id.button)
    Button button;
    @BindView(R.id.button_keep)
    Button buttonKeep;

    IAidlCamera scanner;

    private boolean bStop = false;

    private CountDownLatch countDownLatch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scan);
        ButterKnife.bind(this);

        setButtonName();

        try {
            scanner = DeviceHelper.getCamera();

        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
        //init the scanner first
        initScanner();
    }

    @OnClick({R.id.button,R.id.button_keep})
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.button:
                scanner();
                break;
            case R.id.button_keep:
                keepScanner();
                break;

        }
    }



    /**
     *
     */
    private void initZxingScanner() {
        IntentIntegrator integrator = new  IntentIntegrator(this);

        integrator.setCaptureActivity(CaptureActivity.class)
                .setDesiredBarcodeFormats(IntentIntegrator.PDF_417,
                        IntentIntegrator.QR_CODE,
                        IntentIntegrator.CODE_39,
                        IntentIntegrator.CODE_128)
                .setPrompt("")
                .setCameraId(0)
                .setBeepEnabled(true)
                .setBarcodeImageEnabled(false)
                .initiateScan();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
        if (result != null) {
            if (result.getContents() == null) {
                Log.d(TAG, "onActivityResult: " + "cancel");
            } else {
                Log.d(TAG, "onActivityResult: " + result.getContents());
                showResult(textView, "Result:" + result.getContents());
            }
        } else {
            super.onActivityResult(requestCode, resultCode, data);
        }
    }

    /***
     * starting to scanner
     */
    private void scanner() {
        try {
            if (rb_zxing.isChecked()) {
                initZxingScanner();
                return;
            }
            // FIXME: 2025/3/13 stop the scan first
            scanner.cancelScan();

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
     * keep scanner
     */
    private void keepScanner() {
        bStop = false;
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (true && !bStop) {
                    try {
                        Log.d(TAG, "keepScanner>>>");
                        countDownLatch = new CountDownLatch(1);

                        scanner.cancelScan();


                        scanner.scan(true, true, true, new AidlScanListener.Stub() {
                            @Override
                            public void onScanSuccess(String s, int i) throws RemoteException {
                                System.out.println("type " + i);
                                Log.d(TAG, "onScanSuccess: " + s);
                                showResult(textView, "type:" + i + "\n" + "result:" + s);
                                try {
                                    Thread.sleep(1000);
                                } catch (InterruptedException e) {
                                    throw new RuntimeException(e);
                                }
                                countDownLatch.countDown();
                            }

                            @Override
                            public void onError(int i) throws RemoteException {
                                Log.d(TAG, "onError: " + i);
                                try {
                                    Thread.sleep(1000);
                                } catch (InterruptedException e) {
                                    throw new RuntimeException(e);
                                }
                                countDownLatch.countDown();
                            }
                        });

                        countDownLatch.await();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }).start();

    }

    @Override
    public void onPause() {
        super.onPause();
        try {
            bStop = true;
            countDownLatch.countDown();
            scanner.cancelScan();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * init the scanner
     *when set the camera_type
     * 1: use the front camera
     * 2: use the back camera
     */
    private void  initScanner(){
        Bundle bundle = new Bundle();

        int scannerType = 1;
        //1 FRONT, 2 BACK
        bundle.putInt("camera_type", 1);
        bundle.putInt(ScannerConstant.COMM_SCANNER_TYPE, 1);

        try {
            scanner.initScan(bundle);

        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void setButtonName() {
        button.setText(getString(R.string.menu_scanner));
        buttonKeep.setText(R.string.keep_button);
    }


}