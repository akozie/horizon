package com.horizonpay.sample.utils;


import android.os.Environment;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.smartpossdk.aidl.emv.AidEntity;
import com.horizonpay.smartpossdk.aidl.emv.AidNewEntity;
import com.horizonpay.smartpossdk.aidl.emv.CapkEntity;
import com.horizonpay.smartpossdk.aidl.emv.EmvTags;
import com.horizonpay.smartpossdk.aidl.emv.EmvTermConfig;
import com.horizonpay.utils.BaseUtils;
import com.horizonpay.utils.FormatUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/***************************************************************************************************
 *                          Copyright (C),  Shenzhen Horizon Technology Limited                    *
 *                                   http://www.horizonpay.cn                                      *
 ***************************************************************************************************
 * usage           :
 * Version         : 1
 * Author          : Carl
 * Date            : 2019/08/12
 * Modify          : create file
 **************************************************************************************************/
public class EmvUtil {

    private static final String TAG = EmvUtil.class.getName();

    public static final String[] arqcTLVTags = new String[]{
            "9F26",
            "9F27",
            "9F10",
            "9F37",
            "9F36",
            "95",
            "9A",
            "9C",
            "9F02",
            "5F2A",
            "82",
            "9F1A",
            "9F33",
            "9F34",
            "9F35",
            "9F1E",
            "84",
            "9F09",
            "9F63"
    };

    public static final String[] tags = new String[]{
            "5F20",
            "5F30",
            "9F03",
            "9F26",
            "9F27",
            "9F10",
            "9F37",
            "9F36",
            "95",
            "9A",
            "9C",
            "9F02",
            "5F2A",
            "82",
            "9F1A",
            "9F03",
            "9F33",
            "9F34",
            "9F35",
            "9F1E",
            "84",
            "9F09",
            "9F41",
            "9F63",
            "5A",
            "4F",
            "5F24",
            "5F34",
            "5F28",
            "9F12",
            "50",
            "56",
            "57",
            "9F20",
            "9F6B"
    };

    public static byte[] getExampleARPCData() {
        //TODO Data returned by background server ,should be contain 91 tag, if you need to test ARPC
        // such as : 91 0A F9 8D 4B 51 B4 76 34 74 30 30 ,   if need to set 71 and 72  ,Please add this String
        return HexUtil.hexStringToByte("910AF98D4B51B47634743030");
    }


    public static EmvTermConfig getInitTermConfig() {
        EmvTermConfig config = new EmvTermConfig();
        config.setMerchId("123456789012345");
        config.setTermId("12345678");
        config.setMerchName("horizonpay");
        config.setCapability("E0E8C8"); //E0F8C8
        config.setExtCapability("E000F0A001");
        config.setTermType(0x22);
        config.setCountryCode("0566");
        config.setTransCurrCode("0566");
        config.setTransCurrExp(2);
        config.setMerchCateCode("0000");

        return config;
    }


    public static String getCurrentTime(String format) {
        SimpleDateFormat df = new SimpleDateFormat(format);
        Date curDate = new Date(System.currentTimeMillis());
        return df.format(curDate);
    }

    public static String readPan() {
        String pan = null;
        try {
            pan = DeviceHelper.getEmvHandler().getTagValue(EmvTags.EMV_TAG_IC_PAN);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        if (TextUtils.isEmpty(pan)) {
            return getPanFromTrack2();
        }
        if (pan.endsWith("F")) {
            return pan.substring(0, pan.length() - 1);
        }
        return pan;
    }

    public static String readTrack2() {
        String track2 = null;
        try {
            track2 = DeviceHelper.getEmvHandler().getTagValue(EmvTags.EMV_TAG_IC_TRACK2DATA);
            if (track2 == null || track2.isEmpty()) {
                track2 = DeviceHelper.getEmvHandler().getTagValue(EmvTags.EMV_TAG_IC_TRACK2DD);
            }
            if (track2 == null || track2.isEmpty()) {
                track2 = DeviceHelper.getEmvHandler().getTagValue(EmvTags.M_TAG_IC_9F6B);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        if (!TextUtils.isEmpty(track2) && track2.endsWith("F")) {
            return track2.substring(0, track2.length() - 1);
        }
        return track2;
    }

    public static String readCardExpiryDate() {
        Date date = null;
        String temp = null;
        try {
            temp = DeviceHelper.getEmvHandler().getTagValue(EmvTags.EMV_TAG_IC_APPEXPIREDATE);
            if (!TextUtils.isEmpty(temp) && temp.length() == 6) {
                DateFormat format = new SimpleDateFormat("yyMMdd", Locale.getDefault());
                date = format.parse(temp);
                return new SimpleDateFormat("yyyy/MM/dd", Locale.US).format(date);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return temp;
    }

    public static String readCardHolder() {
        String cardHolderName = null;
        try {
            cardHolderName = DeviceHelper.getEmvHandler().getTagValue(EmvTags.EMV_TAG_IC_CHNAME);
            if (cardHolderName == null || cardHolderName.isEmpty()) {
                String track1 = DeviceHelper.getEmvHandler().getTagValue(EmvTags.EMV_TAG_IC_TRACK1DATA);
                cardHolderName = getCardHolderFromTrack1(track1);
            }
            return cardHolderName;
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return null;
    }

    private static String getCardHolderFromTrack1(String track1) {
        if (track1 != null && track1.length() > 20) {
            int idx = track1.indexOf('^');
            String temp = track1.substring(idx + 1);
            return temp.substring(0, temp.indexOf('^'));
        }
        return null;
    }


    protected static String getPanFromTrack2() {
        String track2 = readTrack2();
        if (track2 != null) {
            for (int i = 0; i < track2.length(); i++) {
                if (track2.charAt(i) == '=' || track2.charAt(i) == 'D') {
                    int endIndex = Math.min(i, 19);
                    return track2.substring(0, endIndex);
                }
            }
        }
        return null;
    }

    public static StringBuilder showEmvTransResult() {
        StringBuilder builder = new StringBuilder();
        TlvDataList tlvDataList = null;
        String tlv = null;
        try {
            tlv = DeviceHelper.getEmvHandler().getTlvByTags(EmvUtil.tags);
            tlvDataList = TlvDataList.fromBinary(tlv);
            AppLog.d(TAG,"ICC Data: " + "\n" + tlv);
            builder.append("---------------------------------------------------\n");
            builder.append("Trans Amount: " + CardUtil.getCurrencyName(DeviceHelper.getEmvHandler().getTagValue(EmvTags.EMV_TAG_TM_CURCODE).substring(1)) + " "
                    + FormatUtils.formatAmount(DeviceHelper.getEmvHandler().getTagValue(EmvTags.EMV_TAG_TM_AUTHAMNTN), 3, ",", 2) + "\n");
            builder.append("Card No: " + readPan() + "\n");
            builder.append("Card Org: " + CardUtil.getCardTypFromAid(tlvDataList.getTLV(EmvTags.EMV_TAG_IC_AID).getValue()) + "\n");
        } catch (Exception e) {
            e.printStackTrace();
        }


        builder.append("Card ExpiryDate: " + readCardExpiryDate() + "\n");
        if (tlvDataList.getTLV(EmvTags.EMV_TAG_IC_CHNAME) != null) {
            builder.append("Card Holder Name: " + tlvDataList.getTLV(EmvTags.EMV_TAG_IC_CHNAME).getGBKValue() + "\n");
        }
        if (tlvDataList.getTLV(EmvTags.EMV_TAG_IC_PANSN) != null) {
            builder.append("Card Sequence Number: " + tlvDataList.getTLV(EmvTags.EMV_TAG_IC_PANSN).getValue() + "\n");
        }
        if (tlvDataList.getTLV(EmvTags.EMV_TAG_IC_SERVICECODE) != null) {
            builder.append("Card Service Code: " + tlvDataList.getTLV(EmvTags.EMV_TAG_IC_SERVICECODE).getValue() + "\n");
        }
        if (tlvDataList.getTLV(EmvTags.EMV_TAG_IC_ISSCOUNTRYCODE) != null) {
            builder.append("Card Issuer Country Code: " + tlvDataList.getTLV(EmvTags.EMV_TAG_IC_ISSCOUNTRYCODE).getValue() + "\n");
        }
        if (tlvDataList.getTLV(EmvTags.EMV_TAG_IC_APNAME) != null) {
            builder.append("App name: " + tlvDataList.getTLV(EmvTags.EMV_TAG_IC_APNAME).getGBKValue() + "\n");
        }
        if (tlvDataList.getTLV(EmvTags.EMV_TAG_IC_APPLABEL) != null) {
            builder.append("App label : " + tlvDataList.getTLV(EmvTags.EMV_TAG_IC_APPLABEL).getGBKValue() + "\n");
        }
        if (tlvDataList.getTLV(EmvTags.EMV_TAG_IC_TRACK1DATA) != null) {
            builder.append("Card Track 1: " + tlvDataList.getTLV(EmvTags.EMV_TAG_IC_TRACK1DATA).getValue() + "\n");
        }

        builder.append("Card Track 2: " + EmvUtil.readTrack2() + "\n");
        builder.append("----------------------------\n");
        for (String tag : EmvUtil.tags) {
            builder.append(tag + "=" + tlvDataList.getTLV(tag) + "\n");
        }
        builder.append("---------------------------------------------------\n");

        return builder;
    }

    public static List<AidEntity> getAidList() {
        Log.d(TAG, "getAidList: ");
        List<AidEntity> aidEntityList = new ArrayList<>();
        Gson gson = new Gson();
        JsonParser parser = new JsonParser();
        JsonArray jsonArray;



        jsonArray = parser.parse(readAssetsTxt("aid.json")).getAsJsonArray();

        if (jsonArray == null) {
            return null;
        }
        for (JsonElement user : jsonArray) {
            AidEntity userBean = gson.fromJson(user, AidEntity.class);
            Log.d(TAG, "getAidList: " + userBean.getAID());
            aidEntityList.add(userBean);
        }
        return aidEntityList;
    }

    /**
     * new aid entity
     * @return
     */
    public static List<AidNewEntity> getNewAidList() {
        Log.d(TAG, "getAidList: ");
        List<AidNewEntity> aidEntityList = new ArrayList<>();
        Gson gson = new Gson();
        JsonParser parser = new JsonParser();
        JsonArray jsonArray;



        jsonArray = parser.parse(readAssetsTxt("new_aid.json")).getAsJsonArray();

        if (jsonArray == null) {
            return null;
        }
        for (JsonElement user : jsonArray) {
            AidNewEntity userBean = gson.fromJson(user, AidNewEntity.class);
            Log.d(TAG, "getAidList: " + userBean.getAID());
            aidEntityList.add(userBean);
        }
        return aidEntityList;
    }

    /**
     *
     * @return
     */
    public static List<CapkEntity> getCapkList() {
        List<CapkEntity> capkEntityList = new ArrayList<>();
        Gson gson = new Gson();
        JsonParser parser = new JsonParser();

        // convert json string to JsonArray
        JsonArray jsonArray;
        jsonArray = parser.parse(readAssetsTxt("capk.json")).getAsJsonArray();

        if (jsonArray == null) {
            return null;
        }

        for (JsonElement user : jsonArray) {
            CapkEntity userBean = gson.fromJson(user, CapkEntity.class);
            capkEntityList.add(userBean);
        }
        return capkEntityList;
    }

    /**
     *
     * @param fileName
     * @return
     */
    public static String readAssetsTxt(String fileName) {
        try {
            InputStream is = BaseUtils.getApp().getAssets().open(fileName);
            int size = is.available();
            // Read the entire asset into a local byte buffer.
            byte[] buffer = new byte[size];
            //noinspection ResultOfMethodCallIgnored
            is.read(buffer);
            is.close();
            // Convert the buffer into a string.
            return new String(buffer, "utf-8");
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;

    }

    /**
     *
     * @param filePath
     * @return
     */
    private static String readFile(String filePath) {
        try {
            InputStream is = new FileInputStream(filePath);
            int size = is.available();
            // Read the entire asset into a local byte buffer.
            byte[] buffer = new byte[size];
            //noinspection ResultOfMethodCallIgnored
            is.read(buffer);
            is.close();
            // Convert the buffer into a string.
            return new String(buffer, "utf-8");
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }



}
