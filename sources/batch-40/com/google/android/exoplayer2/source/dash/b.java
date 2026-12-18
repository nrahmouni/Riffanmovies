package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import c5.n;
import c5.o;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import e5.h0;
import i4.b0;
import i4.i0;
import i4.j0;
import i4.k;
import i4.q;
import j3.s0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k4.g;
import m4.e;
import m4.f;
import m4.i;

/* JADX INFO: compiled from: DashMediaPeriod.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b implements q, j0.a<g<com.google.android.exoplayer2.source.dash.a>>, g.b<com.google.android.exoplayer2.source.dash.a> {
    public static final Pattern w = Pattern.compile("CC([1-4])=(.+)");
    public final int a;
    public final com.google.android.exoplayer2.source.dash.a.InterfaceC0005a b;

    @Nullable
    public final c5.q c;
    public final com.google.android.exoplayer2.drm.a<?> d;
    public final n e;
    public final long f;
    public final o g;
    public final c5.b h;
    public final TrackGroupArray i;
    public final a[] j;
    public final i4.g k;
    public final d l;
    public final b0.a n;

    @Nullable
    public q.a o;
    public j0 r;
    public m4.b s;
    public int t;
    public List<e> u;
    public boolean v;
    public g<com.google.android.exoplayer2.source.dash.a>[] p = v(0);
    public l4.e[] q = new l4.e[0];
    public final IdentityHashMap<g<com.google.android.exoplayer2.source.dash.a>, d.c> m = new IdentityHashMap<>();

    /* JADX INFO: compiled from: DashMediaPeriod.java */
    public static final class a {
        public final int[] a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;

        public static a a(int[] iArr, int i) {
            return new a(3, 1, iArr, i, -1, -1, -1);
        }

        public static a b(int[] iArr, int i) {
            return new a(4, 1, iArr, i, -1, -1, -1);
        }

        public static a c(int i) {
            return new a(4, 2, new int[0], -1, -1, -1, i);
        }

        public static a d(int i, int[] iArr, int i2, int i3, int i5) {
            return new a(i, 0, iArr, i2, i3, i5, -1);
        }

        public a(int i, int i2, int[] iArr, int i3, int i5, int i6, int i7) {
            this.b = i;
            this.a = iArr;
            this.c = i2;
            this.e = i3;
            this.f = i5;
            this.g = i6;
            this.d = i7;
        }
    }

    public static Format g(int i) {
        return h(i, null, -1);
    }

    public static void i(List<e> list, TrackGroup[] trackGroupArr, a[] aVarArr, int i) {
        int i2 = 0;
        while (i2 < list.size()) {
            trackGroupArr[i] = new TrackGroup(new Format[]{Format.t(list.get(i2).a(), "application/x-emsg", null, -1, null)});
            aVarArr[i] = a.c(i2);
            i2++;
            i++;
        }
    }

    public static int j(com.google.android.exoplayer2.drm.a<?> aVar, List<m4.a> list, int[][] iArr, int i, boolean[] zArr, Format[][] formatArr, TrackGroup[] trackGroupArr, a[] aVarArr) {
        int i2;
        int i3;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i) {
            int[] iArr2 = iArr[i5];
            ArrayList arrayList = new ArrayList();
            for (int i7 : iArr2) {
                arrayList.addAll(list.get(i7).c);
            }
            int size = arrayList.size();
            Format[] formatArr2 = new Format[size];
            for (int i8 = 0; i8 < size; i8++) {
                Format formatE = ((i) arrayList.get(i8)).b;
                DrmInitData drmInitData = formatE.l;
                if (drmInitData != null) {
                    formatE = formatE.e(aVar.c(drmInitData));
                }
                formatArr2[i8] = formatE;
            }
            m4.a aVar2 = list.get(iArr2[0]);
            int i9 = i6 + 1;
            if (zArr[i5]) {
                i2 = i9 + 1;
            } else {
                i2 = i9;
                i9 = -1;
            }
            if (formatArr[i5].length != 0) {
                i3 = i2 + 1;
            } else {
                i3 = i2;
                i2 = -1;
            }
            trackGroupArr[i6] = new TrackGroup(formatArr2);
            aVarArr[i6] = a.d(aVar2.b, iArr2, i6, i9, i2);
            if (i9 != -1) {
                trackGroupArr[i9] = new TrackGroup(new Format[]{Format.t(aVar2.a + ":emsg", "application/x-emsg", null, -1, null)});
                aVarArr[i9] = a.b(iArr2, i6);
            }
            if (i2 != -1) {
                trackGroupArr[i2] = new TrackGroup(formatArr[i5]);
                aVarArr[i2] = a.a(iArr2, i6);
            }
            i5++;
            i6 = i3;
        }
        return i6;
    }

    @Nullable
    public static m4.d n(List<m4.d> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            m4.d dVar = list.get(i);
            if (str.equals(dVar.a)) {
                return dVar;
            }
        }
        return null;
    }

    public static Format[] p(List<m4.a> list, int[] iArr) {
        for (int i : iArr) {
            m4.a aVar = list.get(i);
            List list2 = list.get(i).d;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                m4.d dVar = (m4.d) list2.get(i2);
                if ("urn:scte:dash:cc:cea-608:2015".equals(dVar.a)) {
                    String str = dVar.b;
                    if (str == null) {
                        return new Format[]{g(aVar.a)};
                    }
                    String[] strArrU0 = h0.u0(str, ";");
                    Format[] formatArr = new Format[strArrU0.length];
                    for (int i3 = 0; i3 < strArrU0.length; i3++) {
                        Matcher matcher = w.matcher(strArrU0[i3]);
                        if (!matcher.matches()) {
                            return new Format[]{g(aVar.a)};
                        }
                        formatArr[i3] = h(aVar.a, matcher.group(2), Integer.parseInt(matcher.group(1)));
                    }
                    return formatArr;
                }
            }
        }
        return new Format[0];
    }

    public static boolean t(List<m4.a> list, int[] iArr) {
        for (int i : iArr) {
            List list2 = list.get(i).c;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!((i) list2.get(i2)).e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int u(int i, List<m4.a> list, int[][] iArr, boolean[] zArr, Format[][] formatArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (t(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            Format[] formatArrP = p(list, iArr[i3]);
            formatArr[i3] = formatArrP;
            if (formatArrP.length != 0) {
                i2++;
            }
        }
        return i2;
    }

    public final void A(com.google.android.exoplayer2.trackselection.c[] cVarArr, i0[] i0VarArr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < cVarArr.length; i++) {
            com.google.android.exoplayer2.trackselection.c cVar = cVarArr[i];
            if (cVar != null) {
                i0 i0Var = i0VarArr[i];
                if (i0Var == null) {
                    zArr[i] = true;
                    a aVar = this.j[iArr[i]];
                    int i2 = aVar.c;
                    if (i2 == 0) {
                        i0VarArr[i] = k(aVar, cVar, j);
                    } else if (i2 == 2) {
                        i0VarArr[i] = new l4.e(this.u.get(aVar.d), cVar.getTrackGroup().a(0), this.s.d);
                    }
                } else if (i0Var instanceof g) {
                    ((com.google.android.exoplayer2.source.dash.a) ((g) i0Var).o()).b(cVar);
                }
            }
        }
        for (int i3 = 0; i3 < cVarArr.length; i3++) {
            if (i0VarArr[i3] == null && cVarArr[i3] != null) {
                a aVar2 = this.j[iArr[i3]];
                if (aVar2.c == 1) {
                    int iR = r(i3, iArr);
                    if (iR == -1) {
                        i0VarArr[i3] = new k();
                    } else {
                        i0VarArr[i3] = ((g) i0VarArr[iR]).C(j, aVar2.b);
                    }
                }
            }
        }
    }

    public synchronized void b(g<com.google.android.exoplayer2.source.dash.a> gVar) {
        d.c cVarRemove = this.m.remove(gVar);
        if (cVarRemove != null) {
            cVarRemove.l();
        }
    }

    public final int[] s(com.google.android.exoplayer2.trackselection.c[] cVarArr) {
        int[] iArr = new int[cVarArr.length];
        for (int i = 0; i < cVarArr.length; i++) {
            com.google.android.exoplayer2.trackselection.c cVar = cVarArr[i];
            if (cVar != null) {
                iArr[i] = this.i.b(cVar.getTrackGroup());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    public final void y(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, i0[] i0VarArr) {
        for (int i = 0; i < cVarArr.length; i++) {
            if (cVarArr[i] == null || !zArr[i]) {
                i0 i0Var = i0VarArr[i];
                if (i0Var instanceof g) {
                    ((g) i0Var).A(this);
                } else if (i0Var instanceof g.a) {
                    ((g.a) i0Var).c();
                }
                i0VarArr[i] = null;
            }
        }
    }

    public final void z(com.google.android.exoplayer2.trackselection.c[] cVarArr, i0[] i0VarArr, int[] iArr) {
        boolean z;
        for (int i = 0; i < cVarArr.length; i++) {
            i0 i0Var = i0VarArr[i];
            if ((i0Var instanceof k) || (i0Var instanceof g.a)) {
                int iR = r(i, iArr);
                if (iR == -1) {
                    z = i0VarArr[i] instanceof k;
                } else {
                    i0 i0Var2 = i0VarArr[i];
                    z = (i0Var2 instanceof g.a) && ((g.a) i0Var2).a == i0VarArr[iR];
                }
                if (!z) {
                    i0 i0Var3 = i0VarArr[i];
                    if (i0Var3 instanceof g.a) {
                        ((g.a) i0Var3).c();
                    }
                    i0VarArr[i] = null;
                }
            }
        }
    }

    public static Format h(int i, String str, int i2) {
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(":cea608");
        if (i2 != -1) {
            str2 = ":" + i2;
        } else {
            str2 = "";
        }
        sb.append(str2);
        return Format.y(sb.toString(), "application/cea-608", null, -1, 0, str, i2, null, Long.MAX_VALUE, null);
    }

    public static m4.d m(List<m4.d> list) {
        return n(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    @Nullable
    public static m4.d o(List<m4.d> list) {
        return n(list, "http://dashif.org/guidelines/trickmode");
    }

    public static g<com.google.android.exoplayer2.source.dash.a>[] v(int i) {
        return new g[i];
    }

    public void B(m4.b bVar, int i) {
        this.s = bVar;
        this.t = i;
        this.l.p(bVar);
        g<com.google.android.exoplayer2.source.dash.a>[] gVarArr = this.p;
        if (gVarArr != null) {
            for (g<com.google.android.exoplayer2.source.dash.a> gVar : gVarArr) {
                ((com.google.android.exoplayer2.source.dash.a) gVar.o()).c(bVar, i);
            }
            this.o.c(this);
        }
        this.u = bVar.c(i).d;
        for (l4.e eVar : this.q) {
            for (e eVar2 : this.u) {
                if (eVar2.a().equals(eVar.a())) {
                    eVar.d(eVar2, bVar.d && i == bVar.d() - 1);
                    break;
                }
            }
        }
    }

    @Override // i4.q
    public long a(long j, s0 s0Var) {
        for (g<com.google.android.exoplayer2.source.dash.a> gVar : this.p) {
            if (gVar.a == 2) {
                return gVar.a(j, s0Var);
            }
        }
        return j;
    }

    @Override // i4.q
    public boolean continueLoading(long j) {
        return this.r.continueLoading(j);
    }

    @Override // i4.q
    public void discardBuffer(long j, boolean z) {
        for (g<com.google.android.exoplayer2.source.dash.a> gVar : this.p) {
            gVar.discardBuffer(j, z);
        }
    }

    @Override // i4.q
    public void f(q.a aVar, long j) {
        this.o = aVar;
        aVar.e(this);
    }

    @Override // i4.q
    public long getBufferedPositionUs() {
        return this.r.getBufferedPositionUs();
    }

    @Override // i4.q
    public long getNextLoadPositionUs() {
        return this.r.getNextLoadPositionUs();
    }

    @Override // i4.q
    public TrackGroupArray getTrackGroups() {
        return this.i;
    }

    @Override // i4.q
    public boolean isLoading() {
        return this.r.isLoading();
    }

    public final g<com.google.android.exoplayer2.source.dash.a> k(a aVar, com.google.android.exoplayer2.trackselection.c cVar, long j) {
        int i;
        TrackGroup trackGroupA;
        TrackGroup trackGroupA2;
        int i2;
        int i3 = aVar.f;
        boolean z = i3 != -1;
        d.c cVarK = null;
        if (z) {
            trackGroupA = this.i.a(i3);
            i = 1;
        } else {
            i = 0;
            trackGroupA = null;
        }
        int i5 = aVar.g;
        boolean z2 = i5 != -1;
        if (z2) {
            trackGroupA2 = this.i.a(i5);
            i += trackGroupA2.a;
        } else {
            trackGroupA2 = null;
        }
        Format[] formatArr = new Format[i];
        int[] iArr = new int[i];
        if (z) {
            formatArr[0] = trackGroupA.a(0);
            iArr[0] = 4;
            i2 = 1;
        } else {
            i2 = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (z2) {
            for (int i6 = 0; i6 < trackGroupA2.a; i6++) {
                Format formatA = trackGroupA2.a(i6);
                formatArr[i2] = formatA;
                iArr[i2] = 3;
                arrayList.add(formatA);
                i2++;
            }
        }
        if (this.s.d && z) {
            cVarK = this.l.k();
        }
        d.c cVar2 = cVarK;
        g<com.google.android.exoplayer2.source.dash.a> gVar = new g<>(aVar.b, iArr, formatArr, this.b.a(this.g, this.s, this.t, aVar.a, cVar, aVar.b, this.f, z, arrayList, cVar2, this.c), this, this.h, j, this.d, this.e, this.n);
        synchronized (this) {
            this.m.put(gVar, cVar2);
        }
        return gVar;
    }

    @Override // i4.q
    public void maybeThrowPrepareError() throws IOException {
        this.g.maybeThrowError();
    }

    public final int r(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.j[i2].e;
        for (int i5 = 0; i5 < iArr.length; i5++) {
            int i6 = iArr[i5];
            if (i6 == i3 && this.j[i6].c == 0) {
                return i5;
            }
        }
        return -1;
    }

    @Override // i4.q
    public long readDiscontinuity() {
        if (this.v) {
            return -9223372036854775807L;
        }
        this.n.L();
        this.v = true;
        return -9223372036854775807L;
    }

    @Override // i4.q
    public void reevaluateBuffer(long j) {
        this.r.reevaluateBuffer(j);
    }

    @Override // i4.q
    public long seekToUs(long j) {
        for (g<com.google.android.exoplayer2.source.dash.a> gVar : this.p) {
            gVar.B(j);
        }
        for (l4.e eVar : this.q) {
            eVar.c(j);
        }
        return j;
    }

    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public void c(g<com.google.android.exoplayer2.source.dash.a> gVar) {
        this.o.c(this);
    }

    public void x() {
        this.l.n();
        for (g<com.google.android.exoplayer2.source.dash.a> gVar : this.p) {
            gVar.A(this);
        }
        this.o = null;
        this.n.J();
    }

    public b(int i, m4.b bVar, int i2, com.google.android.exoplayer2.source.dash.a.InterfaceC0005a interfaceC0005a, @Nullable c5.q qVar, com.google.android.exoplayer2.drm.a<?> aVar, n nVar, b0.a aVar2, long j, o oVar, c5.b bVar2, i4.g gVar, d.b bVar3) {
        this.a = i;
        this.s = bVar;
        this.t = i2;
        this.b = interfaceC0005a;
        this.c = qVar;
        this.d = aVar;
        this.e = nVar;
        this.n = aVar2;
        this.f = j;
        this.g = oVar;
        this.h = bVar2;
        this.k = gVar;
        this.l = new d(bVar, bVar3, bVar2);
        this.r = gVar.a(this.p);
        f fVarC = bVar.c(i2);
        List<e> list = fVarC.d;
        this.u = list;
        Pair<TrackGroupArray, a[]> pairL = l(aVar, fVarC.c, list);
        this.i = (TrackGroupArray) pairL.first;
        this.j = (a[]) pairL.second;
        aVar2.I();
    }

    public static Pair<TrackGroupArray, a[]> l(com.google.android.exoplayer2.drm.a<?> aVar, List<m4.a> list, List<e> list2) {
        int[][] iArrQ = q(list);
        int length = iArrQ.length;
        boolean[] zArr = new boolean[length];
        Format[][] formatArr = new Format[length][];
        int iU = u(length, list, iArrQ, zArr, formatArr) + length + list2.size();
        TrackGroup[] trackGroupArr = new TrackGroup[iU];
        a[] aVarArr = new a[iU];
        i(list2, trackGroupArr, aVarArr, j(aVar, list, iArrQ, length, zArr, formatArr, trackGroupArr, aVarArr));
        return Pair.create(new TrackGroupArray(trackGroupArr), aVarArr);
    }

    public static int[][] q(List<m4.a> list) {
        int iMin;
        m4.d dVarM;
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i = 0; i < size; i++) {
            sparseIntArray.put(list.get(i).a, i);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i));
            arrayList.add(arrayList2);
            sparseArray.put(i, arrayList2);
        }
        for (int i2 = 0; i2 < size; i2++) {
            m4.a aVar = list.get(i2);
            m4.d dVarO = o(aVar.e);
            if (dVarO == null) {
                dVarO = o(aVar.f);
            }
            if (dVarO == null || (iMin = sparseIntArray.get(Integer.parseInt(dVarO.b), -1)) == -1) {
                iMin = i2;
            }
            if (iMin == i2 && (dVarM = m(aVar.f)) != null) {
                for (String str : h0.u0(dVarM.b, ",")) {
                    int i3 = sparseIntArray.get(Integer.parseInt(str), -1);
                    if (i3 != -1) {
                        iMin = Math.min(iMin, i3);
                    }
                }
            }
            if (iMin != i2) {
                List list2 = (List) sparseArray.get(i2);
                List list3 = (List) sparseArray.get(iMin);
                list3.addAll(list2);
                sparseArray.put(i2, list3);
                arrayList.remove(list2);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2][];
        for (int i5 = 0; i5 < size2; i5++) {
            int[] iArrZ0 = h0.z0((List) arrayList.get(i5));
            iArr[i5] = iArrZ0;
            Arrays.sort(iArrZ0);
        }
        return iArr;
    }

    @Override // i4.q
    public long d(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, i0[] i0VarArr, boolean[] zArr2, long j) {
        int[] iArrS = s(cVarArr);
        y(cVarArr, zArr, i0VarArr);
        z(cVarArr, i0VarArr, iArrS);
        A(cVarArr, i0VarArr, zArr2, j, iArrS);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (i0 i0Var : i0VarArr) {
            if (i0Var instanceof g) {
                arrayList.add((g) i0Var);
            } else if (i0Var instanceof l4.e) {
                arrayList2.add((l4.e) i0Var);
            }
        }
        g<com.google.android.exoplayer2.source.dash.a>[] gVarArrV = v(arrayList.size());
        this.p = gVarArrV;
        arrayList.toArray(gVarArrV);
        l4.e[] eVarArr = new l4.e[arrayList2.size()];
        this.q = eVarArr;
        arrayList2.toArray(eVarArr);
        this.r = this.k.a(this.p);
        return j;
    }
}
