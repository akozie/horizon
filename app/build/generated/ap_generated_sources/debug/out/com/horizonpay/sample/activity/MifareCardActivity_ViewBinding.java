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

public class MifareCardActivity_ViewBinding implements Unbinder {
  private MifareCardActivity target;

  private View view7f08012c;

  private View view7f08012a;

  private View view7f08012b;

  @UiThread
  public MifareCardActivity_ViewBinding(MifareCardActivity target) {
    this(target, target.getWindow().getDecorView());
  }

  @UiThread
  public MifareCardActivity_ViewBinding(final MifareCardActivity target, View source) {
    this.target = target;

    View view;
    target.textView = Utils.findRequiredViewAsType(source, R.id.textView, "field 'textView'", TextView.class);
    view = Utils.findRequiredView(source, R.id.m1, "method 'onClick'");
    view7f08012c = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.m0c, "method 'onClick'");
    view7f08012a = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.m0ev1, "method 'onClick'");
    view7f08012b = view;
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
    MifareCardActivity target = this.target;
    if (target == null) throw new IllegalStateException("Bindings already cleared.");
    this.target = null;

    target.textView = null;

    view7f08012c.setOnClickListener(null);
    view7f08012c = null;
    view7f08012a.setOnClickListener(null);
    view7f08012a = null;
    view7f08012b.setOnClickListener(null);
    view7f08012b = null;
  }
}
