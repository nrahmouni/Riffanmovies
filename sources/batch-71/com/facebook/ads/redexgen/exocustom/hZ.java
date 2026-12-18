package com.facebook.ads.redexgen.exocustom;

import android.webkit.WebView;
import com.facebook.ads.AdError;
import com.facebook.ads.redexgen.X.NB;
import com.facebook.ads.redexgen.X.NC;
import com.facebook.ads.redexgen.X.NP;
import com.facebook.ads.redexgen.X.NQ;
import com.facebook.ads.redexgen.X.S7;
import com.facebook.ads.redexgen.X.SF;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class hZ implements S7 {
    public final NB A00;
    public final NP A01;
    public final SF A02;
    public final dL A03;
    public final boolean A04;

    public hZ(dL dLVar, NP np, SF sf, NB nb, boolean z) {
        this.A03 = dLVar;
        this.A01 = np;
        this.A02 = sf;
        this.A00 = nb;
        this.A04 = z;
    }

    private final void A00() {
        WebView webView = new WebView(this.A03);
        webView.getSettings().setCacheMode(1);
        NQ playableWebViewClient = new NQ(this.A00, this.A01, this.A04);
        webView.setWebViewClient(playableWebViewClient);
        webView.loadUrl(this.A00.A0F());
        NQ.A04(playableWebViewClient);
    }

    private void A01(boolean z) {
        if (this.A00.A0A() == NC.A05) {
            A00();
            return;
        }
        String strA0F = this.A00.A0F();
        if (z) {
            SF sf = this.A02;
            String markupUrlResult = this.A00.A0F();
            strA0F = sf.A0S(markupUrlResult);
        }
        this.A00.A0K(strA0F);
        this.A01.AEa();
    }

    public final void ACh() {
        if (this.A04) {
            this.A01.AEZ(AdError.CACHE_ERROR);
        } else {
            A01(false);
        }
    }

    public final void ACq() {
        A01(true);
    }
}
