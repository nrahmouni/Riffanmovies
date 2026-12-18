package com.facebook.ads.redexgen.exocustom;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.facebook.ads.redexgen.X.6g;
import com.facebook.ads.redexgen.X.Oh;
import com.facebook.ads.redexgen.X.PS;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class g1 extends Oh {
    public final Oh A00 = new g2(this);
    public final 6g A01;

    public g1(6g r2) {
        this.A01 = r2;
    }

    public final void A07(View view, AccessibilityEvent accessibilityEvent) {
        super.A07(view, accessibilityEvent);
        accessibilityEvent.setClassName(6g.class.getName());
        if ((view instanceof 6g) && !A0B()) {
            6g r2 = (6g) view;
            if (r2.getLayoutManager() != null) {
                r2.getLayoutManager().A1v(accessibilityEvent);
            }
        }
    }

    public final void A08(View view, PS ps) {
        super.A08(view, ps);
        ps.A0O(6g.class.getName());
        if (!A0B() && this.A01.getLayoutManager() != null) {
            this.A01.getLayoutManager().A1H(ps);
        }
    }

    public final boolean A09(View view, int i, Bundle bundle) {
        if (super.A09(view, i, bundle)) {
            return true;
        }
        if (!A0B() && this.A01.getLayoutManager() != null) {
            return this.A01.getLayoutManager().A1X(i, bundle);
        }
        return false;
    }

    public final Oh A0A() {
        return this.A00;
    }

    public final boolean A0B() {
        return this.A01.A1r();
    }
}
