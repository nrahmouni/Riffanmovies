package com.instagram.common.viewpoint.core;

import com.facebook.ads.redexgen.X.AJ;
import com.facebook.ads.redexgen.X.AQ;
import com.facebook.ads.redexgen.X.B2;
import com.facebook.ads.redexgen.X.BA;
import com.facebook.ads.redexgen.X.ip;
import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
@ElementTypesAreNonnullByDefault
public abstract class oV<T> implements Comparator<T> {
    @Override // java.util.Comparator
    public abstract int compare(@ParametricNullness T left, @ParametricNullness T right);

    public static <C extends Comparable> oV<C> A03() {
        return AQ.A02;
    }

    public static <T> oV<T> A04(Comparator<T> comparator) {
        if (comparator instanceof oV) {
            return (oV) comparator;
        }
        return new B2(comparator);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ip != com.google.common.base.Function<F, ? extends T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.oV != com.google.common.collect.Ordering<T> */
    public final <F> oV<F> A05(ip<F, ? extends T> function) {
        return new BA(function, this);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.oV != com.google.common.collect.Ordering<T> */
    public <S extends T> oV<S> A06() {
        return new AJ(this);
    }
}
