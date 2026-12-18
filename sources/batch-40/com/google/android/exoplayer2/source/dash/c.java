package com.google.android.exoplayer2.source.dash;

import android.os.SystemClock;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import c5.f;
import c5.o;
import c5.q;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import e5.h0;
import e5.n;
import j3.j;
import j3.s0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import k4.e;
import k4.k;
import k4.l;
import k4.m;
import m4.h;
import m4.i;
import o3.g;
import o3.s;
import o3.u;

/* JADX INFO: compiled from: DefaultDashChunkSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c implements com.google.android.exoplayer2.source.dash.a {
    public final o a;
    public final int[] b;
    public final int c;
    public final f d;
    public final long e;
    public final int f;

    @Nullable
    public final d.c g;
    public final b[] h;
    public com.google.android.exoplayer2.trackselection.c i;
    public m4.b j;
    public int k;
    public IOException l;
    public boolean m;
    public long n;

    /* JADX INFO: compiled from: DefaultDashChunkSource.java */
    public static final class a implements com.google.android.exoplayer2.source.dash.a.InterfaceC0005a {
        public final f.a a;
        public final int b;

        public a(f.a aVar) {
            this(aVar, 1);
        }

        public a(f.a aVar, int i) {
            this.a = aVar;
            this.b = i;
        }

        @Override // com.google.android.exoplayer2.source.dash.a.InterfaceC0005a
        public com.google.android.exoplayer2.source.dash.a a(o oVar, m4.b bVar, int i, int[] iArr, com.google.android.exoplayer2.trackselection.c cVar, int i2, long j, boolean z, List<Format> list, @Nullable d.c cVar2, @Nullable q qVar) {
            f fVarCreateDataSource = this.a.createDataSource();
            if (qVar != null) {
                fVarCreateDataSource.a(qVar);
            }
            return new c(oVar, bVar, i, iArr, cVar, i2, fVarCreateDataSource, j, this.b, z, list, cVar2);
        }
    }

    /* JADX INFO: compiled from: DefaultDashChunkSource.java */
    public static final class b {

        @Nullable
        public final e a;
        public final i b;

        @Nullable
        public final l4.c c;
        public final long d;
        public final long e;

        public b(long j, int i, i iVar, boolean z, List<Format> list, @Nullable u uVar) {
            this(j, iVar, d(i, iVar, z, list, uVar), 0L, iVar.b());
        }

        @Nullable
        public static e d(int i, i iVar, boolean z, List<Format> list, @Nullable u uVar) {
            g fVar;
            String str = iVar.b.h;
            if (m(str)) {
                return null;
            }
            if ("application/x-rawcc".equals(str)) {
                fVar = new w3.a(iVar.b);
            } else if (n(str)) {
                fVar = new s3.e(1);
            } else {
                fVar = new u3.f(z ? 4 : 0, null, null, list, uVar);
            }
            return new e(fVar, i, iVar.b);
        }

        public static boolean n(String str) {
            return str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm");
        }

        @CheckResult
        public b b(long j, i iVar) throws BehindLiveWindowException {
            long segmentNum;
            l4.c cVarB = this.b.b();
            l4.c cVarB2 = iVar.b();
            if (cVarB == null) {
                return new b(j, iVar, this.a, this.e, cVarB);
            }
            if (!cVarB.isExplicit()) {
                return new b(j, iVar, this.a, this.e, cVarB2);
            }
            int segmentCount = cVarB.getSegmentCount(j);
            if (segmentCount == 0) {
                return new b(j, iVar, this.a, this.e, cVarB2);
            }
            long firstSegmentNum = cVarB.getFirstSegmentNum();
            long timeUs = cVarB.getTimeUs(firstSegmentNum);
            long j2 = (((long) segmentCount) + firstSegmentNum) - 1;
            long timeUs2 = cVarB.getTimeUs(j2) + cVarB.getDurationUs(j2, j);
            long firstSegmentNum2 = cVarB2.getFirstSegmentNum();
            long timeUs3 = cVarB2.getTimeUs(firstSegmentNum2);
            long j3 = this.e;
            if (timeUs2 == timeUs3) {
                segmentNum = j3 + ((j2 + 1) - firstSegmentNum2);
            } else {
                if (timeUs2 < timeUs3) {
                    throw new BehindLiveWindowException();
                }
                segmentNum = timeUs3 < timeUs ? j3 - (cVarB2.getSegmentNum(timeUs, j) - firstSegmentNum) : (cVarB.getSegmentNum(timeUs3, j) - firstSegmentNum2) + j3;
            }
            return new b(j, iVar, this.a, segmentNum, cVarB2);
        }

        @CheckResult
        public b c(l4.c cVar) {
            return new b(this.d, this.b, this.a, this.e, cVar);
        }

        public long f() {
            return this.c.getFirstSegmentNum() + this.e;
        }

        public int h() {
            return this.c.getSegmentCount(this.d);
        }

        public long j(long j) {
            return this.c.getSegmentNum(j, this.d) + this.e;
        }

        public long k(long j) {
            return this.c.getTimeUs(j - this.e);
        }

        public h l(long j) {
            return this.c.getSegmentUrl(j - this.e);
        }

        public static boolean m(String str) {
            if (!n.m(str) && !"application/ttml+xml".equals(str)) {
                return false;
            }
            return true;
        }

        public long e(m4.b bVar, int i, long j) {
            if (h() == -1 && bVar.f != -9223372036854775807L) {
                return Math.max(f(), j(((j - j.a(bVar.a)) - j.a(bVar.c(i).b)) - j.a(bVar.f)));
            }
            return f();
        }

        public long g(m4.b bVar, int i, long j) {
            long jF;
            int iH = h();
            if (iH == -1) {
                jF = j((j - j.a(bVar.a)) - j.a(bVar.c(i).b));
            } else {
                jF = f() + ((long) iH);
            }
            return jF - 1;
        }

        public long i(long j) {
            return k(j) + this.c.getDurationUs(j - this.e, this.d);
        }

        public b(long j, i iVar, @Nullable e eVar, long j2, @Nullable l4.c cVar) {
            this.d = j;
            this.b = iVar;
            this.e = j2;
            this.a = eVar;
            this.c = cVar;
        }
    }

    public boolean f(k4.d dVar, boolean z, Exception exc, long j) {
        b bVar;
        int iH;
        if (!z) {
            return false;
        }
        d.c cVar = this.g;
        if (cVar != null && cVar.g(dVar)) {
            return true;
        }
        if (!this.j.d && (dVar instanceof l) && (exc instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) exc).responseCode == 404 && (iH = (bVar = this.h[this.i.b(dVar.c)]).h()) != -1 && iH != 0) {
            if (((l) dVar).e() > (bVar.f() + ((long) iH)) - 1) {
                this.m = true;
                return true;
            }
        }
        if (j == -9223372036854775807L) {
            return false;
        }
        com.google.android.exoplayer2.trackselection.c cVar2 = this.i;
        return cVar2.blacklist(cVar2.b(dVar.c), j);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.dash.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultDashChunkSource.java */
    public static final class C0006c extends k4.b {
        public final b e;

        public C0006c(b bVar, long j, long j2) {
            super(j, j2);
            this.e = bVar;
        }
    }

    public c(o oVar, m4.b bVar, int i, int[] iArr, com.google.android.exoplayer2.trackselection.c cVar, int i2, f fVar, long j, int i3, boolean z, List<Format> list, @Nullable d.c cVar2) {
        this.a = oVar;
        this.j = bVar;
        this.b = iArr;
        this.i = cVar;
        this.c = i2;
        this.d = fVar;
        this.k = i;
        this.e = j;
        this.f = i3;
        this.g = cVar2;
        long jF = bVar.f(i);
        this.n = -9223372036854775807L;
        ArrayList<i> arrayListI = i();
        this.h = new b[cVar.length()];
        for (int i5 = 0; i5 < this.h.length; i5++) {
            this.h[i5] = new b(jF, i2, arrayListI.get(cVar.getIndexInTrackGroup(i5)), z, list, cVar2);
        }
    }

    public long a(long j, s0 s0Var) {
        for (b bVar : this.h) {
            if (bVar.c != null) {
                long j2 = bVar.j(j);
                long jK = bVar.k(j2);
                return h0.q0(j, s0Var, jK, (jK >= j || j2 >= ((long) (bVar.h() + (-1)))) ? jK : bVar.k(j2 + 1));
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.dash.a
    public void b(com.google.android.exoplayer2.trackselection.c cVar) {
        this.i = cVar;
    }

    @Override // com.google.android.exoplayer2.source.dash.a
    public void c(m4.b bVar, int i) {
        try {
            this.j = bVar;
            this.k = i;
            long jF = bVar.f(i);
            ArrayList<i> arrayListI = i();
            for (int i2 = 0; i2 < this.h.length; i2++) {
                i iVar = arrayListI.get(this.i.getIndexInTrackGroup(i2));
                b[] bVarArr = this.h;
                bVarArr[i2] = bVarArr[i2].b(jF, iVar);
            }
        } catch (BehindLiveWindowException e) {
            this.l = e;
        }
    }

    public void d(k4.d dVar) {
        s sVarB;
        if (dVar instanceof k) {
            int iB = this.i.b(((k4.d) ((k) dVar)).c);
            b bVar = this.h[iB];
            if (bVar.c == null && (sVarB = bVar.a.b()) != null) {
                this.h[iB] = bVar.c(new l4.d((o3.b) sVarB, bVar.b.d));
            }
        }
        d.c cVar = this.g;
        if (cVar != null) {
            cVar.h(dVar);
        }
    }

    public void g(long j, long j2, List<? extends l> list, k4.f fVar) {
        int i;
        int i2;
        m[] mVarArr;
        boolean z;
        long j3;
        if (this.l != null) {
            return;
        }
        long j4 = j2 - j;
        long jM = m(j);
        long jA = j.a(this.j.a) + j.a(this.j.c(this.k).b) + j2;
        d.c cVar = this.g;
        if (cVar == null || !cVar.f(jA)) {
            long jH = h();
            boolean z2 = true;
            l lVar = list.isEmpty() ? null : list.get(list.size() - 1);
            int length = this.i.length();
            m[] mVarArr2 = new m[length];
            int i3 = 0;
            while (i3 < length) {
                b bVar = this.h[i3];
                if (bVar.c == null) {
                    mVarArr2[i3] = m.a;
                    i = i3;
                    i2 = length;
                    mVarArr = mVarArr2;
                    z = z2;
                    j3 = jH;
                } else {
                    long jE = bVar.e(this.j, this.k, jH);
                    long jG = bVar.g(this.j, this.k, jH);
                    i = i3;
                    i2 = length;
                    mVarArr = mVarArr2;
                    z = true;
                    j3 = jH;
                    long j5 = j(bVar, lVar, j2, jE, jG);
                    if (j5 < jE) {
                        mVarArr[i] = m.a;
                    } else {
                        mVarArr[i] = new C0006c(bVar, j5, jG);
                    }
                }
                i3 = i + 1;
                z2 = z;
                length = i2;
                mVarArr2 = mVarArr;
                jH = j3;
            }
            boolean z3 = z2;
            long j6 = jH;
            this.i.a(j, j4, jM, list, mVarArr2);
            b bVar2 = this.h[this.i.getSelectedIndex()];
            e eVar = bVar2.a;
            if (eVar != null) {
                i iVar = bVar2.b;
                h hVarD = eVar.a() == null ? iVar.d() : null;
                h hVarC = bVar2.c == null ? iVar.c() : null;
                if (hVarD != null || hVarC != null) {
                    fVar.a = k(bVar2, this.d, this.i.getSelectedFormat(), this.i.getSelectionReason(), this.i.getSelectionData(), hVarD, hVarC);
                    return;
                }
            }
            long j7 = bVar2.d;
            boolean z4 = j7 != -9223372036854775807L ? z3 : false;
            if (bVar2.h() == 0) {
                fVar.b = z4;
                return;
            }
            long jE2 = bVar2.e(this.j, this.k, j6);
            long jG2 = bVar2.g(this.j, this.k, j6);
            n(bVar2, jG2);
            boolean z5 = z4;
            long j8 = j(bVar2, lVar, j2, jE2, jG2);
            if (j8 < jE2) {
                this.l = new BehindLiveWindowException();
                return;
            }
            if (j8 > jG2 || (this.m && j8 >= jG2)) {
                fVar.b = z5;
                return;
            }
            if (z5 && bVar2.k(j8) >= j7) {
                fVar.b = true;
                return;
            }
            int iMin = (int) Math.min(this.f, (jG2 - j8) + 1);
            if (j7 != -9223372036854775807L) {
                while (iMin > 1 && bVar2.k((((long) iMin) + j8) - 1) >= j7) {
                    iMin--;
                }
            }
            fVar.a = l(bVar2, this.d, this.c, this.i.getSelectedFormat(), this.i.getSelectionReason(), this.i.getSelectionData(), j8, iMin, list.isEmpty() ? j2 : -9223372036854775807L);
        }
    }

    public int getPreferredQueueSize(long j, List<? extends l> list) {
        return (this.l != null || this.i.length() < 2) ? list.size() : this.i.evaluateQueueSize(j, list);
    }

    public final long h() {
        return (this.e != 0 ? SystemClock.elapsedRealtime() + this.e : System.currentTimeMillis()) * 1000;
    }

    public final ArrayList<i> i() {
        List list = this.j.c(this.k).c;
        ArrayList<i> arrayList = new ArrayList<>();
        for (int i : this.b) {
            arrayList.addAll(((m4.a) list.get(i)).c);
        }
        return arrayList;
    }

    public final long j(b bVar, @Nullable l lVar, long j, long j2, long j3) {
        return lVar != null ? lVar.e() : h0.r(bVar.j(j), j2, j3);
    }

    public k4.d k(b bVar, f fVar, Format format, int i, Object obj, h hVar, h hVar2) {
        String str = bVar.b.c;
        if (hVar == null || (hVar2 = hVar.a(hVar2, str)) != null) {
            hVar = hVar2;
        }
        return new k(fVar, new c5.h(hVar.b(str), hVar.a, hVar.b, bVar.b.a()), format, i, obj, bVar.a);
    }

    public k4.d l(b bVar, f fVar, int i, Format format, int i2, Object obj, long j, int i3, long j2) {
        i iVar = bVar.b;
        long jK = bVar.k(j);
        h hVarL = bVar.l(j);
        String str = iVar.c;
        if (bVar.a == null) {
            return new k4.n(fVar, new c5.h(hVarL.b(str), hVarL.a, hVarL.b, iVar.a()), format, i2, obj, jK, bVar.i(j), j, i, format);
        }
        int i5 = 1;
        int i6 = 1;
        while (i5 < i3) {
            h hVarA = hVarL.a(bVar.l(((long) i5) + j), str);
            if (hVarA == null) {
                break;
            }
            i6++;
            i5++;
            hVarL = hVarA;
        }
        long jI = bVar.i((((long) i6) + j) - 1);
        long j3 = bVar.d;
        return new k4.i(fVar, new c5.h(hVarL.b(str), hVarL.a, hVarL.b, iVar.a()), format, i2, obj, jK, jI, j2, (j3 == -9223372036854775807L || j3 > jI) ? -9223372036854775807L : j3, j, i6, -iVar.d, bVar.a);
    }

    public final long m(long j) {
        if (this.j.d && this.n != -9223372036854775807L) {
            return this.n - j;
        }
        return -9223372036854775807L;
    }

    public void maybeThrowError() throws IOException {
        IOException iOException = this.l;
        if (iOException != null) {
            throw iOException;
        }
        this.a.maybeThrowError();
    }

    public final void n(b bVar, long j) {
        this.n = this.j.d ? bVar.i(j) : -9223372036854775807L;
    }
}
