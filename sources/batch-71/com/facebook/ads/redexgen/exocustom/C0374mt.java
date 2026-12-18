package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.36;
import com.facebook.ads.redexgen.X.37;
import com.facebook.ads.redexgen.X.38;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.8w;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0374mt implements 38 {
    public long A03;
    public long A04;
    public 8w A09;
    public boolean A0D;
    public boolean A0E;
    public float A01 = 1.0f;
    public float A00 = 1.0f;
    public 36 A07 = 36.A05;
    public 36 A08 = 36.A05;
    public 36 A05 = 36.A05;
    public 36 A06 = 36.A05;
    public ByteBuffer A0A = 38.A00;
    public ShortBuffer A0C = this.A0A.asShortBuffer();
    public ByteBuffer A0B = 38.A00;
    public int A02 = -1;

    public final long A00(long j) {
        if (this.A04 >= 1024) {
            long jA0I = this.A03 - ((long) ((8w) 3M.A01(this.A09)).A0I());
            if (this.A06.A03 == this.A05.A03) {
                long processedInputBytes = 4a.A0U(j, jA0I, this.A04);
                return processedInputBytes;
            }
            long processedInputBytes2 = this.A06.A03;
            long j2 = jA0I * processedInputBytes2;
            long j3 = this.A04;
            long processedInputBytes3 = this.A05.A03;
            return 4a.A0U(j, j2, j3 * processedInputBytes3);
        }
        return (long) (((double) this.A01) * j);
    }

    public final void A01(float f) {
        if (this.A00 != f) {
            this.A00 = f;
            this.A0E = true;
        }
    }

    public final void A02(float f) {
        if (this.A01 != f) {
            this.A01 = f;
            this.A0E = true;
        }
    }

    public final 36 A4z(36 r5) throws 37 {
        int i;
        if (r5.A02 == 2) {
            if (this.A02 == -1) {
                i = r5.A03;
            } else {
                i = this.A02;
            }
            this.A07 = r5;
            this.A08 = new 36(i, r5.A01, 2);
            this.A0E = true;
            return this.A08;
        }
        throw new 37(r5);
    }

    public final ByteBuffer A8V() {
        int iA0H;
        8w r2 = this.A09;
        if (r2 != null && (iA0H = r2.A0H()) > 0) {
            if (this.A0A.capacity() < iA0H) {
                this.A0A = ByteBuffer.allocateDirect(iA0H).order(ByteOrder.nativeOrder());
                this.A0C = this.A0A.asShortBuffer();
            } else {
                this.A0A.clear();
                this.A0C.clear();
            }
            r2.A0L(this.A0C);
            this.A04 += (long) iA0H;
            this.A0A.limit(iA0H);
            this.A0B = this.A0A;
        }
        ByteBuffer outputBuffer = this.A0B;
        this.A0B = 38.A00;
        return outputBuffer;
    }

    public final boolean AAC() {
        return this.A08.A03 != -1 && (Math.abs(this.A01 - 1.0f) >= 1.0E-4f || Math.abs(this.A00 - 1.0f) >= 1.0E-4f || this.A08.A03 != this.A07.A03);
    }

    public final boolean AAG() {
        return this.A0D && (this.A09 == null || this.A09.A0H() == 0);
    }

    public final void AGW() {
        if (this.A09 != null) {
            this.A09.A0K();
        }
        this.A0D = true;
    }

    public final void AGX(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        8w r6 = (8w) 3M.A01(this.A09);
        ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
        int iRemaining = byteBuffer.remaining();
        this.A03 += (long) iRemaining;
        r6.A0M(shortBufferAsShortBuffer);
        byteBuffer.position(byteBuffer.position() + iRemaining);
    }

    public final void flush() {
        if (AAC()) {
            this.A05 = this.A07;
            this.A06 = this.A08;
            if (this.A0E) {
                this.A09 = new 8w(this.A05.A03, this.A05.A01, this.A01, this.A00, this.A06.A03);
            } else if (this.A09 != null) {
                this.A09.A0J();
            }
        }
        this.A0B = 38.A00;
        this.A03 = 0L;
        this.A04 = 0L;
        this.A0D = false;
    }
}
