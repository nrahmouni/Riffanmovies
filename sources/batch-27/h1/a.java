package h1;

import android.content.Intent;
import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DefaultsFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class a {
    public static final Map<Class<?>, Object> a;

    static {
        HashMap map = new HashMap();
        map.put(Bundle.class, new b1.a());
        map.put(Intent.class, new b1.b());
        a = Collections.unmodifiableMap(map);
    }

    public static Map<Class<?>, Object> a() {
        return a;
    }

    public static l1.a b() {
        return new l1.b(1048576L);
    }

    public static z0.a c() {
        return new z0.b();
    }

    public static m1.a d() {
        return new m1.b();
    }

    public static n1.b e() {
        return new n1.a("log");
    }

    public static x0.b f() {
        return new x0.a();
    }

    public static a1.b g() {
        return new a1.a();
    }

    public static e1.b h() {
        return new e1.a();
    }

    public static f1.b i() {
        return new f1.a();
    }

    public static c1.b j() {
        return new c1.a();
    }

    public static d1.b k() {
        return new d1.a();
    }
}
