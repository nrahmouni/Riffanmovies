package rb;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import rb.e;

/* JADX INFO: compiled from: RuntimeEnumAdapter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class d<E extends e> extends com.squareup.wire.a<E> {
    public final Class<E> s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Method f20t;

    public boolean equals(Object obj) {
        return (obj instanceof d) && ((d) obj).s == this.s;
    }

    public int hashCode() {
        return this.s.hashCode();
    }

    public final Method v() {
        Method method = this.f20t;
        if (method != null) {
            return method;
        }
        try {
            Method method2 = this.s.getMethod("fromValue", Integer.TYPE);
            this.f20t = method2;
            return method2;
        } catch (NoSuchMethodException e) {
            throw new AssertionError(e);
        }
    }

    public d(Class<E> cls) {
        super(cls);
        this.s = cls;
    }

    public E u(int i) {
        try {
            return (E) v().invoke(null, Integer.valueOf(i));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError(e);
        }
    }
}
