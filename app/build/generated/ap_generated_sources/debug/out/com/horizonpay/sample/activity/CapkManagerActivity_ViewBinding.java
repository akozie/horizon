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

public class CapkManagerActivity_ViewBinding implements Unbinder {
  private CapkManagerActivity target;

  private View view7f0800ad;

  private View view7f08008a;

  private View view7f0800d8;

  @UiThread
  public CapkManagerActivity_ViewBinding(CapkManagerActivity target) {
    this(target, target.getWindow().getDecorView());
  }

  @UiThread
  public CapkManagerActivity_ViewBinding(final CapkManagerActivity target, View source) {
    this.target = target;

    View view;
    target.textView = Utils.findRequiredViewAsType(source, R.id.textView, "field 'textView'", TextView.class);
    view = Utils.findRequiredView(source, R.id.downloadPuk, "method 'onClick'");
    view7f0800ad = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.clearPuk, "method 'onClick'");
    view7f08008a = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.getPukList, "method 'onClick'");
    view7f0800d8 = view;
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
    CapkManagerActivity target = this.target;
    if (target == null) throw new IllegalStateException("Bindings already cleared.");
    this.target = null;

    target.textView = null;

    view7f0800ad.setOnClickListener(null);
    view7f0800ad = null;
    view7f08008a.setOnClickListener(null);
    view7f08008a = null;
    view7f0800d8.setOnClickListener(null);
    view7f0800d8 = null;
  }
}
