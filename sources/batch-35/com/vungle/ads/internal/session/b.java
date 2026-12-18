package com.vungle.ads.internal.session;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ UnclosedAdDetector a;
    public final /* synthetic */ String b;

    public /* synthetic */ b(UnclosedAdDetector unclosedAdDetector, String str) {
        this.a = unclosedAdDetector;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UnclosedAdDetector.c(this.a, this.b);
    }
}
