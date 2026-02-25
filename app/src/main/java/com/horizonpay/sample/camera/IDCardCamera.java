package com.horizonpay.sample.camera;

import android.app.Activity;
import android.content.Intent;

import androidx.fragment.app.Fragment;

import com.horizonpay.sample.camera.ui.CameraActivity;

import java.lang.ref.WeakReference;

/**
 * @Author : huangruitao
 * @Time : 2023/4/13
 * @Description : CameraActivity
 */
public class IDCardCamera {

    public final static int    TYPE_HEARD     = 1;
    public final static int    TYPE_MRC    = 2;
    public final static int    TYPE_IDE    = 3;
    public final static int    TYPE_IVF    = 4;
    public final static int    TYPE_CAC    = 5;
    public final static int    RESULT_CODE           = 0X11;//结果码
    public final static int    PERMISSION_CODE_FIRST = 0x12;//权限请求码
    public final static String TAKE_TYPE             = "take_type";//拍摄类型标记
    public final static String IMAGE_PATH            = "image_path";//图片路径标记

    private final WeakReference<Activity> mActivity;
    private final WeakReference<Fragment> mFragment;

    public static IDCardCamera create(Activity activity) {
        return new IDCardCamera(activity);
    }

    public static IDCardCamera create(Fragment fragment) {
        return new IDCardCamera(fragment);
    }

    private IDCardCamera(Activity activity) {
        this(activity, (Fragment) null);
    }

    private IDCardCamera(Fragment fragment) {
        this(fragment.getActivity(), fragment);
    }

    private IDCardCamera(Activity activity, Fragment fragment) {
        this.mActivity = new WeakReference(activity);
        this.mFragment = new WeakReference(fragment);
    }

    /**
     * 打开相机
     *
     * @param IDCardDirection
     */
    public void openCamera(int IDCardDirection) {
        Activity activity = this.mActivity.get();
        Fragment fragment = this.mFragment.get();
        Intent intent = new Intent(activity, CameraActivity.class);
        intent.putExtra(TAKE_TYPE, IDCardDirection);
        if (fragment != null) {
            fragment.startActivityForResult(intent, IDCardDirection);
        } else {
            activity.startActivityForResult(intent, IDCardDirection);
        }
    }

    /**
     * 获取图片路径
     *
     * @param data Intent
     * @return 图片路径
     */
    public static String getImagePath(Intent data) {
        if (data != null) {
            return data.getStringExtra(IMAGE_PATH);
        }
        return "";
    }

}

