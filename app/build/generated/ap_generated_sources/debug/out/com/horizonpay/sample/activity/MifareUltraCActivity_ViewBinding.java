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

public class MifareUltraCActivity_ViewBinding implements Unbinder {
  private MifareUltraCActivity target;

  private View view7f080068;

  private View view7f080062;

  private View view7f08006a;

  private View view7f080071;

  private View view7f080063;

  private View view7f08005f;

  private View view7f080072;

  @UiThread
  public MifareUltraCActivity_ViewBinding(MifareUltraCActivity target) {
    this(target, target.getWindow().getDecorView());
  }

  @UiThread
  public MifareUltraCActivity_ViewBinding(final MifareUltraCActivity target, View source) {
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
    view = Utils.findRequiredView(source, R.id.btn_read, "method 'onClick'");
    view7f08006a = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_write, "method 'onClick'");
    view7f080071 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_compatible_write, "method 'onClick'");
    view7f080063 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_auth, "method 'onClick'");
    view7f08005f = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_write_key, "method 'onClick'");
    view7f080072 = view;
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
    MifareUltraCActivity target = this.target;
    if (target == null) throw new IllegalStateException("Bindings already cleared.");
    this.target = null;

    target.tvTip = null;

    view7f080068.setOnClickListener(null);
    view7f080068 = null;
    view7f080062.setOnClickListener(null);
    view7f080062 = null;
    view7f08006a.setOnClickListener(null);
    view7f08006a = null;
    view7f080071.setOnClickListener(null);
    view7f080071 = null;
    view7f080063.setOnClickListener(null);
    view7f080063 = null;
    view7f08005f.setOnClickListener(null);
    view7f08005f = null;
    view7f080072.setOnClickListener(null);
    view7f080072 = null;
  }
}
