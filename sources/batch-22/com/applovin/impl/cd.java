package com.applovin.impl;

import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class cd implements Runnable {
    public final /* synthetic */ ScheduledThreadPoolExecutor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r5.d f35b;

    public /* synthetic */ cd(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, r5.d dVar) {
        this.a = scheduledThreadPoolExecutor;
        this.f35b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r5.b(this.a, this.f35b);
    }
}
