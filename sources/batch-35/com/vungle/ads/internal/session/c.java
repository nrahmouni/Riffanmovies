package com.vungle.ads.internal.session;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class c implements Callable {
    public final /* synthetic */ UnclosedAdDetector a;

    public /* synthetic */ c(UnclosedAdDetector unclosedAdDetector) {
        this.a = unclosedAdDetector;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return UnclosedAdDetector.b(this.a);
    }
}
