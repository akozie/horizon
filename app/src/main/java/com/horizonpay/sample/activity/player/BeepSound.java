package com.horizonpay.sample.activity.player;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Handler;

import com.horizonpay.sample.R;

/***************************************************************************************************
 *                                  Copyright (C), Horizon Inc.                                      *
 *                                    http://www.Horizonpay.cn                                          *
 ***************************************************************************************************
 * File Name     : BeepSound
 * Description   : 
 * Version       : 1
 * Author        : bruce
 * Date          : 2024/11/27
 * Modification  : Created file
 ***************************************************************************************************/
public class BeepSound {

    private static MediaPlayer beep;
    private static MediaPlayer doubleBeep;
    private static MediaPlayer tribleBeep;
    private static MediaPlayer longBeep;
    private static boolean isLongBeeping = false;

    private AudioManager mAudioManager;

    private Handler handler;

    private static BeepSound instance = new BeepSound();

    private BeepSound() {

    }

    public static BeepSound getInstance() {
        return instance;
    }

    public void init(Context context) {
        beep = MediaPlayer.create(context, R.raw.beep);
        doubleBeep = MediaPlayer.create(context, R.raw.beep_d);
        tribleBeep = MediaPlayer.create(context, R.raw.beep_t);
         mAudioManager = (AudioManager) context.getSystemService(Context.AUDIO_SERVICE);
        handler = new Handler(context.getMainLooper());
    }


    public void beep() {
        handler.removeCallbacksAndMessages(null);
        handler.post(new Runnable() {

            @Override
            public void run() {
                beep.start();
            }
        });
    }

    public void doubleBeep() {
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(new Runnable() {

            @Override
            public void run() {
                doubleBeep.start();
            }
        }, 100);

    }

    public void tribleBeep() {
        handler.removeCallbacksAndMessages(null);
        handler.post(new Runnable() {

            @Override
            public void run() {
                tribleBeep.start();
            }
        });

    }

    public void setUpSound(int volume){
        mAudioManager.setStreamVolume(AudioManager.STREAM_MUSIC,volume,0);
//        beep.setVolume(3.5f,3.5f);
    }

    public void setDownSound(int volume){

        mAudioManager.setStreamVolume(AudioManager.STREAM_MUSIC,volume,0);
    }

}
