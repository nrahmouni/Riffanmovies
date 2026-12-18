package ga;

import java.util.Map;

/* JADX INFO: compiled from: FloatWindow.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a {
    public static Map<String, b> a;

    public static void a() {
        b("default_float_window_tag");
    }

    public static void b(String str) {
        Map<String, b> map = a;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        a.get(str).a();
        a.remove(str);
    }
}
