package org.fourthline.cling.model.types;

import java.lang.reflect.ParameterizedType;
import ul.f;

/* JADX INFO: compiled from: AbstractDatatype.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class a<V> implements Datatype<V> {
    public Datatype.Builtin a;

    public String a() {
        if (this instanceof f) {
            return ((f) this).i();
        }
        return b() != null ? b().getDescriptorName() : g().getSimpleName();
    }

    public Datatype.Builtin b() {
        return this.a;
    }

    public String e(V v) throws InvalidValueException {
        if (v == null) {
            return "";
        }
        if (f(v)) {
            return v.toString();
        }
        throw new InvalidValueException("Value is not valid: " + v);
    }

    public boolean f(V v) {
        return v == null || g().isAssignableFrom(v.getClass());
    }

    public void h(Datatype.Builtin builtin) {
        this.a = builtin;
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ")";
    }

    public boolean d(Class cls) {
        return g().isAssignableFrom(cls);
    }

    public Class<V> g() {
        return (Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }
}
