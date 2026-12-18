package com.facebook.video.heroplayer.exocustom;

import android.net.Uri;
import android.os.Looper;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.ads.redexgen.X.jM;
import com.facebook.ads.redexgen.X.mL;
import com.facebook.ads.redexgen.X.mM;
import com.facebook.ads.redexgen.X.mS;
import com.facebook.ads.redexgen.X.nl;
import com.facebook.ads.redexgen.X.oL;
import com.facebook.ads.redexgen.X.oN;
import com.facebook.ads.redexgen.X.oi;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.98, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class AnonymousClass98 extends mS implements InterfaceC0299Cg {
    public long A00;
    public C5H A01;
    public jM<InterfaceExecutorC0370Ez> A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final int A06;
    public final C2Q A07;
    public final oi A08;
    public final InterfaceC01234w A09;
    public final C9U A0A;
    public final InterfaceC0293Ca A0B;
    public final InterfaceC0348Ed A0C;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.jM != com.google.common.base.Supplier<com.facebook.ads.androidx.media3.exoplayer.util.ReleasableExecutor> */
    @MetaExoPlayerCustomization("Allow for passing a new drmSessionManager")
    public AnonymousClass98(oi oiVar, InterfaceC01234w interfaceC01234w, InterfaceC0293Ca interfaceC0293Ca, C9U c9u, InterfaceC0348Ed interfaceC0348Ed, int i, jM<InterfaceExecutorC0370Ez> jMVar) {
        this.A07 = (C2Q) C3M.A01(oiVar.A03);
        this.A08 = oiVar;
        this.A09 = interfaceC01234w;
        this.A0B = interfaceC0293Ca;
        this.A0A = c9u == null ? C9U.A00 : c9u;
        this.A0C = interfaceC0348Ed;
        this.A06 = i;
        this.A04 = true;
        this.A00 = -9223372036854775807L;
        this.A02 = jMVar;
    }

    private void A00() {
        final Timeline anonymousClass97 = new AnonymousClass97(this.A00, this.A05, false, this.A03, null, this.A08);
        if (this.A04) {
            Timeline timeline = new C9C(anonymousClass97) { // from class: com.facebook.ads.redexgen.X.12
                @Override // com.facebook.video.heroplayer.exocustom.C9C
                public final oN A0I(int i, oN oNVar, boolean z) {
                    super.A0I(i, oNVar, z);
                    oNVar.A05 = true;
                    return oNVar;
                }

                @Override // com.facebook.video.heroplayer.exocustom.C9C
                public final oL A0L(int i, oL oLVar, long j) {
                    super.A0L(i, oLVar, j);
                    oLVar.A0F = true;
                    return oLVar;
                }
            };
            anonymousClass97 = timeline;
        }
        A05(anonymousClass97);
    }

    public final void A09() {
    }

    public final void A0A(C5H c5h) {
        this.A01 = c5h;
        this.A0A.AGK();
        this.A0A.AIu((Looper) C3M.A01(Looper.myLooper()), A00());
        A00();
    }

    @Override // com.facebook.video.heroplayer.exocustom.CL
    @MetaExoPlayerCustomization("PlayerId needs to be set")
    public final mM A5O(mL mLVar, EO eo, long j) {
        InterfaceExecutorC0370Ez interfaceExecutorC0370Ez;
        nl nlVarA5A = this.A09.A5A();
        if (this.A01 != null) {
            nlVarA5A.A3v(this.A01);
        }
        Uri uri = this.A07.A00;
        InterfaceC0294Cb interfaceC0294CbA5P = this.A0B.A5P(C01917m.A03);
        C9U c9u = this.A0A;
        C9P c9pA01 = A01(mLVar);
        InterfaceC0348Ed interfaceC0348Ed = this.A0C;
        CW cwA02 = A02(mLVar);
        String str = this.A07.A04;
        int i = this.A06;
        if (this.A02 != null) {
            interfaceExecutorC0370Ez = (InterfaceExecutorC0370Ez) this.A02.get();
        } else {
            interfaceExecutorC0370Ez = null;
        }
        return new C9A(uri, nlVarA5A, interfaceC0294CbA5P, c9u, c9pA01, interfaceC0348Ed, cwA02, this, eo, str, i, interfaceExecutorC0370Ez);
    }

    @Override // com.facebook.video.heroplayer.exocustom.CL
    public final void ABu() {
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC0299Cg
    public final void AFH(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.A00;
        }
        if (!this.A04 && this.A00 == j && this.A05 == z && this.A03 == z2) {
            return;
        }
        this.A00 = j;
        this.A05 = z;
        this.A03 = z2;
        this.A04 = false;
        A00();
    }

    @Override // com.facebook.video.heroplayer.exocustom.CL
    public final void AH0(mM mMVar) {
        ((C9A) mMVar).A0a();
    }
}
