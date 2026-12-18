package com.google.android.exoplayer2.source.smoothstreaming;

import androidx.annotation.Nullable;
import c5.n;
import c5.o;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import i4.b0;
import i4.i0;
import i4.j0;
import i4.q;
import j3.s0;
import java.io.IOException;
import java.util.ArrayList;
import k4.g;

/* JADX INFO: compiled from: SsMediaPeriod.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class c implements q, j0.a<g<b>> {
    public final b.a a;

    @Nullable
    public final c5.q b;
    public final o c;
    public final com.google.android.exoplayer2.drm.a<?> d;
    public final n e;
    public final b0.a f;
    public final c5.b g;
    public final TrackGroupArray h;
    public final i4.g i;

    @Nullable
    public q.a j;
    public com.google.android.exoplayer2.source.smoothstreaming.manifest.a k;
    public g<b>[] l;
    public j0 m;
    public boolean n;

    public final g<b> b(com.google.android.exoplayer2.trackselection.c cVar, long j) {
        int iB = this.h.b(cVar.getTrackGroup());
        return new g<>(this.k.f[iB].a, null, null, this.a.a(this.c, this.k, iB, cVar, this.b), this, this.g, j, this.d, this.e, this.f);
    }

    public static TrackGroupArray g(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, com.google.android.exoplayer2.drm.a<?> aVar2) {
        TrackGroup[] trackGroupArr = new TrackGroup[aVar.f.length];
        int i = 0;
        while (true) {
            com.google.android.exoplayer2.source.smoothstreaming.manifest.a.b[] bVarArr = aVar.f;
            if (i >= bVarArr.length) {
                return new TrackGroupArray(trackGroupArr);
            }
            Format[] formatArr = bVarArr[i].j;
            Format[] formatArr2 = new Format[formatArr.length];
            for (int i2 = 0; i2 < formatArr.length; i2++) {
                Format formatE = formatArr[i2];
                DrmInitData drmInitData = formatE.l;
                if (drmInitData != null) {
                    formatE = formatE.e(aVar2.c(drmInitData));
                }
                formatArr2[i2] = formatE;
            }
            trackGroupArr[i] = new TrackGroup(formatArr2);
            i++;
        }
    }

    public static g<b>[] h(int i) {
        return new g[i];
    }

    public long a(long j, s0 s0Var) {
        for (g<b> gVar : this.l) {
            if (gVar.a == 2) {
                return gVar.a(j, s0Var);
            }
        }
        return j;
    }

    @Override // i4.j0
    public boolean continueLoading(long j) {
        return this.m.continueLoading(j);
    }

    public long d(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, i0[] i0VarArr, boolean[] zArr2, long j) {
        com.google.android.exoplayer2.trackselection.c cVar;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < cVarArr.length; i++) {
            i0 i0Var = i0VarArr[i];
            if (i0Var != null) {
                g gVar = (g) i0Var;
                if (cVarArr[i] == null || !zArr[i]) {
                    gVar.z();
                    i0VarArr[i] = null;
                } else {
                    ((b) gVar.o()).b(cVarArr[i]);
                    arrayList.add(gVar);
                }
            }
            if (i0VarArr[i] == null && (cVar = cVarArr[i]) != null) {
                g<b> gVarB = b(cVar, j);
                arrayList.add(gVarB);
                i0VarArr[i] = gVarB;
                zArr2[i] = true;
            }
        }
        g<b>[] gVarArrH = h(arrayList.size());
        this.l = gVarArrH;
        arrayList.toArray(gVarArrH);
        this.m = this.i.a(this.l);
        return j;
    }

    public void discardBuffer(long j, boolean z) {
        for (g<b> gVar : this.l) {
            gVar.discardBuffer(j, z);
        }
    }

    public void f(q.a aVar, long j) {
        this.j = aVar;
        aVar.e(this);
    }

    @Override // i4.j0
    public long getBufferedPositionUs() {
        return this.m.getBufferedPositionUs();
    }

    @Override // i4.j0
    public long getNextLoadPositionUs() {
        return this.m.getNextLoadPositionUs();
    }

    public TrackGroupArray getTrackGroups() {
        return this.h;
    }

    @Override // i4.j0.a
    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public void c(g<b> gVar) {
        this.j.c(this);
    }

    @Override // i4.j0
    public boolean isLoading() {
        return this.m.isLoading();
    }

    public void j() {
        for (g<b> gVar : this.l) {
            gVar.z();
        }
        this.j = null;
        this.f.J();
    }

    public void k(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar) {
        this.k = aVar;
        for (g<b> gVar : this.l) {
            ((b) gVar.o()).e(aVar);
        }
        this.j.c(this);
    }

    public void maybeThrowPrepareError() throws IOException {
        this.c.maybeThrowError();
    }

    public long readDiscontinuity() {
        if (this.n) {
            return -9223372036854775807L;
        }
        this.f.L();
        this.n = true;
        return -9223372036854775807L;
    }

    @Override // i4.j0
    public void reevaluateBuffer(long j) {
        this.m.reevaluateBuffer(j);
    }

    public long seekToUs(long j) {
        for (g<b> gVar : this.l) {
            gVar.B(j);
        }
        return j;
    }

    public c(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, b.a aVar2, @Nullable c5.q qVar, i4.g gVar, com.google.android.exoplayer2.drm.a<?> aVar3, n nVar, b0.a aVar4, o oVar, c5.b bVar) {
        this.k = aVar;
        this.a = aVar2;
        this.b = qVar;
        this.c = oVar;
        this.d = aVar3;
        this.e = nVar;
        this.f = aVar4;
        this.g = bVar;
        this.i = gVar;
        this.h = g(aVar, aVar3);
        g<b>[] gVarArrH = h(0);
        this.l = gVarArrH;
        this.m = gVar.a(gVarArrH);
        aVar4.I();
    }
}
