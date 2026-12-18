package ej;

/* JADX INFO: compiled from: Duration.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f implements Cloneable {
    public long a;
    public float b = 1.0f;
    public long c;

    public void a(float f2) {
        if (this.b != f2) {
            this.b = f2;
            this.c = (long) (this.a * f2);
        }
    }

    public void b(long j) {
        this.a = j;
        this.c = (long) (j * this.b);
    }

    public f(long j) {
        this.a = j;
        this.c = j;
    }
}
