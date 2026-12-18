package io.bidmachine.util;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.ColorInt;
import androidx.core.view.x0;
import ih.s;
import wh.p;

/* JADX INFO: compiled from: UiUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class UiUtilsKt {
    public static /* synthetic */ void applyFullscreenActivity$default(Activity activity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        applyFullscreenActivity(activity, z);
    }

    public static /* synthetic */ void applySystemUiVisibility$default(Window window, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        applySystemUiVisibility(window, z);
    }

    public static final void applyFullscreenActivity(Activity activity, boolean z) {
        p.g(activity, "<this>");
        activity.requestWindowFeature(1);
        Window window = activity.getWindow();
        if (window != null) {
            window.addFlags(128);
            applySystemUiVisibility(window, z);
        }
        hideKeyboard(activity);
    }

    public static final void applySystemUiVisibility(Window window, boolean z) {
        p.g(window, "<this>");
        if (Build.VERSION.SDK_INT >= 30) {
            WindowInsetsController windowInsetsControllerA = x0.a(window.getDecorView());
            if (windowInsetsControllerA != null) {
                windowInsetsControllerA.setSystemBarsBehavior(2);
                if (z) {
                    windowInsetsControllerA.hide(WindowInsets.Type.statusBars());
                    return;
                }
                return;
            }
            return;
        }
        int i = 0;
        if (z) {
            window.setFlags(1024, 1024);
            i = 4;
        }
        if (i > 0) {
            window.getDecorView().setSystemUiVisibility(i);
        }
    }

    public static final void finishActivityWithoutAnimation(Activity activity) {
        p.g(activity, "<this>");
        activity.finish();
        setNoActivityTransition(activity);
    }

    public static final Boolean hideKeyboard(Activity activity) {
        p.g(activity, "<this>");
        InputMethodManager inputMethodManager = UtilsKt.getInputMethodManager(activity);
        if (inputMethodManager == null) {
            return null;
        }
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus == null) {
            currentFocus = new View(activity);
        }
        return Boolean.valueOf(inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0));
    }

    public static final s setActivityBackgroundColor(Activity activity, @ColorInt int i) {
        p.g(activity, "<this>");
        return UiUtils.setWindowBackgroundColor(activity.getWindow(), i);
    }

    public static final void setNoActivityTransition(Activity activity) {
        p.g(activity, "<this>");
        if (Build.VERSION.SDK_INT < 34) {
            activity.overridePendingTransition(0, 0);
        } else {
            activity.overrideActivityTransition(0, 0, 0);
            activity.overrideActivityTransition(1, 0, 0);
        }
    }

    public static final s setWindowBackgroundColor(Window window, @ColorInt int i) {
        if (window == null) {
            return null;
        }
        window.setBackgroundDrawable(new ColorDrawable(i));
        return s.a;
    }
}
