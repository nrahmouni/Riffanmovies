package mi;

import kotlin.Result;

/* JADX INFO: compiled from: StackTraceRecovery.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class c0 {
    public static final StackTraceElement a = new m.a().a();
    public static final String b;
    public static final String c;

    public static final <E extends Throwable> E a(E e) {
        return e;
    }

    static {
        Object obj;
        Object obj2;
        try {
            Result.a aVar = Result.Companion;
            obj = Result.constructor-impl(Class.forName("kotlin.coroutines.jvm.internal.BaseContinuationImpl").getCanonicalName());
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            obj = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        b = (String) obj;
        try {
            obj2 = Result.constructor-impl(c0.class.getCanonicalName());
        } catch (Throwable th2) {
            Result.a aVar3 = Result.Companion;
            obj2 = Result.constructor-impl(kotlin.c.a(th2));
        }
        if (Result.exceptionOrNull-impl(obj2) != null) {
            obj2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        c = (String) obj2;
    }
}
