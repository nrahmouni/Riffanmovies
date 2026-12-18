package com.apm.insight.j;

import android.os.Handler;

/* JADX INFO: compiled from: BaseTask.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class a implements Runnable {
    private Handler a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f51b = 0L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f52c;

    public final void a() {
        this.a.post(this);
    }

    public final void a(long j) {
        if (j > 0) {
            this.a.postDelayed(this, j);
        } else {
            this.a.post(this);
        }
    }

    public final long b() {
        return this.f52c;
    }

    public a(Handler handler, long j) {
        this.a = handler;
        this.f52c = j;
    }
}
