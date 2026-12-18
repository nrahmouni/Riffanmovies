package io.bidmachine.util.conversion;

/* JADX INFO: compiled from: TypeConversion.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface TypeConversion<T> {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object toOrDefault$default(TypeConversion typeConversion, Object obj, Object obj2, int i, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toOrDefault");
        }
        if ((i & 2) != 0) {
            obj2 = null;
        }
        return typeConversion.toOrDefault(obj, obj2);
    }

    T toOrDefault(Object obj, T t);

    T toOrDefault(String str, T t);

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object toOrDefault$default(TypeConversion typeConversion, String str, Object obj, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toOrDefault");
        }
        if ((i & 2) != 0) {
            obj = null;
        }
        return typeConversion.toOrDefault(str, obj);
    }
}
