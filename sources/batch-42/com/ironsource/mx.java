package com.ironsource;

import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class mx implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ or b;

    public /* synthetic */ mx(Context context, or orVar) {
        this.a = context;
        this.b = orVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cs.b.b(this.a, this.b);
    }
}
