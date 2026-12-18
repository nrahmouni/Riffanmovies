package v5;

import com.google.gson.internal.$Gson;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: TypeToken.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a<T> {
    public final Class<? super T> a;
    public final Type b;
    public final int c;

    public a() {
        Type typeD = d(getClass());
        this.b = typeD;
        this.a = $Gson.Types.k(typeD);
        this.c = typeD.hashCode();
    }

    public static <T> a<T> a(Class<T> cls) {
        return new a<>(cls);
    }

    public static a<?> b(Type type) {
        return new a<>(type);
    }

    public final Class<? super T> c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && $Gson.Types.f(this.b, ((a) obj).b);
    }

    public final Type getType() {
        return this.b;
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return $Gson.Types.u(this.b);
    }

    public static Type d(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            return $Gson.Types.b(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        }
        throw new RuntimeException("Missing type parameter.");
    }

    public a(Type type) {
        Type typeB = $Gson.Types.b((Type) s5.a.b(type));
        this.b = typeB;
        this.a = $Gson.Types.k(typeB);
        this.c = typeB.hashCode();
    }
}
