package com.ironsource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class k20 implements Runnable {
    public final /* synthetic */ wu a;
    public final /* synthetic */ String b;

    public /* synthetic */ k20(wu wuVar, String str) {
        this.a = wuVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wu.g(this.a, this.b);
    }
}
