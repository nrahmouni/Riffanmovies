package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.36;
import com.facebook.ads.redexgen.X.37;
import com.facebook.ads.redexgen.X.38;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.my, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0379my implements 38 {
    public boolean A04;
    public ByteBuffer A02 = 38.A00;
    public ByteBuffer A03 = 38.A00;
    public 36 A00 = 36.A05;
    public 36 A01 = 36.A05;
    public 36 A05 = 36.A05;
    public 36 A06 = 36.A05;

    public abstract 36 A09(36 r1) throws 37;

    public final ByteBuffer A00(int i) {
        if (this.A02.capacity() < i) {
            this.A02 = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.A02.clear();
        }
        this.A03 = this.A02;
        return this.A02;
    }

    public final boolean A01() {
        return this.A03.hasRemaining();
    }

    public void A0A() {
    }

    public void A0B() {
    }

    public final 36 A4z(36 r2) throws 37 {
        this.A00 = r2;
        this.A01 = A09(r2);
        return AAC() ? this.A01 : 36.A05;
    }

    public ByteBuffer A8V() {
        ByteBuffer byteBuffer = this.A03;
        ByteBuffer outputBuffer = 38.A00;
        this.A03 = outputBuffer;
        return byteBuffer;
    }

    public boolean AAC() {
        return this.A01 != 36.A05;
    }

    public boolean AAG() {
        return this.A04 && this.A03 == 38.A00;
    }

    public final void AGW() {
        this.A04 = true;
        A0B();
    }

    public final void flush() {
        this.A03 = 38.A00;
        this.A04 = false;
        this.A05 = this.A00;
        this.A06 = this.A01;
        A0A();
    }
}
