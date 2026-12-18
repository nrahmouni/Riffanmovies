package io.bidmachine.util;

import android.app.Activity;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.Window;
import androidx.annotation.ColorInt;
import ih.s;
import io.bidmachine.util.taskmanager.TaskManager;
import io.bidmachine.util.taskmanager.handler.UIHandlerTaskManager;
import wh.p;

/* JADX INFO: compiled from: UiUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class UiUtils {
    public static final UiUtils INSTANCE = new UiUtils();
    private static final TaskManager TASK_MANAGER = new UIHandlerTaskManager();

    private UiUtils() {
    }

    public static final void applyFullscreenActivity(Activity activity) {
        p.g(activity, "activity");
        applyFullscreenActivity(activity, true);
    }

    public static final int defineOrientationBySize(int i, int i2) {
        return i > i2 ? 2 : 1;
    }

    public static final boolean onUiThread(Runnable runnable) {
        if (runnable == null) {
            return false;
        }
        return TASK_MANAGER.executeSafely(runnable);
    }

    public static final String orientationToString(int i) {
        if (i == 0) {
            return "UNDEFINED";
        }
        if (i != 1) {
            return i != 2 ? "UNKNOWN" : "LANDSCAPE";
        }
        return "PORTRAIT";
    }

    public static final void applyFullscreenActivity(Activity activity, boolean z) {
        p.g(activity, "activity");
        UiUtilsKt.applyFullscreenActivity(activity, z);
    }

    public static /* synthetic */ void applyFullscreenActivity$default(Activity activity, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        applyFullscreenActivity(activity, z);
    }

    public static final void applySystemUiVisibility(Window window, boolean z) {
        p.g(window, "window");
        UiUtilsKt.applySystemUiVisibility(window, z);
    }

    public static final void cancelOnUiThread(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        TASK_MANAGER.cancel(runnable);
    }

    public static final void finishActivityWithoutAnimation(Activity activity) {
        p.g(activity, "activity");
        UiUtilsKt.finishActivityWithoutAnimation(activity);
    }

    public static final Boolean hideKeyboard(Activity activity) {
        p.g(activity, "activity");
        return UiUtilsKt.hideKeyboard(activity);
    }

    public static final boolean onUiThread(Runnable runnable, long j2) {
        if (runnable == null) {
            return false;
        }
        return TASK_MANAGER.scheduleSafely(runnable, j2);
    }

    public static final s setActivityBackgroundColor(Activity activity, @ColorInt int i) {
        p.g(activity, "activity");
        return UiUtilsKt.setActivityBackgroundColor(activity, i);
    }

    public static final void setNoActivityTransition(Activity activity) {
        p.g(activity, "activity");
        UiUtilsKt.setNoActivityTransition(activity);
    }

    public static final boolean isUiThread() {
        return p.b(Looper.myLooper(), Looper.getMainLooper());
    }

    public static final MotionEvent obtainMotionEvent(int i, int i2, int i3) {
        MotionEvent motionEventObtain = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), i, i2, i3, 0);
        p.f(motionEventObtain, "obtain(\n            Syst…,\n            0\n        )");
        return motionEventObtain;
    }

    public static final s setWindowBackgroundColor(Window window, @ColorInt int i) {
        return UiUtilsKt.setWindowBackgroundColor(window, i);
    }
}
