package kotlin.jvm.internal;

import di.c;
import di.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class MutablePropertyReference1Impl extends MutablePropertyReference1 {
    public MutablePropertyReference1Impl(f fVar, String str, String str2) {
        super(CallableReference.NO_RECEIVER, ((wh.f) fVar).a(), str, str2, !(fVar instanceof c) ? 1 : 0);
    }

    public Object get(Object obj) {
        return getGetter().call(new Object[]{obj});
    }

    public void set(Object obj, Object obj2) {
        getSetter().call(new Object[]{obj, obj2});
    }

    public MutablePropertyReference1Impl(Class cls, String str, String str2, int i) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i);
    }

    public MutablePropertyReference1Impl(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
