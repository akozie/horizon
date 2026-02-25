// Generated code from Butter Knife. Do not modify!
package com.horizonpay.sample.activity;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.horizonpay.sample.R;
import java.lang.IllegalStateException;
import java.lang.Override;

public class CameraTestActivity_ViewBinding implements Unbinder {
  private CameraTestActivity target;

  private View view7f08009b;

  private View view7f080077;

  @UiThread
  public CameraTestActivity_ViewBinding(CameraTestActivity target) {
    this(target, target.getWindow().getDecorView());
  }

  @UiThread
  public CameraTestActivity_ViewBinding(final CameraTestActivity target, View source) {
    this.target = target;

    View view;
    target.textView = Utils.findRequiredViewAsType(source, R.id.textView, "field 'textView'", TextView.class);
    view = Utils.findRequiredView(source, R.id.custom_camera, "field 'custom' and method 'onClick'");
    target.custom = Utils.castView(view, R.id.custom_camera, "field 'custom'", Button.class);
    view7f08009b = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.camera, "field 'btCamera' and method 'onClick'");
    target.btCamera = Utils.castView(view, R.id.camera, "field 'btCamera'", Button.class);
    view7f080077 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
  }

  @Override
  @CallSuper
  public void unbind() {
    CameraTestActivity target = this.target;
    if (target == null) throw new IllegalStateException("Bindings already cleared.");
    this.target = null;

    target.textView = null;
    target.custom = null;
    target.btCamera = null;

    view7f08009b.setOnClickListener(null);
    view7f08009b = null;
    view7f080077.setOnClickListener(null);
    view7f080077 = null;
  }
}
