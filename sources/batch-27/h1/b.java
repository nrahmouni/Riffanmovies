package h1;

import android.annotation.SuppressLint;
import android.util.Log;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class b {
    public static final b a = a();

    /* JADX INFO: compiled from: Platform.java */
    public static class a extends b {
        @Override // h1.b
        public void d(String str) {
            Log.w("XLog", str);
        }

        @Override // h1.b
        public String c() {
            return System.lineSeparator();
        }
    }

    public static b a() {
        try {
            Class.forName("android.os.Build");
            return new a();
        } catch (ClassNotFoundException unused) {
            return new b();
        }
    }

    public static b b() {
        return a;
    }

    public void d(String str) {
        System.out.println(str);
    }

    @SuppressLint({"NewApi"})
    public String c() {
        return System.lineSeparator();
    }
}
