package j1;

import android.util.Log;

/* JADX INFO: compiled from: AndroidPrinter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a implements b {
    public int a;

    public a() {
        this(4063);
    }

    public a(int i) {
        this.a = i;
    }

    public static int b(String str, int i, int i2) {
        if (i2 == str.length() || str.charAt(i2) == '\n') {
            return i2;
        }
        for (int i3 = i2 - 1; i < i3; i3--) {
            if (str.charAt(i3) == '\n') {
                return i3 + 1;
            }
        }
        return i2;
    }

    @Override // j1.b
    public void a(int i, String str, String str2) {
        if (str2.length() <= this.a) {
            c(i, str, str2);
            return;
        }
        int length = str2.length();
        int i2 = 0;
        while (i2 < length) {
            int iB = b(str2, i2, Math.min(this.a + i2, length));
            c(i, str, str2.substring(i2, iB));
            i2 = iB;
        }
    }

    public void c(int i, String str, String str2) {
        Log.println(i, str, str2);
    }
}
