package com.fyber.inneractive.sdk.measurement.tracker;

import android.webkit.WebView;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.network.z;
import com.fyber.inneractive.sdk.util.r;
import com.fyber.inneractive.sdk.web.m;
import com.iab.omid.library.fyber.adsession.AdEvents;
import com.iab.omid.library.fyber.adsession.AdSession;
import com.iab.omid.library.fyber.adsession.AdSessionConfiguration;
import com.iab.omid.library.fyber.adsession.AdSessionContext;
import com.iab.omid.library.fyber.adsession.Partner;
import com.iab.omid.library.fyber.publisher.AdSessionStatePublisher;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class f {
    public AdSession a;
    public AdEvents b;
    public final x c;
    public final Partner e;
    public WebView f;
    public boolean d = false;
    public final c g = new c(this);

    public abstract void a();

    public final void a(Throwable th) {
        String str = "OpenMeasurementTracker - " + th.getMessage();
        String simpleName = th.getClass().getSimpleName();
        x xVar = this.c;
        z.a(simpleName, str, xVar != null ? xVar.a : null, xVar != null ? xVar.c() : null);
    }

    public abstract AdSessionConfiguration b();

    public abstract void c();

    public f(Partner partner, m mVar, x xVar) {
        this.e = partner;
        this.f = mVar;
        this.c = xVar;
    }

    public final void a(boolean z) {
        AdSession adSession = this.a;
        if (adSession != null) {
            try {
                adSession.finish();
            } catch (Throwable th) {
                a(th);
            }
            r.b.postDelayed(new d(this), z ? 0 : 1000);
            this.a = null;
            this.b = null;
        }
    }

    public void a(m mVar) {
        AdSessionContext adSessionContextCreateHtmlAdSessionContext;
        WebView webView;
        try {
            AdSessionConfiguration adSessionConfigurationB = b();
            try {
                adSessionContextCreateHtmlAdSessionContext = AdSessionContext.createHtmlAdSessionContext(this.e, mVar, "", "");
            } catch (Throwable th) {
                a(th);
                adSessionContextCreateHtmlAdSessionContext = null;
            }
            AdSession adSessionCreateAdSession = AdSession.createAdSession(adSessionConfigurationB, adSessionContextCreateHtmlAdSessionContext);
            this.a = adSessionCreateAdSession;
            AdSessionStatePublisher adSessionStatePublisher = adSessionCreateAdSession.getAdSessionStatePublisher();
            if (adSessionStatePublisher != null && (webView = adSessionStatePublisher.getWebView()) != null && webView != mVar) {
                webView.setWebViewClient(this.g);
            }
            this.a.registerAdView(mVar);
            this.a.start();
        } catch (Throwable th2) {
            a(th2);
        }
    }
}
