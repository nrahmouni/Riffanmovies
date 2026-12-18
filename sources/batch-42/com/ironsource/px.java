package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class px implements Runnable {
    public final /* synthetic */ IronSourceError a;
    public final /* synthetic */ d7 b;

    public /* synthetic */ px(IronSourceError ironSourceError, d7 d7Var) {
        this.a = ironSourceError;
        this.b = d7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d7.c(this.a, this.b);
    }
}
