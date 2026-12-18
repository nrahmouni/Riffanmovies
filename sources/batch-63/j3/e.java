package j3;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import java.io.IOException;

/* JADX INFO: compiled from: BaseRenderer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class e implements o0, p0 {
    public final int a;
    public q0 c;
    public int d;
    public int e;
    public i4.i0 f;
    public Format[] g;
    public long h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8k;
    public final e0 b = new e0();
    public long i = Long.MIN_VALUE;

    public final p0 getCapabilities() {
        return this;
    }

    @Nullable
    public e5.m getMediaClock() {
        return null;
    }

    public void handleMessage(int i, @Nullable Object obj) throws ExoPlaybackException {
    }

    public abstract void n();

    public void o(boolean z) throws ExoPlaybackException {
    }

    public abstract void p(long j2, boolean z) throws ExoPlaybackException;

    public void q() {
    }

    public void r() throws ExoPlaybackException {
    }

    public final void resetPosition(long j2) throws ExoPlaybackException {
        this.f7j = false;
        this.i = j2;
        p(j2, false);
    }

    public void s() throws ExoPlaybackException {
    }

    public final void setCurrentStreamFinal() {
        this.f7j = true;
    }

    public int supportsMixedMimeTypeAdaptation() throws ExoPlaybackException {
        return 0;
    }

    public void t(Format[] formatArr, long j2) throws ExoPlaybackException {
    }

    public static boolean w(@Nullable com.google.android.exoplayer2.drm.a<?> aVar, @Nullable DrmInitData drmInitData) {
        if (drmInitData == null) {
            return true;
        }
        if (aVar == null) {
            return false;
        }
        return aVar.b(drmInitData);
    }

    public final void d(Format[] formatArr, i4.i0 i0Var, long j2) throws ExoPlaybackException {
        e5.a.f(!this.f7j);
        this.f = i0Var;
        this.i = j2;
        this.g = formatArr;
        this.h = j2;
        t(formatArr, j2);
    }

    public final void disable() {
        e5.a.f(this.e == 1);
        this.b.a();
        this.e = 0;
        this.f = null;
        this.g = null;
        this.f7j = false;
        n();
    }

    public final void e(q0 q0Var, Format[] formatArr, i4.i0 i0Var, long j2, boolean z, long j4) throws ExoPlaybackException {
        e5.a.f(this.e == 0);
        this.c = q0Var;
        this.e = 1;
        o(z);
        d(formatArr, i0Var, j4);
        p(j2, z);
    }

    public final ExoPlaybackException g(Exception exc, @Nullable Format format) {
        int formatSupport;
        if (format == null || this.f8k) {
            formatSupport = 4;
        } else {
            this.f8k = true;
            try {
                formatSupport = p0.getFormatSupport(a(format));
                this.f8k = false;
            } catch (ExoPlaybackException unused) {
                this.f8k = false;
                formatSupport = 4;
            } catch (Throwable th) {
                this.f8k = false;
                throw th;
            }
        }
        return ExoPlaybackException.createForRenderer(exc, j(), format, formatSupport);
    }

    public final long getReadingPositionUs() {
        return this.i;
    }

    public final int getState() {
        return this.e;
    }

    @Nullable
    public final i4.i0 getStream() {
        return this.f;
    }

    public final int getTrackType() {
        return this.a;
    }

    public final q0 h() {
        return this.c;
    }

    public final boolean hasReadStreamToEnd() {
        return this.i == Long.MIN_VALUE;
    }

    public final e0 i() {
        this.b.a();
        return this.b;
    }

    public final boolean isCurrentStreamFinal() {
        return this.f7j;
    }

    public final int j() {
        return this.d;
    }

    public final Format[] k() {
        return this.g;
    }

    @Nullable
    public final <T extends n3.i> DrmSession<T> l(@Nullable Format format, Format format2, @Nullable com.google.android.exoplayer2.drm.a<T> aVar, @Nullable DrmSession<T> drmSession) throws ExoPlaybackException {
        DrmSession<T> drmSessionE = null;
        if (!(!e5.h0.c(format2.l, format == null ? null : format.l))) {
            return drmSession;
        }
        if (format2.l != null) {
            if (aVar == null) {
                throw g(new IllegalStateException("Media requires a DrmSessionManager"), format2);
            }
            drmSessionE = aVar.e((Looper) e5.a.e(Looper.myLooper()), format2.l);
        }
        if (drmSession != null) {
            drmSession.release();
        }
        return drmSessionE;
    }

    public final void maybeThrowStreamError() throws IOException {
        this.f.maybeThrowError();
    }

    public final void reset() {
        e5.a.f(this.e == 0);
        this.b.a();
        q();
    }

    public final void setIndex(int i) {
        this.d = i;
    }

    public final void start() throws ExoPlaybackException {
        e5.a.f(this.e == 1);
        this.e = 2;
        r();
    }

    public final void stop() throws ExoPlaybackException {
        e5.a.f(this.e == 2);
        this.e = 1;
        s();
    }

    public final int u(e0 e0Var, m3.e eVar, boolean z) {
        int iB = this.f.b(e0Var, eVar, z);
        if (iB == -4) {
            if (eVar.isEndOfStream()) {
                this.i = Long.MIN_VALUE;
                return this.f7j ? -4 : -3;
            }
            long j2 = eVar.d + this.h;
            eVar.d = j2;
            this.i = Math.max(this.i, j2);
        } else if (iB == -5) {
            Format format = e0Var.c;
            long j4 = format.m;
            if (j4 != Long.MAX_VALUE) {
                e0Var.c = format.l(j4 + this.h);
            }
        }
        return iB;
    }

    public int v(long j2) {
        return this.f.skipData(j2 - this.h);
    }

    public e(int i) {
        this.a = i;
    }

    public final boolean m() {
        if (hasReadStreamToEnd()) {
            return this.f7j;
        }
        return this.f.isReady();
    }
}
