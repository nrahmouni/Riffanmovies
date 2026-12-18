package com.applovin.impl.sdk;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f178a;
    public final /* synthetic */ Long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a1(n nVar, Long l, Object obj) {
        this.f178a = nVar;
        this.b = l;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n.b(this.f178a, this.b, this.c);
    }
}
