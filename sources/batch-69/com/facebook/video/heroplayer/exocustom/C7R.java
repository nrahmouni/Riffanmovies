package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.Ln;
import com.facebook.ads.redexgen.X.Lx;
import com.facebook.ads.redexgen.X.MB;
import com.facebook.ads.redexgen.X.iw;
import java.util.Arrays;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7R, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
@MetaExoPlayerCustomization("Exo version is final but in Meta code HeroLeastRecentlyUsedCacheEvictor extends this")
public final class C7R implements iw {
    public static byte[] A03;
    public static String[] A04 = {"jtWHdC1JS00IQCACyTEvOJEMPrvoo3Ob", "eCCt1HwS4IToKXyi1WzLFL1R4PlgsDM4", "yXgy4dLxj37Ni2Ba12KifyhgeRBIXCXp", "5p7nRT0g4n3u8StY", "28aCkGMBHBRgMUJ0i4knnGO", "XAmyqmpuCXa4X38XkweYk7F1knbiAlXr", "krkFdswQPRExlipS29WIEjh8hbH7SBjj", "jb"};

    @MetaExoPlayerCustomization("Exo version is private but in Meta code HeroLeastRecentlyUsedCacheEvictor extends this")
    public long A00;

    @MetaExoPlayerCustomization("Exo version is private but in Meta code HeroLeastRecentlyUsedCacheEvictor extends this")
    public final long A01;

    @MetaExoPlayerCustomization("Exo version is private but in Meta code HeroLeastRecentlyUsedCacheEvictor extends this")
    public final TreeSet<Lx> A02 = new TreeSet<>(new MB());

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{46, 61, 34, 40, 63, 8, 42, 40, 35, 46};
    }

    static {
        A02();
    }

    public C7R(long j) {
        this.A01 = j;
    }

    @MetaExoPlayerCustomization("Exo version is private but in Meta code HeroLeastRecentlyUsedCacheEvictor extends this")
    public static int A00(Lx lx, Lx lx2) {
        if (lx.A00 - lx2.A00 == 0) {
            return lx.A02(lx2);
        }
        return lx.A00 < lx2.A00 ? -1 : 1;
    }

    private void A03(Ln ln, long j) {
        C4S.A02(A01(0, 10, 87));
        while (this.A00 + j > this.A01 && !this.A02.isEmpty()) {
            Lx lxFirst = this.A02.first();
            if (A04[1].charAt(10) != 'T') {
                throw new RuntimeException();
            }
            A04[4] = "DjrmhsDHxGC2SVigK1e7Rl2";
            ln.AHl(lxFirst);
        }
        C4S.A00();
    }

    public final void AFJ(Ln ln, Lx lx) {
        this.A02.add(lx);
        this.A00 += lx.A01;
        A03(ln, 0L);
    }

    public final void AFK(Ln ln, Lx lx) {
        this.A02.remove(lx);
        this.A00 -= lx.A01;
    }

    public final void AFL(Ln ln, Lx lx, Lx lx2) {
        AFK(ln, lx);
        AFJ(ln, lx2);
    }

    public final void AFM(Ln ln, String str, long j, long j2) {
        if (j2 != -1) {
            A03(ln, j2);
        }
    }

    public final boolean AHz() {
        return true;
    }
}
