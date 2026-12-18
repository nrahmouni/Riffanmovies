package io.bidmachine;

import io.bidmachine.internal.utils.LogSafeRunnable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class l4 implements LogSafeRunnable {
    public final /* synthetic */ k4.b.a a;
    public final /* synthetic */ int b;

    public /* synthetic */ l4(k4.b.a aVar, int i) {
        this.a = aVar;
        this.b = i;
    }

    public final void onRun() {
        k4.b.a.a(this.a, this.b);
    }
}
