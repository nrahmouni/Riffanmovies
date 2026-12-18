package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class vx implements Runnable {
    public final /* synthetic */ ur a;
    public final /* synthetic */ IronSourceError b;

    public /* synthetic */ vx(ur urVar, IronSourceError ironSourceError) {
        this.a = urVar;
        this.b = ironSourceError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ds.k(this.a, this.b);
    }
}
