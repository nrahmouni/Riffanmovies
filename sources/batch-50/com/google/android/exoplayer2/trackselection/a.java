package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import e5.h0;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import k4.l;
import k4.m;

/* JADX INFO: compiled from: AdaptiveTrackSelection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a extends a5.a {
    public final b g;
    public final long h;
    public final long i;
    public final long j;
    public final float k;
    public final long l;
    public final e5.b m;
    public float n;
    public int o;
    public int p;
    public long q;

    /* JADX INFO: compiled from: AdaptiveTrackSelection.java */
    public interface b {
        long a();
    }

    /* JADX INFO: compiled from: AdaptiveTrackSelection.java */
    public static final class c implements b {
        public final c5.c a;
        public final float b;
        public final long c;

        @Nullable
        public long[][] d;

        public void b(long[][] jArr) {
            e5.a.a(jArr.length >= 2);
            this.d = jArr;
        }

        @Override // com.google.android.exoplayer2.trackselection.a.b
        public long a() {
            long[][] jArr;
            long jMax = Math.max(0L, ((long) (this.a.getBitrateEstimate() * this.b)) - this.c);
            if (this.d == null) {
                return jMax;
            }
            int i = 1;
            while (true) {
                jArr = this.d;
                if (i >= jArr.length - 1 || jArr[i][0] >= jMax) {
                    break;
                }
                i++;
            }
            long[] jArr2 = jArr[i - 1];
            long[] jArr3 = jArr[i];
            long j = jArr2[0];
            float f = (jMax - j) / (jArr3[0] - j);
            long j2 = jArr2[1];
            return j2 + ((long) (f * (jArr3[1] - j2)));
        }

        public c(c5.c cVar, float f, long j) {
            this.a = cVar;
            this.b = f;
            this.c = j;
        }
    }

    /* JADX INFO: compiled from: AdaptiveTrackSelection.java */
    public static class d implements com.google.android.exoplayer2.trackselection.c.b {

        @Nullable
        public final c5.c a;
        public final int b;
        public final int c;
        public final int d;
        public final float e;
        public final float f;
        public final long g;
        public final e5.b h;

        public d() {
            this(10000, 25000, 25000, 0.7f, 0.75f, 2000L, e5.b.a);
        }

        public d(int i, int i2, int i3, float f, float f2, long j, e5.b bVar) {
            this(null, i, i2, i3, f, f2, j, bVar);
        }

        public final com.google.android.exoplayer2.trackselection.c[] a(com.google.android.exoplayer2.trackselection.c.a[] aVarArr, c5.c cVar) {
            c5.c cVar2 = this.a;
            if (cVar2 != null) {
                cVar = cVar2;
            }
            com.google.android.exoplayer2.trackselection.c[] cVarArr = new com.google.android.exoplayer2.trackselection.c[aVarArr.length];
            int i = 0;
            for (int i2 = 0; i2 < aVarArr.length; i2++) {
                com.google.android.exoplayer2.trackselection.c.a aVar = aVarArr[i2];
                if (aVar != null) {
                    int[] iArr = aVar.b;
                    if (iArr.length == 1) {
                        cVarArr[i2] = new a5.b(aVar.a, iArr[0], aVar.c, aVar.d);
                        int i3 = aVar.a.a(aVar.b[0]).e;
                        if (i3 != -1) {
                            i += i3;
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (int i4 = 0; i4 < aVarArr.length; i4++) {
                com.google.android.exoplayer2.trackselection.c.a aVar2 = aVarArr[i4];
                if (aVar2 != null) {
                    int[] iArr2 = aVar2.b;
                    if (iArr2.length > 1) {
                        a aVarB = b(aVar2.a, cVar, iArr2, i);
                        arrayList.add(aVarB);
                        cVarArr[i4] = aVarB;
                    }
                }
            }
            if (arrayList.size() > 1) {
                long[][] jArr = new long[arrayList.size()][];
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    a aVar3 = (a) arrayList.get(i5);
                    jArr[i5] = new long[aVar3.length()];
                    for (int i6 = 0; i6 < aVar3.length(); i6++) {
                        jArr[i5][i6] = aVar3.getFormat((aVar3.length() - i6) - 1).e;
                    }
                }
                long[][][] jArrI = a.i(jArr);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    ((a) arrayList.get(i7)).h(jArrI[i7]);
                }
            }
            return cVarArr;
        }

        public a b(TrackGroup trackGroup, c5.c cVar, int[] iArr, int i) {
            return new a(trackGroup, iArr, new c(cVar, this.e, i), this.b, this.c, this.d, this.f, this.g, this.h);
        }

        @Deprecated
        public d(@Nullable c5.c cVar, int i, int i2, int i3, float f, float f2, long j, e5.b bVar) {
            this.a = cVar;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = f;
            this.f = f2;
            this.g = j;
            this.h = bVar;
        }
    }

    public static int f(double[][] dArr) {
        int length = 0;
        for (double[] dArr2 : dArr) {
            length += dArr2.length;
        }
        return length;
    }

    public static double[][] j(long[][] jArr) {
        double[][] dArr = new double[jArr.length][];
        for (int i = 0; i < jArr.length; i++) {
            dArr[i] = new double[jArr[i].length];
            int i2 = 0;
            while (true) {
                long[] jArr2 = jArr[i];
                if (i2 < jArr2.length) {
                    double[] dArr2 = dArr[i];
                    long j = jArr2[i2];
                    dArr2[i2] = j == -1 ? 0.0d : Math.log(j);
                    i2++;
                }
            }
        }
        return dArr;
    }

    public static double[][] l(double[][] dArr) {
        double[][] dArr2 = new double[dArr.length][];
        for (int i = 0; i < dArr.length; i++) {
            double[] dArr3 = new double[dArr[i].length - 1];
            dArr2[i] = dArr3;
            if (dArr3.length != 0) {
                double[] dArr4 = dArr[i];
                double d2 = dArr4[dArr4.length - 1] - dArr4[0];
                int i2 = 0;
                while (true) {
                    double[] dArr5 = dArr[i];
                    if (i2 < dArr5.length - 1) {
                        int i3 = i2 + 1;
                        dArr2[i][i2] = d2 == 0.0d ? 1.0d : (((dArr5[i2] + dArr5[i3]) * 0.5d) - dArr5[0]) / d2;
                        i2 = i3;
                    }
                }
            }
        }
        return dArr2;
    }

    public static void n(long[][][] jArr, int i, long[][] jArr2, int[] iArr) {
        long j = 0;
        for (int i2 = 0; i2 < jArr.length; i2++) {
            long[] jArr3 = jArr[i2][i];
            long j2 = jArr2[i2][iArr[i2]];
            jArr3[1] = j2;
            j += j2;
        }
        for (long[][] jArr4 : jArr) {
            jArr4[i][0] = j;
        }
    }

    public boolean e(Format format, int i, float f, long j) {
        return ((long) Math.round(((float) i) * f)) <= j;
    }

    @Nullable
    public Object getSelectionData() {
        return null;
    }

    public a(TrackGroup trackGroup, int[] iArr, b bVar, long j, long j2, long j3, float f, long j4, e5.b bVar2) {
        super(trackGroup, iArr);
        this.g = bVar;
        this.h = j * 1000;
        this.i = j2 * 1000;
        this.j = j3 * 1000;
        this.k = f;
        this.l = j4;
        this.m = bVar2;
        this.n = 1.0f;
        this.p = 0;
        this.q = -9223372036854775807L;
    }

    public static long[][][] i(long[][] jArr) {
        int i;
        double[][] dArrJ = j(jArr);
        double[][] dArrL = l(dArrJ);
        int iF = f(dArrL) + 3;
        int i2 = 0;
        long[][][] jArr2 = (long[][][]) Array.newInstance((Class<?>) Long.TYPE, dArrJ.length, iF, 2);
        int[] iArr = new int[dArrJ.length];
        n(jArr2, 1, jArr, iArr);
        int i3 = 2;
        while (true) {
            i = iF - 1;
            if (i3 >= i) {
                break;
            }
            double d2 = Double.MAX_VALUE;
            int i4 = i2;
            int i5 = i4;
            while (i4 < dArrJ.length) {
                int i6 = iArr[i4];
                if (i6 + 1 != dArrJ[i4].length) {
                    double d3 = dArrL[i4][i6];
                    if (d3 < d2) {
                        i5 = i4;
                        d2 = d3;
                    }
                }
                i4++;
            }
            iArr[i5] = iArr[i5] + 1;
            n(jArr2, i3, jArr, iArr);
            i3++;
            i2 = 0;
        }
        for (long[][] jArr3 : jArr2) {
            long[] jArr4 = jArr3[i];
            long[] jArr5 = jArr3[iF - 2];
            jArr4[0] = jArr5[0] * 2;
            jArr4[1] = jArr5[1] * 2;
        }
        return jArr2;
    }

    public void a(long j, long j2, long j3, List<? extends l> list, m[] mVarArr) {
        long jElapsedRealtime = this.m.elapsedRealtime();
        if (this.p == 0) {
            this.p = 1;
            this.o = g(jElapsedRealtime);
            return;
        }
        int i = this.o;
        int iG = g(jElapsedRealtime);
        this.o = iG;
        if (iG == i) {
            return;
        }
        if (!c(i, jElapsedRealtime)) {
            Format format = getFormat(i);
            Format format2 = getFormat(this.o);
            if (format2.e > format.e && j2 < m(j3)) {
                this.o = i;
            } else if (format2.e < format.e && j2 >= this.i) {
                this.o = i;
            }
        }
        if (this.o != i) {
            this.p = 3;
        }
    }

    public int evaluateQueueSize(long j, List<? extends l> list) {
        int i;
        int i2;
        long jElapsedRealtime = this.m.elapsedRealtime();
        if (!o(jElapsedRealtime)) {
            return list.size();
        }
        this.q = jElapsedRealtime;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jO = h0.O(((k4.d) list.get(size - 1)).f - j, this.n);
        long jK = k();
        if (jO < jK) {
            return size;
        }
        Format format = getFormat(g(jElapsedRealtime));
        for (int i3 = 0; i3 < size; i3++) {
            l lVar = list.get(i3);
            Format format2 = ((k4.d) lVar).c;
            if (h0.O(((k4.d) lVar).f - j, this.n) >= jK && format2.e < format.e && (i = format2.o) != -1 && i < 720 && (i2 = format2.n) != -1 && i2 < 1280 && i < format.o) {
                return i3;
            }
        }
        return size;
    }

    public final int g(long j) {
        long jA = this.g.a();
        int i = 0;
        for (int i2 = 0; i2 < ((a5.a) this).b; i2++) {
            if (j == Long.MIN_VALUE || !c(i2, j)) {
                Format format = getFormat(i2);
                if (e(format, format.e, this.n, jA)) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }

    public int getSelectedIndex() {
        return this.o;
    }

    public int getSelectionReason() {
        return this.p;
    }

    public void h(long[][] jArr) {
        ((c) this.g).b(jArr);
    }

    public long k() {
        return this.j;
    }

    public boolean o(long j) {
        long j2 = this.q;
        return j2 == -9223372036854775807L || j - j2 >= this.l;
    }

    public void onPlaybackSpeed(float f) {
        this.n = f;
    }

    public void enable() {
        this.q = -9223372036854775807L;
    }

    public final long m(long j) {
        boolean z;
        if (j != -9223372036854775807L && j <= this.h) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return (long) (j * this.k);
        }
        return this.h;
    }
}
