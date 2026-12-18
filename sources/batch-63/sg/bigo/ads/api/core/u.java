package sg.bigo.ads.api.core;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class u {
    public int d;
    public String a = kf.b.ANONYMOUS_REGION_ID;
    public long b = 0L;
    public long c = 0L;
    public long e = 0L;
    public long f = 0L;
    public String g = kf.b.ANONYMOUS_REGION_ID;
    public boolean h = false;
    public String i = kf.b.ANONYMOUS_REGION_ID;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f65k = 0L;
    private long l = 0L;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f66m = 0L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f67n = 0L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f64j = false;

    public u(int i) {
        this.d = i;
    }

    public final void a(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i == 1) {
            if (this.f65k <= 0) {
                this.f65k = jCurrentTimeMillis;
            }
        } else if (i == 2) {
            if (this.l <= 0) {
                this.l = jCurrentTimeMillis;
            }
        } else {
            if (i != 3) {
                return;
            }
            if (this.f66m <= 0) {
                this.f66m = jCurrentTimeMillis;
            }
            if (this.f67n <= 0) {
                this.f67n = jCurrentTimeMillis;
            }
        }
    }

    public final void a(String str, String str2, boolean z) {
        this.g = str;
        this.i = str2;
        this.h = z;
    }

    public final void b(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i == 1) {
            if (this.b <= 0) {
                long j2 = this.f65k;
                if (j2 > 0) {
                    this.b = jCurrentTimeMillis - j2;
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            this.f64j = true;
            if (this.c <= 0) {
                long j4 = this.l;
                if (j4 > 0) {
                    this.c = jCurrentTimeMillis - j4;
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            if (this.e <= 0) {
                long j5 = this.f66m;
                if (j5 > 0) {
                    this.e = jCurrentTimeMillis - j5;
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4 && this.f <= 0) {
            long j8 = this.f67n;
            if (j8 > 0) {
                this.f = jCurrentTimeMillis - j8;
            }
        }
    }
}
