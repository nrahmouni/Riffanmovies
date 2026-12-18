package hk;

/* JADX INFO: compiled from: HttpHeaderValues.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class h extends ik.e {
    public static final h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ik.d f67e;
    public static final ik.d f;
    public static final ik.d g;
    public static final ik.d h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ik.d f68i;
    public static final ik.d j;
    public static final ik.d k;
    public static final ik.d l;
    public static final ik.d m;
    public static final ik.d n;
    public static final ik.d o;

    public static boolean i(int i2) {
        return i2 == 1 || i2 == 5 || i2 == 10;
    }

    static {
        h hVar = new h();
        d = hVar;
        f67e = hVar.a("close", 1);
        f = hVar.a("chunked", 2);
        g = hVar.a("gzip", 3);
        h = hVar.a("identity", 4);
        f68i = hVar.a("keep-alive", 5);
        j = hVar.a("100-continue", 6);
        k = hVar.a("102-processing", 7);
        l = hVar.a("TE", 8);
        m = hVar.a("bytes", 9);
        n = hVar.a("no-cache", 10);
        o = hVar.a("Upgrade", 11);
    }
}
