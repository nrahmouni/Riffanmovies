package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.Aq;
import com.facebook.ads.redexgen.X.B0;
import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
@ElementTypesAreNonnullByDefault
public abstract class m4 {
    public static final m4 A00 = new B0();
    public static final m4 A02 = new Aq(-1);
    public static final m4 A01 = new Aq(1);

    public abstract int A05();

    public abstract m4 A06(int left, int right);

    public abstract m4 A07(long left, long right);

    public abstract <T> m4 A08(@ParametricNullness T left, @ParametricNullness T right, Comparator<T> comparator);

    public abstract m4 A09(boolean left, boolean right);

    public abstract m4 A0A(boolean left, boolean right);

    public m4() {
    }

    public /* synthetic */ m4(B0 b0) {
        this();
    }

    public static m4 A01() {
        return A00;
    }
}
