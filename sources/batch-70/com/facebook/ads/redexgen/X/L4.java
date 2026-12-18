package com.facebook.ads.redexgen.X;

import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class L4 implements Callable<Void> {
    public final File A00;
    public final /* synthetic */ jN A01;

    public L4(jN jNVar, File file) {
        this.A01 = jNVar;
        this.A00 = file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final Void call() throws Exception {
        jN.A05(this.A01, this.A00);
        return null;
    }
}
