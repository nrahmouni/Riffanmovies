package hg;

import fg.s;
import java.util.concurrent.Callable;
import lg.o;

/* JADX INFO: compiled from: RxAndroidPlugins.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class a {
    public static volatile o<Callable<s>, s> a;
    public static volatile o<s, s> b;

    public static s d(Callable<s> callable) {
        if (callable == null) {
            throw new NullPointerException("scheduler == null");
        }
        o<Callable<s>, s> oVar = a;
        return oVar == null ? c(callable) : b(oVar, callable);
    }

    public static s e(s sVar) {
        if (sVar == null) {
            throw new NullPointerException("scheduler == null");
        }
        o<s, s> oVar = b;
        return oVar == null ? sVar : (s) a(oVar, sVar);
    }

    public static <T, R> R a(o<T, R> oVar, T t) {
        try {
            return (R) oVar.apply(t);
        } catch (Throwable th) {
            throw kg.a.a(th);
        }
    }

    public static s b(o<Callable<s>, s> oVar, Callable<s> callable) {
        s sVar = (s) a(oVar, callable);
        if (sVar != null) {
            return sVar;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    public static s c(Callable<s> callable) {
        try {
            s sVarCall = callable.call();
            if (sVarCall != null) {
                return sVarCall;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw kg.a.a(th);
        }
    }
}
