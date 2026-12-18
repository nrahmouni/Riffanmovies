package io.bidmachine.analytics.internal;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class U {
    public static final T a(Q q) {
        byte[] bytes;
        JSONObject jSONObjectA;
        String string;
        byte[] bytes2 = q.a().isEmpty() ? new byte[0] : s0.a((Map<?, ?>) q.a()).toString().getBytes(fi.c.b);
        String strC = q.c();
        String strD = q.d();
        String strE = q.e();
        long jF = q.f();
        q0 q0VarB = q.b();
        if (q0VarB == null || (jSONObjectA = r0.a(q0VarB)) == null || (string = jSONObjectA.toString()) == null || (bytes = string.getBytes(fi.c.b)) == null) {
            bytes = new byte[0];
        }
        return new T(strC, strD, strE, jF, bytes2, bytes);
    }

    public static final Q a(T t) {
        return new Q(t.c(), t.d(), t.e(), t.f(), t.a().length == 0 ? kotlin.collections.a.h() : s0.a(new JSONObject(new String(t.a(), fi.c.b))), t.b().length == 0 ? null : r0.a(new JSONObject(new String(t.b(), fi.c.b))));
    }
}
