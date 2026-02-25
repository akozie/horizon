// Generated code from Butter Knife. Do not modify!
package com.horizonpay.sample.activity.player;

import android.view.View;
import android.widget.RadioButton;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.horizonpay.sample.R;
import java.lang.IllegalStateException;
import java.lang.Override;

public class MediaPlayerTest_ViewBinding implements Unbinder {
  private MediaPlayerTest target;

  private View view7f080073;

  private View view7f080054;

  private View view7f080051;

  @UiThread
  public MediaPlayerTest_ViewBinding(MediaPlayerTest target) {
    this(target, target.getWindow().getDecorView());
  }

  @UiThread
  public MediaPlayerTest_ViewBinding(final MediaPlayerTest target, View source) {
    this.target = target;

    View view;
    target.normal = Utils.findRequiredViewAsType(source, R.id.one, "field 'normal'", RadioButton.class);
    target.success = Utils.findRequiredViewAsType(source, R.id.double_beep, "field 'success'", RadioButton.class);
    target.fail = Utils.findRequiredViewAsType(source, R.id.trible_beep, "field 'fail'", RadioButton.class);
    view = Utils.findRequiredView(source, R.id.button, "method 'onClick'");
    view7f080073 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btnUp, "method 'onClick'");
    view7f080054 = view;
    view.setOnClickListener(new DebouncingOnClickListener() {
      @Override
      public void doClick(View p0) {
        target.onClick(p0);
      }
    });
    view = Utils.findRequiredView(source, R.id.btnDown, "method 'onClick'");
    view7f080051 = view;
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
    MediaPlayerTest target = this.target;
    if (target == null) throw new IllegalStateException("Bindings already cleared.");
    this.target = null;

    target.normal = null;
    target.success = null;
    target.fail = null;

    view7f080073.setOnClickListener(null);
    view7f080073 = null;
    view7f080054.setOnClickListener(null);
    view7f080054 = null;
    view7f080051.setOnClickListener(null);
    view7f080051 = null;
  }
}
