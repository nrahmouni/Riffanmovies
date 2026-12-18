package com.facebook.ads.redexgen.exocustom;

import android.content.Context;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.3T;
import com.facebook.ads.redexgen.X.4B;
import com.facebook.ads.redexgen.X.4D;
import com.facebook.ads.redexgen.X.56;
import com.facebook.ads.redexgen.X.5H;
import com.facebook.ads.redexgen.X.ES;
import com.facebook.ads.redexgen.X.EU;
import com.facebook.ads.redexgen.X.Eu;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0336lf implements EU, 5H {
    public int A00;
    public int A01;

    @MetaExoPlayerCustomization("Needed for Meta Custom getAvailableSamples")
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public boolean A0A;
    public final 3T A0B;
    public final ES A0C;
    public final Eu A0D;

    @MetaExoPlayerCustomization("Upstream uses Map. Oculus doesn't play well with these collections")
    public final Map<Integer, Long> A0E;
    public final boolean A0F;
    public static final List<Long> A0L = MetaExoPlayerCustomizedCollections.A03(4400000L, 3200000L, 2300000L, 1600000L, 810000L);
    public static final List<Long> A0G = MetaExoPlayerCustomizedCollections.A03(1400000L, 990000L, 730000L, 510000L, 230000L);
    public static final List<Long> A0H = MetaExoPlayerCustomizedCollections.A03(2100000L, 1400000L, 1000000L, 890000L, 640000L);
    public static final List<Long> A0I = MetaExoPlayerCustomizedCollections.A03(2600000L, 1700000L, 1300000L, 1000000L, 700000L);
    public static final List<Long> A0J = MetaExoPlayerCustomizedCollections.A03(5700000L, 3700000L, 2300000L, 1700000L, 990000L);
    public static final List<Long> A0K = MetaExoPlayerCustomizedCollections.A03(2800000L, 1800000L, 1400000L, 1100000L, 870000L);

    @Deprecated
    public C0336lf() {
        this(null, Collections.emptyMap(), 2000, 3T.A00, false);
    }

    public C0336lf(Context context, Map<Integer, Long> initialBitrateEstimates, int i, 3T r7, boolean z) {
        this.A0E = MetaExoPlayerCustomizedCollections.A04(initialBitrateEstimates);
        this.A0C = new ES();
        this.A0D = new Eu(i);
        this.A0B = r7;
        this.A0F = z;
        if (context != null) {
            4D r2 = 4D.A03(context);
            this.A00 = r2.A09();
            this.A04 = A00(this.A00);
            r2.A0A(new 4B() { // from class: com.facebook.ads.redexgen.X.lg
                public final void AEM(int i2) {
                    this.A00.A01(i2);
                }
            });
            return;
        }
        this.A00 = 0;
        this.A04 = A00(0);
    }

    private long A00(int i) {
        Long initialBitrateEstimate = this.A0E.get(Integer.valueOf(i));
        if (initialBitrateEstimate == null) {
            initialBitrateEstimate = this.A0E.get(0);
        }
        if (initialBitrateEstimate == null) {
            initialBitrateEstimate = 1000000L;
        }
        return initialBitrateEstimate.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void A01(int i) {
        int sampleElapsedTimeMs;
        if (this.A00 == 0 || this.A0F) {
            if (this.A0A) {
                i = this.A01;
            }
            if (this.A00 == i) {
                return;
            }
            this.A00 = i;
            if (i == 1 || i == 0 || i == 8) {
                return;
            }
            this.A04 = A00(i);
            long jA6B = this.A0B.A6B();
            if (this.A03 > 0) {
                long nowMs = jA6B - this.A07;
                sampleElapsedTimeMs = (int) nowMs;
            } else {
                sampleElapsedTimeMs = 0;
            }
            A02(sampleElapsedTimeMs, this.A06, this.A04);
            this.A07 = jA6B;
            this.A06 = 0L;
            this.A08 = 0L;
            this.A09 = 0L;
            this.A0D.A06();
        }
    }

    private void A02(int i, long j, long j2) {
        if (i == 0 && j == 0 && j2 == this.A05) {
            return;
        }
        this.A05 = j2;
        this.A0C.A00(i, j, j2);
    }

    public static boolean A04(56 r1, boolean z) {
        return z && !r1.A06(8);
    }

    public final synchronized void ACg(InterfaceC0392nl interfaceC0392nl, 56 r6, boolean z, int i) {
        if (A04(r6, z)) {
            this.A06 += (long) i;
        }
    }

    public final synchronized void AFW(InterfaceC0392nl interfaceC0392nl, 56 r18, boolean z) {
        if (A04(r18, z)) {
            3M.A08(this.A03 > 0);
            long nowMs = this.A0B.A6B();
            int i = (int) (nowMs - this.A07);
            this.A09 += (long) i;
            this.A08 += this.A06;
            if (i > 0) {
                float f = (this.A06 * 8000.0f) / i;
                Eu eu = this.A0D;
                int sampleElapsedTimeMs = (int) Math.sqrt(this.A06);
                eu.A07(sampleElapsedTimeMs, f);
                if (this.A09 >= 2000 || this.A08 >= 524288) {
                    this.A04 = (long) this.A0D.A05(0.5f);
                }
                int sampleElapsedTimeMs2 = this.A02;
                this.A02 = sampleElapsedTimeMs2 + 1;
                A02(i, this.A06, this.A04);
                this.A07 = nowMs;
                this.A06 = 0L;
            }
            int sampleElapsedTimeMs3 = this.A03;
            this.A03 = sampleElapsedTimeMs3 - 1;
        }
    }

    public final synchronized void AFX(@MetaExoPlayerCustomization InterfaceC0392nl interfaceC0392nl, 56 r4, boolean z, boolean z2) {
        if (A04(r4, z)) {
            if (this.A03 == 0) {
                this.A07 = this.A0B.A6B();
            }
            this.A03++;
        }
    }
}
