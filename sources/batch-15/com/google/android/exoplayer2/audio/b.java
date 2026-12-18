package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import e5.h0;
import java.lang.reflect.Method;
import l3.m;

/* JADX INFO: compiled from: AudioTrackPositionTracker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class b {
    public long A;
    public boolean B;
    public long C;
    public long D;
    public final a a;
    public final long[] b;

    @Nullable
    public AudioTrack c;
    public int d;
    public int e;

    @Nullable
    public m f;
    public int g;
    public boolean h;
    public long i;
    public long j;
    public long k;

    @Nullable
    public Method l;
    public long m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public long r;
    public long s;
    public int t;
    public int u;
    public long v;
    public long w;
    public long x;
    public long y;
    public long z;

    /* JADX INFO: compiled from: AudioTrackPositionTracker.java */
    public interface a {
        void onInvalidLatency(long j);

        void onPositionFramesMismatch(long j, long j2, long j3, long j4);

        void onSystemTimeUsMismatch(long j, long j2, long j3, long j4);

        void onUnderrun(int i, long j);
    }

    public static boolean o(int i) {
        return h0.a < 23 && (i == 5 || i == 6);
    }

    public final boolean a() {
        return this.h && ((AudioTrack) e5.a.e(this.c)).getPlayState() == 2 && e() == 0;
    }

    public long d(boolean z) {
        long jF;
        if (((AudioTrack) e5.a.e(this.c)).getPlayState() == 3) {
            m();
        }
        long jNanoTime = System.nanoTime() / 1000;
        m mVar = (m) e5.a.e(this.f);
        boolean zD = mVar.d();
        if (zD) {
            jF = b(mVar.b()) + (jNanoTime - mVar.c());
        } else {
            jF = this.u == 0 ? f() : this.j + jNanoTime;
            if (!z) {
                jF = Math.max(0L, jF - this.m);
            }
        }
        if (this.B != zD) {
            this.D = this.A;
            this.C = this.z;
        }
        long j = jNanoTime - this.D;
        if (j < 1000000) {
            long j2 = this.C + j;
            long j3 = (j * 1000) / 1000000;
            jF = ((jF * j3) + ((1000 - j3) * j2)) / 1000;
        }
        this.A = jNanoTime;
        this.z = jF;
        this.B = zD;
        return jF;
    }

    public final long e() {
        AudioTrack audioTrack = (AudioTrack) e5.a.e(this.c);
        if (this.v != -9223372036854775807L) {
            return Math.min(this.y, this.x + ((((SystemClock.elapsedRealtime() * 1000) - this.v) * ((long) this.g)) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = 4294967295L & ((long) audioTrack.getPlaybackHeadPosition());
        if (this.h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.s = this.q;
            }
            playbackHeadPosition += this.s;
        }
        if (h0.a <= 29) {
            if (playbackHeadPosition == 0 && this.q > 0 && playState == 3) {
                if (this.w == -9223372036854775807L) {
                    this.w = SystemClock.elapsedRealtime();
                }
                return this.q;
            }
            this.w = -9223372036854775807L;
        }
        if (this.q > playbackHeadPosition) {
            this.r++;
        }
        this.q = playbackHeadPosition;
        return playbackHeadPosition + (this.r << 32);
    }

    public boolean i() {
        return ((AudioTrack) e5.a.e(this.c)).getPlayState() == 3;
    }

    public boolean j(long j) {
        return this.w != -9223372036854775807L && j > 0 && SystemClock.elapsedRealtime() - this.w >= 200;
    }

    public boolean k(long j) {
        a aVar;
        int playState = ((AudioTrack) e5.a.e(this.c)).getPlayState();
        if (this.h) {
            if (playState == 2) {
                this.n = false;
                return false;
            }
            if (playState == 1 && e() == 0) {
                return false;
            }
        }
        boolean z = this.n;
        boolean zH = h(j);
        this.n = zH;
        if (z && !zH && playState != 1 && (aVar = this.a) != null) {
            aVar.onUnderrun(this.e, j3.j.b(this.i));
        }
        return true;
    }

    public final void l(long j, long j2) {
        m mVar = (m) e5.a.e(this.f);
        if (mVar.e(j)) {
            long jC = mVar.c();
            long jB = mVar.b();
            if (Math.abs(jC - j) > 5000000) {
                this.a.onSystemTimeUsMismatch(jB, jC, j, j2);
                mVar.f();
            } else if (Math.abs(b(jB) - j2) <= 5000000) {
                mVar.a();
            } else {
                this.a.onPositionFramesMismatch(jB, jC, j, j2);
                mVar.f();
            }
        }
    }

    public final void n(long j) {
        Method method;
        if (!this.o || (method = this.l) == null || j - this.p < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) h0.i((Integer) method.invoke(e5.a.e(this.c), new Object[0]))).intValue()) * 1000) - this.i;
            this.m = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.m = jMax;
            if (jMax > 5000000) {
                this.a.onInvalidLatency(jMax);
                this.m = 0L;
            }
        } catch (Exception unused) {
            this.l = null;
        }
        this.p = j;
    }

    public final void r() {
        this.j = 0L;
        this.u = 0;
        this.t = 0;
        this.k = 0L;
        this.A = 0L;
        this.D = 0L;
    }

    public void s(AudioTrack audioTrack, int i, int i2, int i3) {
        this.c = audioTrack;
        this.d = i2;
        this.e = i3;
        this.f = new m(audioTrack);
        this.g = audioTrack.getSampleRate();
        this.h = o(i);
        boolean Z = h0.Z(i);
        this.o = Z;
        this.i = Z ? b(i3 / i2) : -9223372036854775807L;
        this.q = 0L;
        this.r = 0L;
        this.s = 0L;
        this.n = false;
        this.v = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.p = 0L;
        this.m = 0L;
    }

    public void t() {
        ((m) e5.a.e(this.f)).g();
    }

    public b(a aVar) {
        this.a = (a) e5.a.e(aVar);
        if (h0.a >= 18) {
            try {
                this.l = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.b = new long[10];
    }

    public final long b(long j) {
        return (j * 1000000) / ((long) this.g);
    }

    public int c(long j) {
        return this.e - ((int) (j - (e() * ((long) this.d))));
    }

    public final long f() {
        return b(e());
    }

    public void g(long j) {
        this.x = e();
        this.v = SystemClock.elapsedRealtime() * 1000;
        this.y = j;
    }

    public boolean h(long j) {
        if (j <= e() && !a()) {
            return false;
        }
        return true;
    }

    public final void m() {
        long jF = f();
        if (jF == 0) {
            return;
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.k >= 30000) {
            long[] jArr = this.b;
            int i = this.t;
            jArr[i] = jF - jNanoTime;
            this.t = (i + 1) % 10;
            int i2 = this.u;
            if (i2 < 10) {
                this.u = i2 + 1;
            }
            this.k = jNanoTime;
            this.j = 0L;
            int i3 = 0;
            while (true) {
                int i5 = this.u;
                if (i3 >= i5) {
                    break;
                }
                this.j += this.b[i3] / ((long) i5);
                i3++;
            }
        }
        if (this.h) {
            return;
        }
        l(jNanoTime, jF);
        n(jNanoTime);
    }

    public boolean p() {
        r();
        if (this.v == -9223372036854775807L) {
            ((m) e5.a.e(this.f)).g();
            return true;
        }
        return false;
    }

    public void q() {
        r();
        this.c = null;
        this.f = null;
    }
}
