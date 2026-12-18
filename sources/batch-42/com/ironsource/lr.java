package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class lr implements Runnable {
    public abstract void a() throws Exception;

    public void a(Throwable th) {
        wh.p.g(th, "t");
        au.a(th);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            a();
        } catch (Throwable th) {
            n9.d().a(th);
            try {
                a(th);
            } catch (Throwable th2) {
                n9.d().a(th2);
            }
        }
    }
}
