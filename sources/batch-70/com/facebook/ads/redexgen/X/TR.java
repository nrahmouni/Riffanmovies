package com.facebook.ads.redexgen.X;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class TR implements Callable<Boolean> {
    public final /* synthetic */ W4 A00;
    public final /* synthetic */ String A01;

    public TR(W4 w4, String str) {
        this.A00 = w4;
        this.A01 = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final Boolean call() throws Exception {
        this.A00.A05();
        synchronized (TT.A04) {
            TT.A04.put(this.A01, 2);
        }
        return true;
    }
}
