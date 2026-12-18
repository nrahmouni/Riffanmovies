package kotlin.jvm.internal;

import di.b;
import di.m;
import wh.s;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class PropertyReference1 extends PropertyReference implements m {
    public PropertyReference1() {
    }

    public abstract /* synthetic */ Object get(Object obj);

    public PropertyReference1(Object obj) {
        super(obj);
    }

    public m.a getGetter() {
        return ((m) getReflected()).getGetter();
    }

    public PropertyReference1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }

    public b computeReflected() {
        return s.h(this);
    }

    public Object getDelegate(Object obj) {
        return ((m) getReflected()).getDelegate(obj);
    }

    public Object invoke(Object obj) {
        return get(obj);
    }
}
