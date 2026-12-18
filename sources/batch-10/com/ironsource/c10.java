package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class c10 implements Runnable {
    public final /* synthetic */ qq a;
    public final /* synthetic */ IronSourceError b;

    public /* synthetic */ c10(qq qqVar, IronSourceError ironSourceError) {
        this.a = qqVar;
        this.b = ironSourceError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qq.g(this.a, this.b);
    }
}
