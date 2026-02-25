// Generated code from Butter Knife. Do not modify!
package com.horizonpay.sample.activity;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.horizonpay.sample.R;
import java.lang.IllegalStateException;
import java.lang.Override;

public class LedActivity_ViewBinding implements Unbinder {
  private LedActivity target;

  private View view7f080066;

  private View view7f08006e;

  @UiThread
  public LedActivity_ViewBinding(LedActivity target) {
    this(target, target.getWindow().getDecorView());
  }

  @UiThread
  public LedActivity_ViewBinding(final LedActivity target, View source) {
    this.target = target;

    View view;
    view = Utils.findRequiredView(source, R.id.btn_hardware_led, "field 'button' and method 'onClick'");
    target.button = Utils.castView(view, R.id.btn_hardware_led, "field 'button'", Button.class);
    view7f080066 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    target.led1 = Utils.findRequiredViewAsType(source, R.id.led1, "field 'led1'", CheckBox.class);
    target.led2 = Utils.findRequiredViewAsType(source, R.id.led2, "field 'led2'", CheckBox.class);
    target.led3 = Utils.findRequiredViewAsType(source, R.id.led3, "field 'led3'", CheckBox.class);
    target.led4 = Utils.findRequiredViewAsType(source, R.id.led4, "field 'led4'", CheckBox.class);
    target.iv_blue = Utils.findRequiredViewAsType(source, R.id.iv_blue, "field 'iv_blue'", ImageView.class);
    target.iv_green = Utils.findRequiredViewAsType(source, R.id.iv_green, "field 'iv_green'", ImageView.class);
    target.iv_yellow = Utils.findRequiredViewAsType(source, R.id.iv_yellow, "field 'iv_yellow'", ImageView.class);
    target.iv_red = Utils.findRequiredViewAsType(source, R.id.iv_red, "field 'iv_red'", ImageView.class);
    view = Utils.findRequiredView(source, R.id.btn_soft_led, "method 'onClick'");
    view7f08006e = view;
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
    LedActivity target = this.target;
    if (target == null) throw new IllegalStateException("Bindings already cleared.");
    this.target = null;

    target.button = null;
    target.led1 = null;
    target.led2 = null;
    target.led3 = null;
    target.led4 = null;
    target.iv_blue = null;
    target.iv_green = null;
    target.iv_yellow = null;
    target.iv_red = null;

    view7f080066.setOnClickListener(null);
    view7f080066 = null;
    view7f08006e.setOnClickListener(null);
    view7f08006e = null;
  }
}
