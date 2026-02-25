// Generated code from Butter Knife. Do not modify!
package com.horizonpay.sample.activity;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.horizonpay.sample.R;
import java.lang.IllegalStateException;
import java.lang.Override;

public class keyActivity_ViewBinding implements Unbinder {
  private keyActivity target;

  private View view7f080069;

  private View view7f080055;

  private View view7f080056;

  private View view7f080057;

  private View view7f080058;

  private View view7f080059;

  private View view7f08005a;

  private View view7f08005b;

  private View view7f08005c;

  private View view7f08005d;

  private View view7f08005e;

  private View view7f080060;

  private View view7f080061;

  @UiThread
  public keyActivity_ViewBinding(keyActivity target) {
    this(target, target.getWindow().getDecorView());
  }

  @UiThread
  public keyActivity_ViewBinding(final keyActivity target, View source) {
    this.target = target;

    View view;
    target.texAmount = Utils.findRequiredViewAsType(source, R.id.edit_amount, "field 'texAmount'", TextView.class);
    view = Utils.findRequiredView(source, R.id.btn_proceed, "field 'btnProceed' and method 'onClick'");
    target.btnProceed = Utils.castView(view, R.id.btn_proceed, "field 'btnProceed'", Button.class);
    view7f080069 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    target.keyLinearLayout = Utils.findRequiredViewAsType(source, R.id.linearLayout, "field 'keyLinearLayout'", LinearLayout.class);
    view = Utils.findRequiredView(source, R.id.btn_0, "method 'onClick'");
    view7f080055 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_1, "method 'onClick'");
    view7f080056 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_2, "method 'onClick'");
    view7f080057 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_3, "method 'onClick'");
    view7f080058 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_4, "method 'onClick'");
    view7f080059 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_5, "method 'onClick'");
    view7f08005a = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_6, "method 'onClick'");
    view7f08005b = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_7, "method 'onClick'");
    view7f08005c = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_8, "method 'onClick'");
    view7f08005d = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_9, "method 'onClick'");
    view7f08005e = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_back, "method 'onClick'");
    view7f080060 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btn_clear, "method 'onClick'");
    view7f080061 = view;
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
    keyActivity target = this.target;
    if (target == null) throw new IllegalStateException("Bindings already cleared.");
    this.target = null;

    target.texAmount = null;
    target.btnProceed = null;
    target.keyLinearLayout = null;

    view7f080069.setOnClickListener(null);
    view7f080069 = null;
    view7f080055.setOnClickListener(null);
    view7f080055 = null;
    view7f080056.setOnClickListener(null);
    view7f080056 = null;
    view7f080057.setOnClickListener(null);
    view7f080057 = null;
    view7f080058.setOnClickListener(null);
    view7f080058 = null;
    view7f080059.setOnClickListener(null);
    view7f080059 = null;
    view7f08005a.setOnClickListener(null);
    view7f08005a = null;
    view7f08005b.setOnClickListener(null);
    view7f08005b = null;
    view7f08005c.setOnClickListener(null);
    view7f08005c = null;
    view7f08005d.setOnClickListener(null);
    view7f08005d = null;
    view7f08005e.setOnClickListener(null);
    view7f08005e = null;
    view7f080060.setOnClickListener(null);
    view7f080060 = null;
    view7f080061.setOnClickListener(null);
    view7f080061 = null;
  }
}
