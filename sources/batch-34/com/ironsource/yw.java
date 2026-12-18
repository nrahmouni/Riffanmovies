package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class yw implements Runnable {
    public final /* synthetic */ b7 a;
    public final /* synthetic */ IronSourceError b;

    public /* synthetic */ yw(b7 b7Var, IronSourceError ironSourceError) {
        this.a = b7Var;
        this.b = ironSourceError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b7.c(this.a, this.b);
    }
}
