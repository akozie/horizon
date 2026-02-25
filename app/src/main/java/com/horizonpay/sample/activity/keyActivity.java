package com.horizonpay.sample.activity;

import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.horizonpay.sample.DeviceHelper;
import com.horizonpay.sample.R;
import com.horizonpay.smartpossdk.aidl.sys.IAidlSys;

import java.text.DecimalFormat;
import java.util.Locale;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/***************************************************************************************************
 *                                  Copyright (C), Horizon Inc.                                      *
 *                                    http://www.Horizonpay.cn                                          *
 ***************************************************************************************************
 * File Name     : keyActivity
 * Description   : 
 * Version       : 1
 * Author        : bruce
 * Date          : 2024/11/18
 * Modification  : Created file
 ***************************************************************************************************/
public class keyActivity extends BaseActivity {

    private String TAG = "keyActivity";
    private StringBuilder mAmountBuilder;

    @BindView(R.id.edit_amount)
    TextView texAmount;

    @BindView(R.id.btn_proceed)
    Button btnProceed;

    @BindView(R.id.linearLayout)
    LinearLayout keyLinearLayout;

    private StringBuilder mAmount;

    private String curr;

    private IAidlSys system;

    private TextToSpeech tts;

    private boolean bInitTts = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_key);
        ButterKnife.bind(this);
        setButtonName();
        mAmountBuilder = new StringBuilder();
        setText("0");
        //need to set the full key mode disable


        try {
            system = DeviceHelper.getSysHandle();
            int ret = system.setFullKeyMode(false);

            if (system.getModel().replace(" ", "").toLowerCase().equals("s60")) {
                keyLinearLayout.setVisibility(View.GONE);
                btnProceed.setVisibility(View.GONE);
            }

        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }


        tts = new TextToSpeech(this, new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int status) {
                if (status == TextToSpeech.SUCCESS) {
                    int result = tts.setLanguage(Locale.US);
                    Log.d(TAG, "onInit: " + "Language is not available." + result);
                    if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                        Log.d(TAG, "onInit: " + "Language is not available.");
                    }else {
                        Log.d(TAG, "onInit: " + "TTS Initialization success");
                        bInitTts = true;
                    }
                }
            }
        });
    }

    public void speakOut(String text) {
        if (bInitTts){
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
            } else {
                tts.speak(text, TextToSpeech.QUEUE_FLUSH, null);
            }
        }
    }

    private void setText(String charNum) {
        String temp = mAmountBuilder.toString();
        Log.i(TAG, "temp = " + temp);

        if (temp.length() > 9) {
            return;
        }

        if (charNum != null) {
            mAmountBuilder.append(charNum);
        }

        temp = mAmountBuilder.toString();
        Log.i(TAG, "temp = " + temp);

        if (temp.equals(curr + "0")) {
            temp = curr;
            mAmountBuilder.delete(1, 2);
        }
        mAmount = new StringBuilder(temp);
        Log.i(TAG, "mAmount before = " + mAmount);
        for (int i = 0; i < 4 - mAmountBuilder.length(); i++) {
            mAmount.insert(1, "0");
        }
        Log.i(TAG, "mAmount = " + mAmount);
        mAmount.insert(mAmount.length() - 2, ".");
        Log.i(TAG, "mAmount after = " + mAmount);
        texAmount.setText(printInAmountFormat(mAmount.toString()));

        //mTextAmount.setText(mAmount);

        temp = temp.substring(1);
        Log.i(TAG, "temp.isEmpty() = " + temp.isEmpty());
        if (temp.isEmpty() || Long.parseLong(temp) == 0) {
            Log.i(TAG, "false");
            btnProceed.setEnabled(false);
        } else {
            Log.i(TAG, "true");
            btnProceed.setEnabled(true);
        }
    }

    private String printInAmountFormat(String number) {
        double amount = Double.parseDouble(number.substring(1));
        DecimalFormat formatter = new DecimalFormat("#,##0.00");
        String fin = "";
        Log.i(TAG, "OLUBAYO LENGTH: " + formatter.format(amount).length());
        if (formatter.format(amount).length() < 4)
            fin = "0" + formatter.format(amount);
        else
            fin = "" + formatter.format(amount);
        Log.i(TAG, "printInAmountFormat: " + fin);
        return fin;
    }

    @OnClick({R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3, R.id.btn_4, R.id.btn_5, R.id.btn_6, R.id.btn_7, R.id.btn_8, R.id.btn_9, R.id.btn_back,
            R.id.btn_clear, R.id.btn_proceed})
    public void onClick(View v) {
        Log.d(TAG, "onClick: " + v.getId());

        if (v.getId() != R.id.btn_proceed) {
            DeviceHelper.beepPrompt();
        }

        switch (v.getId()) {
            case R.id.btn_0:
                setText("0");
                break;
            case R.id.btn_1:
                setText("1");
                break;
            case R.id.btn_2:
                setText("2");
                break;
            case R.id.btn_3:
                setText("3");
                break;
            case R.id.btn_4:
                setText("4");
                break;
            case R.id.btn_5:
                setText("5");
                break;
            case R.id.btn_6:
                setText("6");
                break;
            case R.id.btn_7:
                setText("7");
                break;
            case R.id.btn_8:
                setText("8");
                break;
            case R.id.btn_9:
                setText("9");
                break;
            case R.id.btn_back:
                if (mAmountBuilder.length() > 1) {
                    mAmountBuilder.delete(mAmountBuilder.length() - 1, mAmountBuilder.length());
                }
                setText(null);
                break;
            case R.id.btn_clear:
                mAmountBuilder.delete(1, mAmountBuilder.length());
                setText(null);
                break;
            case R.id.btn_proceed:
                Toast.makeText(keyActivity.this, "input " + texAmount.getText().toString(), Toast.LENGTH_SHORT).show();
                speakOut(texAmount.getText().toString());
                break;
            default:
                break;
        }
    }

    private long lastClickTime = 0;

    public boolean onKeyDown(int keyCode, KeyEvent keyEvent) {
        Log.d(TAG, "onKeyDown: " + keyCode + " " + keyEvent);

//        DeviceHelper.beepPrompt();
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastClickTime < 100) {
            return false;
        } else {
            lastClickTime = currentTime;
        }
        switch (keyCode) {

            case KeyEvent.KEYCODE_0:
                setText("0");
                return true;
            case KeyEvent.KEYCODE_1:
                setText("1");
                return true;
            case KeyEvent.KEYCODE_2:
                setText("2");
                return true;
            case KeyEvent.KEYCODE_3:
                setText("3");
                return true;
            case KeyEvent.KEYCODE_4:
                setText("4");
                return true;
            case KeyEvent.KEYCODE_5:
                setText("5");
                return true;
            case KeyEvent.KEYCODE_6:
                setText("6");
                return true;
            case KeyEvent.KEYCODE_7:
                setText("7");
                return true;
            case KeyEvent.KEYCODE_8:
                setText("8");
                return true;
            case KeyEvent.KEYCODE_9:
                setText("9");
                return true;
            case KeyEvent.KEYCODE_DEL:
                if (mAmountBuilder.length() > 1) {
                    mAmountBuilder.delete(mAmountBuilder.length() - 1, mAmountBuilder.length());
                }
                setText(null);
                return true;
            case KeyEvent.KEYCODE_ESCAPE:
                mAmountBuilder.delete(1, mAmountBuilder.length());
                setText(null);
                return true;
            case KeyEvent.KEYCODE_BACK:
                finish();
                return true;
            case KeyEvent.KEYCODE_ENTER:
                Toast.makeText(keyActivity.this, "input " + texAmount.getText().toString(), Toast.LENGTH_SHORT).show();
                speakOut(texAmount.getText().toString());
                return true;
            default:
                return super.onKeyDown(keyCode, keyEvent);
        }
    }

    public boolean onKeyUp(int keCode, KeyEvent event) {
        Log.d(TAG, "onKeyUp: " + keCode);
        return false;
    }


    @Override
    protected void setButtonName() {

    }
}
