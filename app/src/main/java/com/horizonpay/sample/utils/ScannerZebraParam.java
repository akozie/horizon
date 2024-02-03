package com.horizonpay.sample.utils;

import android.os.Parcel;
import android.os.Parcelable;

/***************************************************************************************************
 *                                  Copyright (C), Horizon Inc.                                      *
 *                                    http://www.Horizonpay.cn                                          *
 ***************************************************************************************************
 * File Name     : ScannerZebraParam
 * Usage         :
 * Version       : 1
 * Author        : bruce
 * Date          : 2023/11/9
 * Modification  : Created file
 ***************************************************************************************************/
public class ScannerZebraParam implements Parcelable {

    private short paramNum;
    private byte paramValue;

    protected ScannerZebraParam(Parcel in) {
        paramNum = (short) in.readInt();
        paramValue = in.readByte();
    }

    public ScannerZebraParam(short var1, byte var2) {
        this.paramNum = var1;
        this.paramValue = var2;
    }

    public static final Creator<ScannerZebraParam> CREATOR = new Creator<ScannerZebraParam>() {
        @Override
        public ScannerZebraParam createFromParcel(Parcel in) {
            return new ScannerZebraParam(in);
        }

        @Override
        public ScannerZebraParam[] newArray(int size) {
            return new ScannerZebraParam[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt((int) paramNum);
        dest.writeByte(paramValue);
    }

    public short getParamNum() {
        return paramNum;
    }

    public void setParamNum(short paramNum) {
        this.paramNum = paramNum;
    }

    public byte getParamValue() {
        return paramValue;
    }

    public void setParamValue(byte paramValue) {
        this.paramValue = paramValue;
    }
}
