package androidx.core.util;

import android.annotation.SuppressLint;
import android.util.Half;
import androidx.annotation.RequiresApi;
import wh.p;

/* JADX INFO: compiled from: Half.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class HalfKt {
    @RequiresApi(26)
    public static final Half toHalf(short s) {
        Half halfValueOf = Half.valueOf(s);
        p.f(halfValueOf, "valueOf(this)");
        return halfValueOf;
    }

    @RequiresApi(26)
    public static final Half toHalf(float f) {
        Half halfValueOf = Half.valueOf(f);
        p.f(halfValueOf, "valueOf(this)");
        return halfValueOf;
    }

    @RequiresApi(26)
    public static final Half toHalf(String str) {
        p.g(str, "<this>");
        Half halfValueOf = Half.valueOf(str);
        p.f(halfValueOf, "valueOf(this)");
        return halfValueOf;
    }

    @RequiresApi(26)
    public static final Half toHalf(double d) {
        Half halfValueOf = Half.valueOf((float) d);
        p.f(halfValueOf, "valueOf(this)");
        return halfValueOf;
    }
}
