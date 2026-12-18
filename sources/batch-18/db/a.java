package db;

import android.util.Log;
import wh.p;

/* JADX INFO: compiled from: DefaultLogCat.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a implements b {
    @Override // db.b
    public void a(String str, String str2, Throwable th) {
        p.h(str, "tag");
        p.h(str2, "msg");
        p.h(th, "error");
        Log.e(str, str2, th);
    }

    @Override // db.b
    public void b(String str, String str2) {
        p.h(str, "tag");
        p.h(str2, "msg");
        Log.w(str, str2);
    }

    @Override // db.b
    public void c(String str, String str2) {
        p.h(str, "tag");
        p.h(str2, "msg");
        Log.i(str, str2);
    }

    @Override // db.b
    public void d(String str, String str2) {
        p.h(str, "tag");
        p.h(str2, "msg");
        Log.e(str, str2);
    }

    @Override // db.b
    public void debug(String str, String str2) {
        p.h(str, "tag");
        p.h(str2, "msg");
        Log.d(str, str2);
    }
}
