// Generated code from Butter Knife. Do not modify!
package com.horizonpay.sample.activity;

import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.horizonpay.sample.R;
import java.lang.IllegalStateException;
import java.lang.Override;

public class ScannerActivity_ViewBinding implements Unbinder {
  private ScannerActivity target;

  private View view7f080073;

  private View view7f080075;

  @UiThread
  public ScannerActivity_ViewBinding(ScannerActivity target) {
    this(target, target.getWindow().getDecorView());
  }

  @UiThread
  public ScannerActivity_ViewBinding(final ScannerActivity target, View source) {
    this.target = target;

    View view;
    target.rb_deke_camera = Utils.findRequiredViewAsType(source, R.id.rb_deke_camera, "field 'rb_deke_camera'", RadioButton.class);
    target.rb_zxing = Utils.findRequiredViewAsType(source, R.id.rb_zxing, "field 'rb_zxing'", RadioButton.class);
    target.textView = Utils.findRequiredViewAsType(source, R.id.textView, "field 'textView'", TextView.class);
    view = Utils.findRequiredView(source, R.id.button, "field 'button' and method 'onClick'");
    target.button = Utils.castView(view, R.id.button, "field 'button'", Button.class);
    view7f080073 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.button_keep, "field 'buttonKeep' and method 'onClick'");
    target.buttonKeep = Utils.castView(view, R.id.button_keep, "field 'buttonKeep'", Button.class);
    view7f080075 = view;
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
    ScannerActivity target = this.target;
    if (target == null) throw new IllegalStateException("Bindings already cleared.");
    this.target = null;

    target.rb_deke_camera = null;
    target.rb_zxing = null;
    target.textView = null;
    target.button = null;
    target.buttonKeep = null;

    view7f080073.setOnClickListener(null);
    view7f080073 = null;
    view7f080075.setOnClickListener(null);
    view7f080075 = null;
  }
}
