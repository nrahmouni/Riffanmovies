package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.LS;
import com.facebook.ads.redexgen.X.O4;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class ViewOnClickListenerC0039Yy implements View.OnClickListener {
    public final /* synthetic */ C0022Yh A00;
    public final /* synthetic */ LS A01;

    public ViewOnClickListenerC0039Yy(LS ls, C0022Yh c0022Yh) {
        this.A01 = ls;
        this.A00 = c0022Yh;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A01();
            this.A01.A0B.AEC(O4.A06);
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
