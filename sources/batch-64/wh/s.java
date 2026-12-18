package wh;

import java.util.Arrays;
import java.util.Collections;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.MutablePropertyReference1;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.PropertyReference1;

/* JADX INFO: compiled from: Reflection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class s {
    public static final t a;
    public static final di.c[] b;

    static {
        t tVar = null;
        try {
            tVar = (t) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (tVar == null) {
            tVar = new t();
        }
        a = tVar;
        b = new di.c[0];
    }

    public static di.g a(FunctionReference functionReference) {
        return a.a(functionReference);
    }

    public static di.c b(Class cls) {
        return a.b(cls);
    }

    public static di.f c(Class cls) {
        return a.c(cls, "");
    }

    public static di.n d(di.n nVar) {
        return a.d(nVar);
    }

    public static di.i e(MutablePropertyReference0 mutablePropertyReference0) {
        return a.e(mutablePropertyReference0);
    }

    public static di.j f(MutablePropertyReference1 mutablePropertyReference1) {
        return a.f(mutablePropertyReference1);
    }

    public static di.l g(PropertyReference0 propertyReference0) {
        return a.g(propertyReference0);
    }

    public static di.m h(PropertyReference1 propertyReference1) {
        return a.h(propertyReference1);
    }

    public static String i(Lambda lambda) {
        return a.i(lambda);
    }

    public static String j(m mVar) {
        return a.j(mVar);
    }

    public static di.n k(Class cls) {
        return a.k(b(cls), Collections.emptyList(), false);
    }

    public static di.n l(Class cls, di.o oVar) {
        return a.k(b(cls), Collections.singletonList(oVar), false);
    }

    public static di.n m(Class cls, di.o oVar, di.o oVar2) {
        return a.k(b(cls), Arrays.asList(oVar, oVar2), false);
    }
}
