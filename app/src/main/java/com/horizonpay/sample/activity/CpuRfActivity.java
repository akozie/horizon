package com.horizonpay.sample.activity;

import static com.horizonpay.smartpossdk.data.CtlsCardType.RF_EMV;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.R;
import com.horizonpay.smartpossdk.aidl.cpucard.IAidlCpuRfCard;
import com.horizonpay.utils.ConvertUtils;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/***************************************************************************************************
 *                          Copyright (C),  Shenzhen Horizon Technology Limited                    *
 *                                   http://www.horizonpay.cn                                      *
 ***************************************************************************************************
 * usage           :
 * Version         :
 * Author          :
 * Date            :
 * Modify          :
 **************************************************************************************************/
public class CpuRfActivity extends BaseActivity {

    private String TAG = "CpuRfActivity";

    private  IAidlCpuRfCard aidlCpuRfCard;

    @BindView(R.id.tv_tip)
    TextView tvTip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cpu_rf_card);
        ButterKnife.bind(this);
        try {
            aidlCpuRfCard = DeviceHelper.getDevice().getCpuRfCard();
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
        setButtonName();

    }

    @OnClick({R.id.btn_open, R.id.btn_close, R.id.btn_send, R.id.btn_exist})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_open:
                open();
                break;
            case R.id.btn_close:
                close();
                break;
            case R.id.btn_send:
                send();
                break;
            case R.id.btn_exist:
                onExist();
                break;

        }
    }

    @Override
    public void onPause() {
        super.onPause();

    }


    @Override
    protected void setButtonName() {
    }

    /*
    *  RF_EMV = 30;
     *  RF_ISO14443 = 31;
     *  RF_MODE_A = 32;
     *  RF_MODE_B = 33;
     open the card
     0: success, -1 : failed
     */
    private void open() {
        try {
           boolean ret = aidlCpuRfCard.powerOn(0,RF_EMV,new byte[4]);
           showResult(tvTip, ret? "open success":"open failed");

        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * true : success, false: failed
     */
    private void close() {
        try {
            boolean ret = aidlCpuRfCard.powerOff();
            showResult(tvTip,ret?"close success":"close failed");
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     *
     */
    private void send() {
        byte[] cmd = ConvertUtils.hexString2Bytes("00a404000e325041592e5359532e444446303100");
        byte[] result = new byte[256];
        try {
             int ret = aidlCpuRfCard.exchangeCmd(result,cmd,cmd.length);
            showResult(tvTip,"read data: " + ConvertUtils.bytes2HexString(result));
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     *
     */
    private void onExist() {
        try {
            boolean ret = aidlCpuRfCard.active();
            Log.d(TAG, "exist: " + ret);
            showResult(tvTip,"exist: " + (ret?"yes":"no"));

        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }



}