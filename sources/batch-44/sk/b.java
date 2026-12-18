package sk;

import java.util.Arrays;

/* JADX INFO: compiled from: ServletMapping.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b {
    public String[] a;
    public String b;

    public void c(String str) {
        this.a = new String[]{str};
    }

    public String[] a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public void d(String str) {
        this.b = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String[] strArr = this.a;
        sb2.append(strArr == null ? "[]" : Arrays.asList(strArr).toString());
        sb2.append("=>");
        sb2.append(this.b);
        return sb2.toString();
    }
}
