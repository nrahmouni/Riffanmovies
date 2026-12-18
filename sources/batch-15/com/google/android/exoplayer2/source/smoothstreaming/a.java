package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import androidx.annotation.Nullable;
import c5.f;
import c5.h;
import c5.o;
import c5.q;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import e5.h0;
import j3.s0;
import java.io.IOException;
import java.util.List;
import k4.d;
import k4.e;
import k4.i;
import u3.l;
import u3.m;

/* JADX INFO: compiled from: DefaultSsChunkSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a implements com.google.android.exoplayer2.source.smoothstreaming.b {
    public final o a;
    public final int b;
    public final e[] c;
    public final f d;
    public com.google.android.exoplayer2.trackselection.c e;
    public com.google.android.exoplayer2.source.smoothstreaming.manifest.a f;
    public int g;
    public IOException h;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.smoothstreaming.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultSsChunkSource.java */
    public static final class C0020a implements com.google.android.exoplayer2.source.smoothstreaming.b.a {
        public final f.a a;

        @Override // com.google.android.exoplayer2.source.smoothstreaming.b.a
        public com.google.android.exoplayer2.source.smoothstreaming.b a(o oVar, com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, int i, com.google.android.exoplayer2.trackselection.c cVar, @Nullable q qVar) {
            f fVarCreateDataSource = this.a.createDataSource();
            if (qVar != null) {
                fVarCreateDataSource.a(qVar);
            }
            return new a(oVar, aVar, i, cVar, fVarCreateDataSource);
        }

        public C0020a(f.a aVar) {
            this.a = aVar;
        }
    }

    /* JADX INFO: compiled from: DefaultSsChunkSource.java */
    public static final class b extends k4.b {
        public final com.google.android.exoplayer2.source.smoothstreaming.manifest.a.b e;
        public final int f;

        public b(com.google.android.exoplayer2.source.smoothstreaming.manifest.a.b bVar, int i, int i2) {
            super(i2, bVar.k - 1);
            this.e = bVar;
            this.f = i;
        }
    }

    public void d(d dVar) {
    }

    public a(o oVar, com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, int i, com.google.android.exoplayer2.trackselection.c cVar, f fVar) {
        this.a = oVar;
        this.f = aVar;
        this.b = i;
        this.e = cVar;
        this.d = fVar;
        com.google.android.exoplayer2.source.smoothstreaming.manifest.a.b bVar = aVar.f[i];
        this.c = new e[cVar.length()];
        int i2 = 0;
        while (i2 < this.c.length) {
            int indexInTrackGroup = cVar.getIndexInTrackGroup(i2);
            Format format = bVar.j[indexInTrackGroup];
            m[] mVarArr = format.l != null ? aVar.e.c : null;
            int i3 = bVar.a;
            int i5 = i2;
            this.c[i5] = new e(new u3.f(3, null, new l(indexInTrackGroup, i3, bVar.c, -9223372036854775807L, aVar.g, format, 0, mVarArr, i3 == 2 ? 4 : 0, null, null)), bVar.a, format);
            i2 = i5 + 1;
        }
    }

    public static k4.l h(Format format, f fVar, Uri uri, String str, int i, long j, long j2, long j3, int i2, Object obj, e eVar) {
        return new i(fVar, new h(uri, 0L, -1L, str), format, i2, obj, j, j2, j3, -9223372036854775807L, i, 1, j, eVar);
    }

    public long a(long j, s0 s0Var) {
        com.google.android.exoplayer2.source.smoothstreaming.manifest.a.b bVar = this.f.f[this.b];
        int iD = bVar.d(j);
        long jE = bVar.e(iD);
        return h0.q0(j, s0Var, jE, (jE >= j || iD >= bVar.k + (-1)) ? jE : bVar.e(iD + 1));
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.b
    public void b(com.google.android.exoplayer2.trackselection.c cVar) {
        this.e = cVar;
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.b
    public void e(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar) {
        com.google.android.exoplayer2.source.smoothstreaming.manifest.a.b[] bVarArr = this.f.f;
        int i = this.b;
        com.google.android.exoplayer2.source.smoothstreaming.manifest.a.b bVar = bVarArr[i];
        int i2 = bVar.k;
        com.google.android.exoplayer2.source.smoothstreaming.manifest.a.b bVar2 = aVar.f[i];
        if (i2 == 0 || bVar2.k == 0) {
            this.g += i2;
        } else {
            int i3 = i2 - 1;
            long jE = bVar.e(i3) + bVar.c(i3);
            long jE2 = bVar2.e(0);
            if (jE <= jE2) {
                this.g += i2;
            } else {
                this.g += bVar.d(jE2);
            }
        }
        this.f = aVar;
    }

    public boolean f(d dVar, boolean z, Exception exc, long j) {
        if (z && j != -9223372036854775807L) {
            com.google.android.exoplayer2.trackselection.c cVar = this.e;
            if (cVar.blacklist(cVar.b(dVar.c), j)) {
                return true;
            }
        }
        return false;
    }

    public final void g(long j, long j2, List<? extends k4.l> list, k4.f fVar) {
        int iE;
        long j3 = j2;
        if (this.h != null) {
            return;
        }
        com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar = this.f;
        com.google.android.exoplayer2.source.smoothstreaming.manifest.a.b bVar = aVar.f[this.b];
        if (bVar.k == 0) {
            fVar.b = !aVar.d;
            return;
        }
        if (list.isEmpty()) {
            iE = bVar.d(j3);
        } else {
            iE = (int) (list.get(list.size() - 1).e() - ((long) this.g));
            if (iE < 0) {
                this.h = new BehindLiveWindowException();
                return;
            }
        }
        if (iE >= bVar.k) {
            fVar.b = !this.f.d;
            return;
        }
        long j4 = j3 - j;
        long jI = i(j);
        int length = this.e.length();
        k4.m[] mVarArr = new k4.m[length];
        for (int i = 0; i < length; i++) {
            mVarArr[i] = new b(bVar, this.e.getIndexInTrackGroup(i), iE);
        }
        this.e.a(j, j4, jI, list, mVarArr);
        long jE = bVar.e(iE);
        long jC = jE + bVar.c(iE);
        if (!list.isEmpty()) {
            j3 = -9223372036854775807L;
        }
        long j5 = j3;
        int i2 = iE + this.g;
        int selectedIndex = this.e.getSelectedIndex();
        fVar.a = h(this.e.getSelectedFormat(), this.d, bVar.a(this.e.getIndexInTrackGroup(selectedIndex), iE), null, i2, jE, jC, j5, this.e.getSelectionReason(), this.e.getSelectionData(), this.c[selectedIndex]);
    }

    public int getPreferredQueueSize(long j, List<? extends k4.l> list) {
        return (this.h != null || this.e.length() < 2) ? list.size() : this.e.evaluateQueueSize(j, list);
    }

    public final long i(long j) {
        com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar = this.f;
        if (!aVar.d) {
            return -9223372036854775807L;
        }
        com.google.android.exoplayer2.source.smoothstreaming.manifest.a.b bVar = aVar.f[this.b];
        int i = bVar.k - 1;
        return (bVar.e(i) + bVar.c(i)) - j;
    }

    public void maybeThrowError() throws IOException {
        IOException iOException = this.h;
        if (iOException != null) {
            throw iOException;
        }
        this.a.maybeThrowError();
    }
}
