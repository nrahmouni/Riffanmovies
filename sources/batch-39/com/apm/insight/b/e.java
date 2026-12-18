package com.apm.insight.b;

import androidx.annotation.CallSuper;

/* JADX INFO: compiled from: AbsLooperDispatchListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class e {
    public static long a;
    public static long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f28c = false;

    @CallSuper
    public void a(String str) {
        this.f28c = true;
    }

    public boolean a() {
        return false;
    }

    @CallSuper
    public void b(String str) {
        this.f28c = false;
    }
}
