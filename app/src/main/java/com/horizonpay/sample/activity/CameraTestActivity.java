package com.horizonpay.sample.activity;

import static com.horizonpay.sample.camera.utils.PermissionUtils.permissions;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import com.horizonpay.sample.BuildConfig;
import com.horizonpay.sample.R;
import com.horizonpay.sample.camera.IDCardCamera;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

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
public class CameraTestActivity extends BaseActivity {

    private String TAG = "CameraActivity";

    @BindView(R.id.textView)
    TextView textView;

    @BindView(R.id.custom_camera)
    Button custom;

    @BindView(R.id.camera)
    Button btCamera;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test_camera);
        ButterKnife.bind(this);


    }

    @Override
    protected void setButtonName() {

    }

    @OnClick({R.id.custom_camera, R.id.camera})
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.custom_camera:
                IDCardCamera.create(this).openCamera(IDCardCamera.TYPE_HEARD);
                break;
            case R.id.camera:
                ProcessPictures("img.jpg");
                break;

        }
    }

    @Override
    public void onPause() {
        super.onPause();

    }


    /**
     *
     * @param filename
     */
    void ProcessPictures(String filename) {
        String file = filename;
        File newfile = new File(getApplicationContext().getFilesDir(), file);
        try {
            // check for camera permission
            if (ContextCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.CAMERA)
                    == PackageManager.PERMISSION_GRANTED) {
                newfile.createNewFile();
                Uri outputFileUri = FileProvider.getUriForFile(CameraTestActivity.this, BuildConfig.APPLICATION_ID + ".fileProvider", newfile);
                Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, outputFileUri);
                cameraIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION
                        | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
                startActivityForResult(cameraIntent, 12);
            } else {
                checkPermissions();
            }
        } catch (IOException e) {
            Log.i(TAG, "ERROR OCCURRED: " + e.getMessage());
        }
    }

    /**
     *
     * @return
     */
    private boolean checkPermissions() {
        int result;
        List<String> listPermissionsNeeded = new ArrayList<>();
        for (String p : permissions) {
            result = ContextCompat.checkSelfPermission(this, p);
            Log.i(TAG, "RESPONSE: " + result);
            if (result != PackageManager.PERMISSION_GRANTED) {
                listPermissionsNeeded.add(p);
            }
        }
        if (!listPermissionsNeeded.isEmpty()) {
            ActivityCompat.requestPermissions(this, listPermissionsNeeded.toArray(new String[listPermissionsNeeded.size()]), 10);
            Log.i(TAG, "9rapoint: " + "Returning False");
            return false;
        }
        Log.i(TAG, "9rapoint: " + "Returning True");
        return true;
    }



}