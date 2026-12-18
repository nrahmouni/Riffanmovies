package bh;

import fg.e;
import fg.h;
import fg.k;
import fg.r;
import fg.s;
import fg.t;
import fg.u;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;
import lg.c;
import lg.g;
import lg.o;
import mm.b;

/* JADX INFO: compiled from: RxJavaPlugins.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile g<? super Throwable> f34a;
    public static volatile o<? super Runnable, ? extends Runnable> b;
    public static volatile o<? super Callable<s>, ? extends s> c;
    public static volatile o<? super Callable<s>, ? extends s> d;
    public static volatile o<? super Callable<s>, ? extends s> e;
    public static volatile o<? super Callable<s>, ? extends s> f;
    public static volatile o<? super s, ? extends s> g;
    public static volatile o<? super s, ? extends s> h;
    public static volatile o<? super e, ? extends e> i;
    public static volatile o<? super k, ? extends k> j;
    public static volatile o<? super zg.a, ? extends zg.a> k;
    public static volatile o<? super fg.g, ? extends fg.g> l;
    public static volatile o<? super t, ? extends t> m;
    public static volatile o<? super fg.a, ? extends fg.a> n;
    public static volatile c<? super e, ? super b, ? extends b> o;
    public static volatile c<? super fg.g, ? super h, ? extends h> p;
    public static volatile c<? super k, ? super r, ? extends r> q;
    public static volatile c<? super t, ? super u, ? extends u> r;
    public static volatile c<? super fg.a, ? super fg.b, ? extends fg.b> s;
    public static volatile lg.e t;
    public static volatile boolean u;

    public static s e(Callable<s> callable) {
        ng.a.e(callable, "Scheduler Callable can't be null");
        o<? super Callable<s>, ? extends s> oVar = c;
        return oVar == null ? d(callable) : c(oVar, callable);
    }

    public static s f(Callable<s> callable) {
        ng.a.e(callable, "Scheduler Callable can't be null");
        o<? super Callable<s>, ? extends s> oVar = e;
        return oVar == null ? d(callable) : c(oVar, callable);
    }

    public static s g(Callable<s> callable) {
        ng.a.e(callable, "Scheduler Callable can't be null");
        o<? super Callable<s>, ? extends s> oVar = f;
        return oVar == null ? d(callable) : c(oVar, callable);
    }

    public static s h(Callable<s> callable) {
        ng.a.e(callable, "Scheduler Callable can't be null");
        o<? super Callable<s>, ? extends s> oVar = d;
        return oVar == null ? d(callable) : c(oVar, callable);
    }

    public static boolean i(Throwable th) {
        return (th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException);
    }

    public static boolean j() {
        return u;
    }

    public static fg.a k(fg.a aVar) {
        o<? super fg.a, ? extends fg.a> oVar = n;
        return oVar != null ? (fg.a) b(oVar, aVar) : aVar;
    }

    public static <T> e<T> l(e<T> eVar) {
        o<? super e, ? extends e> oVar = i;
        return oVar != null ? (e) b(oVar, eVar) : eVar;
    }

    public static <T> fg.g<T> m(fg.g<T> gVar) {
        o<? super fg.g, ? extends fg.g> oVar = l;
        return oVar != null ? (fg.g) b(oVar, gVar) : gVar;
    }

    public static <T> k<T> n(k<T> kVar) {
        o<? super k, ? extends k> oVar = j;
        return oVar != null ? (k) b(oVar, kVar) : kVar;
    }

    public static <T> t<T> o(t<T> tVar) {
        o<? super t, ? extends t> oVar = m;
        return oVar != null ? (t) b(oVar, tVar) : tVar;
    }

    public static <T> zg.a<T> p(zg.a<T> aVar) {
        o<? super zg.a, ? extends zg.a> oVar = k;
        return oVar != null ? (zg.a) b(oVar, aVar) : aVar;
    }

    public static boolean q() {
        lg.e eVar = t;
        if (eVar == null) {
            return false;
        }
        try {
            return eVar.a();
        } catch (Throwable th) {
            throw ExceptionHelper.d(th);
        }
    }

    public static s r(s sVar) {
        o<? super s, ? extends s> oVar = g;
        return oVar == null ? sVar : (s) b(oVar, sVar);
    }

    public static void s(Throwable th) {
        g<? super Throwable> gVar = f34a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!i(th)) {
            th = new UndeliverableException(th);
        }
        if (gVar != null) {
            try {
                gVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                A(th2);
            }
        }
        th.printStackTrace();
        A(th);
    }

    public static s t(s sVar) {
        o<? super s, ? extends s> oVar = h;
        return oVar == null ? sVar : (s) b(oVar, sVar);
    }

    public static Runnable u(Runnable runnable) {
        ng.a.e(runnable, "run is null");
        o<? super Runnable, ? extends Runnable> oVar = b;
        return oVar == null ? runnable : (Runnable) b(oVar, runnable);
    }

    public static fg.b v(fg.a aVar, fg.b bVar) {
        c<? super fg.a, ? super fg.b, ? extends fg.b> cVar = s;
        return cVar != null ? (fg.b) a(cVar, aVar, bVar) : bVar;
    }

    public static <T> h<? super T> w(fg.g<T> gVar, h<? super T> hVar) {
        c<? super fg.g, ? super h, ? extends h> cVar = p;
        return cVar != null ? (h) a(cVar, gVar, hVar) : hVar;
    }

    public static <T> r<? super T> x(k<T> kVar, r<? super T> rVar) {
        c<? super k, ? super r, ? extends r> cVar = q;
        return cVar != null ? (r) a(cVar, kVar, rVar) : rVar;
    }

    public static <T> u<? super T> y(t<T> tVar, u<? super T> uVar) {
        c<? super t, ? super u, ? extends u> cVar = r;
        return cVar != null ? (u) a(cVar, tVar, uVar) : uVar;
    }

    public static <T> b<? super T> z(e<T> eVar, b<? super T> bVar) {
        c<? super e, ? super b, ? extends b> cVar = o;
        return cVar != null ? (b) a(cVar, eVar, bVar) : bVar;
    }

    public static void A(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    public static <T, U, R> R a(c<T, U, R> cVar, T t2, U u2) {
        try {
            return (R) cVar.apply(t2, u2);
        } catch (Throwable th) {
            throw ExceptionHelper.d(th);
        }
    }

    public static <T, R> R b(o<T, R> oVar, T t2) {
        try {
            return (R) oVar.apply(t2);
        } catch (Throwable th) {
            throw ExceptionHelper.d(th);
        }
    }

    public static s c(o<? super Callable<s>, ? extends s> oVar, Callable<s> callable) {
        return (s) ng.a.e(b(oVar, callable), "Scheduler Callable result can't be null");
    }

    public static s d(Callable<s> callable) {
        try {
            return (s) ng.a.e(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th) {
            throw ExceptionHelper.d(th);
        }
    }
}
