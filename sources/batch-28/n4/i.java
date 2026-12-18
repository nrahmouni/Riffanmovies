package n4;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import e5.h0;
import i4.b0;
import i4.i0;
import i4.j0;
import i4.q;
import j3.s0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: HlsMediaPeriod.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class i implements q, n.a, HlsPlaylistTracker.b {
    public final f a;
    public final HlsPlaylistTracker b;
    public final e c;

    @Nullable
    public final c5.q d;
    public final com.google.android.exoplayer2.drm.a<?> e;
    public final c5.n f;
    public final b0.a g;
    public final c5.b h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i4.g f22k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f23l;
    public final int m;
    public final boolean n;

    @Nullable
    public q.a o;
    public int p;
    public TrackGroupArray q;
    public j0 u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f24v;
    public final IdentityHashMap<i0, Integer> i = new IdentityHashMap<>();
    public final o j = new o();
    public n[] r = new n[0];
    public n[] s = new n[0];
    public int[][] t = new int[0][];

    public long a(long j, s0 s0Var) {
        return j;
    }

    public static Format k(Format format, @Nullable Format format2, boolean z) {
        String str;
        String str2;
        String str3;
        int i;
        int i2;
        int i3;
        Metadata metadata;
        if (format2 != null) {
            String str4 = format2.f;
            Metadata metadata2 = format2.g;
            int i4 = format2.v;
            int i5 = format2.c;
            int i6 = format2.d;
            String str5 = format2.A;
            str2 = format2.b;
            str = str4;
            metadata = metadata2;
            i3 = i4;
            i = i5;
            i2 = i6;
            str3 = str5;
        } else {
            String strD = h0.D(format.f, 1);
            Metadata metadata3 = format.g;
            if (z) {
                int i7 = format.v;
                str = strD;
                i3 = i7;
                i = format.c;
                metadata = metadata3;
                i2 = format.d;
                str3 = format.A;
                str2 = format.b;
            } else {
                str = strD;
                str2 = null;
                str3 = null;
                i = 0;
                i2 = 0;
                i3 = -1;
                metadata = metadata3;
            }
        }
        return Format.m(format.a, str2, format.h, e5.n.e(str), str, metadata, z ? format.e : -1, i3, -1, null, i, i2, str3);
    }

    public static Map<String, DrmInitData> l(List<DrmInitData> list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap map = new HashMap();
        int i = 0;
        while (i < arrayList.size()) {
            DrmInitData drmInitDataF = list.get(i);
            String str = drmInitDataF.c;
            i++;
            int i2 = i;
            while (i2 < arrayList.size()) {
                DrmInitData drmInitData = (DrmInitData) arrayList.get(i2);
                if (TextUtils.equals(drmInitData.c, str)) {
                    drmInitDataF = drmInitDataF.f(drmInitData);
                    arrayList.remove(i2);
                } else {
                    i2++;
                }
            }
            map.put(str, drmInitDataF);
        }
        return map;
    }

    public static Format m(Format format) {
        String strD = h0.D(format.f, 2);
        return Format.A(format.a, format.b, format.h, e5.n.e(strD), strD, format.g, format.e, format.n, format.o, format.p, null, format.c, format.d);
    }

    public boolean b(Uri uri, long j) {
        boolean zJ = true;
        for (n nVar : this.r) {
            zJ &= nVar.J(uri, j);
        }
        this.o.c(this);
        return zJ;
    }

    public boolean continueLoading(long j) {
        if (this.q != null) {
            return this.u.continueLoading(j);
        }
        for (n nVar : this.r) {
            nVar.n();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00e0 */
    public long d(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, i0[] i0VarArr, boolean[] zArr2, long j) {
        i0[] i0VarArr2 = i0VarArr;
        int[] iArr = new int[cVarArr.length];
        int[] iArr2 = new int[cVarArr.length];
        for (int i = 0; i < cVarArr.length; i++) {
            i0 i0Var = i0VarArr2[i];
            iArr[i] = i0Var == null ? -1 : this.i.get(i0Var).intValue();
            iArr2[i] = -1;
            com.google.android.exoplayer2.trackselection.c cVar = cVarArr[i];
            if (cVar != null) {
                TrackGroup trackGroup = cVar.getTrackGroup();
                int i2 = 0;
                while (true) {
                    n[] nVarArr = this.r;
                    if (i2 >= nVarArr.length) {
                        break;
                    }
                    if (nVarArr[i2].getTrackGroups().b(trackGroup) != -1) {
                        iArr2[i] = i2;
                        break;
                    }
                    i2++;
                }
            }
        }
        this.i.clear();
        int length = cVarArr.length;
        i0[] i0VarArr3 = new i0[length];
        i0[] i0VarArr4 = new i0[cVarArr.length];
        com.google.android.exoplayer2.trackselection.c[] cVarArr2 = new com.google.android.exoplayer2.trackselection.c[cVarArr.length];
        n[] nVarArr2 = new n[this.r.length];
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        while (i4 < this.r.length) {
            for (int i5 = 0; i5 < cVarArr.length; i5++) {
                com.google.android.exoplayer2.trackselection.c cVar2 = null;
                i0VarArr4[i5] = iArr[i5] == i4 ? i0VarArr2[i5] : null;
                if (iArr2[i5] == i4) {
                    cVar2 = cVarArr[i5];
                }
                cVarArr2[i5] = cVar2;
            }
            n nVar = this.r[i4];
            int i6 = i3;
            int i7 = length;
            int i8 = i4;
            com.google.android.exoplayer2.trackselection.c[] cVarArr3 = cVarArr2;
            n[] nVarArr3 = nVarArr2;
            boolean zR = nVar.R(cVarArr2, zArr, i0VarArr4, zArr2, j, z);
            int i9 = 0;
            boolean z2 = false;
            while (true) {
                if (i9 >= cVarArr.length) {
                    break;
                }
                i0 i0Var2 = i0VarArr4[i9];
                if (iArr2[i9] == i8) {
                    e5.a.e(i0Var2);
                    i0VarArr3[i9] = i0Var2;
                    this.i.put(i0Var2, Integer.valueOf(i8));
                    z2 = true;
                } else if (iArr[i9] == i8) {
                    e5.a.f(i0Var2 == null);
                }
                i9++;
            }
            if (z2) {
                nVarArr3[i6] = nVar;
                i3 = i6 + 1;
                if (i6 == 0) {
                    nVar.U(true);
                    if (zR) {
                        this.j.b();
                        z = true;
                    } else {
                        n[] nVarArr4 = this.s;
                        if (nVarArr4.length != 0) {
                            if (nVar != nVarArr4[0]) {
                            }
                        }
                        this.j.b();
                        z = true;
                    }
                } else {
                    nVar.U(false);
                }
            } else {
                i3 = i6;
            }
            i4 = i8 + 1;
            i0VarArr2 = i0VarArr;
            nVarArr2 = nVarArr3;
            length = i7;
            cVarArr2 = cVarArr3;
        }
        System.arraycopy(i0VarArr3, 0, i0VarArr2, 0, length);
        n[] nVarArr5 = (n[]) h0.k0(nVarArr2, i3);
        this.s = nVarArr5;
        this.u = this.f22k.a(nVarArr5);
        return j;
    }

    public void discardBuffer(long j, boolean z) {
        for (n nVar : this.s) {
            nVar.discardBuffer(j, z);
        }
    }

    public void f(q.a aVar, long j) {
        this.o = aVar;
        this.b.d(this);
        i(j);
    }

    public final void g(long j, List<com.google.android.exoplayer2.source.hls.playlist.b.a> list, List<n> list2, List<int[]> list3, Map<String, DrmInitData> map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i).d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z = true;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (h0.c(str, list.get(i2).d)) {
                        com.google.android.exoplayer2.source.hls.playlist.b.a aVar = list.get(i2);
                        arrayList3.add(Integer.valueOf(i2));
                        arrayList.add(aVar.a);
                        arrayList2.add(aVar.b);
                        z &= aVar.b.f != null;
                    }
                }
                n nVarJ = j(1, (Uri[]) arrayList.toArray((Uri[]) h0.j(new Uri[0])), (Format[]) arrayList2.toArray(new Format[0]), null, Collections.emptyList(), map, j);
                list3.add(h0.z0(arrayList3));
                list2.add(nVarJ);
                if (this.f23l && z) {
                    nVarJ.L(new TrackGroup[]{new TrackGroup((Format[]) arrayList2.toArray(new Format[0]))}, 0, new int[0]);
                }
            }
        }
    }

    public long getBufferedPositionUs() {
        return this.u.getBufferedPositionUs();
    }

    public long getNextLoadPositionUs() {
        return this.u.getNextLoadPositionUs();
    }

    public TrackGroupArray getTrackGroups() {
        return (TrackGroupArray) e5.a.e(this.q);
    }

    public final void h(com.google.android.exoplayer2.source.hls.playlist.b bVar, long j, List<n> list, List<int[]> list2, Map<String, DrmInitData> map) {
        boolean z;
        boolean z2;
        int size = bVar.e.size();
        int[] iArr = new int[size];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < bVar.e.size(); i3++) {
            Format format = ((com.google.android.exoplayer2.source.hls.playlist.b.b) bVar.e.get(i3)).b;
            if (format.o > 0 || h0.D(format.f, 2) != null) {
                iArr[i3] = 2;
                i++;
            } else if (h0.D(format.f, 1) != null) {
                iArr[i3] = 1;
                i2++;
            } else {
                iArr[i3] = -1;
            }
        }
        if (i > 0) {
            size = i;
            z = true;
            z2 = false;
        } else if (i2 < size) {
            size -= i2;
            z = false;
            z2 = true;
        } else {
            z = false;
            z2 = false;
        }
        Uri[] uriArr = new Uri[size];
        Format[] formatArr = new Format[size];
        int[] iArr2 = new int[size];
        int i4 = 0;
        for (int i5 = 0; i5 < bVar.e.size(); i5++) {
            if ((!z || iArr[i5] == 2) && (!z2 || iArr[i5] != 1)) {
                com.google.android.exoplayer2.source.hls.playlist.b.b bVar2 = (com.google.android.exoplayer2.source.hls.playlist.b.b) bVar.e.get(i5);
                uriArr[i4] = bVar2.a;
                formatArr[i4] = bVar2.b;
                iArr2[i4] = i5;
                i4++;
            }
        }
        String str = formatArr[0].f;
        n nVarJ = j(0, uriArr, formatArr, bVar.j, bVar.k, map, j);
        list.add(nVarJ);
        list2.add(iArr2);
        if (!this.f23l || str == null) {
            return;
        }
        boolean z3 = h0.D(str, 2) != null;
        boolean z4 = h0.D(str, 1) != null;
        ArrayList arrayList = new ArrayList();
        if (z3) {
            Format[] formatArr2 = new Format[size];
            for (int i6 = 0; i6 < size; i6++) {
                formatArr2[i6] = m(formatArr[i6]);
            }
            arrayList.add(new TrackGroup(formatArr2));
            if (z4 && (bVar.j != null || bVar.g.isEmpty())) {
                arrayList.add(new TrackGroup(new Format[]{k(formatArr[0], bVar.j, false)}));
            }
            List list3 = bVar.k;
            if (list3 != null) {
                for (int i7 = 0; i7 < list3.size(); i7++) {
                    arrayList.add(new TrackGroup(new Format[]{(Format) list3.get(i7)}));
                }
            }
        } else {
            if (!z4) {
                throw new IllegalArgumentException("Unexpected codecs attribute: " + str);
            }
            Format[] formatArr3 = new Format[size];
            for (int i8 = 0; i8 < size; i8++) {
                formatArr3[i8] = k(formatArr[i8], bVar.j, true);
            }
            arrayList.add(new TrackGroup(formatArr3));
        }
        TrackGroup trackGroup = new TrackGroup(new Format[]{Format.t("ID3", "application/id3", null, -1, null)});
        arrayList.add(trackGroup);
        nVarJ.L((TrackGroup[]) arrayList.toArray(new TrackGroup[0]), 0, arrayList.indexOf(trackGroup));
    }

    public final void i(long j) {
        com.google.android.exoplayer2.source.hls.playlist.b bVar = (com.google.android.exoplayer2.source.hls.playlist.b) e5.a.e(this.b.b());
        Map<String, DrmInitData> mapL = this.n ? l(bVar.m) : Collections.emptyMap();
        boolean z = !bVar.e.isEmpty();
        List<com.google.android.exoplayer2.source.hls.playlist.b.a> list = bVar.g;
        List list2 = bVar.h;
        this.p = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            h(bVar, j, arrayList, arrayList2, mapL);
        }
        g(j, list, arrayList, arrayList2, mapL);
        int i = 0;
        while (i < list2.size()) {
            com.google.android.exoplayer2.source.hls.playlist.b.a aVar = (com.google.android.exoplayer2.source.hls.playlist.b.a) list2.get(i);
            int i2 = i;
            n nVarJ = j(3, new Uri[]{aVar.a}, new Format[]{aVar.b}, null, Collections.emptyList(), mapL, j);
            arrayList2.add(new int[]{i2});
            arrayList.add(nVarJ);
            nVarJ.L(new TrackGroup[]{new TrackGroup(new Format[]{aVar.b})}, 0, new int[0]);
            i = i2 + 1;
        }
        this.r = (n[]) arrayList.toArray(new n[0]);
        this.t = (int[][]) arrayList2.toArray(new int[0][]);
        n[] nVarArr = this.r;
        this.p = nVarArr.length;
        nVarArr[0].U(true);
        for (n nVar : this.r) {
            nVar.n();
        }
        this.s = this.r;
    }

    public boolean isLoading() {
        return this.u.isLoading();
    }

    public final n j(int i, Uri[] uriArr, Format[] formatArr, @Nullable Format format, @Nullable List<Format> list, Map<String, DrmInitData> map, long j) {
        return new n(i, this, new d(this.a, this.b, uriArr, formatArr, this.c, this.d, this.j, list), map, this.h, j, format, this.e, this.f, this.g, this.m);
    }

    public void maybeThrowPrepareError() throws IOException {
        for (n nVar : this.r) {
            nVar.maybeThrowPrepareError();
        }
    }

    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public void c(n nVar) {
        this.o.c(this);
    }

    public void o() {
        this.b.a(this);
        for (n nVar : this.r) {
            nVar.N();
        }
        this.o = null;
        this.g.J();
    }

    public void onPlaylistChanged() {
        this.o.c(this);
    }

    @Override // n4.n.a
    public void onPlaylistRefreshRequired(Uri uri) {
        this.b.refreshPlaylist(uri);
    }

    @Override // n4.n.a
    public void onPrepared() {
        int i = this.p - 1;
        this.p = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (n nVar : this.r) {
            i2 += nVar.getTrackGroups().a;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[i2];
        int i3 = 0;
        for (n nVar2 : this.r) {
            int i4 = nVar2.getTrackGroups().a;
            int i5 = 0;
            while (i5 < i4) {
                trackGroupArr[i3] = nVar2.getTrackGroups().a(i5);
                i5++;
                i3++;
            }
        }
        this.q = new TrackGroupArray(trackGroupArr);
        this.o.e(this);
    }

    public long readDiscontinuity() {
        if (this.f24v) {
            return -9223372036854775807L;
        }
        this.g.L();
        this.f24v = true;
        return -9223372036854775807L;
    }

    public void reevaluateBuffer(long j) {
        this.u.reevaluateBuffer(j);
    }

    public long seekToUs(long j) {
        n[] nVarArr = this.s;
        if (nVarArr.length > 0) {
            boolean zQ = nVarArr[0].Q(j, false);
            int i = 1;
            while (true) {
                n[] nVarArr2 = this.s;
                if (i >= nVarArr2.length) {
                    break;
                }
                nVarArr2[i].Q(j, zQ);
                i++;
            }
            if (zQ) {
                this.j.b();
            }
        }
        return j;
    }

    public i(f fVar, HlsPlaylistTracker hlsPlaylistTracker, e eVar, @Nullable c5.q qVar, com.google.android.exoplayer2.drm.a<?> aVar, c5.n nVar, b0.a aVar2, c5.b bVar, i4.g gVar, boolean z, int i, boolean z2) {
        this.a = fVar;
        this.b = hlsPlaylistTracker;
        this.c = eVar;
        this.d = qVar;
        this.e = aVar;
        this.f = nVar;
        this.g = aVar2;
        this.h = bVar;
        this.f22k = gVar;
        this.f23l = z;
        this.m = i;
        this.n = z2;
        this.u = gVar.a(new j0[0]);
        aVar2.I();
    }
}
