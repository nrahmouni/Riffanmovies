package com.ironsource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class g10 implements Runnable {
    public final /* synthetic */ sl a;
    public final /* synthetic */ String b;

    public /* synthetic */ g10(sl slVar, String str) {
        this.a = slVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sl.e(this.a, this.b);
    }
}
