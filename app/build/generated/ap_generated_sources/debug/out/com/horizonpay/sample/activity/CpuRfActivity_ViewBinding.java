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

public class CpuRfActivity_ViewBinding implements Unbinder {
  private CpuRfActivity target;

  private View view7f080068;

  private View view7f080062;

  private View view7f08006d;

  private View view7f080064;

  @UiThread
  public CpuRfActivity_ViewBinding(CpuRfActivity target) {
    this(target, target.getWindow().getDecorView());
  }

  @UiThread
  public CpuRfActivity_ViewBinding(final CpuRfActivity target, View source) {
    this.target = target;

    View view;
    target.tvTip = Utils.findRequiredViewAsType(source, R.id.tv_tip, "field 'tvTip'", TextView.class);
    view = Utils.findRequiredView(source, R.id.btn_open, "method 'onClick'");
    view7f080068 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_close, "method 'onClick'");
    view7f080062 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_send, "method 'onClick'");
    view7f08006d = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_exist, "method 'onClick'");
    view7f080064 = view;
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
    CpuRfActivity target = this.target;
    if (target == null) throw new IllegalStateException("Bindings already cleared.");
    this.target = null;

    target.tvTip = null;

    view7f080068.setOnClickListener(null);
    view7f080068 = null;
    view7f080062.setOnClickListener(null);
    view7f080062 = null;
    view7f08006d.setOnClickListener(null);
    view7f08006d = null;
    view7f080064.setOnClickListener(null);
    view7f080064 = null;
  }
}
