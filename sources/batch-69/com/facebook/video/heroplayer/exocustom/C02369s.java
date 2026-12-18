package com.facebook.video.heroplayer.exocustom;

import android.os.Bundle;
import com.facebook.ads.redexgen.X.oU;
import com.facebook.ads.redexgen.X.op;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9s, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C02369s extends oU {
    public final boolean A00;
    public final boolean A01;
    public static final String A04 = AbstractC01014a.A0h(1);
    public static final String A03 = AbstractC01014a.A0h(2);
    public static final C1R<C02369s> A02 = new op();

    public C02369s() {
        this.A01 = false;
        this.A00 = false;
    }

    public C02369s(boolean z) {
        this.A01 = true;
        this.A00 = z;
    }

    public static C02369s A00(Bundle bundle) {
        boolean isRated = bundle.getInt(oU.A02, -1) == 0;
        C3M.A07(isRated);
        boolean isRated2 = bundle.getBoolean(A04, false);
        if (isRated2) {
            return new C02369s(bundle.getBoolean(A03, false));
        }
        return new C02369s();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C02369s)) {
            return false;
        }
        C02369s c02369s = (C02369s) obj;
        return this.A00 == c02369s.A00 && this.A01 == c02369s.A01;
    }

    public final int hashCode() {
        return BX.A00(Boolean.valueOf(this.A01), Boolean.valueOf(this.A00));
    }
}
