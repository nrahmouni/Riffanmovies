package oi;

import java.util.concurrent.Executor;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.scheduling.CoroutineScheduler;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class e extends ExecutorCoroutineDispatcher {
    public final int b;
    public final int c;
    public final long d;
    public final String e;
    public CoroutineScheduler f = v();

    public void dispatch(kotlin.coroutines.d dVar, Runnable runnable) {
        CoroutineScheduler.m(this.f, runnable, null, false, 6, null);
    }

    public void dispatchYield(kotlin.coroutines.d dVar, Runnable runnable) {
        CoroutineScheduler.m(this.f, runnable, null, true, 2, null);
    }

    public Executor r() {
        return this.f;
    }

    public final CoroutineScheduler v() {
        return new CoroutineScheduler(this.b, this.c, this.d, this.e);
    }

    public final void w(Runnable runnable, h hVar, boolean z) {
        this.f.l(runnable, hVar, z);
    }

    public e(int i, int i2, long j, String str) {
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = str;
    }
}
