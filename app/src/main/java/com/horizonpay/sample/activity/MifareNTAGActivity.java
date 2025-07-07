package com.horizonpay.sample.activity;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.R;
import com.horizonpay.smartpossdk.aidl.mifarecard.IAidMifareUltraNTAG;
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
public class MifareNTAGActivity extends BaseActivity {

    private String TAG = "MifareUltraEv1Activity";

    IAidMifareUltraNTAG iAidMifareUltraNTAG;



    @BindView(R.id.tv_tip)
    TextView tvTip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mful_ntag_card);
        ButterKnife.bind(this);
        try {
            iAidMifareUltraNTAG = DeviceHelper.getDevice().getMifareUltraNTAG();
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
        setButtonName();

    }

    @OnClick({R.id.btn_open, R.id.btn_close, R.id.btn_read, R.id.btn_write,
            R.id.btn_compatible_write, R.id.btn_auth, R.id.btn_write_key, R.id.btn_read_counter,
            R.id.btn_increase_counter, R.id.btn_read_sign,R.id.btn_version})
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
            case R.id.btn_read_sign:
                readSign();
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
            int ret = iAidMifareUltraNTAG.powerOn();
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
            boolean ret = iAidMifareUltraNTAG.powerOff();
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
            byte[] result = iAidMifareUltraNTAG.onReadData(4, 16);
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
            int ret = iAidMifareUltraNTAG.onWriteData(4, ConvertUtils.hexString2Bytes(data));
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
            int ret = iAidMifareUltraNTAG.onCompatibleWriteData(4, data.length, data);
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
            int ret = iAidMifareUltraNTAG.onAuthority(key, pack);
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
            int ret = iAidMifareUltraNTAG.onWriteKey(key, pack);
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
            byte[] result = iAidMifareUltraNTAG.onReadCounter(ConvertUtils.hexString2Bytes("00"));
            showResult(tvTip, "read counter: " + ConvertUtils.bytes2HexString(result));
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }


    /**
     *
     */
    private void readSign() {
        try {
            byte[] result = iAidMifareUltraNTAG.onReadSignData();
            showResult(tvTip, "read sign: " + ConvertUtils.bytes2HexString(result));
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    private void cardType(){
        try {
            String result = iAidMifareUltraNTAG.onReadCardType();
            Log.d(TAG, "cardType: " +  result);

            showResult(tvTip,"card type: " + result);

        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }




}