package sg.bigo.ads.api.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b {
    public static int h = 0;
    public static int i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f60j;
    public int a = 1;
    public boolean b = false;
    public boolean c = false;
    public boolean d = false;
    public boolean e = false;
    public long f = -1L;
    public boolean g = false;

    public static void a() {
        i = 1;
    }

    public static void a(int i2) {
        h = i2;
    }

    public static void a(boolean z) {
        f60j = z;
    }

    public static int b() {
        return h;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c */
    public static b b(int i2) {
        b bVar = new b();
        if (f60j) {
            bVar.g = true;
            bVar.c = true;
            bVar.b = true;
            bVar.f = 2000L;
        } else if (i2 == 2) {
            bVar.g = true;
            bVar.c = true;
            bVar.b = true;
            bVar.f = 2000L;
            bVar.a = 4;
        } else {
            if (i2 == 3) {
                bVar.g = true;
                bVar.c = true;
            } else if (i2 != 4) {
                if (i2 == 12) {
                    bVar.g = true;
                    bVar.c = true;
                    bVar.b = true;
                    bVar.f = 2000L;
                } else if (i2 == 20) {
                    bVar.c = true;
                }
                bVar.a = 4;
            } else {
                bVar.g = true;
                bVar.c = true;
                bVar.b = true;
            }
            bVar.f = 2000L;
            bVar.a = i;
        }
        i = 3;
        return bVar;
    }
}
