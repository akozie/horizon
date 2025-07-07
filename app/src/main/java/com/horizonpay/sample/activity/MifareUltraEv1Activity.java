package com.horizonpay.sample.activity;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.R;
import com.horizonpay.smartpossdk.aidl.mifarecard.IAidMifareUltraEv1;
import com.horizonpay.utils.ConvertUtils;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/***************************************************************************************************
 *                          Copyright (C),  Shenzhen Horizon Technology Limited                    *
 *                                   http://www.horizonpay.cn                                      *
 ***************************************************************************************************
 * usage           :
 * Version         : 1
 * Author          :
 * Date            :
 * Modify          :
 **************************************************************************************************/
public class MifareUltraEv1Activity extends BaseActivity {

    private String TAG = "MifareUltraEv1Activity";

    IAidMifareUltraEv1 iAidMifareUltraEv1;

    @BindView(R.id.tv_tip)
    TextView tvTip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mful_ev1_card);
        ButterKnife.bind(this);
        try {
            iAidMifareUltraEv1 = DeviceHelper.getDevice().getMifareUltraEv1();
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
        setButtonName();

    }

    @OnClick({R.id.btn_open, R.id.btn_close, R.id.btn_read, R.id.btn_write,
            R.id.btn_compatible_write, R.id.btn_auth, R.id.btn_write_key, R.id.btn_read_counter,
            R.id.btn_increase_counter, R.id.btn_read_sign, R.id.btn_tear,R.id.btn_version})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_open:
                open();
                break;
            case R.id.btn_close:
                close();
                break;
            case R.id.btn_read:
                read();
                break;
            case R.id.btn_write:
                write();
                break;
            case R.id.btn_compatible_write:
                compatibleWrite();
                break;
            case R.id.btn_auth:
                auth();
                break;
            case R.id.btn_write_key:
                writeKey();
                break;
            case R.id.btn_read_counter:
                readCounter();
                break;
            case R.id.btn_increase_counter:
                increaseCounter();
                break;
            case R.id.btn_read_sign:
                readSign();
                break;
            case R.id.btn_tear:
                checkTear();
                break;
            case R.id.btn_version:
                cardType();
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
     open the card
     0: success, -1 : failed
     */
    private void open() {
        try {
            int ret = iAidMifareUltraEv1.powerOn();
            showResult(tvTip, ret == 0 ? "open success" : "open failed");

        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * true : success, false: failed
     */
    private void close() {
        try {
            boolean ret = iAidMifareUltraEv1.powerOff();
            showResult(tvTip, ret ? "close success" : "close failed");
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * read the addr 04, get 16 len data
     */
    private void read() {

        try {
            byte[] result = iAidMifareUltraEv1.onReadData(4, 16);
            showResult(tvTip, "read data: " + ConvertUtils.bytes2HexString(result));
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * write the page addr: 04
     * write data: 12345679
     */
    private void write() {
        String data = "12345679";
        try {
            int ret = iAidMifareUltraEv1.onWriteData(4, ConvertUtils.hexString2Bytes(data));
            Log.d(TAG, "write: " + ret);
            showResult(tvTip, "write data: " + (ret == 0 ? "success" : "failed"));

        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * write the :04 page
     * write data: "12345679"
     * data len: 4
     */
    private void compatibleWrite() {
        byte[] data = ConvertUtils.hexString2Bytes("12345679");
        try {
            int ret = iAidMifareUltraEv1.onCompatibleWriteData(4, data.length, data);
            Log.d(TAG, "write: " + ret);
            showResult(tvTip, "write data: " + (ret == 0 ? "success" : "failed"));

        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * this key is 16byte
     */
    private void auth() {
        byte[] key = ConvertUtils.hexString2Bytes("00000000");
        byte[] pack = ConvertUtils.hexString2Bytes("0000");
        try {
            int ret = iAidMifareUltraEv1.onAuthority(key, pack);
            showResult(tvTip, "auth: " + (ret == 0 ? "success" : "failed"));
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * write the key 16byte
     */
    private void writeKey() {
        byte[] key = ConvertUtils.hexString2Bytes("00000000");
        byte[] pack = ConvertUtils.hexString2Bytes("0000");
        try {
            int ret = iAidMifareUltraEv1.onWriteKey(key, pack);
            showResult(tvTip, "write key: " + (ret == 0 ? "success" : "failed"));
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * counter : 00 1byte
     */
    private void readCounter() {
        try {
            byte[] result = iAidMifareUltraEv1.onReadCounter(ConvertUtils.hexString2Bytes("00"));
            showResult(tvTip, "read counter: " + ConvertUtils.bytes2HexString(result));
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * counter: 00 1byte
     * value 4byte:
     */
    private void increaseCounter() {
        byte[] counter = ConvertUtils.hexString2Bytes("00");
        byte[] data = ConvertUtils.hexString2Bytes("00000000");
        try {
            byte[] result =  iAidMifareUltraEv1.onAddCount(counter,data);
            showResult(tvTip, "increase counter: " + ConvertUtils.bytes2HexString(result));
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     *
     */
    private void readSign() {
        try {
            byte[] result = iAidMifareUltraEv1.onReadSignData();
            showResult(tvTip, "read sign: " + ConvertUtils.bytes2HexString(result));
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    private void checkTear() {
        try {
           int ret = iAidMifareUltraEv1.onCheckTearing(ConvertUtils.hexString2Bytes("00"));
            showResult(tvTip, "check tearing: " + (ret == 0?"normal":"action TEARING"));
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    private void cardType(){
        try {
           String result = iAidMifareUltraEv1.onReadCardType();
            Log.d(TAG, "cardType: " +  result);

           showResult(tvTip,"card type: " + result);

        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }


}