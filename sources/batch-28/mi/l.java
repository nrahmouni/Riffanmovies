package mi;

import kotlin.Result;

/* JADX INFO: compiled from: FastServiceLoader.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class l {
    public static final boolean a;

    static {
        Object obj;
        try {
            Result.a aVar = Result.Companion;
            obj = Result.constructor-impl(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
        }
        a = Result.isSuccess-impl(obj);
    }

    public static final boolean a() {
        return a;
    }
}
