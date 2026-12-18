package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.jA;
import com.facebook.ads.redexgen.X.kB;
import com.facebook.ads.redexgen.X.kC;
import com.facebook.ads.redexgen.X.oQ;
import com.facebook.ads.redexgen.X.pg;
import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
@ElementTypesAreNonnullByDefault
public abstract class BI<T> extends pg<T> {
    public kC A00 = kC.A04;

    @CheckForNull
    public T A01;

    @CheckForNull
    public abstract T A02();

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BI != com.google.common.collect.AbstractIterator<T> */
    private boolean A00() {
        this.A00 = kC.A03;
        this.A01 = A02();
        if (this.A00 != kC.A02) {
            this.A00 = kC.A05;
            return true;
        }
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BI != com.google.common.collect.AbstractIterator<T> */
    @CheckForNull
    public final T A01() {
        this.A00 = kC.A02;
        return null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BI != com.google.common.collect.AbstractIterator<T> */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        jA.A0D(this.A00 != kC.A03);
        switch (kB.A00[this.A00.ordinal()]) {
            case 1:
                return false;
            case 2:
                return true;
            default:
                return A00();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BI != com.google.common.collect.AbstractIterator<T> */
    @Override // java.util.Iterator
    @ParametricNullness
    public final T next() {
        if (hasNext()) {
            this.A00 = kC.A04;
            T t = (T) oQ.A01(this.A01);
            this.A01 = null;
            return t;
        }
        throw new NoSuchElementException();
    }
}
