package com.google.android.exoplayer2.audio;

import e5.h0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: TrimmingAudioProcessor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class j extends c {
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m = h0.f;
    public int n;
    public long o;

    @Override // com.google.android.exoplayer2.audio.c
    public AudioProcessor.a c(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        this.k = true;
        return (this.i == 0 && this.j == 0) ? AudioProcessor.a.e : aVar;
    }

    @Override // com.google.android.exoplayer2.audio.c
    public void d() {
        if (this.k) {
            this.k = false;
            int i = this.j;
            int i2 = this.b.d;
            this.m = new byte[i * i2];
            this.l = this.i * i2;
        }
        this.n = 0;
    }

    @Override // com.google.android.exoplayer2.audio.c
    public void e() {
        if (this.k) {
            int i = this.n;
            if (i > 0) {
                this.o += (long) (i / this.b.d);
            }
            this.n = 0;
        }
    }

    @Override // com.google.android.exoplayer2.audio.c
    public void f() {
        this.m = h0.f;
    }

    public long h() {
        return this.o;
    }

    public void i() {
        this.o = 0L;
    }

    public void j(int i, int i2) {
        this.i = i;
        this.j = i2;
    }

    @Override // com.google.android.exoplayer2.audio.c
    public ByteBuffer getOutput() {
        int i;
        if (super.isEnded() && (i = this.n) > 0) {
            g(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.getOutput();
    }

    @Override // com.google.android.exoplayer2.audio.c
    public boolean isEnded() {
        if (super.isEnded() && this.n == 0) {
            return true;
        }
        return false;
    }

    public void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.l);
        this.o += (long) (iMin / this.b.d);
        this.l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.l > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.n + i2) - this.m.length;
        ByteBuffer byteBufferG = g(length);
        int iQ = h0.q(length, 0, this.n);
        byteBufferG.put(this.m, 0, iQ);
        int iQ2 = h0.q(length - iQ, 0, i2);
        byteBuffer.limit(byteBuffer.position() + iQ2);
        byteBufferG.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i3 = i2 - iQ2;
        int i4 = this.n - iQ;
        this.n = i4;
        byte[] bArr = this.m;
        System.arraycopy(bArr, iQ, bArr, 0, i4);
        byteBuffer.get(this.m, this.n, i3);
        this.n += i3;
        byteBufferG.flip();
    }
}
