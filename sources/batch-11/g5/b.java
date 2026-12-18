package g5;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import e5.h0;
import e5.r;
import j3.e;
import j3.p0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: CameraMotionRenderer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b extends e {
    public final m3.e l;
    public final r m;
    public long n;

    @Nullable
    public a o;
    public long p;

    public b() {
        super(5);
        this.l = new m3.e(1);
        this.m = new r();
    }

    public void handleMessage(int i, @Nullable Object obj) throws ExoPlaybackException {
        if (i == 7) {
            this.o = (a) obj;
        } else {
            super.handleMessage(i, obj);
        }
    }

    public boolean isReady() {
        return true;
    }

    public int a(Format format) {
        return "application/x-camera-motion".equals(format.i) ? p0.create(4) : p0.create(0);
    }

    public void t(Format[] formatArr, long j) throws ExoPlaybackException {
        this.n = j;
    }

    public final void y() {
        this.p = 0L;
        a aVar = this.o;
        if (aVar != null) {
            aVar.onCameraMotionReset();
        }
    }

    public boolean isEnded() {
        return hasReadStreamToEnd();
    }

    public void n() {
        y();
    }

    public void p(long j, boolean z) throws ExoPlaybackException {
        y();
    }

    public void render(long j, long j2) throws ExoPlaybackException {
        float[] fArrX;
        while (!hasReadStreamToEnd() && this.p < 100000 + j) {
            this.l.clear();
            if (u(i(), this.l, false) == -4 && !this.l.isEndOfStream()) {
                this.l.c();
                m3.e eVar = this.l;
                this.p = eVar.d;
                if (this.o != null && (fArrX = x((ByteBuffer) h0.i(eVar.b))) != null) {
                    ((a) h0.i(this.o)).onCameraMotion(this.p - this.n, fArrX);
                }
            } else {
                return;
            }
        }
    }

    @Nullable
    public final float[] x(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.m.J(byteBuffer.array(), byteBuffer.limit());
        this.m.L(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = Float.intBitsToFloat(this.m.m());
        }
        return fArr;
    }
}
