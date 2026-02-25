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

public class SysActivity_ViewBinding implements Unbinder {
  private SysActivity target;

  private View view7f080195;

  private View view7f080135;

  private View view7f0800cc;

  private View view7f080048;

  private View view7f080049;

  private View view7f0800dc;

  private View view7f0800dd;

  private View view7f0801dd;

  private View view7f08016f;

  private View view7f080113;

  private View view7f080170;

  private View view7f0800f1;

  private View view7f0800f2;

  private View view7f0800ef;

  private View view7f0801da;

  private View view7f080114;

  private View view7f080191;

  private View view7f08004a;

  private View view7f08018c;

  private View view7f08004d;

  private View view7f0801de;

  private View view7f0801df;

  private View view7f0800b4;

  private View view7f0800a9;

  private View view7f0800b5;

  @UiThread
  public SysActivity_ViewBinding(SysActivity target) {
    this(target, target.getWindow().getDecorView());
  }

  @UiThread
  public SysActivity_ViewBinding(final SysActivity target, View source) {
    this.target = target;

    View view;
    target.textView = Utils.findRequiredViewAsType(source, R.id.textView, "field 'textView'", TextView.class);
    view = Utils.findRequiredView(source, R.id.sn, "method 'onClick'");
    view7f080195 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.model, "method 'onClick'");
    view7f080135 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.firmware, "method 'onClick'");
    view7f0800cc = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.app0, "method 'onClick'");
    view7f080048 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.app1, "method 'onClick'");
    view7f080049 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.gpsoff, "method 'onClick'");
    view7f0800dc = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.gpson, "method 'onClick'");
    view7f0800dd = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.updatefm, "method 'onClick'");
    view7f0801dd = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.reboot, "method 'onClick'");
    view7f08016f = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.launcher1, "method 'onClick'");
    view7f080113 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.recovery, "method 'onClick'");
    view7f080170 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.isfore, "method 'onClick'");
    view7f0800f1 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.isnotfore, "method 'onClick'");
    view7f0800f2 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.install, "method 'onClick'");
    view7f0800ef = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.uninstall, "method 'onClick'");
    view7f0801da = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.launcher2, "method 'onClick'");
    view7f080114 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.sim, "method 'onClick'");
    view7f080191 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.appstore, "method 'onClick'");
    view7f08004a = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.settings, "method 'onClick'");
    view7f08018c = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.b_location, "method 'onClick'");
    view7f08004d = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.usb_device, "method 'onClick'");
    view7f0801de = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.usb_host, "method 'onClick'");
    view7f0801df = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.enableKioskMode, "method 'onClick'");
    view7f0800b4 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.disableKiosk, "method 'onClick'");
    view7f0800a9 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.enableStartApp, "method 'onClick'");
    view7f0800b5 = view;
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
    SysActivity target = this.target;
    if (target == null) throw new IllegalStateException("Bindings already cleared.");
    this.target = null;

    target.textView = null;

    view7f080195.setOnClickListener(null);
    view7f080195 = null;
    view7f080135.setOnClickListener(null);
    view7f080135 = null;
    view7f0800cc.setOnClickListener(null);
    view7f0800cc = null;
    view7f080048.setOnClickListener(null);
    view7f080048 = null;
    view7f080049.setOnClickListener(null);
    view7f080049 = null;
    view7f0800dc.setOnClickListener(null);
    view7f0800dc = null;
    view7f0800dd.setOnClickListener(null);
    view7f0800dd = null;
    view7f0801dd.setOnClickListener(null);
    view7f0801dd = null;
    view7f08016f.setOnClickListener(null);
    view7f08016f = null;
    view7f080113.setOnClickListener(null);
    view7f080113 = null;
    view7f080170.setOnClickListener(null);
    view7f080170 = null;
    view7f0800f1.setOnClickListener(null);
    view7f0800f1 = null;
    view7f0800f2.setOnClickListener(null);
    view7f0800f2 = null;
    view7f0800ef.setOnClickListener(null);
    view7f0800ef = null;
    view7f0801da.setOnClickListener(null);
    view7f0801da = null;
    view7f080114.setOnClickListener(null);
    view7f080114 = null;
    view7f080191.setOnClickListener(null);
    view7f080191 = null;
    view7f08004a.setOnClickListener(null);
    view7f08004a = null;
    view7f08018c.setOnClickListener(null);
    view7f08018c = null;
    view7f08004d.setOnClickListener(null);
    view7f08004d = null;
    view7f0801de.setOnClickListener(null);
    view7f0801de = null;
    view7f0801df.setOnClickListener(null);
    view7f0801df = null;
    view7f0800b4.setOnClickListener(null);
    view7f0800b4 = null;
    view7f0800a9.setOnClickListener(null);
    view7f0800a9 = null;
    view7f0800b5.setOnClickListener(null);
    view7f0800b5 = null;
  }
}
