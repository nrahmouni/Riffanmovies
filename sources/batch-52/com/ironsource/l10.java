package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class l10 implements Runnable {
    public final /* synthetic */ sq a;
    public final /* synthetic */ IronSourceError b;

    public /* synthetic */ l10(sq sqVar, IronSourceError ironSourceError) {
        this.a = sqVar;
        this.b = ironSourceError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sq.c(this.a, this.b);
    }
}
