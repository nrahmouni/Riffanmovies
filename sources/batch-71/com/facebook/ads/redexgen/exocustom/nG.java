package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3T;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.6W;
import com.facebook.ads.redexgen.X.ob;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
@MetaExoPlayerCustomization("Should be final")
public class nG implements 6W {
    public static String[] A05 = {"hSbyIXWx35EcWpJ5mgpqJrodnP2zgUAj", "AVKvZ0FxnTaSPhab1fIF2iZ72kGLJbya", "jBX7iJXGD8JRWgbUYtK1siSQEeTEZwCL", "i2fIBHFmzda6l4Lh5IwFm1sKJFPGPiRM", "MPSpeSFedASltWD94wRgDX9C2oesADq", "pjPp4ZdncQK9eqjJ4SlffLD", "oopCB6d3Vy5GhBPVddSO0qnC65I08xM", "WPZc57Li25BnEd3F6sy7axVnNov0V"};
    public long A00;
    public long A01;
    public ob A02 = ob.A06;
    public boolean A03;
    public final 3T A04;

    public nG(3T r2) {
        this.A04 = r2;
    }

    public void A00() {
        if (!this.A03) {
            this.A00 = this.A04.A6B();
            this.A03 = true;
        }
    }

    public void A01() {
        if (this.A03) {
            A02(A8h());
            this.A03 = false;
        }
    }

    public void A02(long j) {
        this.A01 = j;
        if (this.A03) {
            this.A00 = this.A04.A6B();
        }
    }

    public ob A8e() {
        return this.A02;
    }

    public long A8h() {
        long elapsedSinceBaseMs = this.A01;
        if (this.A03) {
            long jA6B = this.A04.A6B();
            long positionUs = this.A00;
            long j = jA6B - positionUs;
            if (this.A02.A01 == 1.0f) {
                long positionUs2 = 4a.A0O(j);
                return elapsedSinceBaseMs + positionUs2;
            }
            long positionUs3 = this.A02.A03(j);
            return elapsedSinceBaseMs + positionUs3;
        }
        return elapsedSinceBaseMs;
    }

    public void AIt(ob obVar) {
        if (this.A03) {
            long jA8h = A8h();
            String[] strArr = A05;
            if (strArr[3].charAt(3) == strArr[2].charAt(3)) {
                throw new RuntimeException();
            }
            A05[7] = "MyAjQeitkUrtgk2AHovxe6SLNdU2U";
            A02(jA8h);
        }
        this.A02 = obVar;
    }
}
