package wh;

import java.util.List;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.MutablePropertyReference1;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.PropertyReference1;

/* JADX INFO: compiled from: ReflectionFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class t {
    public di.g a(FunctionReference functionReference) {
        return functionReference;
    }

    public di.n d(di.n nVar) {
        y yVar = (y) nVar;
        return new y(nVar.d(), nVar.getArguments(), yVar.l(), yVar.k() | 2);
    }

    public di.i e(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    public di.j f(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    public di.l g(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    public di.m h(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }

    public di.c b(Class cls) {
        return new g(cls);
    }

    public di.f c(Class cls, String str) {
        return new r(cls, str);
    }

    public di.n k(di.e eVar, List<di.o> list, boolean z) {
        return new y(eVar, list, z);
    }

    public String i(Lambda lambda) {
        return j(lambda);
    }

    public String j(m mVar) {
        String string = mVar.getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            return string.substring(21);
        }
        return string;
    }
}
