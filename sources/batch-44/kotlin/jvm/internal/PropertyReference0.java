package kotlin.jvm.internal;

import di.b;
import di.l;
import wh.s;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class PropertyReference0 extends PropertyReference implements l {
    public PropertyReference0() {
    }

    public abstract /* synthetic */ Object get();

    public PropertyReference0(Object obj) {
        super(obj);
    }

    public l.a getGetter() {
        return ((l) getReflected()).getGetter();
    }

    public PropertyReference0(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }

    public b computeReflected() {
        return s.g(this);
    }

    public Object getDelegate() {
        return ((l) getReflected()).getDelegate();
    }

    public Object invoke() {
        return get();
    }
}
