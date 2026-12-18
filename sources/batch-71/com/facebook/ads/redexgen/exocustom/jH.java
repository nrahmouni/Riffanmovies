package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.BK;
import com.facebook.ads.redexgen.X.BZ;
import com.google.common.base.ElementTypesAreNonnullByDefault;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
@ElementTypesAreNonnullByDefault
public final class jH {
    public final int A00;
    public final BZ A01;
    public final jG A02;
    public final boolean A03;

    public jH(jG strategy) {
        this(strategy, false, BZ.A03(), Integer.MAX_VALUE);
    }

    public jH(jG strategy, boolean omitEmptyStrings, BZ trimmer, int limit) {
        this.A02 = strategy;
        this.A03 = omitEmptyStrings;
        this.A01 = trimmer;
        this.A00 = limit;
    }

    public static jH A02(char separator) {
        return A03(BZ.A02(separator));
    }

    public static jH A03(final BZ separatorMatcher) {
        jA.A04(separatorMatcher);
        return new jH(new BK(separatorMatcher));
    }

    private Iterator<String> A04(CharSequence sequence) {
        return this.A02.AAc(this, sequence);
    }

    public final List<String> A06(CharSequence sequence) {
        jA.A04(sequence);
        Iterator<String> itA04 = A04(sequence);
        List<String> result = new ArrayList<>();
        while (itA04.hasNext()) {
            result.add(itA04.next());
        }
        return Collections.unmodifiableList(result);
    }
}
