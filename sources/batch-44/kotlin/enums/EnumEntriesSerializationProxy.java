package kotlin.enums;

import java.io.Serializable;
import java.lang.Enum;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: EnumEntriesSerializationProxy.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class EnumEntriesSerializationProxy<E extends Enum<E>> implements Serializable {
    public static final a a = new a(null);
    private static final long serialVersionUID = 0;
    private final Class<E> c;

    /* JADX INFO: compiled from: EnumEntriesSerializationProxy.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }
    }

    public EnumEntriesSerializationProxy(E[] eArr) {
        p.g(eArr, "entries");
        Class<E> cls = (Class<E>) eArr.getClass().getComponentType();
        p.d(cls);
        this.c = cls;
    }

    private final Object readResolve() {
        E[] enumConstants = this.c.getEnumConstants();
        p.f(enumConstants, "getEnumConstants(...)");
        return kotlin.enums.a.a(enumConstants);
    }
}
