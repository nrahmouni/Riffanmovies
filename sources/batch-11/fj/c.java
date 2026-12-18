package fj;

/* JADX INFO: compiled from: CachingPolicy.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c {
    public static final c h;
    public static final c i;
    public static final c j;
    public int a;
    public float b;
    public long c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f50e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f51f = 20;
    public int g = 150;

    static {
        c cVar = new c(16, 0.3f, 0L, 50, 0.01f);
        h = cVar;
        i = new c(16, 0.5f, -1L, 50, 0.005f);
        j = cVar;
    }

    public c(int i2, float f2, long j2, int i3, float f3) {
        this.b = 0.3f;
        this.c = 0L;
        this.d = 0.01f;
        this.f50e = 0;
        this.a = i2;
        this.a = 32;
        this.b = f2;
        this.c = j2;
        this.f50e = i3;
        this.d = f3;
    }
}
