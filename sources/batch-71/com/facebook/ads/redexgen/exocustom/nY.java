package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.2T;
import com.facebook.ads.redexgen.X.5I;
import com.facebook.ads.redexgen.X.5N;
import com.facebook.ads.redexgen.X.5R;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class nY extends 5I {
    public static byte[] A08;
    public static String[] A09 = {"2IbL45Ge7WjUS4gtY5SZcZFVqhRirSld", "R240sFcJ0pzYp66WnJ67Fmsy55XV16O5", "h", "VUex99WpL2gwlvzu7iug41y", "F", "dnMRZWWEUUUJRwdjb1Aq9wn", "Gu9WZr0VQrtP2JtflAIpRNlkyE1rsTK5", "oyOSTbE54dsFuYwfZhcf3OLki3UIwS0J"};

    @MetaExoPlayerCustomization("Keep track of the non-adjusted timestamp")
    public long A00;
    public long A01;
    public ByteBuffer A02;
    public ByteBuffer A03;
    public boolean A04;
    public final 5N A05;
    public final int A06;
    public final int A07;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 25);
            if (A09[2].length() == 11) {
                throw new RuntimeException();
            }
            String[] strArr = A09;
            strArr[1] = "TMnkcu7Wbc02Avo68LXTGXdgCiHDzCoJ";
            strArr[6] = "32B0HSZuRu1EwrCyQNusNP3p455vxDa3";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A08 = new byte[]{40, 32, 32, 40, 97, 42, 55, 32, 97, 43, 42, 44, 32, 43, 42, 61};
    }

    static {
        A05();
        2T.A03(A03(0, 16, 86));
    }

    public nY(int i) {
        this(i, 0);
    }

    public nY(int i, int i2) {
        this.A05 = new 5N();
        this.A06 = i;
        this.A07 = i2;
    }

    public static nY A02() {
        return new nY(0);
    }

    private ByteBuffer A04(int i) {
        if (this.A06 == 1) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
            if (A09[2].length() != 11) {
                A09[2] = "";
                return byteBufferAllocate;
            }
        } else {
            int i2 = this.A06;
            if (A09[2].length() != 11) {
                String[] strArr = A09;
                strArr[7] = "Xhbg2bf7wDHhg84e2eXJTK6LXJwKWSr7";
                strArr[0] = "Xvqd08ordVMo4CmGxDs2k5pAuekgSSjU";
                if (i2 == 2) {
                    return ByteBuffer.allocateDirect(i);
                }
                throw new 5R(this.A02 == null ? 0 : this.A02.capacity(), i);
            }
        }
        throw new RuntimeException();
    }

    public void A0A() {
        super.A0A();
        if (this.A02 != null) {
            this.A02.clear();
        }
        if (this.A03 != null) {
            this.A03.clear();
        }
        this.A04 = false;
    }

    public final void A0B() {
        if (this.A02 != null) {
            this.A02.flip();
        }
        if (this.A03 != null) {
            this.A03.flip();
        }
    }

    @EnsuresNonNull({"data"})
    public final void A0C(int i) {
        int i2 = i + this.A07;
        ByteBuffer newData = this.A02;
        if (newData == null) {
            ByteBuffer currentData = A04(i2);
            this.A02 = currentData;
            return;
        }
        int position = newData.capacity();
        int capacity = newData.position();
        int i3 = capacity + i2;
        if (position >= i3) {
            this.A02 = newData;
            return;
        }
        ByteBuffer byteBufferA04 = A04(i3);
        byteBufferA04.order(newData.order());
        if (capacity > 0) {
            newData.flip();
            String[] strArr = A09;
            if (strArr[7].charAt(29) != strArr[0].charAt(29)) {
                throw new RuntimeException();
            }
            A09[3] = "fNtiW8alSIVNhAh4w2LF63Pxxp";
            byteBufferA04.put(newData);
        }
        this.A02 = byteBufferA04;
    }

    @EnsuresNonNull({"supplementalData"})
    public final void A0D(int i) {
        if (this.A03 == null || this.A03.capacity() < i) {
            this.A03 = ByteBuffer.allocate(i);
        } else {
            this.A03.clear();
        }
    }

    public final boolean A0E() {
        return A09(1073741824);
    }
}
