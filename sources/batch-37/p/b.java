package p;

import a5.c;
import c5.i;
import com.google.android.exoplayer2.source.TrackGroupArray;
import e5.h0;
import j3.f0;
import j3.j;
import j3.o0;

/* JADX INFO: compiled from: MyDefaultLoadControl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b implements f0 {
    public final i a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final int g;
    public final boolean h;
    public final long i;
    public final boolean j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f19l;
    public boolean m;

    public b() {
        this(new i(true, 65536));
    }

    public static boolean e(o0[] o0VarArr, c cVar) {
        for (int i = 0; i < o0VarArr.length; i++) {
            if (o0VarArr[i].getTrackType() == 2 && cVar.a(i) != null) {
                return true;
            }
        }
        return false;
    }

    public int c(o0[] o0VarArr, c cVar) {
        int iD = 0;
        for (int i = 0; i < o0VarArr.length; i++) {
            if (cVar.a(i) != null) {
                iD += d(o0VarArr[i].getTrackType());
            }
        }
        return iD;
    }

    public final void f(boolean z) {
        this.k = 0;
        this.f19l = false;
        if (z) {
            this.a.d();
        }
    }

    public void onPrepared() {
        f(false);
    }

    public void onReleased() {
        f(true);
    }

    public void onStopped() {
        f(true);
    }

    @Deprecated
    public b(i iVar) {
        this(iVar, 10000, 20000, 20000, 2500, 5000, -1, true, 0, false);
    }

    public static void b(int i, int i2, String str, String str2) {
        e5.a.b(i >= i2, str + " cannot be less than " + str2);
    }

    public static int d(int i) {
        switch (i) {
            case 0:
                return 36438016;
            case 1:
                return 3538944;
            case 2:
                return 32768000;
            case 3:
            case 4:
            case 5:
                return 131072;
            case 6:
                return 0;
            default:
                throw new IllegalArgumentException();
        }
    }

    public c5.b getAllocator() {
        return this.a;
    }

    public long getBackBufferDurationUs() {
        return this.i;
    }

    public boolean retainBackBufferFromKeyframe() {
        return this.j;
    }

    public boolean shouldContinueLoading(long j, float f) {
        boolean z = true;
        boolean z3 = this.a.c() >= this.k;
        long jMin = this.m ? this.c : this.b;
        if (f > 1.0f) {
            jMin = Math.min(h0.J(jMin, f), this.d);
        }
        if (j < jMin) {
            if (!this.h && z3) {
                z = false;
            }
            this.f19l = z;
        } else if (j >= this.d || z3) {
            this.f19l = false;
        }
        return this.f19l;
    }

    public b(i iVar, int i, int i2, int i3, int i4, int i5, int i6, boolean z, int i7, boolean z3) {
        b(i4, 0, "bufferForPlaybackMs", "0");
        b(i5, 0, "bufferForPlaybackAfterRebufferMs", "0");
        b(i, i4, "minBufferAudioMs", "bufferForPlaybackMs");
        b(i2, i4, "minBufferVideoMs", "bufferForPlaybackMs");
        b(i, i5, "minBufferAudioMs", "bufferForPlaybackAfterRebufferMs");
        b(i2, i5, "minBufferVideoMs", "bufferForPlaybackAfterRebufferMs");
        b(i3, i, "maxBufferMs", "minBufferAudioMs");
        b(i3, i2, "maxBufferMs", "minBufferVideoMs");
        b(i7, 0, "backBufferDurationMs", "0");
        this.a = iVar;
        this.b = j.a(i);
        this.c = j.a(i2);
        this.d = j.a(i3);
        this.e = j.a(i4);
        this.f = j.a(i5);
        this.g = i6;
        this.h = z;
        this.i = j.a(i7);
        this.j = z3;
    }

    public void a(o0[] o0VarArr, TrackGroupArray trackGroupArray, c cVar) {
        this.m = e(o0VarArr, cVar);
        int iC = this.g;
        if (iC == -1) {
            iC = c(o0VarArr, cVar);
        }
        this.k = iC;
        this.a.e(iC);
    }

    public boolean shouldStartPlayback(long j, float f, boolean z) {
        long j2;
        long jO = h0.O(j, f);
        if (z) {
            j2 = this.f;
        } else {
            j2 = this.e;
        }
        if (j2 > 0 && jO < j2 && (this.h || this.a.c() < this.k)) {
            return false;
        }
        return true;
    }
}
