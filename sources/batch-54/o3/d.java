package o3;

import e5.h0;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import okio.internal._BufferKt;

/* JADX INFO: compiled from: DefaultExtractorInput.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d implements h {
    public final c5.f b;
    public final long c;
    public long d;
    public int f;
    public int g;
    public byte[] e = new byte[65536];
    public final byte[] a = new byte[_BufferKt.SEGMENTING_THRESHOLD];

    public final void a(int i) {
        if (i != -1) {
            this.d += (long) i;
        }
    }

    @Override // o3.h
    public boolean advancePeekPosition(int i, boolean z) throws InterruptedException, IOException {
        b(i);
        int iC = this.g - this.f;
        while (iC < i) {
            iC = c(this.e, this.f, i, iC, z);
            if (iC == -1) {
                return false;
            }
            this.g = this.f + iC;
        }
        this.f += i;
        return true;
    }

    @Override // o3.h
    public boolean peekFully(byte[] bArr, int i, int i2, boolean z) throws InterruptedException, IOException {
        if (!advancePeekPosition(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override // o3.h
    public boolean readFully(byte[] bArr, int i, int i2, boolean z) throws InterruptedException, IOException {
        int iD = d(bArr, i, i2);
        while (iD < i2 && iD != -1) {
            iD = c(bArr, i, i2, iD, z);
        }
        a(iD);
        return iD != -1;
    }

    @Override // o3.h
    public void resetPeekPosition() {
        this.f = 0;
    }

    @Override // o3.h
    public void skipFully(int i) throws InterruptedException, IOException {
        f(i, false);
    }

    public final void b(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, h0.q(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    public final int d(byte[] bArr, int i, int i2) {
        int i3 = this.g;
        if (i3 == 0) {
            return 0;
        }
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.e, 0, bArr, i, iMin);
        g(iMin);
        return iMin;
    }

    public final int e(int i) {
        int iMin = Math.min(this.g, i);
        g(iMin);
        return iMin;
    }

    public final void g(int i) {
        int i2 = this.g - i;
        this.g = i2;
        this.f = 0;
        byte[] bArr = this.e;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.e = bArr2;
    }

    @Override // o3.h
    public long getLength() {
        return this.c;
    }

    @Override // o3.h
    public long getPeekPosition() {
        return this.d + ((long) this.f);
    }

    @Override // o3.h
    public long getPosition() {
        return this.d;
    }

    public d(c5.f fVar, long j4, long j5) {
        this.b = fVar;
        this.d = j4;
        this.c = j5;
    }

    public final int c(byte[] bArr, int i, int i2, int i3, boolean z) throws InterruptedException, IOException {
        if (!Thread.interrupted()) {
            int i4 = this.b.read(bArr, i + i3, i2 - i3);
            if (i4 == -1) {
                if (i3 == 0 && z) {
                    return -1;
                }
                throw new EOFException();
            }
            return i3 + i4;
        }
        throw new InterruptedException();
    }

    public boolean f(int i, boolean z) throws InterruptedException, IOException {
        int iE = e(i);
        while (iE < i && iE != -1) {
            iE = c(this.a, -iE, Math.min(i, this.a.length + iE), iE, z);
        }
        a(iE);
        if (iE != -1) {
            return true;
        }
        return false;
    }

    @Override // o3.h
    public int peek(byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        int iMin;
        b(i2);
        int i3 = this.g;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            iMin = c(this.e, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.g += iMin;
        } else {
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(this.e, this.f, bArr, i, iMin);
        this.f += iMin;
        return iMin;
    }

    @Override // o3.h
    public void peekFully(byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        peekFully(bArr, i, i2, false);
    }

    @Override // o3.h
    public int read(byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        int iD = d(bArr, i, i2);
        if (iD == 0) {
            iD = c(bArr, i, i2, 0, true);
        }
        a(iD);
        return iD;
    }

    @Override // o3.h
    public int skip(int i) throws InterruptedException, IOException {
        int iE = e(i);
        if (iE == 0) {
            byte[] bArr = this.a;
            iE = c(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        a(iE);
        return iE;
    }

    @Override // o3.h
    public void readFully(byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        readFully(bArr, i, i2, false);
    }

    @Override // o3.h
    public void advancePeekPosition(int i) throws InterruptedException, IOException {
        advancePeekPosition(i, false);
    }
}
