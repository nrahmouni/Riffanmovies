package com.inmobi.media;

import com.iab.omid.library.inmobi.adsession.Partner;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class H9 extends G9 {
    public Partner b = Partner.createPartner("Inmobi", "a" + fi.y.K("10.8.3", ".", "", false, 4, null));

    public final void a(AdConfig adConfig) {
        AdConfig.OmidConfig omidConfig;
        AdConfig.ViewabilityConfig viewability;
        try {
            if (adConfig == null || (viewability = adConfig.getViewability()) == null || (omidConfig = viewability.getOmidConfig()) == null) {
                omidConfig = new AdConfig.OmidConfig();
            }
            this.b = Partner.createPartner(omidConfig.getPartnerKey(), "a" + fi.y.K("10.8.3", ".", "", false, 4, null));
            B9.a(omidConfig);
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }
}
