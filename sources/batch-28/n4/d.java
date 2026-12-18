package n4;

import android.net.Uri;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import c5.q;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import e5.f0;
import e5.h0;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: HlsChunkSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class d {
    public final f a;
    public final c5.f b;
    public final c5.f c;
    public final o d;
    public final Uri[] e;
    public final Format[] f;
    public final HlsPlaylistTracker g;
    public final TrackGroup h;

    @Nullable
    public final List<Format> i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f15k;

    @Nullable
    public IOException m;

    @Nullable
    public Uri n;
    public boolean o;
    public com.google.android.exoplayer2.trackselection.c p;
    public boolean r;
    public final FullSegmentEncryptionKeyCache j = new FullSegmentEncryptionKeyCache(4);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte[] f16l = h0.f;
    public long q = -9223372036854775807L;

    /* JADX INFO: compiled from: HlsChunkSource.java */
    public static final class a extends k4.j {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public byte[] f17k;

        public a(c5.f fVar, c5.h hVar, Format format, int i, @Nullable Object obj, byte[] bArr) {
            super(fVar, hVar, 3, format, i, obj, bArr);
        }

        @Nullable
        public byte[] h() {
            return this.f17k;
        }

        public void e(byte[] bArr, int i) {
            this.f17k = Arrays.copyOf(bArr, i);
        }
    }

    /* JADX INFO: compiled from: HlsChunkSource.java */
    public static final class c extends k4.b {
        public final com.google.android.exoplayer2.source.hls.playlist.c e;
        public final long f;

        public c(com.google.android.exoplayer2.source.hls.playlist.c cVar, long j, int i) {
            super(i, cVar.o.size() - 1);
            this.e = cVar;
            this.f = j;
        }
    }

    /* JADX INFO: renamed from: n4.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HlsChunkSource.java */
    public static final class C0009d extends a5.a {
        public int g;

        @Nullable
        public Object getSelectionData() {
            return null;
        }

        public int getSelectionReason() {
            return 0;
        }

        public int getSelectedIndex() {
            return this.g;
        }

        public C0009d(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
            this.g = b(trackGroup.a(0));
        }

        public void a(long j, long j2, long j3, List<? extends k4.l> list, k4.m[] mVarArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (!c(this.g, jElapsedRealtime)) {
                return;
            }
            for (int i = ((a5.a) this).b - 1; i >= 0; i--) {
                if (!c(i, jElapsedRealtime)) {
                    this.g = i;
                    return;
                }
            }
            throw new IllegalStateException();
        }
    }

    @Nullable
    public final k4.d h(@Nullable Uri uri, int i) {
        if (uri == null) {
            return null;
        }
        byte[] bArrC = this.j.c(uri);
        if (bArrC != null) {
            this.j.b(uri, bArrC);
            return null;
        }
        return new a(this.c, new c5.h(uri, 0L, -1L, null, 1), this.f[i], this.p.getSelectionReason(), this.p.getSelectionData(), this.f16l);
    }

    public boolean k(Uri uri, long j) {
        int iIndexOf;
        int i = 0;
        while (true) {
            Uri[] uriArr = this.e;
            if (i >= uriArr.length) {
                i = -1;
                break;
            }
            if (uriArr[i].equals(uri)) {
                break;
            }
            i++;
        }
        if (i == -1 || (iIndexOf = this.p.indexOf(i)) == -1) {
            return true;
        }
        this.r = uri.equals(this.n) | this.r;
        return j == -9223372036854775807L || this.p.blacklist(iIndexOf, j);
    }

    public void l() {
        this.m = null;
    }

    /* JADX INFO: compiled from: HlsChunkSource.java */
    public static final class b {

        @Nullable
        public k4.d a;
        public boolean b;

        @Nullable
        public Uri c;

        public void a() {
            this.a = null;
            this.b = false;
            this.c = null;
        }

        public b() {
            a();
        }
    }

    @Nullable
    public static Uri c(com.google.android.exoplayer2.source.hls.playlist.c cVar, @Nullable com.google.android.exoplayer2.source.hls.playlist.c.a aVar) {
        String str;
        if (aVar == null || (str = aVar.h) == null) {
            return null;
        }
        return f0.d(cVar.a, str);
    }

    public k4.m[] a(@Nullable h hVar, long j) {
        int iB = hVar == null ? -1 : this.h.b(((k4.d) hVar).c);
        int length = this.p.length();
        k4.m[] mVarArr = new k4.m[length];
        for (int i = 0; i < length; i++) {
            int indexInTrackGroup = this.p.getIndexInTrackGroup(i);
            Uri uri = this.e[indexInTrackGroup];
            if (this.g.isSnapshotValid(uri)) {
                com.google.android.exoplayer2.source.hls.playlist.c playlistSnapshot = this.g.getPlaylistSnapshot(uri, false);
                e5.a.e(playlistSnapshot);
                long initialStartTimeUs = playlistSnapshot.f - this.g.getInitialStartTimeUs();
                long jB = b(hVar, indexInTrackGroup != iB, playlistSnapshot, initialStartTimeUs, j);
                long j2 = playlistSnapshot.i;
                if (jB < j2) {
                    mVarArr[i] = k4.m.a;
                } else {
                    mVarArr[i] = new c(playlistSnapshot, initialStartTimeUs, (int) (jB - j2));
                }
            } else {
                mVarArr[i] = k4.m.a;
            }
        }
        return mVarArr;
    }

    public final long b(@Nullable h hVar, boolean z, com.google.android.exoplayer2.source.hls.playlist.c cVar, long j, long j2) {
        long jF;
        long size;
        if (hVar != null && !z) {
            return hVar.e();
        }
        long j3 = cVar.p + j;
        if (hVar != null && !this.o) {
            j2 = ((k4.d) hVar).f;
        }
        if (cVar.l || j2 < j3) {
            jF = h0.f(cVar.o, Long.valueOf(j2 - j), true, !this.g.isLive() || hVar == null);
            size = cVar.i;
        } else {
            jF = cVar.i;
            size = cVar.o.size();
        }
        return jF + size;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0055 */
    public void d(long j, long j2, List<h> list, boolean z, b bVar) {
        long j3;
        long jMax;
        int i;
        Uri uri;
        com.google.android.exoplayer2.source.hls.playlist.c cVar;
        h hVar = list.isEmpty() ? null : list.get(list.size() - 1);
        int iB = hVar == null ? -1 : this.h.b(((k4.d) hVar).c);
        long jMax2 = j2 - j;
        long jM = m(j);
        if (hVar == null || this.o) {
            j3 = jMax2;
            jMax = jM;
        } else {
            long jB = hVar.b();
            jMax2 = Math.max(0L, jMax2 - jB);
            if (jM != -9223372036854775807L) {
                j3 = jMax2;
                jMax = Math.max(0L, jM - jB);
            } else {
                j3 = jMax2;
                jMax = jM;
            }
        }
        this.p.a(j, j3, jMax, list, a(hVar, j2));
        int selectedIndexInTrackGroup = this.p.getSelectedIndexInTrackGroup();
        boolean z2 = iB != selectedIndexInTrackGroup;
        Uri uri2 = this.e[selectedIndexInTrackGroup];
        if (!this.g.isSnapshotValid(uri2)) {
            bVar.c = uri2;
            this.r &= uri2.equals(this.n);
            this.n = uri2;
            return;
        }
        com.google.android.exoplayer2.source.hls.playlist.c playlistSnapshot = this.g.getPlaylistSnapshot(uri2, true);
        e5.a.e(playlistSnapshot);
        this.o = playlistSnapshot.c;
        p(playlistSnapshot);
        long initialStartTimeUs = playlistSnapshot.f - this.g.getInitialStartTimeUs();
        h hVar2 = hVar;
        long jB2 = b(hVar, z2, playlistSnapshot, initialStartTimeUs, j2);
        if (jB2 >= playlistSnapshot.i || hVar2 == null || !z2) {
            i = selectedIndexInTrackGroup;
            uri = uri2;
            cVar = playlistSnapshot;
        } else {
            Uri uri3 = this.e[iB];
            com.google.android.exoplayer2.source.hls.playlist.c playlistSnapshot2 = this.g.getPlaylistSnapshot(uri3, true);
            e5.a.e(playlistSnapshot2);
            initialStartTimeUs = playlistSnapshot2.f - this.g.getInitialStartTimeUs();
            uri = uri3;
            cVar = playlistSnapshot2;
            jB2 = hVar2.e();
            i = iB;
        }
        long j4 = cVar.i;
        if (jB2 < j4) {
            this.m = new BehindLiveWindowException();
            return;
        }
        int i2 = (int) (jB2 - j4);
        int size = cVar.o.size();
        if (i2 >= size) {
            if (!cVar.l) {
                bVar.c = uri;
                this.r &= uri.equals(this.n);
                this.n = uri;
                return;
            } else {
                if (z || size == 0) {
                    bVar.b = true;
                    return;
                }
                i2 = size - 1;
            }
        }
        this.r = false;
        this.n = null;
        com.google.android.exoplayer2.source.hls.playlist.c.a aVar = (com.google.android.exoplayer2.source.hls.playlist.c.a) cVar.o.get(i2);
        Uri uriC = c(cVar, aVar.b);
        k4.d dVarH = h(uriC, i);
        bVar.a = dVarH;
        if (dVarH != null) {
            return;
        }
        Uri uriC2 = c(cVar, aVar);
        k4.d dVarH2 = h(uriC2, i);
        bVar.a = dVarH2;
        if (dVarH2 != null) {
            return;
        }
        bVar.a = h.h(this.a, this.b, this.f[i], initialStartTimeUs, cVar, i2, uri, this.i, this.p.getSelectionReason(), this.p.getSelectionData(), this.f15k, this.d, hVar2, this.j.a(uriC2), this.j.a(uriC));
    }

    public TrackGroup e() {
        return this.h;
    }

    public com.google.android.exoplayer2.trackselection.c f() {
        return this.p;
    }

    public boolean g(k4.d dVar, long j) {
        com.google.android.exoplayer2.trackselection.c cVar = this.p;
        return cVar.blacklist(cVar.indexOf(this.h.b(dVar.c)), j);
    }

    public void i() throws IOException {
        IOException iOException = this.m;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.n;
        if (uri == null || !this.r) {
            return;
        }
        this.g.maybeThrowPlaylistRefreshError(uri);
    }

    public void j(k4.d dVar) {
        if (dVar instanceof a) {
            a aVar = (a) dVar;
            this.f16l = aVar.f();
            this.j.b(((k4.d) aVar).a.a, (byte[]) e5.a.e(aVar.h()));
        }
    }

    public final long m(long j) {
        long j2 = this.q;
        if (j2 != -9223372036854775807L) {
            return j2 - j;
        }
        return -9223372036854775807L;
    }

    public void n(boolean z) {
        this.f15k = z;
    }

    public void o(com.google.android.exoplayer2.trackselection.c cVar) {
        this.p = cVar;
    }

    public final void p(com.google.android.exoplayer2.source.hls.playlist.c cVar) {
        this.q = cVar.l ? -9223372036854775807L : cVar.d() - this.g.getInitialStartTimeUs();
    }

    public d(f fVar, HlsPlaylistTracker hlsPlaylistTracker, Uri[] uriArr, Format[] formatArr, e eVar, @Nullable q qVar, o oVar, @Nullable List<Format> list) {
        this.a = fVar;
        this.g = hlsPlaylistTracker;
        this.e = uriArr;
        this.f = formatArr;
        this.d = oVar;
        this.i = list;
        c5.f fVarCreateDataSource = eVar.createDataSource(1);
        this.b = fVarCreateDataSource;
        if (qVar != null) {
            fVarCreateDataSource.a(qVar);
        }
        this.c = eVar.createDataSource(3);
        this.h = new TrackGroup(formatArr);
        int[] iArr = new int[uriArr.length];
        for (int i = 0; i < uriArr.length; i++) {
            iArr[i] = i;
        }
        this.p = new C0009d(this.h, iArr);
    }
}
