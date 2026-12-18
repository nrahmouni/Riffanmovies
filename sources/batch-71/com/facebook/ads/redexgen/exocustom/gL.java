package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.1q;
import com.facebook.debug.log.BLogLevelCallback;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class gL {
    public static volatile gE A02 = 1q.A00();
    public static volatile boolean A03 = false;
    public static boolean A00 = false;
    public static final List<BLogLevelCallback> A01 = new ArrayList();

    static {
        A02.AIo(5);
        gD.A00(A02);
    }

    public static void A00(@Nullable String str, String str2) {
        if (A02.AAP(4)) {
            A02.A9l(str, str2);
        }
    }

    public static void A01(@Nullable String str, String str2, Object obj) {
        if (A02.AAP(4)) {
            A00(str, gG.A0J(str2, obj));
        }
    }

    public static void A02(@Nullable String str, String str2, Throwable th) {
        if (A02.AAP(4)) {
            A02.A9m(str, str2, th);
        }
    }
}
