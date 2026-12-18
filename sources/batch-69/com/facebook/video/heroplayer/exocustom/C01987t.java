package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.kk;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7t, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C01987t implements kk {
    public long A00;
    public final long A01;
    public final AnonymousClass45 A03 = new AnonymousClass45();
    public final AnonymousClass45 A02 = new AnonymousClass45();

    public C01987t(long j, long j2, long j3) {
        this.A00 = j;
        this.A01 = j3;
        this.A03.A04(0L);
        this.A02.A04(j2);
    }

    public final void A00(long j) {
        this.A00 = j;
    }

    public final void A01(long j, long j2) {
        if (A02(j)) {
            return;
        }
        this.A03.A04(j);
        this.A02.A04(j2);
    }

    public final boolean A02(long j) {
        long lastIndexedTimeUs = this.A03.A03(this.A03.A02() - 1);
        return j - lastIndexedTimeUs < 100000;
    }

    public final long A7b() {
        return this.A01;
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC0419Gw
    public final long A7l() {
        return this.A00;
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC0419Gw
    public final C0418Gv A8t(long j) {
        int iA0C = AbstractC01014a.A0C(this.A03, j, true, true);
        C0420Gx c0420Gx = new C0420Gx(this.A03.A03(iA0C), this.A02.A03(iA0C));
        if (c0420Gx.A01 != j) {
            int targetIndex = this.A03.A02();
            if (iA0C != targetIndex - 1) {
                int targetIndex2 = iA0C + 1;
                long jA03 = this.A03.A03(targetIndex2);
                int targetIndex3 = iA0C + 1;
                C0420Gx nextSeekPoint = new C0420Gx(jA03, this.A02.A03(targetIndex3));
                return new C0418Gv(c0420Gx, nextSeekPoint);
            }
        }
        return new C0418Gv(c0420Gx);
    }

    public final long A99(long j) {
        return this.A03.A03(AbstractC01014a.A0C(this.A02, j, true, true));
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC0419Gw
    public final boolean AAa() {
        return true;
    }
}
