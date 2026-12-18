package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.ads.redexgen.X.KZ;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class aR {
    public static final int A00 = XP.A00();

    public static void A00(dL dLVar, ViewGroup viewGroup, String str) {
        new KZ(viewGroup, dLVar).A07(str);
        View view = new View(dLVar);
        view.setId(A00);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        XP.A0P(view, dLVar);
        viewGroup.addView(view, 0);
    }
}
