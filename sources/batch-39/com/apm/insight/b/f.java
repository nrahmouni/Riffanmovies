package com.apm.insight.b;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CrashANRHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class f {
    private static volatile f a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static g f29c;
    private final b b;

    public static f a(Context context) {
        if (a == null) {
            synchronized (f.class) {
                if (a == null) {
                    a = new f(context);
                }
            }
        }
        return a;
    }

    public static g b() {
        return f29c;
    }

    public final void c() {
        this.b.a();
    }

    public final void d() {
        this.b.b();
    }

    private f(@NonNull Context context) {
        this.b = new b(context);
        g gVar = new g();
        f29c = gVar;
        gVar.a();
    }

    public final b a() {
        return this.b;
    }
}
