package com.ironsource;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class e30 implements Runnable {
    public final /* synthetic */ z a;
    public final /* synthetic */ AdapterErrorType b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;

    public /* synthetic */ e30(z zVar, AdapterErrorType adapterErrorType, int i, String str) {
        this.a = zVar;
        this.b = adapterErrorType;
        this.c = i;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z.c(this.a, this.b, this.c, this.d);
    }
}
