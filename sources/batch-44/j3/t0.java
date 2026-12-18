package j3;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: SimpleExoPlayer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class t0 extends d implements m0.d, m0.c {
    public int A;

    @Nullable
    public m3.d B;

    @Nullable
    public m3.d C;
    public int D;
    public l3.d E;
    public float F;

    @Nullable
    public i4.r G;
    public List<r4.b> H;
    public boolean I;

    @Nullable
    public e5.u J;
    public boolean K;
    public boolean L;
    public final o0[] b;
    public final s c;
    public final Handler d;
    public final b e;
    public final CopyOnWriteArraySet<f5.i> f;
    public final CopyOnWriteArraySet<l3.f> g;
    public final CopyOnWriteArraySet<r4.j> h;
    public final CopyOnWriteArraySet<a4.d> i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CopyOnWriteArraySet<f5.q> f9j;
    public final CopyOnWriteArraySet<com.google.android.exoplayer2.audio.a> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c5.c f10l;
    public final k3.a m;
    public final j3.a n;
    public final c o;
    public final v0 p;
    public final w0 q;

    @Nullable
    public Format r;

    @Nullable
    public Format s;

    @Nullable
    public f5.e t;

    @Nullable
    public Surface u;
    public boolean v;
    public int w;

    @Nullable
    public SurfaceHolder x;

    @Nullable
    public TextureView y;
    public int z;

    /* JADX INFO: compiled from: SimpleExoPlayer.java */
    public final class b implements f5.q, com.google.android.exoplayer2.audio.a, r4.j, a4.d, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, c.b, j3.a.b, m0.b {
        public b() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        public void e(m3.d dVar) {
            t0.this.C = dVar;
            Iterator it = t0.this.k.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.a) it.next()).e(dVar);
            }
        }

        public void executePlayerCommand(int i) {
            t0 t0Var = t0.this;
            t0Var.Z(t0Var.getPlayWhenReady(), i);
        }

        public void g(m3.d dVar) {
            Iterator it = t0.this.k.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.a) it.next()).g(dVar);
            }
            t0.this.s = null;
            t0.this.C = null;
            t0.this.D = 0;
        }

        public void h(m3.d dVar) {
            t0.this.B = dVar;
            Iterator it = t0.this.f9j.iterator();
            while (it.hasNext()) {
                ((f5.q) it.next()).h(dVar);
            }
        }

        public void k(m3.d dVar) {
            Iterator it = t0.this.f9j.iterator();
            while (it.hasNext()) {
                ((f5.q) it.next()).k(dVar);
            }
            t0.this.r = null;
            t0.this.B = null;
        }

        public void o(Metadata metadata) {
            Iterator it = t0.this.i.iterator();
            while (it.hasNext()) {
                ((a4.d) it.next()).o(metadata);
            }
        }

        public void onAudioBecomingNoisy() {
            t0.this.setPlayWhenReady(false);
        }

        public void onAudioDecoderInitialized(String str, long j2, long j5) {
            Iterator it = t0.this.k.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.a) it.next()).onAudioDecoderInitialized(str, j2, j5);
            }
        }

        public void onAudioSessionId(int i) {
            if (t0.this.D == i) {
                return;
            }
            t0.this.D = i;
            for (l3.f fVar : t0.this.g) {
                if (!t0.this.k.contains(fVar)) {
                    fVar.onAudioSessionId(i);
                }
            }
            Iterator it = t0.this.k.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.a) it.next()).onAudioSessionId(i);
            }
        }

        public void onAudioSinkUnderrun(int i, long j2, long j5) {
            Iterator it = t0.this.k.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.a) it.next()).onAudioSinkUnderrun(i, j2, j5);
            }
        }

        public void onCues(List<r4.b> list) {
            t0.this.H = list;
            Iterator it = t0.this.h.iterator();
            while (it.hasNext()) {
                ((r4.j) it.next()).onCues(list);
            }
        }

        public void onDroppedFrames(int i, long j2) {
            Iterator it = t0.this.f9j.iterator();
            while (it.hasNext()) {
                ((f5.q) it.next()).onDroppedFrames(i, j2);
            }
        }

        public void onLoadingChanged(boolean z) {
            if (t0.this.J != null) {
                if (z && !t0.this.K) {
                    t0.this.J.a(0);
                    t0.this.K = true;
                } else {
                    if (z || !t0.this.K) {
                        return;
                    }
                    t0.this.J.b(0);
                    t0.this.K = false;
                }
            }
        }

        public void onPlayerStateChanged(boolean z, int i) {
            t0.this.a0();
        }

        public void onRenderedFirstFrame(Surface surface) {
            if (t0.this.u == surface) {
                Iterator it = t0.this.f.iterator();
                while (it.hasNext()) {
                    ((f5.i) it.next()).onRenderedFirstFrame();
                }
            }
            Iterator it2 = t0.this.f9j.iterator();
            while (it2.hasNext()) {
                ((f5.q) it2.next()).onRenderedFirstFrame(surface);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            t0.this.Y(new Surface(surfaceTexture), true);
            t0.this.P(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            t0.this.Y(null, true);
            t0.this.P(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            t0.this.P(i, i2);
        }

        public void onVideoDecoderInitialized(String str, long j2, long j5) {
            Iterator it = t0.this.f9j.iterator();
            while (it.hasNext()) {
                ((f5.q) it.next()).onVideoDecoderInitialized(str, j2, j5);
            }
        }

        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            for (f5.i iVar : t0.this.f) {
                if (!t0.this.f9j.contains(iVar)) {
                    iVar.onVideoSizeChanged(i, i2, i3, f);
                }
            }
            Iterator it = t0.this.f9j.iterator();
            while (it.hasNext()) {
                ((f5.q) it.next()).onVideoSizeChanged(i, i2, i3, f);
            }
        }

        public void r(Format format) {
            t0.this.r = format;
            Iterator it = t0.this.f9j.iterator();
            while (it.hasNext()) {
                ((f5.q) it.next()).r(format);
            }
        }

        public void setVolumeMultiplier(float f) {
            t0.this.T();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            t0.this.P(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            t0.this.Y(surfaceHolder.getSurface(), false);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            t0.this.Y(null, false);
            t0.this.P(0, 0);
        }

        public void w(Format format) {
            t0.this.s = format;
            Iterator it = t0.this.k.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.a) it.next()).w(format);
            }
        }
    }

    public final void Z(boolean z, int i) {
        int i2 = 0;
        boolean z2 = z && i != -1;
        if (z2 && i != 1) {
            i2 = 1;
        }
        this.c.S(z2, i2);
    }

    @Nullable
    public m0.c getTextComponent() {
        return this;
    }

    @Nullable
    public m0.d getVideoComponent() {
        return this;
    }

    @Deprecated
    public t0(Context context, r0 r0Var, a5.d dVar, f0 f0Var, @Nullable com.google.android.exoplayer2.drm.a<n3.j> aVar, c5.c cVar, k3.a aVar2, e5.b bVar, Looper looper) {
        this.f10l = cVar;
        this.m = aVar2;
        b bVar2 = new b();
        this.e = bVar2;
        CopyOnWriteArraySet<f5.i> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        this.f = copyOnWriteArraySet;
        CopyOnWriteArraySet<l3.f> copyOnWriteArraySet2 = new CopyOnWriteArraySet<>();
        this.g = copyOnWriteArraySet2;
        this.h = new CopyOnWriteArraySet<>();
        this.i = new CopyOnWriteArraySet<>();
        CopyOnWriteArraySet<f5.q> copyOnWriteArraySet3 = new CopyOnWriteArraySet<>();
        this.f9j = copyOnWriteArraySet3;
        CopyOnWriteArraySet<com.google.android.exoplayer2.audio.a> copyOnWriteArraySet4 = new CopyOnWriteArraySet<>();
        this.k = copyOnWriteArraySet4;
        Handler handler = new Handler(looper);
        this.d = handler;
        o0[] o0VarArrA = r0Var.a(handler, bVar2, bVar2, bVar2, bVar2, aVar);
        this.b = o0VarArrA;
        this.F = 1.0f;
        this.D = 0;
        this.E = l3.d.f;
        this.w = 1;
        this.H = Collections.emptyList();
        s sVar = new s(o0VarArrA, dVar, f0Var, cVar, bVar, looper);
        this.c = sVar;
        aVar2.G(sVar);
        sVar.a(aVar2);
        sVar.a(bVar2);
        copyOnWriteArraySet3.add(aVar2);
        copyOnWriteArraySet.add(aVar2);
        copyOnWriteArraySet4.add(aVar2);
        copyOnWriteArraySet2.add(aVar2);
        I(aVar2);
        cVar.f(handler, aVar2);
        if (aVar instanceof DefaultDrmSessionManager) {
            ((DefaultDrmSessionManager) aVar).i(handler, aVar2);
        }
        this.n = new j3.a(context, handler, bVar2);
        this.o = new c(context, handler, bVar2);
        this.p = new v0(context);
        this.q = new w0(context);
    }

    public void I(a4.d dVar) {
        this.i.add(dVar);
    }

    public Looper L() {
        return this.c.v();
    }

    public a5.d O() {
        return this.c.B();
    }

    public final void P(int i, int i2) {
        if (i == this.z && i2 == this.A) {
            return;
        }
        this.z = i;
        this.A = i2;
        Iterator<f5.i> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onSurfaceSizeChanged(i, i2);
        }
    }

    public final void S() {
        TextureView textureView = this.y;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.e) {
                e5.k.h("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.y.setSurfaceTextureListener(null);
            }
            this.y = null;
        }
        SurfaceHolder surfaceHolder = this.x;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.e);
            this.x = null;
        }
    }

    public final void T() {
        float f = this.F * this.o.f();
        for (o0 o0Var : this.b) {
            if (o0Var.getTrackType() == 1) {
                this.c.u(o0Var).m(2).l(Float.valueOf(f)).k();
            }
        }
    }

    public final void V(@Nullable f5.e eVar) {
        for (o0 o0Var : this.b) {
            if (o0Var.getTrackType() == 2) {
                this.c.u(o0Var).m(8).l(eVar).k();
            }
        }
        this.t = eVar;
    }

    public final void Y(@Nullable Surface surface, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (o0 o0Var : this.b) {
            if (o0Var.getTrackType() == 2) {
                arrayList.add(this.c.u(o0Var).m(1).l(surface).k());
            }
        }
        Surface surface2 = this.u;
        if (surface2 != null && surface2 != surface) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((n0) it.next()).a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            if (this.v) {
                this.u.release();
            }
        }
        this.u = surface;
        this.v = z;
    }

    public void b(f5.i iVar) {
        this.f.remove(iVar);
    }

    public void c(r4.j jVar) {
        if (!this.H.isEmpty()) {
            jVar.onCues(this.H);
        }
        this.h.add(jVar);
    }

    public void clearVideoSurfaceView(@Nullable SurfaceView surfaceView) {
        K(surfaceView == null ? null : surfaceView.getHolder());
    }

    public void d(f5.i iVar) {
        this.f.add(iVar);
    }

    public void f(r4.j jVar) {
        this.h.remove(jVar);
    }

    public void setVideoSurfaceView(@Nullable SurfaceView surfaceView) {
        X(surfaceView == null ? null : surfaceView.getHolder());
    }

    public void J() {
        b0();
        V(null);
    }

    public void K(@Nullable SurfaceHolder surfaceHolder) {
        b0();
        if (surfaceHolder != null && surfaceHolder == this.x) {
            X(null);
        }
    }

    @Nullable
    public ExoPlaybackException M() {
        b0();
        return this.c.y();
    }

    public k0 N() {
        b0();
        return this.c.z();
    }

    public void Q(i4.r rVar, boolean z, boolean z2) {
        b0();
        i4.r rVar2 = this.G;
        if (rVar2 != null) {
            rVar2.k(this.m);
            this.m.F();
        }
        this.G = rVar;
        rVar.d(this.d, this.m);
        boolean playWhenReady = getPlayWhenReady();
        Z(playWhenReady, this.o.n(playWhenReady, 2));
        this.c.Q(rVar, z, z2);
    }

    public void R() {
        b0();
        this.n.b(false);
        this.p.a(false);
        this.q.a(false);
        this.o.h();
        this.c.R();
        S();
        Surface surface = this.u;
        if (surface != null) {
            if (this.v) {
                surface.release();
            }
            this.u = null;
        }
        i4.r rVar = this.G;
        if (rVar != null) {
            rVar.k(this.m);
            this.G = null;
        }
        if (this.K) {
            ((e5.u) e5.a.e(this.J)).b(0);
            this.K = false;
        }
        this.f10l.c(this.m);
        this.H = Collections.emptyList();
        this.L = true;
    }

    public void U(@Nullable k0 k0Var) {
        b0();
        this.c.T(k0Var);
    }

    public void W(@Nullable Surface surface) {
        b0();
        S();
        if (surface != null) {
            J();
        }
        int i = 0;
        Y(surface, false);
        if (surface != null) {
            i = -1;
        }
        P(i, i);
    }

    public void X(@Nullable SurfaceHolder surfaceHolder) {
        b0();
        S();
        if (surfaceHolder != null) {
            J();
        }
        this.x = surfaceHolder;
        if (surfaceHolder == null) {
            Y(null, false);
            P(0, 0);
            return;
        }
        surfaceHolder.addCallback(this.e);
        Surface surface = surfaceHolder.getSurface();
        if (surface != null && surface.isValid()) {
            Y(surface, false);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            P(surfaceFrame.width(), surfaceFrame.height());
        } else {
            Y(null, false);
            P(0, 0);
        }
    }

    public void a(m0.b bVar) {
        b0();
        this.c.a(bVar);
    }

    public final void a0() {
        int playbackState = getPlaybackState();
        if (playbackState != 1) {
            if (playbackState != 2 && playbackState != 3) {
                if (playbackState != 4) {
                    throw new IllegalStateException();
                }
            } else {
                this.p.a(getPlayWhenReady());
                this.q.a(getPlayWhenReady());
                return;
            }
        }
        this.p.a(false);
        this.q.a(false);
    }

    public final void b0() {
        IllegalStateException illegalStateException;
        if (Looper.myLooper() != L()) {
            if (this.I) {
                illegalStateException = null;
            } else {
                illegalStateException = new IllegalStateException();
            }
            e5.k.i("SimpleExoPlayer", "Player is accessed on the wrong thread. See https://exoplayer.dev/issues/player-accessed-on-wrong-thread", illegalStateException);
            this.I = true;
        }
    }

    public void clearVideoTextureView(@Nullable TextureView textureView) {
        b0();
        if (textureView != null && textureView == this.y) {
            setVideoTextureView(null);
        }
    }

    public void e(m0.b bVar) {
        b0();
        this.c.e(bVar);
    }

    public long getBufferedPosition() {
        b0();
        return this.c.getBufferedPosition();
    }

    public long getContentPosition() {
        b0();
        return this.c.getContentPosition();
    }

    public int getCurrentAdGroupIndex() {
        b0();
        return this.c.getCurrentAdGroupIndex();
    }

    public int getCurrentAdIndexInAdGroup() {
        b0();
        return this.c.getCurrentAdIndexInAdGroup();
    }

    public long getCurrentPosition() {
        b0();
        return this.c.getCurrentPosition();
    }

    public u0 getCurrentTimeline() {
        b0();
        return this.c.getCurrentTimeline();
    }

    public TrackGroupArray getCurrentTrackGroups() {
        b0();
        return this.c.getCurrentTrackGroups();
    }

    public a5.c getCurrentTrackSelections() {
        b0();
        return this.c.getCurrentTrackSelections();
    }

    public int getCurrentWindowIndex() {
        b0();
        return this.c.getCurrentWindowIndex();
    }

    public long getDuration() {
        b0();
        return this.c.getDuration();
    }

    public boolean getPlayWhenReady() {
        b0();
        return this.c.getPlayWhenReady();
    }

    public int getPlaybackState() {
        b0();
        return this.c.getPlaybackState();
    }

    public int getPlaybackSuppressionReason() {
        b0();
        return this.c.getPlaybackSuppressionReason();
    }

    public int getRendererType(int i) {
        b0();
        return this.c.getRendererType(i);
    }

    public int getRepeatMode() {
        b0();
        return this.c.getRepeatMode();
    }

    public boolean getShuffleModeEnabled() {
        b0();
        return this.c.getShuffleModeEnabled();
    }

    public long getTotalBufferedDuration() {
        b0();
        return this.c.getTotalBufferedDuration();
    }

    public boolean isPlayingAd() {
        b0();
        return this.c.isPlayingAd();
    }

    public void seekTo(int i, long j2) {
        b0();
        this.m.E();
        this.c.seekTo(i, j2);
    }

    public void setPlayWhenReady(boolean z) {
        b0();
        Z(z, this.o.n(z, getPlaybackState()));
    }

    public void setRepeatMode(int i) {
        b0();
        this.c.setRepeatMode(i);
    }

    public void setShuffleModeEnabled(boolean z) {
        b0();
        this.c.setShuffleModeEnabled(z);
    }

    public void setVideoTextureView(@Nullable TextureView textureView) {
        SurfaceTexture surfaceTexture;
        b0();
        S();
        if (textureView != null) {
            J();
        }
        this.y = textureView;
        if (textureView == null) {
            Y(null, true);
            P(0, 0);
            return;
        }
        if (textureView.getSurfaceTextureListener() != null) {
            e5.k.h("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.e);
        if (textureView.isAvailable()) {
            surfaceTexture = textureView.getSurfaceTexture();
        } else {
            surfaceTexture = null;
        }
        if (surfaceTexture == null) {
            Y(null, true);
            P(0, 0);
        } else {
            Y(new Surface(surfaceTexture), true);
            P(textureView.getWidth(), textureView.getHeight());
        }
    }

    public void stop(boolean z) {
        b0();
        this.o.n(getPlayWhenReady(), 1);
        this.c.stop(z);
        i4.r rVar = this.G;
        if (rVar != null) {
            rVar.k(this.m);
            this.m.F();
            if (z) {
                this.G = null;
            }
        }
        this.H = Collections.emptyList();
    }
}
