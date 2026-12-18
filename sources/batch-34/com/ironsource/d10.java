package com.ironsource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class d10 implements Runnable {
    public final /* synthetic */ r7.c a;
    public final /* synthetic */ wf.a b;

    public /* synthetic */ d10(r7.c cVar, wf.a aVar) {
        this.a = cVar;
        this.b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r7.c.a(this.a, this.b);
    }
}
