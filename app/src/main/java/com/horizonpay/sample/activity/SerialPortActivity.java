package com.horizonpay.sample.activity;

import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.R;
import com.horizonpay.sample.utils.AppLog;
import com.horizonpay.smartpossdk.SdkResult;
import com.horizonpay.smartpossdk.aidl.serialport.IAidlSerialPort;
import com.horizonpay.smartpossdk.aidl.serialport.IAidlUsbSerialPort;
import com.horizonpay.smartpossdk.aidl.serialport.SerialPortConfig;
import com.horizonpay.smartpossdk.data.SerialPortConst;
import com.horizonpay.utils.ConvertUtils;

import java.util.Arrays;
import java.util.HashMap;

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
public class SerialPortActivity extends BaseActivity {
    private static final String TAG = "SerialPortActivity";

    @BindView(R.id.textView)
    TextView textView;

    @BindView(R.id.etTransData)
    EditText etTransData;

    private IAidlSerialPort serialPort;
    private boolean isOpen = false;

//    private SerialPortHelper serialPortHelper;


    private UsbManager usbManager;

    private HashMap<String, UsbDevice> usbDevices;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_serial_port);
        ButterKnife.bind(this);
        setButtonName();
        try {
            serialPort = DeviceHelper.getSerialPort();
        } catch (Exception e) {
            e.printStackTrace();
        }
//        serialPortHelper = new SerialPortHelper(32);
        usbManager = (UsbManager) getSystemService(Context.USB_SERVICE);


    }

    @OnClick({R.id.connect, R.id.close, R.id.send})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.connect:
                connect();
                break;
            case R.id.close:
                close();
                break;
            case R.id.send:
                send();
                break;
        }

    }

    private void setConfig() {
        SerialPortConfig config = new SerialPortConfig();
        config.setPort(4);
        config.setBaudRate(SerialPortConst.BaudRate.BAUDRATE_115200);
        config.setDataBit(SerialPortConst.DataBit.BIT_8);
        config.setOddCheck(SerialPortConst.OddCheck.NONE);
        config.setStopBit(SerialPortConst.StopBit.BIT_1);

        try {
            serialPort.setConfig(config);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void connect() {

//        String usbConfig = "diag,serial_tty,serial_smd,adb";
//        if (Build.VERSION.SDK_INT >= 29) {
//            usbConfig = "morefun_tty,adb";
//        }
//        Intent intent = new Intent("com.morefun.usbdevice");
//        sendBroadcast(intent);

        setConfig();
        int ret = -1;
        try {

            ret = serialPort.open();
            Log.d(TAG, "connect open: " + ret);
            // FIXME: 2023/8/28 need to connect again
            if (ret != 0){
                serialPort.close();
                ret = serialPort.open();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (ret == SdkResult.Success) {
            isOpen = true;
            showResult(textView, "Serial port connect success");
            recv();
        } else {
            showResult(textView, "connect fail:" + ret);
            isOpen = false;
        }

    }

    private void connectAgain() {
        setConfig();
        int ret = 0;
        try {
            serialPort.close();
            ret = serialPort.open();
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (ret == SdkResult.Success) {
            isOpen = true;
            showResult(textView, "Serial port connect success");
        } else {
            showResult(textView, "connect fail:" + ret);
            isOpen = false;
        }



    }


    private void close() {
        try {
            serialPort.close();
            isOpen = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * send the data
     */
    private void send() {

        try {
            String sendMessage = etTransData.getText().toString();
            if (TextUtils.isEmpty(sendMessage) || !isOpen) {
                return;
            }

            byte[] data = sendMessage.getBytes();
            AppLog.d(TAG, "send: " + ConvertUtils.bytes2HexString(data));
            int send = serialPort.send(data);
            showResult(textView, "send ret:" + send);
            if (send != 0){
                showResult(textView, "please open serial again");
                connectAgain();
            }


//            recv();
        } catch (RemoteException e) {
            showResult(textView, e.getMessage());
        }

    }


    /**
     * receive the data
     */
    private void recv() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (isOpen) {
                    try {
                        byte[] recvBytes = new byte[1024];

                        int read = serialPort.read(recvBytes, recvBytes.length, 1_000);
                        Log.d(TAG, "run:  " + read);

                        if (read > 0) {
                            recvBytes = Arrays.copyOfRange(recvBytes, 0, read);

                            showResult(textView, ConvertUtils.bytes2HexString(recvBytes) + "\r\n");
                        }

                        SystemClock.sleep(20);
                    } catch (RemoteException e) {

                    }
                }
            }
        }).start();

    }

    @Override
    protected void setButtonName() {

    }

}


