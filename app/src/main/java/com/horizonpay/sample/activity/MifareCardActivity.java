package com.horizonpay.sample.activity;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.R;
import com.horizonpay.sample.utils.AppLog;
import com.horizonpay.sample.utils.HexUtil;
import com.horizonpay.sample.utils.SweetDialogUtil;
import com.horizonpay.smartpossdk.SdkResult;
import com.horizonpay.smartpossdk.aidl.cardreader.IAidlCardReader;
import com.horizonpay.smartpossdk.aidl.emv.AidlCheckCardListener;
import com.horizonpay.smartpossdk.aidl.m0ccard.IAidlM0CCard;
import com.horizonpay.smartpossdk.aidl.m0ev1card.IAidlM0Ev1Card;
import com.horizonpay.smartpossdk.aidl.m1card.IAidlM1Card;
import com.horizonpay.smartpossdk.aidl.magcard.TrackData;
import com.horizonpay.smartpossdk.data.CardReaderConst;
import com.horizonpay.smartpossdk.data.CardTypeConst;
import com.horizonpay.smartpossdk.data.MifareConst;
import com.horizonpay.utils.AlgorithmUtils;
import com.horizonpay.utils.ConvertUtils;

import java.util.Arrays;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;


public class MifareCardActivity extends BaseActivity {
    private static final String TAG = "MifareCardActivity";
    IAidlCardReader cardreader;
    IAidlM1Card m1card;
    IAidlM0Ev1Card m0Ev1Card;
    IAidlM0CCard m0CCard;
    private boolean isSupport;
    @BindView(R.id.textView)
    TextView textView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mifare);
        ButterKnife.bind(this);

        setButtonName();
        try {
            cardreader = DeviceHelper.getCardReader();
            m1card = DeviceHelper.getM1CardHandler();
            m0CCard = DeviceHelper.getM0CCardHandler();
            m0Ev1Card = DeviceHelper.getM0Ev1CardHandler();
            isSupport = m1card.isSupport();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @OnClick({R.id.m1, R.id.m0c, R.id.m0ev1})
    public void onClick(View view) {
        if (!isSupport) {
            showResult(textView, getString(R.string.err_not_support_api));
            return;
        }

        showResult(textView, getString(R.string.msg_rfcard));
        switch (view.getId()) {
            case R.id.m1:
//                m1CardProcess();
                searchCard(new String[]{CardReaderConst.ReaderTYPE.ICC_READERTYPE_M1CARD});
//                searchCard(new String[]{CardReaderConst.ReaderTYPE.ICC_READERTYPE_M1CARD,
//                        CardReaderConst.ReaderTYPE.ICC_READERTYPE_M0CCARD,
//                        CardReaderConst.ReaderTYPE.ICC_READERTYPE_M0Ev1CARD});
                break;
            case R.id.m0c:
                searchCard(new String[]{CardReaderConst.ReaderTYPE.ICC_READERTYPE_M0CCARD});
                break;
            case R.id.m0ev1:
                searchCard(new String[]{CardReaderConst.ReaderTYPE.ICC_READERTYPE_M0Ev1CARD});
                break;
        }

    }

    private void searchCard(final String[] cardType) {
        try {
            cardreader.readICCard(false, true, 30 * 1000, cardType, checkCardListener);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private AidlCheckCardListener.Stub checkCardListener = new AidlCheckCardListener.Stub() {
        @Override
        public void onFindMagCard(TrackData data) throws RemoteException {
            AppLog.d(TAG, "onFindMagCard: ");
        }

        @Override
        public void onSwipeCardFail() throws RemoteException {
            AppLog.d(TAG, "onSwipeCardFail: ");
        }

        @Override
        public void onFindICCard() throws RemoteException {
            showResult(textView, "Find Contact IC Card");

        }

        @Override
        public void onFindRFCard(int ctlsCardType) throws RemoteException {
            AppLog.d(TAG, "onFindRFCard: " + ctlsCardType);
            showResult(textView, "Find Contactless IC Card");
            mifareCardProcess(ctlsCardType);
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


    private void mifareCardProcess(int cardType) {
        AppLog.d(TAG, "cardType is " + cardType);
        switch (cardType) {
            case CardTypeConst.MIFARE_TYPE.MIFARE_CLASSIC_CARD:
                m1CardProcess();
                break;
            case CardTypeConst.MIFARE_TYPE.MIFARE_ULTRALIGHT_EV1:
                m0Ev1CardProcess();
                break;
            case CardTypeConst.MIFARE_TYPE.MIFARE_ULTRALIGHT_C:
                m0CCardProcess();
                break;
        }
    }

    private void m0Ev1CardProcess() {
        final String CMD_READ = "04000000";
        StringBuilder builder = new StringBuilder();
        if (m0Ev1Card == null) {
            SweetDialogUtil.showError(MifareCardActivity.this, getString(R.string.msg_readfail_retry));
            return;
        }


        try {
            builder.append("Mifare Utralight EV1 Card Test\n");

            byte[] ver = new byte[16];
            m0Ev1Card.getVersion(ConvertUtils.hexString2Bytes("03000000"), ver);
            builder.append("Version:" + ConvertUtils.bytes2HexString(ver) + "\n");

            byte[] sign = new byte[40];
            m0Ev1Card.readSign(ConvertUtils.hexString2Bytes("0B000000"), sign);
            builder.append("ReadSign:" + ConvertUtils.bytes2HexString(sign) + "\n");

            byte[] bytes = new byte[4];
            byte[] readRslt = new byte[24];
            for (int i = 0; i < 40; i++) {
                HexUtil.int2bytes(i, bytes, 0);
                m0Ev1Card.read(
                        ConvertUtils.hexString2Bytes("04000000" + ConvertUtils.bytes2HexString(bytes))
                        , readRslt);
                String outPut =
                        "---------\npage " + i
                                + " " + " page byte " + ConvertUtils.bytes2HexString(bytes) + " "
                                + ConvertUtils.bytes2HexString(readRslt);
                builder.append(outPut + "\n");
                Log.i("M0ev1-read", outPut);
            }
            showResult(textView, builder.toString());
            //fast_read
            //05000000
            //auth 0A000000
        } catch (RemoteException e) {
            e.printStackTrace();
        }


    }


    private void m0CCardProcess() {
        final String CMD_READ = "04000000";
        StringBuilder builder = new StringBuilder();
        if (m0CCard == null) {
            SweetDialogUtil.showError(MifareCardActivity.this, getString(R.string.msg_readfail_retry));
            return;
        }

        byte[] rslt = new byte[24];
        try {
            builder.append("Mifare Utralight C Card Test\n");
            m0CCard.read(ConvertUtils.hexString2Bytes(CMD_READ + "01000000"), rslt);
            builder.append("read:" + ConvertUtils.bytes2HexString(rslt) + "\n");

            for (int i = 0; i < 21; i++) {
                byte[] pageIdx = new byte[4];
                byte[] rst2 = new byte[24];
                HexUtil.int2bytes(i, pageIdx, 0);
                m0CCard.read(ConvertUtils.hexString2Bytes(CMD_READ + ConvertUtils.bytes2HexString(pageIdx)), rst2);

                String outPut =
                        "---------\npage " + i
                                + " " + " page byte " + ConvertUtils.bytes2HexString(pageIdx) + " "
                                + ConvertUtils.bytes2HexString(rst2) + "\n";

                builder.append(outPut);
                Log.i("M0c-read", outPut);
            }


            //auth1auth2
            byte[] KEY_DOUBLE = ConvertUtils.hexString2Bytes("49454D4B41455242214E4143554F5946");
            byte randomA[] = ConvertUtils.hexString2Bytes("A8AF3B256C75ED40");
            String AUTH1_CMD = "08000000";
            String AUTH2_CMD = "09000000";
            byte[] auth1Out = new byte[16];
            byte[] auth1cmd = ConvertUtils.hexString2Bytes(AUTH1_CMD);

            m0CCard.auth1(ConvertUtils.hexString2Bytes(AUTH1_CMD), auth1Out);
            Log.i(TAG, "auth1out-" + ConvertUtils.bytes2HexString(auth1Out));
            builder.append("auth1 out: " + ConvertUtils.bytes2HexString(auth1Out) + "\n");
            byte[] randomBEncrypt = new byte[8];
            System.arraycopy(auth1Out, 8, randomBEncrypt, 0, 8);
            byte[] IV = new byte[8];
            System.arraycopy(randomBEncrypt, 0, IV, 0, 8);
            Log.i(TAG, ConvertUtils.bytes2HexString(randomBEncrypt));   //Get Random bytes after encryption
            builder.append("randomBEncrypt: " + ConvertUtils.bytes2HexString(randomBEncrypt) + "\n");

            byte[] randomB = AlgorithmUtils.decrypt3DESCBC(randomBEncrypt, KEY_DOUBLE, new byte[8]);
            byte[] randomBFirstB2Last = HexUtil.insertFirst2Last(randomB);//第一个字节放到最后一个

            String randomArandomBFirst2Last =
                    ConvertUtils.bytes2HexString(randomA) + ConvertUtils.bytes2HexString(randomBFirstB2Last);

            Log.i(TAG, "rbEncrypt-" + ConvertUtils.bytes2HexString(randomBEncrypt));
            Log.i(TAG, "rb-" + ConvertUtils.bytes2HexString(randomB));
            Log.i(TAG, "rbf2l-" + ConvertUtils.bytes2HexString(randomBFirstB2Last));
            Log.i(TAG, "ra+rbf2l-" + randomArandomBFirst2Last);
            Log.i(TAG, "IV-" + ConvertUtils.bytes2HexString(IV));

            builder.append("rbEncrypt-" + ConvertUtils.bytes2HexString(randomBEncrypt) + "\n");
            builder.append("rb-" + ConvertUtils.bytes2HexString(randomB) + "\n");
            builder.append("rbf2l-" + ConvertUtils.bytes2HexString(randomBFirstB2Last) + "\n");
            builder.append("ra+rbf2l-" + randomArandomBFirst2Last + "\n");
            builder.append("IV-" + ConvertUtils.bytes2HexString(IV) + "\n");

            byte[] asAuth2Input = AlgorithmUtils.encrypt3DESCBC(ConvertUtils.hexString2Bytes(randomArandomBFirst2Last), KEY_DOUBLE, IV);

            String asAuth2InputStr = ConvertUtils.bytes2HexString(asAuth2Input);
            byte[] IVCard = new byte[8];
            System.arraycopy(asAuth2Input, 8, IVCard, 0, 8);

            builder.append("asAuth2InputStr-" + asAuth2InputStr + "\n");
            byte[] auth2 = ConvertUtils.hexString2Bytes(AUTH2_CMD + asAuth2InputStr);
            byte[] auth2Out = new byte[16];
            m0CCard.auth2(auth2, auth2Out);

            byte[] auth2Out8 = new byte[8];
            System.arraycopy(auth2Out, 8, auth2Out8, 0, 8);

            byte[] randomAF2L = AlgorithmUtils.decrypt3DESCBC(auth2Out8, KEY_DOUBLE, IVCard);

            byte[] randomAoriginal = HexUtil.insertLast2First(randomAF2L);

            builder.append("auth2-" + ConvertUtils.bytes2HexString(auth2) + "\n");
            builder.append("auth2Out-" + ConvertUtils.bytes2HexString(auth2Out) + "\n");
            builder.append("auth2Out8-" + ConvertUtils.bytes2HexString(auth2Out8) + "\n");
            builder.append("IVCard-" + ConvertUtils.bytes2HexString(IVCard) + "\n");
            builder.append("randomAF2L-" + ConvertUtils.bytes2HexString(randomAF2L) + "\n");
            builder.append("randomAoriginal-" + ConvertUtils.bytes2HexString(randomAoriginal) + "\n");
            if (ConvertUtils.bytes2HexString(randomA).equals(ConvertUtils.bytes2HexString(randomAoriginal))) {
                builder.append("auth1-auth2-success" + "\n");
            } else {
                builder.append("auth1-auth2-failed" + "\n");
            }


            showResult(textView, builder.toString());
        } catch (RemoteException e) {
            e.printStackTrace();
        }


    }


    private void m1CardProcess() {
        try {
            byte[] key = new byte[]{(byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xff};
            byte[] uid = new byte[64];

            StringBuilder builder = new StringBuilder();
            if (m1card == null) {
                SweetDialogUtil.showError(MifareCardActivity.this, getString(R.string.msg_readfail_retry));
                return;
            }

            int ret = m1card.authority(MifareConst.KeyType.KEYTYPE_A, 1, key, uid);
            if (ret != SdkResult.Success) {
                showResult(textView, "M1 card authority:" + ret);
                return;
            }
            Log.d(TAG, "m1CardProcess: " + ConvertUtils.bytes2HexString(uid));

            int len = 16;
            byte[] buf = new byte[len];
            byte[] value = new byte[]{(byte) 0x0A};
            byte[] write = new byte[]{(byte) 0x12, (byte) 0x34, (byte) 0x56, (byte) 0x78, (byte) 0x90, (byte) 0xAB, (byte) 0xCD, (byte) 0xEF, (byte) 0x12, (byte) 0x34, (byte) 0x56, (byte) 0x78, (byte) 0x90, (byte) 0xAB, (byte) 0xCD, (byte) 0xEF};

            byte[] write1 = new byte[]{(byte) 0x12, (byte) 0x34, (byte) 0x56, (byte) 0x78, (byte) 0x90, (byte) 0xAB, (byte) 0xCD, (byte) 0xEF, (byte) 0x12, (byte) 0x34, (byte) 0x56, (byte) 0x78, (byte) 0x90, (byte) 0xAB, (byte) 0xCD, (byte) 0xEF};

            Arrays.fill(write, (byte) 0x00);

            write[4] = (byte) 0xff;
            write[5] = (byte) 0xff;
            write[6] = (byte) 0xff;
            write[7] = (byte) 0xff;
            write[12] = ~0;
            write[13] = 0;
            write[14] = ~0;
            write[15] = 0;

            builder.append("M1Card Test\n");
            m1card.readBlock(4, buf);
            builder.append("readBlock4:" + HexUtil.bytesToHexString(buf) + "\n");

            int result = m1card.writeBlock(4, write1);
            builder.append("writeBlock4:" + HexUtil.bytesToHexString(write1) + "\n" + " result: " + result+ "\n");

            m1card.readBlock(4, buf);
            builder.append("readBlock4:" + HexUtil.bytesToHexString(buf) + "\n");

            m1card.readBlock(0, buf);
            builder.append("readBlock0:" + HexUtil.bytesToHexString(buf) + "\n");

            m1card.readBlock(1, buf);
            builder.append("readBlock1:" + HexUtil.bytesToHexString(buf) + "\n");

            m1card.operateBlock(MifareConst.OperType.INCREMENT, 4, value, 0);
            m1card.readBlock(4, buf);
            builder.append("=====operateBlock INCREMENT=====\n");
            builder.append("readBlock4:" + HexUtil.bytesToHexString(buf) + "\n");


            m1card.operateBlock(MifareConst.OperType.DECREMENT, 4, value, 0);
            m1card.readBlock(4, buf);
            builder.append("=====operateBlock DECREMENT=====\n");
            builder.append("readBlock4:" + HexUtil.bytesToHexString(buf) + "\n");

            m1card.operateBlock(MifareConst.OperType.BACKUP, 4, null, 1);
            m1card.readBlock(4, buf);
            builder.append("=====operateBlock BACKUP=====\n");
            builder.append("readBlock4:" + HexUtil.bytesToHexString(buf) + "\n");

            showResult(textView, builder.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void mifareUltralightEv1Process() {

    }

    @Override
    protected void setButtonName() {
    }


}