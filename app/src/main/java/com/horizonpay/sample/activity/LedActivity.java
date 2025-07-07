package com.horizonpay.sample.activity;

import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;

import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.R;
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
public class LedActivity extends BaseActivity {
    private final String TAG = LedActivity.class.getName();
    private boolean isSupport;
    @BindView(R.id.btn_hardware_led)
    Button button;

    @BindView(R.id.led1)
    CheckBox led1;

    @BindView(R.id.led2)
    CheckBox led2;

    @BindView(R.id.led3)
    CheckBox led3;

    @BindView(R.id.led4)
    CheckBox led4;

    @BindView(R.id.iv_blue)
    ImageView iv_blue;

    @BindView(R.id.iv_green)
    ImageView iv_green;

    @BindView(R.id.iv_yellow)
    ImageView iv_yellow;

    @BindView(R.id.iv_red)
    ImageView iv_red;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_led);
        ButterKnife.bind(this);

        setButtonName();
        try {
            isSupport = DeviceHelper.getLed().isSupport();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @OnClick({R.id.btn_hardware_led, R.id.btn_soft_led})
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.btn_hardware_led:
                if (!isSupport) {
                    ToastUtils.showShort(R.string.err_not_support_api);
                } else {
                    setLed();
                }
                break;
            case R.id.btn_soft_led:
                softLed();
                break;
        }

    }

    private void setLed() {
        try {
            DeviceHelper.getLed().PowerLed(led1.isChecked(), led2.isChecked(), led3.isChecked(), led4.isChecked());
        } catch (RemoteException e) {
            e.printStackTrace();
        }

    }

    private void softLed() {
        setBlueLed(led1.isChecked());
        setYellowLed(led2.isChecked());
        setGreenLed(led3.isChecked());
        setRedLed(led4.isChecked());
    }

    private void setBlueLed(boolean isOn) {
        this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                iv_blue.setBackgroundResource(isOn ? R.drawable.blue_led_on : R.drawable.blue_led_off);
            }
        });
    }

    private void setYellowLed(boolean isOn) {
        this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                iv_yellow.setBackgroundResource(isOn ? R.drawable.yellow_led_on : R.drawable.yellow_led_off);
            }
        });
    }

    private void setGreenLed(boolean isOn) {
        this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                iv_green.setBackgroundResource(isOn ? R.drawable.green_led_on : R.drawable.green_led_off);
            }
        });
    }

    private void setRedLed(boolean isOn) {
        this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                iv_red.setBackgroundResource(isOn ? R.drawable.red_led_on : R.drawable.red_led_off);
            }
        });
    }

    @Override
    protected void setButtonName() {
        button.setText(getString(R.string.menu_led));
    }

}