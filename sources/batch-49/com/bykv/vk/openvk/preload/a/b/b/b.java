package com.bykv.vk.openvk.preload.a.b.b;

import com.bykv.vk.openvk.preload.a.b.d;
import java.lang.reflect.AccessibleObject;

/* JADX INFO: compiled from: ReflectionAccessor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class b {
    private static final b a;

    public abstract void a(AccessibleObject accessibleObject);

    public static b a() {
        return a;
    }

    static {
        b cVar;
        if (d.a() < 9) {
            cVar = new a();
        } else {
            cVar = new c();
        }
        a = cVar;
    }
}
