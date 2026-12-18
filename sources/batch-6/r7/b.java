package r7;

/* JADX INFO: compiled from: DefaultIdGenerator.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b implements t7.c.d {
    public int a(String str, String str2, boolean z) {
        return z ? t7.f.O(t7.f.o("%sp%s@dir", new Object[]{str, str2})).hashCode() : t7.f.O(t7.f.o("%sp%s", new Object[]{str, str2})).hashCode();
    }

    public int b(int i, String str, String str2, boolean z) {
        return a(str, str2, z);
    }
}
