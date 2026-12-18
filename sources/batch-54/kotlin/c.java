package kotlin;

import wh.p;

/* JADX INFO: compiled from: Result.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c {
    public static final Object a(Throwable th) {
        p.g(th, "exception");
        return new Result.Failure(th);
    }

    public static final void b(Object obj) throws Throwable {
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
    }
}
