package com.facebook.ads.redexgen.exocustom;

import android.content.Context;
import com.facebook.ads.AdSettings;
import com.facebook.ads.redexgen.X.SQ;
import com.facebook.ads.redexgen.X.Se;
import com.facebook.ads.redexgen.X.TL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class hB implements TL {
    public final String A71() {
        return null;
    }

    public final String A7F() {
        return null;
    }

    public final Se A7e(SQ sq) {
        return null;
    }

    public final String A8O() {
        return null;
    }

    public final String A98() {
        if (AdSettings.getTestAdType() != AdSettings.TestAdType.DEFAULT) {
            return AdSettings.getTestAdType().getAdTypeString();
        }
        return null;
    }

    public final boolean AAR() {
        return AdSettings.isMixedAudience();
    }

    public final boolean AAX() {
        return false;
    }

    public final Boolean AAb() {
        return null;
    }

    public final boolean isTestMode(Context context) {
        return AdSettings.isTestMode(context);
    }
}
