package com.horizonpay.sample.activity.player;

import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;

import com.horizonpay.sample.R;
import com.horizonpay.sample.activity.BaseActivity;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/***************************************************************************************************
 *                                  Copyright (C), Horizon Inc.                                      *
 *                                    http://www.Horizonpay.cn                                          *
 ***************************************************************************************************
 * File Name     : MediaPlayerTest
 * Description   : test the media player
 * Version       : 1
 * Author        : bruce
 * Date          : 2024/11/27
 * Modification  : Created file
 ***************************************************************************************************/
public class MediaPlayerTest extends BaseActivity {

    @BindView(R.id.one)
    RadioButton normal;

    @BindView(R.id.double_beep)
    RadioButton success;

    @BindView(R.id.trible_beep)
    RadioButton fail;

    private int volume = 5;


    private BeepSound beepSound = BeepSound.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
        ButterKnife.bind(this);
        beepSound.init(this);
        setButtonName();
    }

    @OnClick({R.id.button,R.id.btnUp,R.id.btnDown})
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.button:
                setbeep();
                break;
            case R.id.btnDown:
                volume -= 2;
                if (volume < 3){
                    volume = 3;
                }
                beepSound.setDownSound(volume);
                break;
            case R.id.btnUp:
                volume += 2;
                if (volume > 50){
                    volume = 50;
                }
                beepSound.setUpSound(volume);
                break;
        }

    }

    private void setbeep() {
        if (normal.isChecked()) {
            beepSound.beep();
        } else if (success.isChecked()) {
            beepSound.doubleBeep();
        } else if (fail.isChecked()) {
            beepSound.tribleBeep();
        } else {
            beepSound.beep();
        }

    }



    @Override
    protected void setButtonName() {

    }
}
