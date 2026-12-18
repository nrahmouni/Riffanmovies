package v8;

import f9.b;

/* JADX INFO: compiled from: ExceptionUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class a {
    public static void a(Class<?> cls, String str) {
        try {
            throw new IllegalArgumentException("classs name:" + cls.getName() + ":--->" + str);
        } catch (Exception e) {
            e.printStackTrace();
            b.c(e.toString());
        }
    }
}
