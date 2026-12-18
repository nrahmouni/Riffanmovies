package io.bidmachine.analytics.internal;

import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class K {
    private Object a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;

    public final InputStream a(List<String> list) {
        Object objA;
        Object obj;
        Method method;
        try {
            Result.a aVar = Result.Companion;
            Class<?> cls = Class.forName(s0.a(this.b));
            objA = Result.constructor-impl(cls.getMethod(s0.a(this.c), new Class[0]).invoke(cls.getConstructor(List.class).newInstance(jh.b0.B0(list)), new Object[0]));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            objA = Result.constructor-impl(kotlin.c.a(th));
        }
        this.a = objA;
        if (Result.isSuccess-impl(objA)) {
            try {
                obj = Result.constructor-impl((InputStream) ((objA == null || (method = objA.getClass().getMethod(s0.a(this.d), new Class[0])) == null) ? null : method.invoke(objA, new Object[0])));
            } catch (Throwable th2) {
                Result.a aVar3 = Result.Companion;
                objA = kotlin.c.a(th2);
                obj = Result.constructor-impl(objA);
            }
        } else {
            obj = Result.constructor-impl(objA);
        }
        return (InputStream) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final void a() {
        Method method;
        Object objA = this.a;
        if (Result.isSuccess-impl(objA)) {
            try {
                Result.constructor-impl((objA == null || (method = objA.getClass().getMethod(s0.a(this.e), new Class[0])) == null) ? null : method.invoke(objA, new Object[0]));
                return;
            } catch (Throwable th) {
                Result.a aVar = Result.Companion;
                objA = kotlin.c.a(th);
            }
        }
        Result.constructor-impl(objA);
    }

    public K() {
        Result.a aVar = Result.Companion;
        this.a = Result.constructor-impl(kotlin.c.a(new NullPointerException()));
        this.b = "amF2YS5sYW5nLlByb2Nlc3NCdWlsZGVy";
        this.c = "c3RhcnQ=";
        this.d = "Z2V0SW5wdXRTdHJlYW0=";
        this.e = "ZGVzdHJveQ==";
    }
}
