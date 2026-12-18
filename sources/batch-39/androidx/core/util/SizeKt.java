package androidx.core.util;

import android.annotation.SuppressLint;
import android.util.Size;
import android.util.SizeF;
import androidx.annotation.RequiresApi;
import androidx.core.view.MotionEventCompat;
import wh.p;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class SizeKt {
    @RequiresApi(MotionEventCompat.AXIS_WHEEL)
    public static final int component1(Size size) {
        p.g(size, "<this>");
        return size.getWidth();
    }

    @RequiresApi(MotionEventCompat.AXIS_WHEEL)
    public static final int component2(Size size) {
        p.g(size, "<this>");
        return size.getHeight();
    }

    @RequiresApi(MotionEventCompat.AXIS_WHEEL)
    public static final float component1(SizeF sizeF) {
        p.g(sizeF, "<this>");
        return sizeF.getWidth();
    }

    @RequiresApi(MotionEventCompat.AXIS_WHEEL)
    public static final float component2(SizeF sizeF) {
        p.g(sizeF, "<this>");
        return sizeF.getHeight();
    }

    public static final float component1(SizeFCompat sizeFCompat) {
        p.g(sizeFCompat, "<this>");
        return sizeFCompat.getWidth();
    }

    public static final float component2(SizeFCompat sizeFCompat) {
        p.g(sizeFCompat, "<this>");
        return sizeFCompat.getHeight();
    }
}
