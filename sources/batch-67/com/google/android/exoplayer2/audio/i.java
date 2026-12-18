package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import e5.h0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import l3.p;

/* JADX INFO: compiled from: SonicAudioProcessor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class i implements AudioProcessor {
    public int b;
    public float c = 1.0f;
    public float d = 1.0f;
    public AudioProcessor.a e;
    public AudioProcessor.a f;
    public AudioProcessor.a g;
    public AudioProcessor.a h;
    public boolean i;

    @Nullable
    public p j;
    public ByteBuffer k;
    public ShortBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public long b(long j) {
        long j2 = this.o;
        if (j2 < 1024) {
            return (long) (((double) this.c) * j);
        }
        int i = this.h.a;
        int i2 = this.g.a;
        return i == i2 ? h0.r0(j, this.n, j2) : h0.r0(j, this.n * ((long) i), j2 * ((long) i2));
    }

    public AudioProcessor.a a(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        int i = this.b;
        if (i == -1) {
            i = aVar.a;
        }
        this.e = aVar;
        AudioProcessor.a aVar2 = new AudioProcessor.a(i, aVar.b, 2);
        this.f = aVar2;
        this.i = true;
        return aVar2;
    }

    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.m;
        this.m = AudioProcessor.a;
        return byteBuffer;
    }

    public boolean isActive() {
        return this.f.a != -1 && (Math.abs(this.c - 1.0f) >= 0.01f || Math.abs(this.d - 1.0f) >= 0.01f || this.f.a != this.e.a);
    }

    public boolean isEnded() {
        p pVar;
        return this.p && ((pVar = this.j) == null || pVar.k() == 0);
    }

    public void queueEndOfStream() {
        p pVar = this.j;
        if (pVar != null) {
            pVar.r();
        }
        this.p = true;
    }

    public void queueInput(ByteBuffer byteBuffer) {
        p pVar = (p) e5.a.e(this.j);
        if (byteBuffer.hasRemaining()) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.n += (long) iRemaining;
            pVar.s(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
        int iK = pVar.k();
        if (iK > 0) {
            if (this.k.capacity() < iK) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iK).order(ByteOrder.nativeOrder());
                this.k = byteBufferOrder;
                this.l = byteBufferOrder.asShortBuffer();
            } else {
                this.k.clear();
                this.l.clear();
            }
            pVar.j(this.l);
            this.o += (long) iK;
            this.k.limit(iK);
            this.m = this.k;
        }
    }

    public void reset() {
        this.c = 1.0f;
        this.d = 1.0f;
        AudioProcessor.a aVar = AudioProcessor.a.e;
        this.e = aVar;
        this.f = aVar;
        this.g = aVar;
        this.h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.a;
        this.k = byteBuffer;
        this.l = byteBuffer.asShortBuffer();
        this.m = byteBuffer;
        this.b = -1;
        this.i = false;
        this.j = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    public i() {
        AudioProcessor.a aVar = AudioProcessor.a.e;
        this.e = aVar;
        this.f = aVar;
        this.g = aVar;
        this.h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.a;
        this.k = byteBuffer;
        this.l = byteBuffer.asShortBuffer();
        this.m = byteBuffer;
        this.b = -1;
    }

    public float c(float f) {
        float fP = h0.p(f, 0.1f, 8.0f);
        if (this.d != fP) {
            this.d = fP;
            this.i = true;
        }
        return fP;
    }

    public float d(float f) {
        float fP = h0.p(f, 0.1f, 8.0f);
        if (this.c != fP) {
            this.c = fP;
            this.i = true;
        }
        return fP;
    }

    public void flush() {
        if (isActive()) {
            AudioProcessor.a aVar = this.e;
            this.g = aVar;
            AudioProcessor.a aVar2 = this.f;
            this.h = aVar2;
            if (this.i) {
                this.j = new p(aVar.a, aVar.b, this.c, this.d, aVar2.a);
            } else {
                p pVar = this.j;
                if (pVar != null) {
                    pVar.i();
                }
            }
        }
        this.m = AudioProcessor.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }
}
