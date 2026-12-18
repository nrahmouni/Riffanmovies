package com.facebook.video.heroplayer.exocustom;

import android.text.TextUtils;
import com.facebook.ads.redexgen.X.N3;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.XH;
import com.facebook.ads.redexgen.X.Zp;
import com.facebook.ads.redexgen.X.cn;
import com.facebook.ads.redexgen.X.eW;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ex, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0368Ex extends eW {
    public final /* synthetic */ US A00;
    public final /* synthetic */ XH A01;
    public final /* synthetic */ cn A02;
    public final /* synthetic */ C0366Ev A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;

    public C0368Ex(C0366Ev c0366Ev, String str, cn cnVar, US us, Map map, XH xh) {
        this.A03 = c0366Ev;
        this.A04 = str;
        this.A02 = cnVar;
        this.A00 = us;
        this.A05 = map;
        this.A01 = xh;
    }

    public final void A03() {
        if (!this.A03.A02.A0Z() && !TextUtils.isEmpty(this.A04) && !this.A03.A08.get(this.A02.A02())) {
            this.A00.AB5(this.A04, new Zp(this.A05).A03(this.A03.A03).A02(this.A01).A05());
            N3.A07(this.A03.A00, this.A03.A09);
            this.A03.A08.put(this.A02.A02(), true);
        }
    }
}
