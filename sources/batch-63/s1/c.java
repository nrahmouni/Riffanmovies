package s1;

import android.util.Log;
import java.lang.reflect.Method;
import wh.p;

/* JADX INFO: compiled from: UnityReflection.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c {
    public static final c a = new c();
    public static final String b = c.class.getCanonicalName();
    public static Class<?> c;

    public static final void a() {
        d("UnityFacebookSDKPlugin", "CaptureViewHierarchy", kf.b.ANONYMOUS_REGION_ID);
    }

    public static final void c(String str) {
        d("UnityFacebookSDKPlugin", "OnReceiveMapping", str);
    }

    public static final void d(String str, String str2, String str3) {
        try {
            if (c == null) {
                c = a.b();
            }
            Class<?> cls = c;
            if (cls == null) {
                p.y("unityPlayer");
                throw null;
            }
            Method method = cls.getMethod("UnitySendMessage", String.class, String.class, String.class);
            Class<?> cls2 = c;
            if (cls2 != null) {
                method.invoke(cls2, str, str2, str3);
            } else {
                p.y("unityPlayer");
                throw null;
            }
        } catch (Exception e) {
            Log.e(b, "Failed to send message to Unity", e);
        }
    }

    public final Class<?> b() throws ClassNotFoundException {
        Class<?> cls = Class.forName("com.unity3d.player.UnityPlayer");
        p.f(cls, "forName(UNITY_PLAYER_CLASS)");
        return cls;
    }
}
