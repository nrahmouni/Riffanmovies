package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.8z;
import com.facebook.ads.redexgen.X.HK;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class l4 implements HK {
    public static String[] A00 = {"S2ZlE7yw63A48uwr9dQcAEYhUnBJ4Yn0", "jzjCSZ", "gN1GhDNq1ONaTY", "QUbV6eP7CXYOE5n4wRXfJJIvrecH4qk8", "luywBeNRakBazgpsmb", "EdZTTUAmlRsHtXkkAmykmZcXBm9Gnzxa", "aBS20hcvH8Cg0VDZoQaxMtYiCLoGsxgc", "2I8VYTEH9eD6qwDjwvQqiLyn0yln2Tpt"};

    public abstract Metadata A0R(8z r1, ByteBuffer byteBuffer);

    /* JADX WARN: Code duplicated, block: B:16:0x0046 */
    public final Metadata A5g(8z r6) {
        boolean z;
        ByteBuffer byteBuffer = (ByteBuffer) 3M.A01(r6.A02);
        if (byteBuffer.position() == 0 && byteBuffer.hasArray()) {
            int iArrayOffset = byteBuffer.arrayOffset();
            String[] strArr = A00;
            if (strArr[7].charAt(18) == strArr[3].charAt(18)) {
                throw new RuntimeException();
            }
            A00[1] = "EqsX6PhC";
            if (iArrayOffset == 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        3M.A07(z);
        if (r6.A04()) {
            return null;
        }
        return A0R(r6, byteBuffer);
    }
}
