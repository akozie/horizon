package com.horizonpay.sample.camera;

import android.graphics.Bitmap;

/**
 * @Author : huangruitao
 * @Time : 2023/4/13
 * @Description : 裁剪监听接口
 */
public interface CropListener {

    void onFinish(Bitmap bitmap);

}
