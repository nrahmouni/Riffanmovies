package db;

import wh.p;

/* JADX INFO: compiled from: LogUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class c {
    public static final c a = new c();

    public final void a(String str, String str2) {
        b bVarA;
        p.h(str, "tag");
        p.h(str2, "msg");
        d dVar = d.c;
        if (dVar.b() && (bVarA = dVar.a()) != null) {
            bVarA.debug(str, str2);
        }
    }

    public final void b(String str, String str2) {
        b bVarA;
        p.h(str, "tag");
        p.h(str2, "msg");
        d dVar = d.c;
        if (dVar.b() && (bVarA = dVar.a()) != null) {
            bVarA.d(str, str2);
        }
    }

    public final void c(String str, String str2, Throwable th) {
        b bVarA;
        p.h(str, "tag");
        p.h(str2, "msg");
        p.h(th, "error");
        d dVar = d.c;
        if (dVar.b() && (bVarA = dVar.a()) != null) {
            bVarA.a(str, str2, th);
        }
    }

    public final void d(String str, String str2) {
        b bVarA;
        p.h(str, "tag");
        p.h(str2, "msg");
        d dVar = d.c;
        if (dVar.b() && (bVarA = dVar.a()) != null) {
            bVarA.c(str, str2);
        }
    }

    public final void e(String str, String str2) {
        b bVarA;
        p.h(str, "tag");
        p.h(str2, "msg");
        d dVar = d.c;
        if (dVar.b() && (bVarA = dVar.a()) != null) {
            bVarA.b(str, str2);
        }
    }
}
