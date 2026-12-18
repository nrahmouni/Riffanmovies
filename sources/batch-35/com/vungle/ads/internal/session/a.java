package com.vungle.ads.internal.session;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ UnclosedAdDetector a;

    public /* synthetic */ a(UnclosedAdDetector unclosedAdDetector) {
        this.a = unclosedAdDetector;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UnclosedAdDetector.a(this.a);
    }
}
