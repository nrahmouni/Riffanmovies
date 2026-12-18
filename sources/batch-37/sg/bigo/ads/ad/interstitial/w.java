package sg.bigo.ads.ad.interstitial;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class w {
    public boolean a;
    public int b;
    public int c;
    public boolean d;
    public int e;
    public int j;
    public boolean k;
    public int m;
    public int n;
    public boolean f = false;
    public boolean g = false;
    public boolean h = false;
    public int i = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f35l = 0;

    public static int a(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 3;
        }
        if (i != 2) {
            return i != 3 ? 0 : 10;
        }
        return 5;
    }

    public static int b(int i) {
        if (i == 0) {
            return 1;
        }
        if (i != 1) {
            return i != 3 ? 5 : 10;
        }
        return 3;
    }
}
