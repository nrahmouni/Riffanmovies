package com.mbridge.msdk.thrid.okhttp.internal;

/* JADX INFO: compiled from: NamedRunnable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class b implements Runnable {
    public final String a;

    public abstract void b();

    public b(String str, Object... objArr) {
        this.a = c.a(str, objArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.a);
        try {
            b();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
