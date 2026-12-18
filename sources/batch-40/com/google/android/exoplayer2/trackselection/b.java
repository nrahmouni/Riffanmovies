package com.google.android.exoplayer2.trackselection;

import a5.d;
import a5.e;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import e5.h0;
import e5.n;
import i4.r;
import j3.p0;
import j3.q0;
import j3.u0;
import java.util.Arrays;

/* JADX INFO: compiled from: MappingTrackSelector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class b extends d {

    @Nullable
    public a c;

    /* JADX INFO: compiled from: MappingTrackSelector.java */
    public static final class a {

        @Deprecated
        public final int a;
        public final int b;
        public final int[] c;
        public final TrackGroupArray[] d;
        public final int[] e;
        public final int[][][] f;
        public final TrackGroupArray g;

        public int b(int i, int i2, int[] iArr) {
            int i3 = 0;
            int iMin = 16;
            String str = null;
            boolean z = false;
            int i5 = 0;
            while (i3 < iArr.length) {
                String str2 = this.d[i].a(i2).a(iArr[i3]).i;
                int i6 = i5 + 1;
                if (i5 == 0) {
                    str = str2;
                } else {
                    z |= !h0.c(str, str2);
                }
                iMin = Math.min(iMin, p0.getAdaptiveSupport(this.f[i][i2][i3]));
                i3++;
                i5 = i6;
            }
            return z ? Math.min(iMin, this.e[i]) : iMin;
        }

        public int a(int i, int i2, boolean z) {
            int i3 = this.d[i].a(i2).a;
            int[] iArr = new int[i3];
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                int iF = f(i, i2, i6);
                if (iF == 4 || (z && iF == 3)) {
                    iArr[i5] = i6;
                    i5++;
                }
            }
            return b(i, i2, Arrays.copyOf(iArr, i5));
        }

        public int c() {
            return this.b;
        }

        public int d(int i) {
            return this.c[i];
        }

        public TrackGroupArray e(int i) {
            return this.d[i];
        }

        public int f(int i, int i2, int i3) {
            return p0.getFormatSupport(this.f[i][i2][i3]);
        }

        public a(int[] iArr, TrackGroupArray[] trackGroupArrayArr, int[] iArr2, int[][][] iArr3, TrackGroupArray trackGroupArray) {
            this.c = iArr;
            this.d = trackGroupArrayArr;
            this.f = iArr3;
            this.e = iArr2;
            this.g = trackGroupArray;
            int length = iArr.length;
            this.b = length;
            this.a = length;
        }
    }

    public static int f(p0[] p0VarArr, TrackGroup trackGroup, int[] iArr, boolean z) throws ExoPlaybackException {
        int length = p0VarArr.length;
        boolean z2 = true;
        int i = 0;
        for (int i2 = 0; i2 < p0VarArr.length; i2++) {
            p0 p0Var = p0VarArr[i2];
            int iMax = 0;
            for (int i3 = 0; i3 < trackGroup.a; i3++) {
                iMax = Math.max(iMax, p0.getFormatSupport(p0Var.a(trackGroup.a(i3))));
            }
            boolean z3 = iArr[i2] == 0;
            if (iMax > i || (iMax == i && z && !z2 && z3)) {
                length = i2;
                z2 = z3;
                i = iMax;
            }
        }
        return length;
    }

    public static int[] i(p0[] p0VarArr) throws ExoPlaybackException {
        int length = p0VarArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = p0VarArr[i].supportsMixedMimeTypeAdaptation();
        }
        return iArr;
    }

    public final e e(p0[] p0VarArr, TrackGroupArray trackGroupArray, r.a aVar, u0 u0Var) throws ExoPlaybackException {
        int[] iArr = new int[p0VarArr.length + 1];
        int length = p0VarArr.length + 1;
        TrackGroup[][] trackGroupArr = new TrackGroup[length][];
        int[][][] iArr2 = new int[p0VarArr.length + 1][][];
        for (int i = 0; i < length; i++) {
            int i2 = trackGroupArray.a;
            trackGroupArr[i] = new TrackGroup[i2];
            iArr2[i] = new int[i2][];
        }
        int[] iArrI = i(p0VarArr);
        for (int i3 = 0; i3 < trackGroupArray.a; i3++) {
            TrackGroup trackGroupA = trackGroupArray.a(i3);
            int iF = f(p0VarArr, trackGroupA, iArr, n.h(trackGroupA.a(0).i) == 4);
            int[] iArrH = iF == p0VarArr.length ? new int[trackGroupA.a] : h(p0VarArr[iF], trackGroupA);
            int i5 = iArr[iF];
            trackGroupArr[iF][i5] = trackGroupA;
            iArr2[iF][i5] = iArrH;
            iArr[iF] = i5 + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[p0VarArr.length];
        int[] iArr3 = new int[p0VarArr.length];
        for (int i6 = 0; i6 < p0VarArr.length; i6++) {
            int i7 = iArr[i6];
            trackGroupArrayArr[i6] = new TrackGroupArray((TrackGroup[]) h0.k0(trackGroupArr[i6], i7));
            iArr2[i6] = (int[][]) h0.k0(iArr2[i6], i7);
            iArr3[i6] = p0VarArr[i6].getTrackType();
        }
        a aVar2 = new a(iArr3, trackGroupArrayArr, iArrI, iArr2, new TrackGroupArray((TrackGroup[]) h0.k0(trackGroupArr[p0VarArr.length], iArr[p0VarArr.length])));
        Pair<q0[], c[]> pairJ = j(aVar2, iArr2, iArrI);
        return new e((q0[]) pairJ.first, (c[]) pairJ.second, aVar2);
    }

    public abstract Pair<q0[], c[]> j(a aVar, int[][][] iArr, int[] iArr2) throws ExoPlaybackException;

    public static int[] h(p0 p0Var, TrackGroup trackGroup) throws ExoPlaybackException {
        int[] iArr = new int[trackGroup.a];
        for (int i = 0; i < trackGroup.a; i++) {
            iArr[i] = p0Var.a(trackGroup.a(i));
        }
        return iArr;
    }

    public final void d(Object obj) {
        this.c = (a) obj;
    }

    @Nullable
    public final a g() {
        return this.c;
    }
}
