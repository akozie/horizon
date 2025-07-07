package com.horizonpay.sample.activity;

import android.os.Bundle;
import android.os.RemoteException;
import android.widget.Button;
import android.widget.TextView;

import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.R;
import com.horizonpay.sample.utils.AppLog;
import com.horizonpay.sample.utils.SweetDialogUtil;
import com.horizonpay.smartpossdk.aidl.psamcard.IAidlPsamCard;
import com.horizonpay.utils.ConvertUtils;
import com.horizonpay.utils.ToastUtils;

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
public class PsamCardActivity extends BaseActivity {
    private final String LOG_TAG = PsamCardActivity.class.getSimpleName();
    IAidlPsamCard psamCard;
    private boolean isSupport;

    @BindView(R.id.textView)
    TextView textView;

    @BindView(R.id.button)
    Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_with_button);
        ButterKnife.bind(this);

        setButtonName();

        try {
            psamCard = DeviceHelper.getPsamCard();
            isSupport = psamCard.isSupport();
        } catch (RemoteException e) {
            e.printStackTrace();
        }

    }

    @OnClick({R.id.button})
    public void onClick() {
        if (!isSupport) {
            ToastUtils.showShort(R.string.err_not_support_api);
            showResult(textView, getString(R.string.err_not_support_api));
        } else {

            AppLog.d(LOG_TAG,"onClick: Satart search card >>>>>>");
            new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        exchangeApdu();
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
            });

        }
    }


    private void exchangeApdu() throws RemoteException {
        try {

             /*   card detect mode
                2 = PSAMSlOT2;
                3 = PSAMSlOT3;
                1 = PSAMSlOT1;
              */
            String cmd = "00A4040008A00000033301010100";
            byte[] atr = new byte[64];
           boolean ret =  psamCard.powerOn(1,0,atr);
           if (ret){
               showResult(textView, "PSAM power on successful");
           }else{
               SweetDialogUtil.showError(PsamCardActivity.this, getString(R.string.msg_readfail_retry));
               return;
           }

            byte[] cmdBytes = ConvertUtils.hexString2Bytes(cmd);
            byte[] tmp = new byte[256];
            byte[] data = psamCard.exchangeCmd(tmp, cmdBytes, cmdBytes.length);

            if (data != null){
                showResult(textView, ConvertUtils.bytes2HexString(data));
            }else {
                showResult(textView, "get data null");
            }


        } catch (Exception e) {
            e.printStackTrace();
            showResult(textView, e.toString());
        }
    }

    @Override
    protected void setButtonName() {
        button.setText(getString(R.string.menu_apdu));
    }


}