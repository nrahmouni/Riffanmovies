package kotlin.jvm.internal;

import di.b;
import di.j;
import di.m;
import wh.s;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class MutablePropertyReference1 extends MutablePropertyReference implements j {
    public MutablePropertyReference1() {
    }

    public abstract /* synthetic */ Object get(Object obj);

    public abstract /* synthetic */ void set(Object obj, Object obj2);

    public MutablePropertyReference1(Object obj) {
        super(obj);
    }

    public m.a getGetter() {
        return ((j) getReflected()).getGetter();
    }

    public j.a getSetter() {
        return ((j) getReflected()).getSetter();
    }

    public MutablePropertyReference1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }

    public b computeReflected() {
        return s.f(this);
    }

    public Object getDelegate(Object obj) {
        return ((j) getReflected()).getDelegate(obj);
    }

    public Object invoke(Object obj) {
        return get(obj);
    }
}
