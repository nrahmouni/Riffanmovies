package tl;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: GetterStateVariableAccessor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class b extends c {
    public Method a;

    public Method d() {
        return this.a;
    }

    @Override // tl.c
    public String toString() {
        return super.toString() + " Method: " + d();
    }

    public b(Method method) {
        this.a = method;
    }

    @Override // tl.c
    public Class<?> a() {
        return d().getReturnType();
    }

    @Override // tl.c
    public Object b(Object obj) throws Exception {
        return om.d.k(d(), obj, new Object[0]);
    }
}
