package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.PD;
import com.facebook.ads.redexgen.X.m4;
import com.facebook.ads.redexgen.X.q7;
import com.google.common.collect.ParametricNullness;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class B0 extends m4 {
    public B0() {
        super(null);
    }

    private final m4 A00(int result) {
        if (result < 0) {
            return m4.A02();
        }
        return result > 0 ? m4.A03() : m4.A04();
    }

    public final int A05() {
        return 0;
    }

    public final m4 A06(int left, int right) {
        return A00(AD.A01(left, right));
    }

    public final m4 A07(long left, long right) {
        return A00(q7.A01(left, right));
    }

    public final <T> m4 A08(@ParametricNullness T left, @ParametricNullness T right, Comparator<T> comparator) {
        return A00(comparator.compare(left, right));
    }

    public final m4 A09(boolean left, boolean right) {
        return A00(PD.A00(left, right));
    }

    public final m4 A0A(boolean left, boolean right) {
        return A00(PD.A00(right, left));
    }
}
