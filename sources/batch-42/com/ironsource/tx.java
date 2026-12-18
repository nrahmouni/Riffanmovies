package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class tx implements Runnable {
    public final /* synthetic */ IronSourceError a;

    public /* synthetic */ tx(IronSourceError ironSourceError) {
        this.a = ironSourceError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ds.j(this.a);
    }
}
