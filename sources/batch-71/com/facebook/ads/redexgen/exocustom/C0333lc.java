package com.facebook.ads.redexgen.exocustom;

import android.os.Looper;
import android.os.SystemClock;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.3X;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.Eg;
import com.facebook.ads.redexgen.X.Eh;
import com.facebook.ads.redexgen.X.Ei;
import com.facebook.ads.redexgen.X.Ej;
import com.facebook.ads.redexgen.X.Ek;
import com.facebook.ads.redexgen.X.El;
import com.facebook.ads.redexgen.X.Ey;
import com.facebook.ads.redexgen.X.Ez;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0333lc {
    public static byte[] A03;
    public static String[] A04 = {"unLJAGqnT9K2C6pR52hzklfZHwTRg6Yr", "LeSEUls9Myr0akOYyr4ALINYOEymKOkL", "W8GYPv6JCblyMHrg4mb8qhrlE9HlP5p8", "LeDDfwbzgRXTDhaT1cwFWvWAB6ITTWPz", "taf7WKL89SeyG6P6BerDozU5lBYArJ2v", "", "BSTJObkWS6NqTAYjIRk7bCGrxc9Lgut2", "ohz3nwuOVveogY5495fLWWA936p3Bkwf"};
    public static final Eh A05;
    public static final Eh A06;
    public static final Eh A07;
    public static final Eh A08;
    public Ei<? extends Ej> A00;
    public IOException A01;
    public final Ez A02;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 59);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A03 = new byte[]{62, 3, 20, 43, 23, 26, 2, 30, 9, 65, 55, 20, 26, 31, 30, 9, 65};
    }

    static {
        A07();
        A07 = A01(false, -9223372036854775807L);
        A08 = A01(true, -9223372036854775807L);
        A05 = new Eh(2, -9223372036854775807L, null);
        A06 = new Eh(3, -9223372036854775807L, null);
    }

    @MetaExoPlayerCustomization(type = {"MERGED"})
    public C0333lc(Ez ez) {
        this.A02 = ez;
    }

    @MetaExoPlayerCustomization(type = {"MERGED"})
    public C0333lc(String str) {
        this(Ey.A00(4a.A0u(A06(0, 17, 64) + str), new 3X() { // from class: com.facebook.ads.redexgen.X.ld
            public final void A31(Object obj) {
                ((ExecutorService) obj).shutdown();
            }
        }));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Eg != com.facebook.ads.androidx.media3.exoplayer.upstream.Loader$Callback<T extends com.facebook.ads.redexgen.X.Ej> */
    @MetaExoPlayerCustomization("D14742363 Needed to accept supplied looper for Exo2DashLiveManifestFetcher manifest loading")
    private final <T extends Ej> long A00(Looper looper, T t, Eg<T> eg, int i) {
        3M.A08(looper != null);
        this.A01 = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new Ei(this, looper, t, eg, i, jElapsedRealtime).A06(0L);
        return jElapsedRealtime;
    }

    public static Eh A01(boolean z, long j) {
        return new Eh(z ? 1 : 0, j, null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Eg != com.facebook.ads.androidx.media3.exoplayer.upstream.Loader$Callback<T extends com.facebook.ads.redexgen.X.Ej> */
    public final <T extends Ej> long A08(T t, Eg<T> eg, int i) {
        Looper looper = (Looper) 3M.A02(Looper.myLooper());
        return A00(looper, t, eg, i);
    }

    public final void A09() {
        ((Ei) 3M.A02(this.A00)).A07(false);
    }

    public final void A0A() {
        this.A01 = null;
    }

    public final void A0B(int i) throws IOException {
        if (this.A01 == null) {
            if (this.A00 != null) {
                Ei<? extends Ej> ei = this.A00;
                if (i == Integer.MIN_VALUE) {
                    Ei<? extends Ej> ei2 = this.A00;
                    String[] strArr = A04;
                    if (strArr[6].charAt(7) == strArr[1].charAt(7)) {
                        throw new RuntimeException();
                    }
                    A04[2] = "wo2YdO45DQEJfRTdGKzxAcazBLTDj4mX";
                    i = ei2.A07;
                }
                ei.A05(i);
                return;
            }
            return;
        }
        throw this.A01;
    }

    public final void A0C(Ek ek) {
        if (this.A00 != null) {
            Ei<? extends Ej> ei = this.A00;
            String[] strArr = A04;
            if (strArr[5].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[4] = "XVuhTdSnDMDRP6HltjyP328n9S8al0u6";
            strArr2[0] = "1piWh3nqPhJ4K6qVEs9qRP5dHkNT6n7u";
            ei.A07(true);
        }
        if (ek != null) {
            this.A02.execute(new El(ek));
        }
        this.A02.AGr();
    }

    public final boolean A0D() {
        return this.A01 != null;
    }

    public final boolean A0E() {
        return this.A00 != null;
    }
}
