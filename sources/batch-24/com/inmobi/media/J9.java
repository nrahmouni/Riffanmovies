package com.inmobi.media;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class J9 {
    public static final I9 a(byte b) {
        if (b == 1) {
            return I9.PORTRAIT;
        }
        if (b == 2) {
            return I9.REVERSE_PORTRAIT;
        }
        if (b == 3) {
            return I9.LANDSCAPE;
        }
        return b == 4 ? I9.REVERSE_LANDSCAPE : I9.PORTRAIT;
    }

    public static final boolean b(I9 i9) {
        wh.p.g(i9, "<this>");
        return i9 == I9.LANDSCAPE || i9 == I9.REVERSE_LANDSCAPE;
    }

    public static final int a(I9 i9) {
        wh.p.g(i9, "<this>");
        int iOrdinal = i9.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        if (iOrdinal == 1) {
            return 90;
        }
        if (iOrdinal == 2) {
            return 180;
        }
        if (iOrdinal == 3) {
            return 270;
        }
        throw new NoWhenBranchMatchedException();
    }
}
