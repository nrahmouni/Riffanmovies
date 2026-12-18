package n4;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.upstream.Loader;
import e5.r;
import i4.b0;
import i4.h0;
import i4.i0;
import i4.j0;
import j3.e0;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import o3.s;
import o3.u;

/* JADX INFO: compiled from: HlsSampleStreamWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class n implements Loader.b<k4.d>, Loader.f, j0, o3.i, h0.b {
    public static final Set<Integer> V = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 4)));
    public boolean A;
    public int B;
    public Format C;

    @Nullable
    public Format D;
    public boolean E;
    public TrackGroupArray F;
    public Set<TrackGroup> G;
    public int[] H;
    public int I;
    public boolean J;
    public boolean[] K;
    public boolean[] L;
    public long M;
    public long N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public long S;

    @Nullable
    public DrmInitData T;
    public int U;
    public final int a;
    public final a b;
    public final d c;
    public final c5.b d;

    @Nullable
    public final Format e;
    public final com.google.android.exoplayer2.drm.a<?> f;
    public final c5.n g;
    public final b0.a i;
    public final int j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList<h> f26l;
    public final List<h> m;
    public final Runnable n;
    public final Runnable o;
    public final Handler p;
    public final ArrayList<j> q;
    public final Map<String, DrmInitData> r;
    public c[] s;
    public Set<Integer> u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public SparseIntArray f27v;
    public u w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f28x;
    public int y;
    public boolean z;
    public final Loader h = new Loader("Loader:HlsSampleStreamWrapper");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d.b f25k = new d.b();
    public int[] t = new int[0];

    /* JADX INFO: compiled from: HlsSampleStreamWrapper.java */
    public interface a extends j0.a<n> {
        void onPlaylistRefreshRequired(Uri uri);

        void onPrepared();
    }

    /* JADX INFO: compiled from: HlsSampleStreamWrapper.java */
    public static class b implements u {
        public static final Format g = Format.s(null, "application/id3", Long.MAX_VALUE);
        public static final Format h = Format.s(null, "application/x-emsg", Long.MAX_VALUE);
        public final b4.a a = new b4.a();
        public final u b;
        public final Format c;
        public Format d;
        public byte[] e;
        public int f;

        public void a(Format format) {
            this.d = format;
            this.b.a(this.c);
        }

        public int b(o3.h hVar, int i, boolean z) throws InterruptedException, IOException {
            f(this.f + i);
            int i2 = hVar.read(this.e, this.f, i);
            if (i2 != -1) {
                this.f += i2;
                return i2;
            }
            if (z) {
                return -1;
            }
            throw new EOFException();
        }

        public void c(long j, int i, int i2, int i3, @Nullable u.a aVar) {
            e5.a.e(this.d);
            r rVarG = g(i2, i3);
            if (!e5.h0.c(this.d.i, this.c.i)) {
                if (!"application/x-emsg".equals(this.d.i)) {
                    e5.k.h("EmsgUnwrappingTrackOutput", "Ignoring sample for unsupported format: " + this.d.i);
                    return;
                }
                EventMessage eventMessageB = this.a.b(rVarG);
                if (!e(eventMessageB)) {
                    e5.k.h("EmsgUnwrappingTrackOutput", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.c.i, eventMessageB.getWrappedMetadataFormat()));
                    return;
                }
                rVarG = new r((byte[]) e5.a.e(eventMessageB.getWrappedMetadataBytes()));
            }
            int iA = rVarG.a();
            this.b.d(rVarG, iA);
            this.b.c(j, i, iA, i3, aVar);
        }

        public void d(r rVar, int i) {
            f(this.f + i);
            rVar.h(this.e, this.f, i);
            this.f += i;
        }

        public final void f(int i) {
            byte[] bArr = this.e;
            if (bArr.length < i) {
                this.e = Arrays.copyOf(bArr, i + (i / 2));
            }
        }

        public final r g(int i, int i2) {
            int i3 = this.f - i2;
            r rVar = new r(Arrays.copyOfRange(this.e, i3 - i, i3));
            byte[] bArr = this.e;
            System.arraycopy(bArr, i3, bArr, 0, i2);
            this.f = i2;
            return rVar;
        }

        public b(u uVar, int i) {
            this.b = uVar;
            if (i != 1) {
                if (i == 3) {
                    this.c = h;
                } else {
                    throw new IllegalArgumentException("Unknown metadataType: " + i);
                }
            } else {
                this.c = g;
            }
            this.e = new byte[0];
            this.f = 0;
        }

        public final boolean e(EventMessage eventMessage) {
            Format wrappedMetadataFormat = eventMessage.getWrappedMetadataFormat();
            if (wrappedMetadataFormat != null && e5.h0.c(this.c.i, wrappedMetadataFormat.i)) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: HlsSampleStreamWrapper.java */
    public static final class c extends h0 {
        public final Map<String, DrmInitData> F;

        @Nullable
        public DrmInitData G;

        @Nullable
        public final Metadata Y(@Nullable Metadata metadata) {
            if (metadata == null) {
                return null;
            }
            int iD = metadata.d();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= iD) {
                    i2 = -1;
                    break;
                }
                Metadata.Entry entryC = metadata.c(i2);
                if ((entryC instanceof PrivFrame) && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame) entryC).b)) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return metadata;
            }
            if (iD == 1) {
                return null;
            }
            Metadata.Entry[] entryArr = new Metadata.Entry[iD - 1];
            while (i < iD) {
                if (i != i2) {
                    entryArr[i < i2 ? i : i - 1] = metadata.c(i);
                }
                i++;
            }
            return new Metadata(entryArr);
        }

        public void Z(@Nullable DrmInitData drmInitData) {
            this.G = drmInitData;
            C();
        }

        public Format s(Format format) {
            DrmInitData drmInitData;
            DrmInitData drmInitData2 = this.G;
            if (drmInitData2 == null) {
                drmInitData2 = format.l;
            }
            if (drmInitData2 != null && (drmInitData = this.F.get(drmInitData2.c)) != null) {
                drmInitData2 = drmInitData;
            }
            return super.s(format.a(drmInitData2, Y(format.g)));
        }

        public c(c5.b bVar, Looper looper, com.google.android.exoplayer2.drm.a<?> aVar, Map<String, DrmInitData> map) {
            super(bVar, looper, aVar);
            this.F = map;
        }
    }

    public static int w(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public final void K() {
        this.z = true;
        C();
    }

    public final void T() {
        this.A = true;
    }

    public void c(s sVar) {
    }

    public void endTracks() {
        this.R = true;
        this.p.post(this.o);
    }

    public final TrackGroupArray q(TrackGroup[] trackGroupArr) {
        for (int i = 0; i < trackGroupArr.length; i++) {
            TrackGroup trackGroup = trackGroupArr[i];
            Format[] formatArr = new Format[trackGroup.a];
            for (int i2 = 0; i2 < trackGroup.a; i2++) {
                Format formatA = trackGroup.a(i2);
                DrmInitData drmInitData = formatA.l;
                if (drmInitData != null) {
                    formatA = formatA.e(this.f.c(drmInitData));
                }
                formatArr[i2] = formatA;
            }
            trackGroupArr[i] = new TrackGroup(formatArr);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    public void reevaluateBuffer(long j) {
    }

    public static o3.f o(int i, int i2) {
        e5.k.h("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new o3.f();
    }

    public static Format r(@Nullable Format format, Format format2, boolean z) {
        if (format == null) {
            return format2;
        }
        int i = z ? format.e : -1;
        int i2 = format.v;
        if (i2 == -1) {
            i2 = format2.v;
        }
        int i3 = i2;
        String strD = e5.h0.D(format.f, e5.n.h(format2.i));
        String strE = e5.n.e(strD);
        if (strE == null) {
            strE = format2.i;
        }
        return format2.c(format.a, format.b, strE, strD, format.g, i, format.n, format.o, i3, format.c, format.A);
    }

    public static boolean t(Format format, Format format2) {
        String str = format.i;
        String str2 = format2.i;
        int iH = e5.n.h(str);
        if (iH != 3) {
            return iH == e5.n.h(str2);
        }
        if (e5.h0.c(str, str2)) {
            return !("application/cea-608".equals(str) || "application/cea-708".equals(str)) || format.B == format2.B;
        }
        return false;
    }

    public static boolean y(k4.d dVar) {
        return dVar instanceof h;
    }

    public final void B() {
        int i = this.F.a;
        int[] iArr = new int[i];
        this.H = iArr;
        Arrays.fill(iArr, -1);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (true) {
                c[] cVarArr = this.s;
                if (i3 >= cVarArr.length) {
                    break;
                }
                if (t(cVarArr[i3].z(), this.F.a(i2).a(0))) {
                    this.H[i2] = i3;
                    break;
                }
                i3++;
            }
        }
        Iterator<j> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public final void C() {
        if (!this.E && this.H == null && this.z) {
            for (c cVar : this.s) {
                if (cVar.z() == null) {
                    return;
                }
            }
            if (this.F != null) {
                B();
                return;
            }
            m();
            T();
            this.b.onPrepared();
        }
    }

    public void D() throws IOException {
        this.h.maybeThrowError();
        this.c.i();
    }

    /* JADX INFO: renamed from: F, reason: from bridge method before code generation */
    public void e(k4.d dVar, long j, long j2, boolean z) {
        this.i.w(dVar.a, dVar.d(), dVar.c(), dVar.b, this.a, dVar.c, dVar.d, dVar.e, dVar.f, dVar.g, j, j2, dVar.a());
        if (z) {
            return;
        }
        O();
        if (this.B > 0) {
            this.b.c(this);
        }
    }

    /* JADX INFO: renamed from: G, reason: from bridge method before code generation */
    public void g(k4.d dVar, long j, long j2) {
        this.c.j(dVar);
        this.i.z(dVar.a, dVar.d(), dVar.c(), dVar.b, this.a, dVar.c, dVar.d, dVar.e, dVar.f, dVar.g, j, j2, dVar.a());
        if (this.A) {
            this.b.c(this);
        } else {
            continueLoading(this.M);
        }
    }

    /* JADX INFO: renamed from: H, reason: from bridge method before code generation */
    public Loader.c l(k4.d dVar, long j, long j2, IOException iOException, int i) {
        Loader.c cVarG;
        long jA = dVar.a();
        boolean zY = y(dVar);
        long jA2 = this.g.a(dVar.b, j2, iOException, i);
        boolean zG = jA2 != -9223372036854775807L ? this.c.g(dVar, jA2) : false;
        if (zG) {
            if (zY && jA == 0) {
                ArrayList<h> arrayList = this.f26l;
                e5.a.f(arrayList.remove(arrayList.size() - 1) == dVar);
                if (this.f26l.isEmpty()) {
                    this.N = this.M;
                }
            }
            cVarG = Loader.f;
        } else {
            long jB = this.g.b(dVar.b, j2, iOException, i);
            cVarG = jB != -9223372036854775807L ? Loader.g(false, jB) : Loader.g;
        }
        Loader.c cVar = cVarG;
        this.i.C(dVar.a, dVar.d(), dVar.c(), dVar.b, this.a, dVar.c, dVar.d, dVar.e, dVar.f, dVar.g, j, j2, jA, iOException, !cVar.c());
        if (zG) {
            if (this.A) {
                this.b.c(this);
            } else {
                continueLoading(this.M);
            }
        }
        return cVar;
    }

    public void I() {
        this.u.clear();
    }

    public boolean J(Uri uri, long j) {
        return this.c.k(uri, j);
    }

    public void N() {
        if (this.A) {
            for (c cVar : this.s) {
                cVar.J();
            }
        }
        this.h.l(this);
        this.p.removeCallbacksAndMessages(null);
        this.E = true;
        this.q.clear();
    }

    public final void O() {
        for (c cVar : this.s) {
            cVar.P(this.O);
        }
        this.O = false;
    }

    public final boolean P(long j) {
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            if (!this.s[i].S(j, false) && (this.L[i] || !this.J)) {
                return false;
            }
        }
        return true;
    }

    public boolean Q(long j, boolean z) {
        this.M = j;
        if (z()) {
            this.N = j;
            return true;
        }
        if (this.z && !z && P(j)) {
            return false;
        }
        this.N = j;
        this.Q = false;
        this.f26l.clear();
        if (this.h.i()) {
            this.h.e();
        } else {
            this.h.f();
            O();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0120 */
    /* JADX WARN: Code duplicated, block: B:73:0x0129 */
    public boolean R(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, i0[] i0VarArr, boolean[] zArr2, long j, boolean z) {
        boolean z2;
        boolean z3;
        j();
        int i = this.B;
        int i2 = 0;
        for (int i3 = 0; i3 < cVarArr.length; i3++) {
            j jVar = (j) i0VarArr[i3];
            if (jVar != null && (cVarArr[i3] == null || !zArr[i3])) {
                this.B--;
                jVar.d();
                i0VarArr[i3] = null;
            }
        }
        boolean z4 = z || (!this.P ? j == this.M : i != 0);
        com.google.android.exoplayer2.trackselection.c cVarF = this.c.f();
        boolean z5 = z4;
        com.google.android.exoplayer2.trackselection.c cVar = cVarF;
        for (int i4 = 0; i4 < cVarArr.length; i4++) {
            com.google.android.exoplayer2.trackselection.c cVar2 = cVarArr[i4];
            if (cVar2 != null) {
                int iB = this.F.b(cVar2.getTrackGroup());
                if (iB == this.I) {
                    this.c.o(cVar2);
                    cVar = cVar2;
                }
                if (i0VarArr[i4] == null) {
                    this.B++;
                    j jVar2 = new j(this, iB);
                    i0VarArr[i4] = jVar2;
                    zArr2[i4] = true;
                    if (this.H != null) {
                        jVar2.a();
                        if (!z5) {
                            c cVar3 = this.s[this.H[iB]];
                            z5 = (cVar3.S(j, true) || cVar3.x() == 0) ? false : true;
                        }
                    }
                }
            }
        }
        if (this.B == 0) {
            this.c.l();
            this.D = null;
            this.O = true;
            this.f26l.clear();
            if (this.h.i()) {
                if (this.z) {
                    c[] cVarArr2 = this.s;
                    int length = cVarArr2.length;
                    while (i2 < length) {
                        cVarArr2[i2].n();
                        i2++;
                    }
                }
                this.h.e();
            } else {
                O();
            }
        } else {
            if (this.f26l.isEmpty() || e5.h0.c(cVar, cVarF)) {
                z2 = z;
            } else {
                if (this.P) {
                    z3 = true;
                } else {
                    long j2 = j < 0 ? -j : 0L;
                    h hVarU = u();
                    cVar.a(j, j2, -9223372036854775807L, this.m, this.c.a(hVarU, j));
                    if (cVar.getSelectedIndexInTrackGroup() != this.c.e().b(((k4.d) hVarU).c)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                if (z3) {
                    this.O = true;
                    z2 = true;
                    z5 = true;
                } else {
                    z2 = z;
                }
            }
            if (z5) {
                Q(j, z2);
                while (i2 < i0VarArr.length) {
                    if (i0VarArr[i2] != null) {
                        zArr2[i2] = true;
                    }
                    i2++;
                }
            }
        }
        Y(i0VarArr);
        this.P = true;
        return z5;
    }

    public void S(@Nullable DrmInitData drmInitData) {
        if (e5.h0.c(this.T, drmInitData)) {
            return;
        }
        this.T = drmInitData;
        int i = 0;
        while (true) {
            c[] cVarArr = this.s;
            if (i >= cVarArr.length) {
                return;
            }
            if (this.L[i]) {
                cVarArr[i].Z(drmInitData);
            }
            i++;
        }
    }

    public void U(boolean z) {
        this.c.n(z);
    }

    public void V(long j) {
        if (this.S != j) {
            this.S = j;
            for (c cVar : this.s) {
                cVar.T(j);
            }
        }
    }

    public final void Y(i0[] i0VarArr) {
        this.q.clear();
        for (i0 i0Var : i0VarArr) {
            if (i0Var != null) {
                this.q.add((j) i0Var);
            }
        }
    }

    public void b(Format format) {
        this.p.post(this.n);
    }

    public boolean continueLoading(long j) {
        List<h> listEmptyList;
        long jMax;
        if (this.Q || this.h.i() || this.h.h()) {
            return false;
        }
        if (z()) {
            listEmptyList = Collections.emptyList();
            jMax = this.N;
        } else {
            listEmptyList = this.m;
            h hVarU = u();
            jMax = hVarU.f() ? ((k4.d) hVarU).g : Math.max(this.M, ((k4.d) hVarU).f);
        }
        List<h> list = listEmptyList;
        this.c.d(j, jMax, list, this.A || !list.isEmpty(), this.f25k);
        d.b bVar = this.f25k;
        boolean z = bVar.b;
        k4.d dVar = bVar.a;
        Uri uri = bVar.c;
        bVar.a();
        if (z) {
            this.N = -9223372036854775807L;
            this.Q = true;
            return true;
        }
        if (dVar == null) {
            if (uri != null) {
                this.b.onPlaylistRefreshRequired(uri);
            }
            return false;
        }
        if (y(dVar)) {
            this.N = -9223372036854775807L;
            h hVar = (h) dVar;
            hVar.k(this);
            this.f26l.add(hVar);
            this.C = ((k4.d) hVar).c;
        }
        this.i.F(dVar.a, dVar.b, this.a, dVar.c, dVar.d, dVar.e, dVar.f, dVar.g, this.h.m(dVar, this, this.g.getMinimumLoadableRetryCount(dVar.b)));
        return true;
    }

    public void discardBuffer(long j, boolean z) {
        if (!this.z || z()) {
            return;
        }
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            this.s[i].m(j, z, this.K[i]);
        }
    }

    public long getBufferedPositionUs() {
        if (this.Q) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.N;
        }
        long jMax = this.M;
        h hVarU = u();
        if (!hVarU.f()) {
            if (this.f26l.size() > 1) {
                ArrayList<h> arrayList = this.f26l;
                hVarU = arrayList.get(arrayList.size() - 2);
            } else {
                hVarU = null;
            }
        }
        if (hVarU != null) {
            jMax = Math.max(jMax, ((k4.d) hVarU).g);
        }
        if (this.z) {
            for (c cVar : this.s) {
                jMax = Math.max(jMax, cVar.v());
            }
        }
        return jMax;
    }

    public boolean isLoading() {
        return this.h.i();
    }

    public final void j() {
        e5.a.f(this.A);
        e5.a.e(this.F);
        e5.a.e(this.G);
    }

    public final void m() {
        int length = this.s.length;
        int i = 6;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            int i4 = 2;
            if (i3 >= length) {
                break;
            }
            String str = this.s[i3].z().i;
            if (!e5.n.n(str)) {
                i4 = e5.n.l(str) ? 1 : e5.n.m(str) ? 3 : 6;
            }
            if (w(i4) > w(i)) {
                i2 = i3;
                i = i4;
            } else if (i4 == i && i2 != -1) {
                i2 = -1;
            }
            i3++;
        }
        TrackGroup trackGroupE = this.c.e();
        int i5 = trackGroupE.a;
        this.I = -1;
        this.H = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            this.H[i6] = i6;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        for (int i7 = 0; i7 < length; i7++) {
            Format formatZ = this.s[i7].z();
            if (i7 == i2) {
                Format[] formatArr = new Format[i5];
                if (i5 == 1) {
                    formatArr[0] = formatZ.i(trackGroupE.a(0));
                } else {
                    for (int i8 = 0; i8 < i5; i8++) {
                        formatArr[i8] = r(trackGroupE.a(i8), formatZ, true);
                    }
                }
                trackGroupArr[i7] = new TrackGroup(formatArr);
                this.I = i7;
            } else {
                trackGroupArr[i7] = new TrackGroup(new Format[]{r((i == 2 && e5.n.l(formatZ.i)) ? this.e : null, formatZ, false)});
            }
        }
        this.F = q(trackGroupArr);
        e5.a.f(this.G == null);
        this.G = Collections.emptySet();
    }

    public void n() {
        if (this.A) {
            return;
        }
        continueLoading(this.M);
    }

    public void onLoaderReleased() {
        for (c cVar : this.s) {
            cVar.M();
        }
    }

    public final h0 p(int i, int i2) {
        int length = this.s.length;
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        c cVar = new c(this.d, this.p.getLooper(), this.f, this.r);
        if (z) {
            cVar.Z(this.T);
        }
        cVar.T(this.S);
        cVar.W(this.U);
        cVar.V(this);
        int i3 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.t, i3);
        this.t = iArrCopyOf;
        iArrCopyOf[length] = i;
        this.s = (c[]) e5.h0.i0(this.s, cVar);
        boolean[] zArrCopyOf = Arrays.copyOf(this.L, i3);
        this.L = zArrCopyOf;
        zArrCopyOf[length] = z;
        this.J |= z;
        this.u.add(Integer.valueOf(i2));
        this.f27v.append(i2, length);
        if (w(i2) > w(this.f28x)) {
            this.y = length;
            this.f28x = i2;
        }
        this.K = Arrays.copyOf(this.K, i3);
        return cVar;
    }

    public final boolean s(h hVar) {
        int i = hVar.j;
        int length = this.s.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.K[i2] && this.s[i2].I() == i) {
                return false;
            }
        }
        return true;
    }

    public u track(int i, int i2) {
        u uVarP;
        if (!V.contains(Integer.valueOf(i2))) {
            int i3 = 0;
            while (true) {
                u[] uVarArr = this.s;
                if (i3 >= uVarArr.length) {
                    uVarP = null;
                    break;
                }
                if (this.t[i3] == i) {
                    uVarP = uVarArr[i3];
                    break;
                }
                i3++;
            }
        } else {
            uVarP = v(i, i2);
        }
        if (uVarP == null) {
            if (this.R) {
                return o(i, i2);
            }
            uVarP = p(i, i2);
        }
        if (i2 != 4) {
            return uVarP;
        }
        if (this.w == null) {
            this.w = new b(uVarP, this.j);
        }
        return this.w;
    }

    public final h u() {
        ArrayList<h> arrayList = this.f26l;
        return arrayList.get(arrayList.size() - 1);
    }

    @Nullable
    public final u v(int i, int i2) {
        e5.a.a(V.contains(Integer.valueOf(i2)));
        int i3 = this.f27v.get(i2, -1);
        if (i3 == -1) {
            return null;
        }
        if (this.u.add(Integer.valueOf(i2))) {
            this.t[i3] = i;
        }
        return this.t[i3] == i ? this.s[i3] : o(i, i2);
    }

    public void x(int i, boolean z) {
        this.U = i;
        for (c cVar : this.s) {
            cVar.W(i);
        }
        if (z) {
            for (c cVar2 : this.s) {
                cVar2.X();
            }
        }
    }

    public final boolean z() {
        return this.N != -9223372036854775807L;
    }

    public n(int i, a aVar, d dVar, Map<String, DrmInitData> map, c5.b bVar, long j, @Nullable Format format, com.google.android.exoplayer2.drm.a<?> aVar2, c5.n nVar, b0.a aVar3, int i2) {
        this.a = i;
        this.b = aVar;
        this.c = dVar;
        this.r = map;
        this.d = bVar;
        this.e = format;
        this.f = aVar2;
        this.g = nVar;
        this.i = aVar3;
        this.j = i2;
        Set<Integer> set = V;
        this.u = new HashSet(set.size());
        this.f27v = new SparseIntArray(set.size());
        this.s = new c[0];
        this.L = new boolean[0];
        this.K = new boolean[0];
        ArrayList<h> arrayList = new ArrayList<>();
        this.f26l = arrayList;
        this.m = Collections.unmodifiableList(arrayList);
        this.q = new ArrayList<>();
        this.n = new Runnable() { // from class: n4.k
            @Override // java.lang.Runnable
            public final void run() {
                this.a.C();
            }
        };
        this.o = new Runnable() { // from class: n4.l
            @Override // java.lang.Runnable
            public final void run() {
                this.a.K();
            }
        };
        this.p = new Handler();
        this.M = j;
        this.N = j;
    }

    public boolean A(int i) {
        if (!z() && this.s[i].E(this.Q)) {
            return true;
        }
        return false;
    }

    public void E(int i) throws IOException {
        D();
        this.s[i].G();
    }

    public void L(TrackGroup[] trackGroupArr, int i, int... iArr) {
        this.F = q(trackGroupArr);
        this.G = new HashSet();
        for (int i2 : iArr) {
            this.G.add(this.F.a(i2));
        }
        this.I = i;
        Handler handler = this.p;
        final a aVar = this.b;
        Objects.requireNonNull(aVar);
        handler.post(new Runnable() { // from class: n4.m
            @Override // java.lang.Runnable
            public final void run() {
                aVar.onPrepared();
            }
        });
        T();
    }

    public int M(int i, e0 e0Var, m3.e eVar, boolean z) {
        Format format;
        if (z()) {
            return -3;
        }
        int i2 = 0;
        if (!this.f26l.isEmpty()) {
            int i3 = 0;
            while (i3 < this.f26l.size() - 1 && s(this.f26l.get(i3))) {
                i3++;
            }
            e5.h0.p0(this.f26l, 0, i3);
            h hVar = this.f26l.get(0);
            Format format2 = ((k4.d) hVar).c;
            if (!format2.equals(this.D)) {
                this.i.l(this.a, format2, ((k4.d) hVar).d, ((k4.d) hVar).e, ((k4.d) hVar).f);
            }
            this.D = format2;
        }
        int iK = this.s[i].K(e0Var, eVar, z, this.Q, this.M);
        if (iK == -5) {
            Format formatI = (Format) e5.a.e(e0Var.c);
            if (i == this.y) {
                int I = this.s[i].I();
                while (i2 < this.f26l.size() && this.f26l.get(i2).j != I) {
                    i2++;
                }
                if (i2 < this.f26l.size()) {
                    format = ((k4.d) this.f26l.get(i2)).c;
                } else {
                    format = (Format) e5.a.e(this.C);
                }
                formatI = formatI.i(format);
            }
            e0Var.c = formatI;
        }
        return iK;
    }

    public int W(int i, long j) {
        if (z()) {
            return 0;
        }
        c cVar = this.s[i];
        if (this.Q && j > cVar.v()) {
            return cVar.f();
        }
        return cVar.e(j);
    }

    public void X(int i) {
        j();
        e5.a.e(this.H);
        int i2 = this.H[i];
        e5.a.f(this.K[i2]);
        this.K[i2] = false;
    }

    public long getNextLoadPositionUs() {
        if (z()) {
            return this.N;
        }
        if (this.Q) {
            return Long.MIN_VALUE;
        }
        return ((k4.d) u()).g;
    }

    public TrackGroupArray getTrackGroups() {
        j();
        return this.F;
    }

    public int k(int i) {
        j();
        e5.a.e(this.H);
        int i2 = this.H[i];
        if (i2 == -1) {
            if (!this.G.contains(this.F.a(i))) {
                return -2;
            }
            return -3;
        }
        boolean[] zArr = this.K;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }

    public void maybeThrowPrepareError() throws IOException {
        D();
        if (this.Q && !this.A) {
            throw new ParserException("Loading finished before preparation is complete.");
        }
    }
}
