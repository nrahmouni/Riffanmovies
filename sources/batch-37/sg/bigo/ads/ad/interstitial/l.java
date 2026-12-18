package sg.bigo.ads.ad.interstitial;

import android.os.SystemClock;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class l {
    public int a = 1;
    public int b = 2;
    public int c = 3;
    public int d = 4;
    public int e = 5;
    public int f = 6;
    public int g = 7;
    public int h = 8;
    public int i = 1;
    public int j = 2;
    public long k = 0L;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f31l = 0L;
    public long m = 0L;
    public int[] n = new int[10];
    public long[] o = new long[10];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long[] f32p = new long[10];
    public boolean[][] q;
    public boolean[][] r;
    public boolean s;

    public l() {
        Class cls = Boolean.TYPE;
        this.q = (boolean[][]) Array.newInstance((Class<?>) cls, 10, 10);
        this.r = (boolean[][]) Array.newInstance((Class<?>) cls, 10, 10);
        this.s = false;
    }

    private int a() {
        return (this.k == 0 || SystemClock.elapsedRealtime() - this.k > 5000) ? this.j : this.i;
    }

    private void a(sg.bigo.ads.api.core.c cVar, int i, int i2) {
        try {
            boolean[] zArr = this.r[i2];
            if (zArr[i]) {
                return;
            }
            zArr[i] = true;
            sg.bigo.ads.core.d.b.a(cVar, i, i2, SystemClock.elapsedRealtime() - this.f32p[i]);
        } catch (Exception unused) {
        }
    }

    private void a(sg.bigo.ads.api.core.c cVar, int i, int i2, int i3, int i4, int i5, int i6) {
        long jElapsedRealtime;
        long j;
        try {
            if (this.s) {
                return;
            }
            boolean[] zArr = this.q[i2];
            if (zArr[i]) {
                return;
            }
            zArr[i] = true;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.o[i];
            if (i == this.a) {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                j = this.o[i];
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                j = this.f31l;
            }
            sg.bigo.ads.core.d.b.a(cVar, i, i2, jElapsedRealtime2, jElapsedRealtime - j, i3, i4, i5, i6);
        } catch (Exception unused) {
        }
    }

    public final void a(int i) {
        try {
            long[] jArr = this.o;
            if (jArr[i] == 0) {
                jArr[i] = SystemClock.elapsedRealtime();
            }
        } catch (Exception unused) {
        }
    }

    public final void a(sg.bigo.ads.api.core.c cVar, int i) {
        try {
            long[] jArr = this.o;
            if (jArr[i] == 0) {
                jArr[i] = SystemClock.elapsedRealtime();
            }
            if (this.f32p[i] != 0) {
                int[] iArr = this.n;
                int i2 = iArr[i];
                iArr[i] = 0;
                a(cVar, i, i2);
            }
        } catch (Exception unused) {
        }
    }

    public final void a(sg.bigo.ads.api.core.c cVar, int i, int i2, int i3, int i4, int i5) {
        try {
            this.f32p[i] = SystemClock.elapsedRealtime();
            this.n[i] = a();
            a(cVar, i, this.n[i], i2, i3, i4, i5);
        } catch (Exception unused) {
        }
    }
}
