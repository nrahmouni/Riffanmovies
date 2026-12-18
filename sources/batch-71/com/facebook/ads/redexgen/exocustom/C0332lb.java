package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3X;
import com.facebook.ads.redexgen.X.Ez;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0332lb implements Ez {
    public final /* synthetic */ 3X A00;
    public final /* synthetic */ Executor A01;

    public C0332lb(Executor executor, 3X r2) {
        this.A01 = executor;
        this.A00 = r2;
    }

    public final void AGr() {
        this.A00.A31(this.A01);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.A01.execute(runnable);
    }
}
