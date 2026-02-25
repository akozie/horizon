// Generated code from Butter Knife. Do not modify!
package com.horizonpay.sample.activity;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.horizonpay.sample.R;
import java.lang.IllegalStateException;
import java.lang.Override;

public class PinPad3DesActivity_ViewBinding implements Unbinder {
  private PinPad3DesActivity target;

  private View view7f080127;

  private View view7f080125;

  private View view7f080128;

  private View view7f0800ed;

  private View view7f080076;

  private View view7f0800ee;

  private View view7f080124;

  @UiThread
  public PinPad3DesActivity_ViewBinding(PinPad3DesActivity target) {
    this(target, target.getWindow().getDecorView());
  }

  @UiThread
  public PinPad3DesActivity_ViewBinding(final PinPad3DesActivity target, View source) {
    this.target = target;

    View view;
    target.textView = Utils.findRequiredViewAsType(source, R.id.textView, "field 'textView'", TextView.class);
    view = Utils.findRequiredView(source, R.id.loadmasterkey, "method 'onClick'");
    view7f080127 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.loadclearmasterkey, "method 'onClick'");
    view7f080125 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.loadworkkey, "method 'onClick'");
    view7f080128 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.inputPin, "method 'onClick'");
    view7f0800ed = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.calcMac, "method 'onClick'");
    view7f080076 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.inputoffPin, "method 'onClick'");
    view7f0800ee = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.loadPlainWorkKey, "method 'onClick'");
    view7f080124 = view;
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
    PinPad3DesActivity target = this.target;
    if (target == null) throw new IllegalStateException("Bindings already cleared.");
    this.target = null;

    target.textView = null;

    view7f080127.setOnClickListener(null);
    view7f080127 = null;
    view7f080125.setOnClickListener(null);
    view7f080125 = null;
    view7f080128.setOnClickListener(null);
    view7f080128 = null;
    view7f0800ed.setOnClickListener(null);
    view7f0800ed = null;
    view7f080076.setOnClickListener(null);
    view7f080076 = null;
    view7f0800ee.setOnClickListener(null);
    view7f0800ee = null;
    view7f080124.setOnClickListener(null);
    view7f080124 = null;
  }
}
