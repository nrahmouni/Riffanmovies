package k3;

import a4.d;
import android.view.Surface;
import androidx.annotation.Nullable;
import c5.c;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import f5.i;
import f5.q;
import i4.b0;
import i4.r;
import j3.k0;
import j3.m0;
import j3.u0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import n3.f;

/* JADX INFO: compiled from: AnalyticsCollector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a implements m0.b, d, com.google.android.exoplayer2.audio.a, q, b0, c.a, f, i, l3.f {
    public final e5.b b;
    public m0 e;
    public final CopyOnWriteArraySet<k3.b> a = new CopyOnWriteArraySet<>();
    public final b d = new b();
    public final u0.c c = new u0.c();

    /* JADX INFO: compiled from: AnalyticsCollector.java */
    public static final class b {

        @Nullable
        public C0017a d;

        @Nullable
        public C0017a e;

        @Nullable
        public C0017a f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f115h;
        public final ArrayList<C0017a> a = new ArrayList<>();
        public final HashMap<r.a, C0017a> b = new HashMap<>();
        public final u0.b c = new u0.b();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public u0 f114g = u0.a;

        public void l() {
            this.f115h = false;
            this.e = this.d;
        }

        public void m() {
            this.f115h = true;
        }

        public void n(u0 u0Var) {
            for (int i = 0; i < this.a.size(); i++) {
                C0017a c0017aP = p(this.a.get(i), u0Var);
                this.a.set(i, c0017aP);
                this.b.put(c0017aP.a, c0017aP);
            }
            C0017a c0017a = this.f;
            if (c0017a != null) {
                this.f = p(c0017a, u0Var);
            }
            this.f114g = u0Var;
            this.e = this.d;
        }

        @Nullable
        public C0017a o(int i) {
            C0017a c0017a = null;
            for (int i2 = 0; i2 < this.a.size(); i2++) {
                C0017a c0017a2 = this.a.get(i2);
                int iB = this.f114g.b(c0017a2.a.a);
                if (iB != -1 && this.f114g.f(iB, this.c).c == i) {
                    if (c0017a != null) {
                        return null;
                    }
                    c0017a = c0017a2;
                }
            }
            return c0017a;
        }

        @Nullable
        public C0017a b() {
            return this.e;
        }

        @Nullable
        public C0017a c() {
            if (this.a.isEmpty()) {
                return null;
            }
            ArrayList<C0017a> arrayList = this.a;
            return arrayList.get(arrayList.size() - 1);
        }

        @Nullable
        public C0017a d(r.a aVar) {
            return this.b.get(aVar);
        }

        @Nullable
        public C0017a e() {
            if (this.a.isEmpty() || this.f114g.q() || this.f115h) {
                return null;
            }
            return this.a.get(0);
        }

        @Nullable
        public C0017a f() {
            return this.f;
        }

        public boolean g() {
            return this.f115h;
        }

        public void h(int i, r.a aVar) {
            int iB = this.f114g.b(aVar.a);
            boolean z = iB != -1;
            u0 u0Var = z ? this.f114g : u0.a;
            if (z) {
                i = this.f114g.f(iB, this.c).c;
            }
            C0017a c0017a = new C0017a(aVar, u0Var, i);
            this.a.add(c0017a);
            this.b.put(aVar, c0017a);
            this.d = this.a.get(0);
            if (this.a.size() != 1 || this.f114g.q()) {
                return;
            }
            this.e = this.d;
        }

        public boolean i(r.a aVar) {
            C0017a c0017aRemove = this.b.remove(aVar);
            if (c0017aRemove == null) {
                return false;
            }
            this.a.remove(c0017aRemove);
            C0017a c0017a = this.f;
            if (c0017a != null && aVar.equals(c0017a.a)) {
                this.f = this.a.isEmpty() ? null : this.a.get(0);
            }
            if (this.a.isEmpty()) {
                return true;
            }
            this.d = this.a.get(0);
            return true;
        }

        public void j(int i) {
            this.e = this.d;
        }

        public void k(r.a aVar) {
            this.f = this.b.get(aVar);
        }

        public final C0017a p(C0017a c0017a, u0 u0Var) {
            int iB = u0Var.b(c0017a.a.a);
            if (iB == -1) {
                return c0017a;
            }
            return new C0017a(c0017a.a, u0Var, u0Var.f(iB, this.c).c);
        }
    }

    public final void onRenderedFirstFrame() {
    }

    public final void onRenderedFirstFrame(@Nullable Surface surface) {
        k3.b.a aVarD = D();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().E(aVarD, surface);
        }
    }

    /* JADX INFO: renamed from: k3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnalyticsCollector.java */
    public static final class C0017a {
        public final r.a a;
        public final u0 b;
        public final int c;

        public C0017a(r.a aVar, u0 u0Var, int i) {
            this.a = aVar;
            this.b = u0Var;
            this.c = i;
        }
    }

    public final k3.b.a A() {
        return y(this.d.c());
    }

    public final k3.b.a B(int i, @Nullable r.a aVar) {
        e5.a.e(this.e);
        if (aVar != null) {
            C0017a c0017aD = this.d.d(aVar);
            return c0017aD != null ? y(c0017aD) : x(u0.a, i, aVar);
        }
        u0 currentTimeline = this.e.getCurrentTimeline();
        if (!(i < currentTimeline.p())) {
            currentTimeline = u0.a;
        }
        return x(currentTimeline, i, null);
    }

    public final k3.b.a C() {
        return y(this.d.e());
    }

    public final k3.b.a D() {
        return y(this.d.f());
    }

    public final void E() {
        if (this.d.g()) {
            return;
        }
        k3.b.a aVarC = C();
        this.d.m();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().l(aVarC);
        }
    }

    public final void F() {
        for (C0017a c0017a : new ArrayList(this.d.a)) {
            c(c0017a.c, c0017a.a);
        }
    }

    public void G(m0 m0Var) {
        e5.a.f(this.e == null || this.d.a.isEmpty());
        this.e = (m0) e5.a.e(m0Var);
    }

    @Override // j3.m0.b
    public final void j(u0 u0Var, int i) {
        this.d.n(u0Var);
        k3.b.a aVarC = C();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().A(aVarC, i);
        }
    }

    @Override // j3.m0.b
    public final void onPositionDiscontinuity(int i) {
        this.d.j(i);
        k3.b.a aVarC = C();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().k(aVarC, i);
        }
    }

    @Override // j3.m0.b
    public final void onSeekProcessed() {
        if (this.d.g()) {
            this.d.l();
            k3.b.a aVarC = C();
            Iterator<k3.b> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().b(aVarC);
            }
        }
    }

    public final void q(int i, r.a aVar) {
        this.d.h(i, aVar);
        k3.b.a aVarB = B(i, aVar);
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarB);
        }
    }

    public final void v(int i, r.a aVar) {
        this.d.k(aVar);
        k3.b.a aVarB = B(i, aVar);
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().t(aVarB);
        }
    }

    public final k3.b.a y(@Nullable C0017a c0017a) {
        e5.a.e(this.e);
        if (c0017a == null) {
            int currentWindowIndex = this.e.getCurrentWindowIndex();
            C0017a c0017aO = this.d.o(currentWindowIndex);
            if (c0017aO == null) {
                u0 currentTimeline = this.e.getCurrentTimeline();
                if (!(currentWindowIndex < currentTimeline.p())) {
                    currentTimeline = u0.a;
                }
                return x(currentTimeline, currentWindowIndex, null);
            }
            c0017a = c0017aO;
        }
        return x(c0017a.b, c0017a.c, c0017a.a);
    }

    public final k3.b.a z() {
        return y(this.d.b());
    }

    public a(e5.b bVar) {
        this.b = (e5.b) e5.a.e(bVar);
    }

    @Override // j3.m0.b
    public final void a(ExoPlaybackException exoPlaybackException) {
        k3.b.a aVarZ = z();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().j(aVarZ, exoPlaybackException);
        }
    }

    @Override // j3.m0.b
    public final void b(k0 k0Var) {
        k3.b.a aVarC = C();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().n(aVarC, k0Var);
        }
    }

    public final void c(int i, r.a aVar) {
        k3.b.a aVarB = B(i, aVar);
        if (this.d.i(aVar)) {
            Iterator<k3.b> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().y(aVarB);
            }
        }
    }

    public final void d(int i, @Nullable r.a aVar, b0.c cVar) {
        k3.b.a aVarB = B(i, aVar);
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().x(aVarB, cVar);
        }
    }

    public final void e(m3.d dVar) {
        k3.b.a aVarC = C();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().v(aVarC, 1, dVar);
        }
    }

    public final void f(int i, @Nullable r.a aVar, b0.b bVar, b0.c cVar) {
        k3.b.a aVarB = B(i, aVar);
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().f(aVarB, bVar, cVar);
        }
    }

    public final void g(m3.d dVar) {
        k3.b.a aVarZ = z();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().e(aVarZ, 1, dVar);
        }
    }

    public final void h(m3.d dVar) {
        k3.b.a aVarC = C();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().v(aVarC, 2, dVar);
        }
    }

    public final void i() {
        k3.b.a aVarD = D();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().g(aVarD);
        }
    }

    public final void k(m3.d dVar) {
        k3.b.a aVarZ = z();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().e(aVarZ, 2, dVar);
        }
    }

    public final void l(int i, @Nullable r.a aVar, b0.b bVar, b0.c cVar) {
        k3.b.a aVarB = B(i, aVar);
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().w(aVarB, bVar, cVar);
        }
    }

    public final void m() {
        k3.b.a aVarZ = z();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().u(aVarZ);
        }
    }

    public final void o(Metadata metadata) {
        k3.b.a aVarC = C();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().r(aVarC, metadata);
        }
    }

    public final void onAudioDecoderInitialized(String str, long j2, long j4) {
        k3.b.a aVarD = D();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().q(aVarD, 1, str, j4);
        }
    }

    @Override // l3.f
    public final void onAudioSessionId(int i) {
        k3.b.a aVarD = D();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().m(aVarD, i);
        }
    }

    public final void onAudioSinkUnderrun(int i, long j2, long j4) {
        k3.b.a aVarD = D();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().M(aVarD, i, j2, j4);
        }
    }

    public final void onBandwidthSample(int i, long j2, long j4) {
        k3.b.a aVarA = A();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().I(aVarA, i, j2, j4);
        }
    }

    public final void onDrmKeysLoaded() {
        k3.b.a aVarD = D();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().J(aVarD);
        }
    }

    public final void onDrmKeysRestored() {
        k3.b.a aVarD = D();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().K(aVarD);
        }
    }

    public final void onDrmSessionManagerError(Exception exc) {
        k3.b.a aVarD = D();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().s(aVarD, exc);
        }
    }

    public final void onDroppedFrames(int i, long j2) {
        k3.b.a aVarZ = z();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().h(aVarZ, i, j2);
        }
    }

    @Override // j3.m0.b
    public void onIsPlayingChanged(boolean z) {
        k3.b.a aVarC = C();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().c(aVarC, z);
        }
    }

    @Override // j3.m0.b
    public final void onLoadingChanged(boolean z) {
        k3.b.a aVarC = C();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().L(aVarC, z);
        }
    }

    @Override // j3.m0.b
    public void onPlaybackSuppressionReasonChanged(int i) {
        k3.b.a aVarC = C();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().F(aVarC, i);
        }
    }

    @Override // j3.m0.b
    public final void onPlayerStateChanged(boolean z, int i) {
        k3.b.a aVarC = C();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().d(aVarC, z, i);
        }
    }

    @Override // j3.m0.b
    public final void onRepeatModeChanged(int i) {
        k3.b.a aVarC = C();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().p(aVarC, i);
        }
    }

    @Override // j3.m0.b
    public final void onShuffleModeEnabledChanged(boolean z) {
        k3.b.a aVarC = C();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().H(aVarC, z);
        }
    }

    public void onSurfaceSizeChanged(int i, int i2) {
        k3.b.a aVarD = D();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().z(aVarD, i, i2);
        }
    }

    public final void onVideoDecoderInitialized(String str, long j2, long j4) {
        k3.b.a aVarD = D();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().q(aVarD, 2, str, j4);
        }
    }

    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        k3.b.a aVarD = D();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().i(aVarD, i, i2, i3, f);
        }
    }

    public final void p(int i, @Nullable r.a aVar, b0.b bVar, b0.c cVar, IOException iOException, boolean z) {
        k3.b.a aVarB = B(i, aVar);
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().B(aVarB, bVar, cVar, iOException, z);
        }
    }

    public final void r(Format format) {
        k3.b.a aVarD = D();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().o(aVarD, 2, format);
        }
    }

    public final void s(int i, @Nullable r.a aVar, b0.b bVar, b0.c cVar) {
        k3.b.a aVarB = B(i, aVar);
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().G(aVarB, bVar, cVar);
        }
    }

    public final void t(int i, @Nullable r.a aVar, b0.c cVar) {
        k3.b.a aVarB = B(i, aVar);
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().C(aVarB, cVar);
        }
    }

    @Override // j3.m0.b
    public final void u(TrackGroupArray trackGroupArray, a5.c cVar) {
        k3.b.a aVarC = C();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().D(aVarC, trackGroupArray, cVar);
        }
    }

    public final void w(Format format) {
        k3.b.a aVarD = D();
        Iterator<k3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().o(aVarD, 1, format);
        }
    }

    public k3.b.a x(u0 u0Var, int i, @Nullable r.a aVar) {
        boolean z;
        if (u0Var.q()) {
            aVar = null;
        }
        r.a aVar2 = aVar;
        long jElapsedRealtime = this.b.elapsedRealtime();
        boolean z2 = true;
        if (u0Var == this.e.getCurrentTimeline() && i == this.e.getCurrentWindowIndex()) {
            z = true;
        } else {
            z = false;
        }
        long jA = 0;
        if (aVar2 != null && aVar2.b()) {
            if (!z || this.e.getCurrentAdGroupIndex() != aVar2.b || this.e.getCurrentAdIndexInAdGroup() != aVar2.c) {
                z2 = false;
            }
            if (z2) {
                jA = this.e.getCurrentPosition();
            }
        } else if (z) {
            jA = this.e.getContentPosition();
        } else if (!u0Var.q()) {
            jA = u0Var.n(i, this.c).a();
        }
        return new k3.b.a(jElapsedRealtime, u0Var, i, aVar2, jA, this.e.getCurrentPosition(), this.e.getTotalBufferedDuration());
    }
}
