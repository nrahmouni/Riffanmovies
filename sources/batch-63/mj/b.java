package mj;

/* JADX INFO: compiled from: AppStatusManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b {
    public static b b;
    public int a = 0;

    public static b b() {
        if (b == null) {
            synchronized (b.class) {
                if (b == null) {
                    b = new b();
                }
            }
        }
        return b;
    }

    public int a() {
        return this.a;
    }

    public void c(int i) {
        this.a = i;
    }
}
