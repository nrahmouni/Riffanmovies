package com.facebook.video.heroplayer.exocustom;

import android.os.Bundle;
import com.facebook.ads.redexgen.X.oS;
import com.facebook.ads.redexgen.X.oU;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9o, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C02329o extends oU {
    public final boolean A00;
    public final boolean A01;
    public static final String A04 = AbstractC01014a.A0h(1);
    public static final String A03 = AbstractC01014a.A0h(2);
    public static final C1R<C02329o> A02 = new oS();

    public C02329o() {
        this.A01 = false;
        this.A00 = false;
    }

    public C02329o(boolean z) {
        this.A01 = true;
        this.A00 = z;
    }

    public static C02329o A00(Bundle bundle) {
        boolean rated = bundle.getInt(oU.A02, -1) == 3;
        C3M.A07(rated);
        boolean rated2 = bundle.getBoolean(A04, false);
        if (rated2) {
            return new C02329o(bundle.getBoolean(A03, false));
        }
        return new C02329o();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C02329o)) {
            return false;
        }
        C02329o c02329o = (C02329o) obj;
        return this.A00 == c02329o.A00 && this.A01 == c02329o.A01;
    }

    public final int hashCode() {
        return BX.A00(Boolean.valueOf(this.A01), Boolean.valueOf(this.A00));
    }
}
