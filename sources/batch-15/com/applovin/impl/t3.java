package com.applovin.impl;

import android.webkit.WebView;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class t3 extends s3 {
    public AdSessionContext a(WebView webView) {
        try {
            return ((s3) this).a.getOpenMeasurementVerificationScriptResources().size() > 0 ? AdSessionContext.createNativeAdSessionContext(((s3) this).b.d0().b(), ((s3) this).b.d0().a(), ((s3) this).a.getOpenMeasurementVerificationScriptResources(), ((s3) this).a.getOpenMeasurementContentUrl(), ((s3) this).a.getOpenMeasurementCustomReferenceData()) : AdSessionContext.createHtmlAdSessionContext(((s3) this).b.d0().b(), webView, ((s3) this).a.getOpenMeasurementContentUrl(), ((s3) this).a.getOpenMeasurementCustomReferenceData());
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                ((s3) this).c.a(((s3) this).d, "Failed to create ad session context", th);
            }
            return null;
        }
    }

    public t3(com.applovin.impl.sdk.ad.a aVar) {
        super(aVar);
    }

    public AdSessionConfiguration a() {
        try {
            return AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.LOADED, Owner.NATIVE, Owner.NONE, false);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                ((s3) this).c.a(((s3) this).d, "Failed to create ad session configuration", th);
            }
            return null;
        }
    }
}
