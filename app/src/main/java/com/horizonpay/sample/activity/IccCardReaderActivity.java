package com.horizonpay.sample.activity;


import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import com.horizonpay.sample.BuildConfig;
import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.MyApplication;
import com.horizonpay.sample.R;
import com.horizonpay.sample.pay.CardReadMode;
import com.horizonpay.sample.pay.CreditCard;
import com.horizonpay.sample.pay.TransactionResultCode;
import com.horizonpay.sample.utils.AppLog;
import com.horizonpay.sample.utils.CardUtil;
import com.horizonpay.sample.utils.EmvUtil;
import com.horizonpay.sample.utils.TlvDataList;
import com.horizonpay.smartpossdk.aidl.cardreader.IAidlCardReader;
import com.horizonpay.smartpossdk.aidl.emv.AidlCheckCardListener;
import com.horizonpay.smartpossdk.aidl.emv.AidlEmvStartListener;
import com.horizonpay.smartpossdk.aidl.emv.CandidateAID;
import com.horizonpay.smartpossdk.aidl.emv.EmvFinalSelectData;
import com.horizonpay.smartpossdk.aidl.emv.EmvTransData;
import com.horizonpay.smartpossdk.aidl.emv.EmvTransOutputData;
import com.horizonpay.smartpossdk.aidl.emv.IAidlEmvL2;
import com.horizonpay.smartpossdk.aidl.magcard.TrackData;
import com.horizonpay.smartpossdk.data.CardTypeConst;
import com.horizonpay.smartpossdk.data.EmvConstant;
import com.horizonpay.utils.ToastUtils;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/***************************************************************************************************
 *                          Copyright (C),  Shenzhen Horizon Technology Limited                    *
 *                                   http://www.horizonpay.cn                                      *
 ***************************************************************************************************
 * usage           :
 * Version         : 1
 * Author          : Administrator 
 * Date            : 2021/8/4
 * Modify          : create file
 **************************************************************************************************/
public class IccCardReaderActivity extends BaseActivity {
    private final String LOG_TAG = IccCardReaderActivity.class.getSimpleName();
    private IAidlCardReader cardreader;
    private IAidlEmvL2 mEmvL2;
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
            cardreader = DeviceHelper.getCardReader();
//            cardreader.isCardExisted(CardTypeConst.ICC);
            mEmvL2 = DeviceHelper.getEmvHandler();
            isSupport = cardreader.isSupport();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @OnClick({R.id.button})
    public void onClick() {
        if (!isSupport) {
            ToastUtils.showShort(R.string.err_not_support_api);
        } else {
            showResult(textView, getString(R.string.please_insert_card));

            AppLog.d(LOG_TAG, "Satart search card >>>>>>");
            searchCard();
        }
    }

    long startTick;

    private void searchCard() {
        button.setEnabled(false);
        try {
            startTick = System.currentTimeMillis();
            cardreader.searchCard(false, true, true, 30, checkCardListener); //Time-out 30 second
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private AidlCheckCardListener.Stub checkCardListener = new AidlCheckCardListener.Stub() {
        @Override
        public void onFindMagCard(TrackData data) throws RemoteException {
            showResult(textView, "time = " + (System.currentTimeMillis() - startTick) + "ms");
            String builder = "Card: " + data.getCardNo() +
                    "\nTk1: " + data.getTrack1Data() +
                    "\nTk2: " + data.getTrack2Data() +
                    "\nTk3: " + data.getTrack3Data() +
                    "\nExpiryDate: " + data.getExpiryDate() +
                    "\nServiceCode: " + data.getServiceCode() +
                    "\nHolder: " + data.getCardholderName() +
                    "\nIs IC card: " + (data.isIccCard() ? "Yes" : "No");
            showResult(textView, builder);
            stopSearch();
        }

        @Override
        public void onSwipeCardFail() throws RemoteException {
            showResult(textView, "Swip card Failed");
        }

        @Override
        public void onFindICCard() throws RemoteException {
            showResult(textView, "Find Contact IC Card");
            showResult(textView, "time = " + (System.currentTimeMillis() - startTick) + "ms");
            stopSearch();

            CreditCard creditCard = new CreditCard();
            creditCard.setCardReadMode(CardReadMode.CONTACT);
            stopSearch();
            AppLog.i(LOG_TAG, "startEMVProcess>>>>>: ");
            startEMVProcess();
        }

        @Override
        public void onFindRFCard(int ctlsCardType) throws RemoteException {
            showResult(textView, "Find Contactless IC Card");
            showResult(textView, "time = " + (System.currentTimeMillis() - startTick) + "ms");
            stopSearch();
            AppLog.i(LOG_TAG, "startEMVProcess>>>>>: ");
            startEMVProcess();
        }

        @Override
        public void onTimeout() throws RemoteException {
            showResult(textView, "onTimeout");
        }

        @Override
        public void onCancelled() throws RemoteException {
            showResult(textView, "onCancelled");
        }

        @Override
        public void onError(int errCode) throws RemoteException {
            showResult(textView, "onError " + errCode);
        }
    };

    @Override
    protected void setButtonName() {
        button.setText(getString(R.string.menu_icccard_reader));
    }

    private void stopSearch() {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                button.setEnabled(true);
                try {
                    cardreader.cancelSearchCard();
                } catch (RemoteException | NullPointerException e) {
                    e.printStackTrace();
                }
            }
        });

    }

    private void initEmvParam() {
        try {
            mEmvL2.setTermConfig(EmvUtil.getInitTermConfig());
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private void startEMVProcess() {
        initEmvParam();
        EmvTransData emvTransData = new EmvTransData();
        emvTransData.setAmount(1);
        emvTransData.setOtherAmount(0);
        emvTransData.setForceOnline(true);
        emvTransData.setEmvFlowType(EmvConstant.EmvTransFlow.FULL);
        emvTransData.setTransType((byte) 0x00);
        emvTransData.setTransTime("60000");

        Bundle config = new Bundle();
        // FIXME: 2023/8/1 use for centerm
        config.putByte(EmvConstant.EmvTransDataConstants.TRANS_TYPE, (byte) 0x05);
        try {
            mEmvL2.setTransDataConfigExt(config);
        } catch (RemoteException e) {
            e.printStackTrace();
        }

        try {
            mEmvL2.startEmvProcess(emvTransData, emvStartListener);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private AidlEmvStartListener.Stub emvStartListener = new AidlEmvStartListener.Stub() {
        @Override
        public void onRequestAmount() throws RemoteException {
            AppLog.d(LOG_TAG, "emvStartListener onRequestAmount: ");
            mEmvL2.requestAmountResp("1");
        }

        @Override
        public void onRequestAidSelect(int times, List<CandidateAID> aids) throws RemoteException {
            AppLog.d(LOG_TAG, "onRequestAidSelect: " + times);
            mEmvL2.requestAidSelectResp(1);

        }


        @Override
        public void onFinalSelectAid(EmvFinalSelectData emvFinalSelectData) throws RemoteException {
            AppLog.d(LOG_TAG, "onFinalSelectAid: " + emvFinalSelectData.getAid());
            mEmvL2.requestFinalSelectAidResp(emvFinalSelectData.getAid());
        }

        @Override
        public void onConfirmCardNo(final String cardNo) throws RemoteException {
            AppLog.d(LOG_TAG, "onConfirmCardNo: " + cardNo);
            AppLog.i(LOG_TAG, "time = " + (System.currentTimeMillis() - startTick) + "ms");
//            mEmvL2.confirmCardNoResp(true);

            // FIXME: 2023/8/1 update for centerm
            showResult(textView, "test result: " + EmvUtil.showEmvTransResult().toString());

            mEmvL2.stopEmvProcess();

        }


        @Override
        public void onRequestPin(boolean isOnlinePIN, int leftTimes) throws RemoteException {
            AppLog.d(LOG_TAG, "onCardHolderInputPin isOnlinePin: " + isOnlinePIN + "offlinePIN leftTimes: " + leftTimes);

            String PAN = mEmvL2.getTagValue("5A");
            if (PAN != null) {
                PAN = PAN.replace("F", "");
            }
            AppLog.d(LOG_TAG, "onRequestPin: PAN " + PAN);
            mEmvL2.requestPinResp(null, false);

        }

        @Override
        public void onResquestOfflinePinDisp(int i) throws RemoteException {
            if (i == 0) {
                AppLog.d(LOG_TAG, "onResquestOfflinePinDisp: PIN OK !");
            } else {
                AppLog.d(LOG_TAG, "WRONG PIN --> " + i + "Chance Left");
            }

        }


        @Override
        public void onRequestOnline(EmvTransOutputData emvTransOutputData) throws RemoteException {
            AppLog.d(LOG_TAG, "onRequestOnline: true");
            AppLog.d(LOG_TAG, "time = " + (System.currentTimeMillis() - startTick) + "ms");
            String respCode = "00";
            String iccData = "";
            mEmvL2.requestOnlineResp(respCode, iccData);
        }

        @Override
        public void onFinish(final int emvResult, EmvTransOutputData emvTransOutputData) throws RemoteException {
            AppLog.d(LOG_TAG, "CallBack onFinish: ");
            AppLog.d(LOG_TAG, "time = " + (System.currentTimeMillis() - startTick) + "ms");
            emvFinish(emvResult, emvTransOutputData);
        }

        @Override
        public void onError(int errCode) throws RemoteException {
            AppLog.e(LOG_TAG, "onError: errcode: " + errCode);
            emvFinish(EmvConstant.EmvTransResultCode.ERROR_UNKNOWN, new EmvTransOutputData());
        }


    };

    private void emvFinish(int emvResult, EmvTransOutputData emvTransOutputData) throws RemoteException {
        TransactionResultCode transactionResultCode = TransactionResultCode.DECLINED_BY_ONLINE;
        CreditCard creditCard = null;
        AppLog.d(LOG_TAG, "emvFinish Result: " + emvResult);
        AppLog.d(LOG_TAG, "emvFinish AC: " + emvTransOutputData.getAcType());
        showResult(textView, "" + EmvUtil.showEmvTransResult().toString());
    }


}
