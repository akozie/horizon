// Generated code from Butter Knife. Do not modify!
package com.horizonpay.sample.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.horizonpay.sample.R;
import java.lang.IllegalStateException;
import java.lang.Override;

public class SerialPortActivity_ViewBinding implements Unbinder {
  private SerialPortActivity target;

  private View view7f080091;

  private View view7f08008e;

  private View view7f08018b;

  @UiThread
  public SerialPortActivity_ViewBinding(SerialPortActivity target) {
    this(target, target.getWindow().getDecorView());
  }

  @UiThread
  public SerialPortActivity_ViewBinding(final SerialPortActivity target, View source) {
    this.target = target;

    View view;
    target.textView = Utils.findRequiredViewAsType(source, R.id.textView, "field 'textView'", TextView.class);
    target.etTransData = Utils.findRequiredViewAsType(source, R.id.etTransData, "field 'etTransData'", EditText.class);
    view = Utils.findRequiredView(source, R.id.connect, "method 'onClick'");
    view7f080091 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.close, "method 'onClick'");
    view7f08008e = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.send, "method 'onClick'");
    view7f08018b = view;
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
    SerialPortActivity target = this.target;
    if (target == null) throw new IllegalStateException("Bindings already cleared.");
    this.target = null;

    target.textView = null;
    target.etTransData = null;

    view7f080091.setOnClickListener(null);
    view7f080091 = null;
    view7f08008e.setOnClickListener(null);
    view7f08008e = null;
    view7f08018b.setOnClickListener(null);
    view7f08018b = null;
  }
}
