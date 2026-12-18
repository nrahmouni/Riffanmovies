package j3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;

/* JADX INFO: compiled from: DefaultMediaClock.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class h implements e5.m {
    public final e5.z a;
    public final a b;

    @Nullable
    public o0 c;

    @Nullable
    public e5.m d;
    public boolean e = true;
    public boolean f;

    /* JADX INFO: compiled from: DefaultMediaClock.java */
    public interface a {
        void b(k0 k0Var);
    }

    public void f() {
        this.f = true;
        this.a.c();
    }

    public void g() {
        this.f = false;
        this.a.d();
    }

    public void a(o0 o0Var) {
        if (o0Var == this.c) {
            this.d = null;
            this.c = null;
            this.e = true;
        }
    }

    public void b(k0 k0Var) {
        e5.m mVar = this.d;
        if (mVar != null) {
            mVar.b(k0Var);
            k0Var = this.d.getPlaybackParameters();
        }
        this.a.b(k0Var);
    }

    public void d(long j4) {
        this.a.a(j4);
    }

    public final boolean e(boolean z) {
        o0 o0Var = this.c;
        return o0Var == null || o0Var.isEnded() || (!this.c.isReady() && (z || this.c.hasReadStreamToEnd()));
    }

    public k0 getPlaybackParameters() {
        e5.m mVar = this.d;
        return mVar != null ? mVar.getPlaybackParameters() : this.a.getPlaybackParameters();
    }

    public long getPositionUs() {
        return this.e ? this.a.getPositionUs() : this.d.getPositionUs();
    }

    public h(a aVar, e5.b bVar) {
        this.b = aVar;
        this.a = new e5.z(bVar);
    }

    public void c(o0 o0Var) throws ExoPlaybackException {
        e5.m mVar;
        e5.m mediaClock = o0Var.getMediaClock();
        if (mediaClock != null && mediaClock != (mVar = this.d)) {
            if (mVar == null) {
                this.d = mediaClock;
                this.c = o0Var;
                mediaClock.b(this.a.getPlaybackParameters());
                return;
            }
            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
    }

    public long h(boolean z) {
        i(z);
        return getPositionUs();
    }

    public final void i(boolean z) {
        if (e(z)) {
            this.e = true;
            if (this.f) {
                this.a.c();
                return;
            }
            return;
        }
        long positionUs = this.d.getPositionUs();
        if (this.e) {
            if (positionUs < this.a.getPositionUs()) {
                this.a.d();
                return;
            } else {
                this.e = false;
                if (this.f) {
                    this.a.c();
                }
            }
        }
        this.a.a(positionUs);
        k0 playbackParameters = this.d.getPlaybackParameters();
        if (!playbackParameters.equals(this.a.getPlaybackParameters())) {
            this.a.b(playbackParameters);
            this.b.b(playbackParameters);
        }
    }
}
