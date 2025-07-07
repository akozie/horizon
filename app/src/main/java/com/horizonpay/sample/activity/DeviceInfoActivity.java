package com.horizonpay.sample.activity;


import android.Manifest;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.core.app.ActivityCompat;

import com.horizonpay.sample.BuildConfig;
import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.R;
import com.horizonpay.smartpossdk.data.SysConst.DeviceInfo;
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
 * Author          : Ashur Liu
 * Date            : 2017/12/18
 * Modify          : create file
 **************************************************************************************************/
public class DeviceInfoActivity extends BaseActivity {
    private final String LOG_TAG = DeviceInfoActivity.class.getSimpleName();
    private static final String TAG = "DeviceInfoActivity";

    public static final String DEVICE_IMEI = "imei";
    public static final String DEVICE_IMSI = "imsi";
    public static final String DEVICE_ICCID = "iccid";

    public static final String DEVICE_IMEI_2 = "imei2";
    public static final String DEVICE_IMSI_2 = "imsi2";
    public static final String DEVICE_ICCID_2 = "iccid2";

    private String imei_1;
    private String imei_2;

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
    }

    @OnClick({R.id.button})
    public void onClick() {
        getDeviceInfo();
    }

    private void getDeviceInfo() {
        try {
            String[] telInfo = telephonyCellLocation(this);

            Bundle devInfo = DeviceHelper.getSysHandle().getDeviceInfo();
            String vendor = devInfo.getString(DeviceInfo.DEVICE_VENDOR);
            String model = devInfo.getString(DeviceInfo.DEVICE_MODEL);
            String os_ver = devInfo.getString(DeviceInfo.DEVICE_OS_VER);
            String sn = devInfo.getString(DeviceInfo.DEVICE_SN);
            String sdk_version = devInfo.getString(DeviceInfo.DEVICE_SDK_VER);
            String firmware = devInfo.getString(DeviceInfo.DEVICE_FIRMWARE_VER);
            String hl = devInfo.getString(DeviceInfo.DEVICE_HL_VERSION);
            String vendorSdkVer = devInfo.getString(DeviceInfo.DEVICE_VENDOR_SDK_VER);
            //

            String imei = devInfo.getString(DEVICE_IMEI);
            String imsi = devInfo.getString(DEVICE_IMSI);
            String iccid = devInfo.getString(DEVICE_ICCID);
            String imei2 = devInfo.getString(DEVICE_IMEI_2);
            String imsi2 = devInfo.getString(DEVICE_IMSI_2);
            String iccid2 = devInfo.getString(DEVICE_ICCID_2);


            StringBuilder builder = new StringBuilder();
            builder.append(getString(R.string.vendorInfo) + vendor + "\n");
            builder.append(getString(R.string.model) + model + "\n");
            builder.append(getString(R.string.systemVer) + os_ver + "\n");
            builder.append(getString(R.string.serialNo) + sn + "\n");
            builder.append(getString(R.string.sdkv) + sdk_version + "\n");
            builder.append(getString(R.string.firmware) + firmware + "\n");
            builder.append(getString(R.string.hl) + hl + "\n");
            builder.append(getString(R.string.vendor_sdk_ver) + vendorSdkVer + "\n");
            builder.append(getString(R.string.demo_ver) + BuildConfig.VERSION_NAME + "\n");
//            builder.append("DebugMode: " + debug);
            builder.append("wifiIno:" + getWifiInfo(this));

            if (!TextUtils.isEmpty(imei)) {
                builder.append("IMEI:" + imei + "\n");
            }

            if (!TextUtils.isEmpty(imei2)) {
                builder.append("IMEI2:" + imei2 + "\n");
            }

            if (!TextUtils.isEmpty(imsi)) {
                builder.append("IMSI:" + imsi + "\n");
            }

            if (!TextUtils.isEmpty(imsi2)) {
                builder.append("IMSI2:" + imsi2 + "\n");
            }

            if (!TextUtils.isEmpty(iccid)) {
                builder.append("ICCID:" + iccid + "\n");
            }

            if (!TextUtils.isEmpty(iccid2)) {
                builder.append("ICCID2:" + iccid2 + "\n");
            }

            showResult(textView, builder.toString());
        } catch (RemoteException e) {
            ToastUtils.showShort(e.getMessage());
            showResult(textView, e.getMessage());
        }


        getWifiInfo(this);

        blueCheck();

    }

    public int getSimCount() {
        int activeSubscriptionInfoCount = -1;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_PHONE_STATE) != PackageManager.PERMISSION_GRANTED) {
                return activeSubscriptionInfoCount;
            }
            activeSubscriptionInfoCount =
                    SubscriptionManager.from(this).getActiveSubscriptionInfoCount();
        }
        return activeSubscriptionInfoCount;
    }

    public static String getWifiInfo(Context context) {
        WifiManager wifiManager = (WifiManager) context.getSystemService(Context.WIFI_SERVICE);
        Log.d(TAG, "getWifiInfo: " + wifiManager.getConnectionInfo().toString());
        return "WiFi Info: " + wifiManager.getConnectionInfo().toString();
    }

    @SuppressLint("MissingPermission")
    private String[] telephonyCellLocation(Context context) {
        String[] ret = new String[4];
        ret[0] = "0";
        ret[1] = "0";
        ret[2] = "0";
        ret[3] = "0";
        try {
            TelephonyManager tel = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                Log.d(TAG, "telephonyCellLocation IMEI 1: " + tel.getImei());
            }

            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O){
                Log.d(TAG, "telephonyCellLocation IMEI 1: " + tel.getDeviceId());
                imei_1 = tel.getDeviceId();
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    Log.d(TAG, "telephonyCellLocation IMEI 2: " + tel.getDeviceId(1));
                    imei_2 = tel.getDeviceId(1);
                }
            }
            List<CellInfo> cellInfos = tel.getAllCellInfo();
            if (cellInfos != null) {
                for (CellInfo cellInfo : cellInfos) {
                    if (cellInfo instanceof CellInfoGsm) {
                        CellIdentityGsm cellIdentityGsm = ((CellInfoGsm) cellInfo).getCellIdentity();
                        int cid = cellIdentityGsm.getCid();
                        int lac = cellIdentityGsm.getLac();
                        int mcc = cellIdentityGsm.getMcc();
                        int mnc = cellIdentityGsm.getMnc();
                        Log.d(TAG, "cid:" + cid + " lac:" + lac + " mcc:" + mcc + " mnc:" + mnc);
                        ret[0] = String.valueOf(cid);
                        ret[1] = String.valueOf(lac);
                        ret[2] = String.valueOf(mnc);
                        ret[3] = String.valueOf(mcc);
                        return ret;
                    } else if (cellInfo instanceof CellInfoCdma) {
                        CellIdentityCdma cellIdentityCdma = ((CellInfoCdma) cellInfo).getCellIdentity();
                        int cid = cellIdentityCdma.getBasestationId();
                        int lac = cellIdentityCdma.getSystemId();
                        int mcc = cellIdentityCdma.getNetworkId();
                        int mnc = cellIdentityCdma.getSystemId();

                        Log.d(TAG, "cid:" + cid + " lac:" + lac + " mcc:" + mcc + " mnc:" + mnc);
                        ret[0] = String.valueOf(cid);
                        ret[1] = String.valueOf(lac);
                        ret[2] = String.valueOf(mnc);
                        ret[3] = String.valueOf(mcc);
                        return ret;
                    } else if (cellInfo instanceof CellInfoLte) {
                        CellIdentityLte cellIdentityLte = ((CellInfoLte) cellInfo).getCellIdentity();
                        int ci = cellIdentityLte.getCi();
                        int tac = cellIdentityLte.getTac();
                        int mcc = cellIdentityLte.getMcc();
                        int mnc = cellIdentityLte.getMnc();
                        Log.d(TAG, "cid:" + ci + " lac:" + tac + " mcc:" + mcc + " mnc:" + mnc);
                        ret[0] = String.valueOf(ci);
                        ret[1] = String.valueOf(tac);
                        ret[2] = String.valueOf(mnc);
                        ret[3] = String.valueOf(mcc);
                        return ret;
                    } else if (cellInfo instanceof CellInfoWcdma) {
                        CellIdentityWcdma cellIdentityWcdma = ((CellInfoWcdma) cellInfo).getCellIdentity();
                        int cid = cellIdentityWcdma.getCid();
                        int lac = cellIdentityWcdma.getLac();
                        int mcc = cellIdentityWcdma.getMcc();
                        int mnc = cellIdentityWcdma.getMnc();
                        Log.d(TAG, "cid:" + cid + " lac:" + lac + " mcc:" + mcc + " mnc:" + mnc);
                        ret[0] = String.valueOf(cid);
                        ret[1] = String.valueOf(lac);
                        ret[2] = String.valueOf(mnc);
                        ret[3] = String.valueOf(mcc);
                        return ret;
                    }
                }
            } else {
                Log.d(TAG, "cellList is null");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ret;
    }






    @Override
    protected void setButtonName() {
        button.setText(getString(R.string.device_info));
    }

    private void blueCheck(){
        BluetoothAdapter bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        if (bluetoothAdapter == null){
            Log.d(TAG, "blueCheck: not blue");
        }else {
            if (!bluetoothAdapter.isEnabled()){
                Log.d(TAG, "blueCheck: off");
            } else {
                Log.d(TAG, "blueCheck: on");
            }
        }
    }


}