package com.facebook.ads.redexgen.exocustom;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;
import com.facebook.ads.redexgen.X.Oe;
import com.facebook.ads.redexgen.X.Og;
import com.facebook.ads.redexgen.X.Oh;
import com.facebook.ads.redexgen.X.PU;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class gY extends Og {
    public final View.AccessibilityDelegate A00(Oh oh) {
        return new Oe(this, oh);
    }

    public final PU A01(View.AccessibilityDelegate accessibilityDelegate, View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = accessibilityDelegate.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new PU(accessibilityNodeProvider);
        }
        return null;
    }

    public final boolean A02(View.AccessibilityDelegate accessibilityDelegate, View view, int i, Bundle bundle) {
        return accessibilityDelegate.performAccessibilityAction(view, i, bundle);
    }
}
