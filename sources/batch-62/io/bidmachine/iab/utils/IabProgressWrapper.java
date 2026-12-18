package io.bidmachine.iab.utils;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import io.bidmachine.iab.vast.view.CircleCountdownView;
import io.bidmachine.iab.vast.view.LinearCountdownView;
import io.bidmachine.iab.vast.view.TextCountdownView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class IabProgressWrapper extends IabElementWrapper<View> {
    public IabProgressWrapper(@Nullable View.OnClickListener onClickListener) {
        super(onClickListener);
    }

    public View b(Context context, IabElementStyle iabElementStyle) {
        if ("text".equals(iabElementStyle.getStyle()) || "text-reverse".equals(iabElementStyle.getStyle())) {
            return new TextCountdownView(context);
        }
        return ("circular".equals(iabElementStyle.getStyle()) || "circular-reverse".equals(iabElementStyle.getStyle())) ? new CircleCountdownView(context) : new LinearCountdownView(context);
    }

    public IabElementStyle c(Context context, IabElementStyle iabElementStyle) {
        if (iabElementStyle != null) {
            if ("text".equals(iabElementStyle.getStyle()) || "text-reverse".equals(iabElementStyle.getStyle())) {
                return Assets.DEF_TEXT_PROGRESS_STYLE;
            }
            if ("circular".equals(iabElementStyle.getStyle()) || "circular-reverse".equals(iabElementStyle.getStyle())) {
                return Assets.DEF_COUNT_DOWN_PROGRESS_STYLE;
            }
        }
        return Assets.DEF_LINEAR_PROGRESS_STYLE;
    }

    public void changePercentage(float f, int i2, int i4) {
        IabElementStyle iabElementStyle = ((IabElementWrapper) this).c;
        if (iabElementStyle == null) {
            return;
        }
        boolean z = iabElementStyle.getStyle() != null && ((IabElementWrapper) this).c.getStyle().endsWith("reverse");
        View view = ((IabElementWrapper) this).b;
        if (view instanceof TextCountdownView) {
            TextCountdownView textCountdownView = (TextCountdownView) view;
            if (i4 == 0) {
                textCountdownView.setText("");
                return;
            }
            if (z) {
                i2 = i4 - i2;
            }
            textCountdownView.setRemaining(Math.max(1, i2));
            return;
        }
        if (view instanceof CircleCountdownView) {
            CircleCountdownView circleCountdownView = (CircleCountdownView) view;
            if (z) {
                circleCountdownView.changePercentage(f, i4 != 0 ? Math.max(1, i4 - i2) : 0);
                return;
            } else {
                circleCountdownView.changePercentage(100.0f - f, i2);
                return;
            }
        }
        if (view instanceof LinearCountdownView) {
            LinearCountdownView linearCountdownView = (LinearCountdownView) view;
            if (z) {
                f = 100.0f - f;
            }
            linearCountdownView.changePercentage(f);
        }
    }
}
