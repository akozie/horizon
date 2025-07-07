package com.horizonpay.sample.activity;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.R;
import com.horizonpay.sample.utils.AidsUtil;
import com.horizonpay.sample.utils.EmvUtil;
import com.horizonpay.smartpossdk.aidl.emv.AidEntity;
import com.horizonpay.smartpossdk.aidl.emv.AidNewEntity;
import com.horizonpay.smartpossdk.aidl.emv.CapkEntity;
import com.horizonpay.smartpossdk.aidl.emv.IAidlEmvL2;
import com.horizonpay.smartpossdk.data.SysConst;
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
 * Author          : Atos
 * Date            : 2017/12/18
 * Modify          : create file
 **************************************************************************************************/
public class AidManagerActivity extends BaseActivity {
    private final String LOG_TAG = AidManagerActivity.class.getSimpleName();
    private final boolean LOG_ENABLE = true;
    private IAidlEmvL2 mEmvL2;
    private boolean isSupport;
    @BindView(R.id.textView)
    TextView textView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aid);
        ButterKnife.bind(this);

        try {
            mEmvL2 = DeviceHelper.getEmvHandler();
            Log.d(LOG_TAG, "onCreate: " + mEmvL2);
            isSupport = mEmvL2.isSupport();
        } catch (RemoteException e) {
            e.printStackTrace();
            ToastUtils.showShort(e.getMessage());
        }
    }

    @OnClick({R.id.downloadAid, R.id.clearAid, R.id.getAidList})
    public void onClick(View view) {
        if (!isSupport) {
            ToastUtils.showShort(R.string.err_not_support_api);
            return;
        }

        switch (view.getId()) {
            case R.id.downloadAid:
                new Thread(new Runnable() {
                    @Override
                    public void run() {
//                        downloadAID();
                        addAid();
                    }
                }).start();
                break;
            case R.id.clearAid:
                clearAID();
                break;
            case R.id.getAidList:
                getAIDList();
                break;
        }
    }

    private void downloadAID() {
        List<AidEntity> aidEntityList = AidsUtil.getAllAids();

        boolean ret = false;
//        try {
//            mEmvL2.addAids(aidEntityList);
//        } catch (RemoteException e) {
//            throw new RuntimeException(e);
//        }
        for (int i = 0; i < aidEntityList.size(); i++) {
            String tip = "Download aid" + String.format("(%d)", i);
            showResult(textView, tip);
            AidEntity emvAidPara = aidEntityList.get(i);
            try {
                ret = mEmvL2.addAid(emvAidPara);
                if (!ret) {
                    break;
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            SystemClock.sleep(50);
            showResult(textView, "Download aid :" + emvAidPara.getAID() + (ret == true ? " success" : " fail"));
        }
    }

    private void initAid() {

        try {
            IAidlEmvL2 iAidlEmvL2 = DeviceHelper.getEmvHandler();

            iAidlEmvL2.deleteAllAids();

            List<AidEntity> aidEntityList = EmvUtil.getAidList();
            if (aidEntityList == null) {
                Log.d("TAG", "aidEntityList: null");

                return;
            }
            boolean ret = iAidlEmvL2.addAids(aidEntityList);
            if (ret) {
                showResult(textView, "Download aid :" + aidEntityList.size() + (ret == true ? " success" : " fail"));

            }

        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
        //clear the aid
        ////  "emvId": "08"

    }

    private void initNewAid() {
        try {
            IAidlEmvL2 iAidlEmvL2 = DeviceHelper.getEmvHandler();

            iAidlEmvL2.deleteAllAids();

            List<AidNewEntity> aidEntityList = EmvUtil.getNewAidList();
            if (aidEntityList == null) {
                Log.d("TAG", "aidEntityList: null");

                return;
            }
            boolean ret = iAidlEmvL2.newAddAids(aidEntityList);
            if (ret) {
                showResult(textView, "Download aid :" + aidEntityList.size() + (ret == true ? " success" : " fail"));

            }

        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
        //clear the aid
        ////  "emvId": "08"

    }

    /**
     * check use which aid inject way
     */
    private void addAid() {
        String sdkVersion = "";
        try {
            Bundle bundle = DeviceHelper.getDevice().getSysHandler().getDeviceInfo();
            sdkVersion = bundle.getString(SysConst.DeviceInfo.DEVICE_SDK_VER);
            Log.d(LOG_TAG, "searchCard: " + sdkVersion);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
        if (!TextUtils.isEmpty(sdkVersion)) {
            if (sdkVersion.compareTo("2.21.250103") >= 0) {
                initNewAid();
            } else {
                initAid();
            }
        } else {
            //still go the old aid
            initAid();
        }
    }

    /**
     * init capk
     */

    private void clearAID() {
        try {
            boolean ret = mEmvL2.deleteAllAids();
            if (ret) {
                showResult(textView, getString(R.string.mesg_aid_clear_succ));
            } else {
                showResult(textView, getString(R.string.mesg_aid_clear_fail));
            }
        } catch (RemoteException e) {

        }

    }

    private void getAIDList() {

        List<AidEntity> aidEntityList = null;
        try {
            aidEntityList = mEmvL2.getAidParaList();
            StringBuilder builder = new StringBuilder();
            builder.append("\n AID num: " + aidEntityList.size());
            for (int i = 0; i < aidEntityList.size(); i++) {
                AidEntity emvAidPara = aidEntityList.get(i);
                builder.append("\n AID:\n" + emvAidPara.getAID());
                builder.append("\n TermAppVer: " + emvAidPara.getAppVersion());
                builder.append("\n TFL_Domestic: " + emvAidPara.getFloorLimit());
                builder.append("\n TAC_Default: " + emvAidPara.getTacDefault());
                builder.append("\n TAC_Online: " + emvAidPara.getTacOnline());
                builder.append("\n TAC_Denial: " + emvAidPara.getTacDenial());
                builder.append("\n RdVisaTransLimit: " + emvAidPara.getRdVisaTransLimit());
                builder.append("\n RFOfflineLimit: " + emvAidPara.getRdCtlsFloorLimit());
                builder.append("\n RFTransLimit: " + emvAidPara.getRdCtlsTransLimit());
                builder.append("\n RFCVMLimit: " + emvAidPara.getRdCtlsCvmLimit());
                builder.append("\n DDOL: " + emvAidPara.getDDOL());
            }

            showResult(textView, builder.toString());
        } catch (RemoteException e) {
            e.printStackTrace();
            showResult(textView, e.getMessage());
        }

    }


    @Override
    protected void setButtonName() {

    }


}