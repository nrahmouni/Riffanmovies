package com.facebook.ads.redexgen.X;

import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0140Nl {

    @Nullable
    public static HandlerC0139Nk A00;
    public static final AtomicBoolean A01 = new AtomicBoolean();

    public static HandlerC0139Nk A00(cu cuVar) {
        if (A00 == null) {
            A00 = new HandlerC0139Nk(cuVar);
        }
        return A00;
    }

    public static void A01(cu cuVar) {
        if (UA.A0F(cuVar)) {
            A03(cuVar);
        }
    }

    public static void A02(cu cuVar) {
        if (UA.A0E(cuVar)) {
            A03(cuVar);
        }
    }

    public static void A03(cu cuVar) {
        if (A01.compareAndSet(false, true)) {
            XJ.A01.execute(new go(cuVar));
        }
    }
}
