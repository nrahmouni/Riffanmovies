package kotlin.jvm.internal;

import di.b;
import di.i;
import di.l;
import wh.s;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class MutablePropertyReference0 extends MutablePropertyReference implements i {
    public MutablePropertyReference0() {
    }

    public abstract /* synthetic */ Object get();

    public abstract /* synthetic */ void set(Object obj);

    public MutablePropertyReference0(Object obj) {
        super(obj);
    }

    public l.a getGetter() {
        return ((i) getReflected()).getGetter();
    }

    public i.a getSetter() {
        return ((i) getReflected()).getSetter();
    }

    public MutablePropertyReference0(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }

    public b computeReflected() {
        return s.e(this);
    }

    public Object getDelegate() {
        return ((i) getReflected()).getDelegate();
    }

    public Object invoke() {
        return get();
    }
}
