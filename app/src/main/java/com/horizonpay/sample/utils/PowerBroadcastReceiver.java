package com.horizonpay.sample.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

/***************************************************************************************************
 *                                  Copyright (C), Horizon Inc.                                      *
 *                                    http://www.Horizonpay.cn                                          *
 ***************************************************************************************************
 * File Name     : PowerBroadcastReceiver
 * Description   : power broad
 * Version       : 1
 * Author        : bruce
 * Date          : 2024/6/27
 * Modification  : Created file
 ***************************************************************************************************/
public class PowerBroadcastReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        Log.d("PowerBroadcastReceiver" , "action" + action);
        if (action.equals(Intent.ACTION_POWER_DISCONNECTED)){
            Log.d("PowerBroadcastReceiver" ,"power disconnect");
        }else if (action.equals(Intent.ACTION_POWER_CONNECTED)){
            Log.d("PowerBroadcastReceiver" ,"power connect");
        }
    }
}