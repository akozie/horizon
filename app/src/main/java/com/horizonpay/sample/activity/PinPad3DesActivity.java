package com.horizonpay.sample.activity;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.utils.AppLog;
import com.horizonpay.smartpossdk.aidl.pinpad.AidlPinPadInputListener;
import com.horizonpay.smartpossdk.aidl.pinpad.IAidlPinpad;
import com.horizonpay.smartpossdk.data.PinpadConst;
import com.horizonpay.sample.R;
import com.horizonpay.sample.utils.HexUtil;

import com.horizonpay.utils.AlgorithmUtils;
import com.horizonpay.utils.ConvertUtils;
import com.horizonpay.utils.FormatUtils;

import java.util.Arrays;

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
public class PinPad3DesActivity extends BaseActivity {

    private static final String TAG = "PinPad3DesActivity";
    private static final int KEK_KEY_INDEX = 0;
    private static final int MASTER_KEY_INDEX = 0;
    private static final int WORK_KEY_INDEX = 0;
    IAidlPinpad innerpinpad;
    private boolean isSupport;
    @BindView(R.id.textView)
    TextView textView;

    private String KEK = "FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF";
    private String clearMasterKey = "31313131313131313131313131313131"; // plaintext masterKey

    private String enMasterKey = "E168332B6C49D3C7E168332B6C49D3C7"; //encryption by the kek key
    private String clearPinKey = "35353535353535353535353535353535";   //plaintext pin key

    private String enPinkey = "D0FB24EA73F599C1D0FB24EA73F599C1";      // encryption pin key ,Encrypted by Masterkey

    private String clearMacKey = "33333333333333333333333333333333";   // plaintext mac key

    private String enMackey = "4BF6E91B1E3A9D814BF6E91B1E3A9D81";      //encryption mac key,Encrypted by Masterkey

    private String clearDataKey = "37373737373737373737373737373737";  //plain data key
    private String enDataKey = "16B2CCB944DA2CE916B2CCB944DA2CE9";      //encryption data key,Encrypted by Masterkey



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pinpad_3des);
        ButterKnife.bind(this);
        setButtonName();
        try {
            innerpinpad = DeviceHelper.getPinpad();
            isSupport = innerpinpad.isSupport();
            innerpinpad.setKeyAlgorithm(PinpadConst.KeyAlgorithm.DES);
        } catch (RemoteException e) {
            showResult(textView, e.getMessage());
        }

    }

    @OnClick({R.id.loadmasterkey, R.id.loadclearmasterkey, R.id.loadworkkey, R.id.inputPin, R.id.calcMac, R.id.inputoffPin,R.id.loadPlainWorkKey})
    public void onClick(View view) {
        if (!isSupport) {
            showResult(textView, getString(R.string.err_not_support_api));
        }

        switch (view.getId()) {
            case R.id.loadmasterkey:
                loadMasterKey();
                break;
            case R.id.loadclearmasterkey:
                loadClearMasterKey();
                break;
            case R.id.loadworkkey:
                loadWorkKey();
                break;
            case R.id.inputPin:
                inputPin();
//                newInputOnlinePIN();
                break;
            case R.id.inputoffPin:
                inputOfflinePin();
                break;
            case R.id.calcMac:
                calcMac();
                break;
            case R.id.loadPlainWorkKey:
                loadPlainWorkKey();
                break;

            default:
                break;
        }
    }

    private void loadClearMasterKey() {
        try {
            //MK: 4B9F30D51BCB6A594B9F30D51BCB6A59 31313131313131313131313131313131
            byte[] masterKey = HexUtil.hexStringToByte(clearMasterKey);
            boolean result = innerpinpad.injectClearTMK(MASTER_KEY_INDEX, masterKey, new byte[4]);
            if (result) {
                showResult(textView, "loadClearMasterKey [31313131313131313131313131313131] success");
            } else {
                showResult(textView, "loadClearMasterKey [31313131313131313131313131313131] failed");
            }

        } catch (RemoteException e) {
            AppLog.d(TAG, e.getMessage());
        }
    }

    private void loadMasterKey() {
        try {
            // KEK: FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF
            // MK:  31313131313131313131313131313131
            // FIXME: 2023/8/1 add the load tek ----bruce
            byte[] TKey = HexUtil.hexStringToByte(KEK);
            boolean ret = innerpinpad.injectTek(KEK_KEY_INDEX,TKey,null);
            if (ret) {
                showResult(textView, "injectSecureTEK [FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF] success");
            } else {
                showResult(textView, "injectSecureTEK [FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF] failed");
            }

            byte[] masterKey = HexUtil.hexStringToByte(enMasterKey);
            byte[] kcv = HexUtil.hexStringToByte("40826A58");

            boolean result = innerpinpad.injectSecureTMK(KEK_KEY_INDEX, MASTER_KEY_INDEX, masterKey, kcv);
            if (result) {
                showResult(textView, "injectSecureTMK [31313131313131313131313131313131] success");
            } else {
                showResult(textView, "injectSecureTMK [31313131313131313131313131313131] failed");
            }
            getRandomNumber(2);
        } catch (RemoteException e) {
            AppLog.d(TAG, e.getMessage());
        }

    }

    public String getRandomNumber(int len) {
        if (len > 16) {
            return null;
        }
        byte[] aa = new byte[0];
        byte[] bb = new byte[0];
        byte[] cc = new byte[0];
        byte[] dd = new byte[0];
        try {
            aa = innerpinpad.getRandom();
            bb = innerpinpad.getRandom();
            cc = innerpinpad.getRandom();
            dd = innerpinpad.getRandom();
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }

        String s = ConvertUtils.bytes2HexString(aa) + ConvertUtils.bytes2HexString(bb) + ConvertUtils.bytes2HexString(cc) + ConvertUtils.bytes2HexString(dd);
        Log.d(TAG, "getRandomNumber: " + s);

        StringBuffer stringBuffer = new StringBuffer();

        s = s.toLowerCase();
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isLowerCase(s.charAt(i))) {
                stringBuffer.append(s.charAt(i));
            }
        }

        Log.d(TAG, "getRandomNumber: " + stringBuffer.toString());

        if (stringBuffer.toString().length() < 16) {
            for (int i = stringBuffer.toString().length(); i < 16; i++) {
                stringBuffer.append("0");
            }
        }

        Log.d(TAG, "getRandomNumber: " + stringBuffer.toString());

        return stringBuffer.toString().substring(0,len);
    }


    private void loadWorkKey() {
        //Pin key: 35353535353535353535353535353535
        try {
            //Encrypted PIN key
            byte[] pinKey = HexUtil.hexStringToByte(enPinkey);
            byte[] kcv = HexUtil.hexStringToByte("D2DB51F1");   // load PIN key "35353535353535353535353535353535"
            kcv = AlgorithmUtils.encrypt3DES(ConvertUtils.hexString2Bytes("0000000000000000"), ConvertUtils.hexString2Bytes(clearPinKey)); //D2DB51F1
            Log.d(TAG, "loadWorkKey: " + ConvertUtils.bytes2HexString(Arrays.copyOfRange(kcv,0,4)));
            boolean result = innerpinpad.injectWorkKey(WORK_KEY_INDEX, PinpadConst.PinPadKeyType.TPINK, pinKey,  Arrays.copyOfRange(kcv,0,4));
            if (result) {
                showResult(textView, "load pin key success");
            } else {
                showResult(textView, "load pin key failed");
            }
        } catch (RemoteException e) {
            AppLog.d(TAG, e.getMessage());
        }
        //Mac key: 33333333333333333333333333333333
        try {
            //Encrypted Mac key
            byte[] mackey = HexUtil.hexStringToByte(enMackey);
            byte[] kcv = AlgorithmUtils.encrypt3DES(ConvertUtils.hexString2Bytes("0000000000000000"), ConvertUtils.hexString2Bytes(clearMacKey)); //ADC67D84

            boolean result = innerpinpad.injectWorkKey(WORK_KEY_INDEX, PinpadConst.PinPadKeyType.TMACK, mackey, Arrays.copyOfRange(kcv,0,4));
            if (result) {
                showResult(textView, "load mac key success");
            } else {
                showResult(textView, "load mac key failed");
            }
        } catch (RemoteException e) {
            AppLog.d(TAG, e.getMessage());
        }
        //Data key: 37373737373737373737373737373737
        try {
            //plain data key
            byte[] datakey = HexUtil.hexStringToByte(enDataKey);

            byte[] kcv = AlgorithmUtils.encrypt3DES(ConvertUtils.hexString2Bytes("0000000000000000"), ConvertUtils.hexString2Bytes(clearDataKey)); //3AA3EA2D
            boolean result = innerpinpad.injectWorkKey(WORK_KEY_INDEX, PinpadConst.PinPadKeyType.TDATAK, datakey, Arrays.copyOfRange(kcv,0,4));
            if (result) {
                showResult(textView, "load td key success");
            } else {
                showResult(textView, "load td key failed");
            }
        } catch (RemoteException e) {
            AppLog.d(TAG, e.getMessage());
        }

    }

    /**
     * test the loadPlain work key interface
     */
    private void loadPlainWorkKey() {
        //Pin key: 35353535353535353535353535353535
        try {
            //Encrypted PIN key
            byte[] pinKey = HexUtil.hexStringToByte(clearPinKey);
            byte[] kcv = HexUtil.hexStringToByte("D2DB51F1");   // load PIN key "35353535353535353535353535353535"
            kcv = AlgorithmUtils.encrypt3DES(ConvertUtils.hexString2Bytes("0000000000000000"), ConvertUtils.hexString2Bytes(clearPinKey)); //D2DB51F1
            boolean result = innerpinpad.injectPlainWorkKey(WORK_KEY_INDEX, PinpadConst.PinPadKeyType.TPINK, pinKey, Arrays.copyOfRange(kcv,0,4));
            if (result) {
                showResult(textView, "load pin key success");
            } else {
                showResult(textView, "load pin key failed");
            }
        } catch (RemoteException e) {
            AppLog.d(TAG, e.getMessage());
        }
        //Mac key: 33333333333333333333333333333333
        try {
            //Encrypted Mac key
            byte[] mackey = HexUtil.hexStringToByte(clearMacKey);
            byte[] kcv = AlgorithmUtils.encrypt3DES(ConvertUtils.hexString2Bytes("0000000000000000"), ConvertUtils.hexString2Bytes(clearMacKey)); //ADC67D84
            boolean result = innerpinpad.injectPlainWorkKey(WORK_KEY_INDEX, PinpadConst.PinPadKeyType.TMACK, mackey, Arrays.copyOfRange(kcv,0,4));
            if (result) {
                showResult(textView, "load mac key success");
            } else {
                showResult(textView, "load mac key failed");
            }
        } catch (RemoteException e) {
            AppLog.d(TAG, e.getMessage());
        }
        //Data key: 37373737373737373737373737373737
        try {
            //plain data key
            byte[] datakey = HexUtil.hexStringToByte(clearDataKey);
            byte[] kcv = AlgorithmUtils.encrypt3DES(ConvertUtils.hexString2Bytes("0000000000000000"), ConvertUtils.hexString2Bytes(clearDataKey)); //3AA3EA2D
//            byte[] kcv = new byte[4];
            boolean result = innerpinpad.injectPlainWorkKey(WORK_KEY_INDEX, PinpadConst.PinPadKeyType.TDATAK, datakey, Arrays.copyOfRange(kcv,0,4));
            if (result) {
                showResult(textView, "load td key success");
            } else {
                showResult(textView, "load td key failed");
            }
        } catch (RemoteException e) {
            AppLog.d(TAG, e.getMessage());
        }

    }




    private void inputPin() {
        // FIXME: 2023/8/1 bruce
        Bundle bundle = setPinpadUI(true);
        try {
            innerpinpad.inputOnlinePin(bundle, new int[]{4, 4}, 10, "1234567890123456", 0, PinpadConst.PinAlgorithmMode.ISO9564FMT1, new AidlPinPadInputListener.Stub() {
                @Override
                public void onConfirm(byte[] data, boolean noPin, String s) throws RemoteException {
                    Log.d(TAG, "onConfirm: " + noPin);
                    String builder = "Is Pin input:" + (noPin ? "No" : "Yes") +
                            "\npinBlock:" + HexUtil.bytesToHexString(data);
                    showResult(textView, builder);
                }

                @Override
                public void onSendKey(int keyCode) throws RemoteException {
                }

                @Override
                public void onCancel() throws RemoteException {
                    showResult(textView, "inputOnlinePin: onCancel");
                }

                @Override
                public void onError(int errorCode) throws RemoteException {
                    showResult(textView, "inputOnlinePin:" + "onError:" + errorCode);

                }

                @Override
                public void getPinPadKey(byte[] keys) throws RemoteException {
                    Log.d(TAG, "getPinPadKey: ");
                }

                @Override
                public void getPinNum(String num) throws RemoteException {

                }
            });
        } catch (RemoteException e) {
            e.printStackTrace();
            showResult(textView, "inputOnlinePin:" + "RemoteException");
        }
    }

    private void inputOfflinePin() {
        // FIXME: 2023/8/1 add bruce
        Bundle bundle = setPinpadUI(false);
        try {
            innerpinpad.inputOfflinePin(bundle, new int[]{4, 6}, 15, new AidlPinPadInputListener.Stub() {
                @Override
                public void onConfirm(byte[] data, boolean noPin, String s) throws RemoteException {
                    byte[] formatedData = FormatUtils.appendArray(data, (data.length + 7) / 8 * 8, true, (byte) 0x00);
                    String builder = "Is Pin input:" + (noPin ? "No" : "Yes") +
                            "\npinBlock:" + HexUtil.bytesToHexString(data) +
                            "\nen pin:" + HexUtil.bytesToHexString(formatedData);
                    showResult(textView, builder);
                }

                @Override
                public void onSendKey(int keyCode) throws RemoteException {
                }

                @Override
                public void onCancel() throws RemoteException {
                    showResult(textView, "inputOfflinePin: onCancel");
                }

                @Override
                public void onError(int errorCode) throws RemoteException {
                    showResult(textView, "inputOfflinePin:" + "onError:" + errorCode);

                }

                @Override
                public void getPinPadKey(byte[] keys) throws RemoteException {

                }

                @Override
                public void getPinNum(String num) throws RemoteException {

                }
            });
        } catch (RemoteException e) {
            e.printStackTrace();
            showResult(textView, "inputOfflinePin:" + "RemoteException");
        }
    }

    private void calcMac() {
        byte[] data = HexUtil.hexStringToByte("00000000005010016222620910029130840241205100100367FD3414057DB801BE18A309A544C5174CC777525974CBD467BCC56EA16629F3B016488A6C314921485C75F57066D4682FEDC1F910C5C8136A201279B590898B40D7098461D345168810CCFEBC61204B3E6F364A95175EF54C7EBAAEC2A6AEE44D9783747124D313B78A3F754C5ECC611533C4957377DD2067DF927C80461C4E4C20A8A4CC57EF1CCE2BC1AEEA442431256F66A25AB855912BA82FB8AD308F0EDE358CDDDEA63C95401B8335C8689E5735E0FB96733426FD71A7248E140A95CB4B4313AC0DBDA1E70EA8800000000000");
        byte[] mac = new byte[0];
        try {
            mac = innerpinpad.calcMac(WORK_KEY_INDEX, PinpadConst.MacType.TYPE_X919, data, new byte[16]);
            Log.d(TAG, "calcMac: " + ConvertUtils.bytes2HexString(mac));
            //System.out.println("Random Data:"+ HexUtil.bytesToHexString(innerpinpad.getRandom()));
        } catch (RemoteException e) {
            e.printStackTrace();
        }


        showResult(textView, "Calc mac:" + ConvertUtils.bytes2HexString(mac));

    }


    @Override
    protected void setButtonName() {

    }

    // FIXME: 2023/8/1

    /**
     * add for pin ui
     * bruce
     * @param isOnline
     * @return
     */
    private Bundle setPinpadUI(boolean isOnline) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(PinpadConst.PinpadShow.COMMON_NEW_LAYOUT, false);
        bundle.putString(PinpadConst.PinpadShow.COMMON_OK_TEXT, "Enter");
        bundle.putBoolean(PinpadConst.PinpadShow.COMMON_SUPPORT_BYPASS, false);
        bundle.putBoolean(PinpadConst.PinpadShow.COMMON_SUPPORT_KEYVOICE, true);
        bundle.putBoolean(PinpadConst.PinpadShow.COMMON_IS_RANDOM, false);
        bundle.putBoolean(PinpadConst.PinpadShow.IS_SHOW_PASSWORD_BOX, true);

        if (isOnline) {
            bundle.putString(PinpadConst.PinpadShow.TITLE_HEAD_CONTENT, "Please Enter PIN");
        } else {
            bundle.putString(PinpadConst.PinpadShow.TITLE_HEAD_CONTENT, "Please Enter Offline PIN");
        }
        //
        if (Build.MODEL.equals("S60")){
            bundle.putBoolean("COMMON_IS_PHYSICAL_KEYBOARD", true);

        }
        return bundle;
    }


    /**
     * if the masterKey and pinkey is all plaintext
     * please check this example
     */

    private void test(){

        String masterKey = "070D44CC8AF1D47B51FF11D57BBEC7F6";
        String clearPinKey = "A1CAAADCC4A7DD276E8F8866600A70C8";

        try {
           boolean ret = innerpinpad.injectClearTMK(MASTER_KEY_INDEX,ConvertUtils.hexString2Bytes(masterKey),new byte[4]);

            //encryption clearPinkey first
            if (ret){
                byte[] enPinKey = AlgorithmUtils.encrypt3DES(ConvertUtils.hexString2Bytes(clearPinKey) ,ConvertUtils.hexString2Bytes(masterKey));
                byte[] pinKeyKcv = AlgorithmUtils.encrypt3DES(ConvertUtils.hexString2Bytes("0000000000000000"),ConvertUtils.hexString2Bytes(clearPinKey));
                ret = innerpinpad.injectWorkKey(WORK_KEY_INDEX,PinpadConst.PinPadKeyType.TPINK,enPinKey,Arrays.copyOfRange(pinKeyKcv,0,4));
                Log.d(TAG, "test: inject pinkey : " + ret);
            }

        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }

    }



}