package ej;

/* JADX INFO: compiled from: DanmakuTimer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e {
    public long a;
    public long b;

    public long a(long j) {
        return update(this.a + j);
    }

    public long b() {
        return this.b;
    }

    public long update(long j) {
        long j2 = j - this.a;
        this.b = j2;
        this.a = j;
        return j2;
    }
}
