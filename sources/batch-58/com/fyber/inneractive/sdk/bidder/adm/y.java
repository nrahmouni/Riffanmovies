package com.fyber.inneractive.sdk.bidder.adm;

import android.text.TextUtils;
import android.util.Base64;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.CreativeType;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.ImpressionData;
import com.fyber.inneractive.sdk.flow.B;
import com.fyber.inneractive.sdk.network.U;
import com.fyber.inneractive.sdk.network.f0;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class y implements com.fyber.inneractive.sdk.response.j {
    public AdmParametersOuterClass.AdmParameters a;
    public final String b;
    public String c;
    public final String d;

    public final void a(B b, com.fyber.inneractive.sdk.config.global.r rVar) {
        try {
            AdmParametersOuterClass.AdmParameters from = AdmParametersOuterClass.AdmParameters.parseFrom(Base64.decode(this.b, 0));
            this.a = from;
            if (from != null) {
                b.a();
            }
            b(b, rVar);
        } catch (Exception e) {
            IAlog.f("failed to parse ad markup payload %s", new Object[]{e.getMessage()});
            com.fyber.inneractive.sdk.util.r.b.post(new u(b, e));
        }
    }

    public final void b(B b, com.fyber.inneractive.sdk.config.global.r rVar) {
        AdmParametersOuterClass.AdmParameters admParameters = this.a;
        com.fyber.inneractive.sdk.response.e eVar = null;
        String markupUrl = (admParameters == null || !admParameters.hasMarkupUrl()) ? null : this.a.getMarkupUrl();
        if (TextUtils.isEmpty(markupUrl)) {
            com.fyber.inneractive.sdk.util.r.b.post(new x(b));
            return;
        }
        try {
            AdmParametersOuterClass.AdmParameters admParameters2 = this.a;
            int iA = admParameters2 != null ? admParameters2.getAdType().a() : c.OTHER.a();
            com.fyber.inneractive.sdk.response.a aVarA = com.fyber.inneractive.sdk.response.a.a(iA);
            if (aVarA == null) {
                aVarA = com.fyber.inneractive.sdk.response.a.RETURNED_ADTYPE_MRAID;
            }
            com.fyber.inneractive.sdk.factories.e eVar2 = (com.fyber.inneractive.sdk.factories.e) com.fyber.inneractive.sdk.factories.d.a.a.get(aVarA);
            com.fyber.inneractive.sdk.response.b bVarB = eVar2 != null ? eVar2.b() : null;
            if (bVarB != null) {
                bVarB.a = bVarB.a();
                a(bVarB);
                eVar = bVarB.a;
            } else {
                IAlog.a("failed parse adm network request with no input stream - received ad type %s does not have an appropriate parser", new Object[]{Integer.valueOf(iA)});
            }
        } catch (Exception e) {
            IAlog.a("failed parse adm network request with no input stream", e, new Object[0]);
        }
        com.fyber.inneractive.sdk.response.e eVar3 = eVar;
        f0 f0Var = new f0(new v(this, b, eVar3), markupUrl, this, rVar, eVar3);
        ((U) f0Var).d = new w(this);
        IAConfigManager.O.s.b(f0Var);
    }

    public y(String str, String str2) {
        this.b = str;
        this.d = str2;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x035d */
    public final void a(com.fyber.inneractive.sdk.response.b bVar) {
        int i;
        com.fyber.inneractive.sdk.ignite.m mVar;
        bVar.a.D = true;
        IAConfigManager.O.x.e = true;
        ImpressionData impressionData = new ImpressionData();
        AdmParametersOuterClass.AdmParameters admParameters = this.a;
        if (admParameters == null) {
            return;
        }
        int iA = admParameters.getAdType().a();
        if (this.a.hasErrorMessage()) {
            this.a.getErrorMessage();
        }
        String sessionId = this.a.hasSessionId() ? this.a.getSessionId() : null;
        Long lValueOf = this.a.hasContentId() ? Long.valueOf(this.a.getContentId()) : null;
        if (this.a.hasPublisherId()) {
            this.a.getPublisherId();
        }
        Integer numValueOf = this.a.hasAdWidth() ? Integer.valueOf(this.a.getAdWidth()) : null;
        Integer numValueOf2 = this.a.hasAdHeight() ? Integer.valueOf(this.a.getAdHeight()) : null;
        String sdkImpressionUrl = this.a.hasSdkImpressionUrl() ? this.a.getSdkImpressionUrl() : null;
        String sdkClickUrl = this.a.hasSdkClickUrl() ? this.a.getSdkClickUrl() : null;
        Integer numValueOf3 = this.a.hasAdExpirationInterval() ? Integer.valueOf(this.a.getAdExpirationInterval()) : null;
        String adCompletionUrl = this.a.hasAdCompletionUrl() ? this.a.getAdCompletionUrl() : null;
        String attributionImpressionUrl = this.a.hasAttributionImpressionUrl() ? this.a.getAttributionImpressionUrl() : null;
        String attributionClickUrl = this.a.hasAttributionClickUrl() ? this.a.getAttributionClickUrl() : null;
        bVar.b = this.a.hasAdUnitId() ? this.a.getAdUnitId() : null;
        String strName = this.a.getAdUnitType().name();
        Locale locale = Locale.US;
        strName.toLowerCase(locale);
        String lowerCase = this.a.hasAdUnitId() ? this.a.getAdUnitDisplayType().name().toLowerCase(locale) : null;
        String adNetworkName = this.a.hasAdNetworkName() ? this.a.getAdNetworkName() : null;
        Long lValueOf2 = this.a.hasAdNetworkId() ? Long.valueOf(this.a.getAdNetworkId()) : null;
        String creativeId = this.a.hasCreativeId() ? this.a.getCreativeId() : null;
        String adDomain = this.a.hasAdDomain() ? this.a.getAdDomain() : null;
        String appBundleId = this.a.hasAppBundleId() ? this.a.getAppBundleId() : null;
        String campaignId = this.a.hasCampaignId() ? this.a.getCampaignId() : null;
        String string = this.a.hasPricingValue() ? Double.toString(this.a.getPricingValue()) : null;
        String strValueOf = this.a.hasSpotId() ? String.valueOf(this.a.getSpotId()) : null;
        impressionData.setCpmValue(string);
        impressionData.setCurrency("USD");
        if (this.a.hasMrcData()) {
            int pixelPercent = this.a.getMrcData().hasPixelPercent() ? this.a.getMrcData().getPixelPercent() : 0;
            int pixelDuration = this.a.getMrcData().hasPixelDuration() ? this.a.getMrcData().getPixelDuration() : -1;
            String pixelImpressionUrl = this.a.getMrcData().hasPixelImpressionUrl() ? this.a.getMrcData().getPixelImpressionUrl() : null;
            com.fyber.inneractive.sdk.response.e eVar = bVar.a;
            eVar.v = pixelPercent;
            eVar.w = pixelDuration;
            eVar.x = pixelImpressionUrl;
        } else {
            numValueOf2 = numValueOf2;
            sdkImpressionUrl = sdkImpressionUrl;
            sdkClickUrl = sdkClickUrl;
        }
        Boolean boolValueOf = this.a.hasSkipMode() ? Boolean.valueOf(this.a.getSkipMode()) : null;
        bVar.a.s = this.a.toString();
        bVar.a.a(numValueOf3 != null ? numValueOf3.toString() : "");
        impressionData.setImpressionId(sessionId);
        impressionData.setDemandSource(adNetworkName);
        bVar.a.d = lValueOf != null ? lValueOf.toString() : "";
        bVar.a.getClass();
        bVar.a.getClass();
        com.fyber.inneractive.sdk.response.e eVar2 = bVar.a;
        eVar2.A = appBundleId;
        eVar2.B = this.d;
        eVar2.C = strValueOf;
        if (lValueOf2 != null) {
            impressionData.setDemandId(lValueOf2);
        }
        com.fyber.inneractive.sdk.response.e eVar3 = bVar.a;
        eVar3.g = iA;
        if (numValueOf != null) {
            eVar3.e = numValueOf.intValue();
        }
        if (numValueOf2 != null) {
            bVar.a.f = numValueOf2.intValue();
        }
        com.fyber.inneractive.sdk.response.e eVar4 = bVar.a;
        eVar4.k = sdkImpressionUrl;
        eVar4.l = sdkClickUrl;
        eVar4.q = adCompletionUrl;
        eVar4.m = attributionImpressionUrl;
        eVar4.n = attributionClickUrl;
        eVar4.o = bVar.b;
        try {
            eVar4.p = UnitDisplayType.fromValue(lowerCase);
        } catch (IllegalArgumentException unused) {
            bVar.a.p = UnitDisplayType.INTERSTITIAL;
        }
        if (!TextUtils.isEmpty(creativeId)) {
            impressionData.setCreativeId(creativeId);
        }
        if (!TextUtils.isEmpty(adDomain)) {
            impressionData.setAdvertiserDomain(adDomain);
        }
        if (!TextUtils.isEmpty(campaignId)) {
            impressionData.setCampaignId(campaignId);
        }
        impressionData.setCountry(com.fyber.inneractive.sdk.util.k.j());
        bVar.a.t = impressionData;
        if (boolValueOf == null) {
            i = -1;
        } else {
            i = boolValueOf.booleanValue() ? 1 : 0;
        }
        bVar.a.y = i;
        String igniteInstallUrl = this.a.hasIgniteInstallUrl() ? this.a.getIgniteInstallUrl() : null;
        if (!TextUtils.isEmpty(igniteInstallUrl)) {
            bVar.a.G = igniteInstallUrl;
        }
        com.fyber.inneractive.sdk.response.e eVar5 = bVar.a;
        com.fyber.inneractive.sdk.ignite.m mVar2 = com.fyber.inneractive.sdk.ignite.m.NONE;
        AdmParametersOuterClass.AdmParameters admParameters2 = this.a;
        if (admParameters2 == null) {
            mVar = mVar2;
        } else {
            n igniteMode = admParameters2.hasIgniteMode() ? this.a.getIgniteMode() : null;
            if (igniteMode == null || igniteMode.equals(n.NONE)) {
                mVar = mVar2;
            } else {
                mVar = igniteMode.equals(n.SINGLETAP) ? com.fyber.inneractive.sdk.ignite.m.SINGLE_TAP : com.fyber.inneractive.sdk.ignite.m.TRUE_SINGLE_TAP;
            }
        }
        if (mVar != null) {
            mVar2 = mVar;
        } else {
            eVar5.getClass();
        }
        eVar5.H = mVar2;
        String igniteLauncherActivity = this.a.hasIgniteLauncherActivity() ? this.a.getIgniteLauncherActivity() : null;
        if (!TextUtils.isEmpty(igniteLauncherActivity)) {
            bVar.a.I = igniteLauncherActivity;
        }
        Boolean boolValueOf2 = this.a.hasBrandBidderDontShowEndcard() ? Boolean.valueOf(this.a.getBrandBidderDontShowEndcard()) : null;
        if (boolValueOf2 != null) {
            bVar.a.E = boolValueOf2.booleanValue() ? "1" : "0";
        }
        String brandBidderCtaText = this.a.getBrandBidderCtaText();
        if (!TextUtils.isEmpty(brandBidderCtaText)) {
            bVar.a.F = brandBidderCtaText;
        }
        Boolean boolValueOf3 = this.a.hasMraidVideoOMSignal() ? Boolean.valueOf(this.a.getMraidVideoOMSignal()) : null;
        if (boolValueOf3 != null) {
            bVar.a.J = boolValueOf3.booleanValue();
        }
        bVar.a.M = CreativeType.fromValue(this.a.getCreativeType());
    }

    public final String a() {
        return this.c;
    }
}
