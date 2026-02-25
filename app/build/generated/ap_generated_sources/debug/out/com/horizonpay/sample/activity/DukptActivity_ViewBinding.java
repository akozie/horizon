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

public class DukptActivity_ViewBinding implements Unbinder {
  private DukptActivity target;

  private View view7f0800ed;

  private View view7f0800b1;

  private View view7f0800af;

  private View view7f0800b0;

  private View view7f080076;

  private View view7f0800ea;

  private View view7f0800d6;

  private View view7f08019a;

  @UiThread
  public DukptActivity_ViewBinding(DukptActivity target) {
    this(target, target.getWindow().getDecorView());
  }

  @UiThread
  public DukptActivity_ViewBinding(final DukptActivity target, View source) {
    this.target = target;

    View view;
    target.textView = Utils.findRequiredViewAsType(source, R.id.textView, "field 'textView'", TextView.class);
    view = Utils.findRequiredView(source, R.id.inputPin, "method 'onClick'");
    view7f0800ed = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.dukptInit, "method 'onClick'");
    view7f0800b1 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.dukptDeccrypt, "method 'onClick'");
    view7f0800af = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.dukptEncrypt, "method 'onClick'");
    view7f0800b0 = view;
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
    view = Utils.findRequiredView(source, R.id.increaseKsn, "method 'onClick'");
    view7f0800ea = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.getKsn, "method 'onClick'");
    view7f0800d6 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.softwareDukpt, "method 'onClick'");
    view7f08019a = view;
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
    DukptActivity target = this.target;
    if (target == null) throw new IllegalStateException("Bindings already cleared.");
    this.target = null;

    target.textView = null;

    view7f0800ed.setOnClickListener(null);
    view7f0800ed = null;
    view7f0800b1.setOnClickListener(null);
    view7f0800b1 = null;
    view7f0800af.setOnClickListener(null);
    view7f0800af = null;
    view7f0800b0.setOnClickListener(null);
    view7f0800b0 = null;
    view7f080076.setOnClickListener(null);
    view7f080076 = null;
    view7f0800ea.setOnClickListener(null);
    view7f0800ea = null;
    view7f0800d6.setOnClickListener(null);
    view7f0800d6 = null;
    view7f08019a.setOnClickListener(null);
    view7f08019a = null;
  }
}
