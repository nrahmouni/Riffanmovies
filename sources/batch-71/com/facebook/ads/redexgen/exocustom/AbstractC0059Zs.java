package com.facebook.ads.redexgen.exocustom;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0059Zs {
    public static void A00(View view, boolean z, View.OnClickListener onClickListener) {
        if (!z) {
            view.setOnClickListener(onClickListener);
        } else {
            if (!z) {
                return;
            }
            ViewOnClickListenerC0058Zr viewOnClickListenerC0058Zr = new ViewOnClickListenerC0058Zr(onClickListener);
            view.setOnClickListener(viewOnClickListenerC0058Zr);
            view.setOnTouchListener(new ViewOnTouchListenerC0057Zq(viewOnClickListenerC0058Zr));
        }
    }
}
