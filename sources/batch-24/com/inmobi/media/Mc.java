package com.inmobi.media;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CallSuper;
import com.google.android.gms.ads.RequestConfiguration;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class Mc extends E0 {
    public static final Lc h = new Lc();
    private static final String i = "Mc";
    public static final String j = "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: ";
    public static final String k = "Ad show is already called. Please wait for the the ad to be shown.";
    public static final String l = "preload() and load() cannot be called on the same instance, please use a different instance.";
    public static final String m = "Please make an ad request first in order to start loading the ad.";
    public static final String n = "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: ";
    private byte a;
    private Boolean b;
    private PublisherCallbacks c;
    private final Handler d = new Handler(Looper.getMainLooper());
    private AdMetaInfo e;
    private f5 f;
    private WatermarkData g;

    public static /* synthetic */ void r() {
    }

    public final void a(byte b) {
        this.a = b;
    }

    public final void b(PublisherCallbacks publisherCallbacks) {
        this.c = publisherCallbacks;
    }

    public void c(AdMetaInfo adMetaInfo) {
        wh.p.g(adMetaInfo, "info");
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onAdLoadSucceeded " + this);
        }
        this.e = adMetaInfo;
        Q0 q0J = j();
        if (q0J != null) {
            q0J.b((byte) 1);
        }
    }

    public abstract Q0 j();

    public final void a(Boolean bool) {
        this.b = bool;
    }

    public final void b(WatermarkData watermarkData) {
        this.g = watermarkData;
    }

    public final void d(AdMetaInfo adMetaInfo) {
        this.e = adMetaInfo;
    }

    public void e() {
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onAdWillShow " + this);
        }
        byte b = this.a;
        if (b == 4 || b == 5) {
            return;
        }
        this.d.post(new z6.d1(this));
        f5 f5Var2 = this.f;
        if (f5Var2 != null) {
            String str2 = i;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).d(str2, "AdManager state - WILL_DISPLAY");
        }
        this.a = (byte) 4;
    }

    public void h() {
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onUserLeftApplication " + this);
        }
        this.d.post(new z6.c1(this));
    }

    public final JSONObject k() {
        JSONObject bidInfo;
        AdMetaInfo adMetaInfo = this.e;
        return (adMetaInfo == null || (bidInfo = adMetaInfo.getBidInfo()) == null) ? new JSONObject() : bidInfo;
    }

    public final PublisherCallbacks l() {
        return this.c;
    }

    public final String m() {
        String creativeID;
        AdMetaInfo adMetaInfo = this.e;
        return (adMetaInfo == null || (creativeID = adMetaInfo.getCreativeID()) == null) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : creativeID;
    }

    public final AdMetaInfo n() {
        return this.e;
    }

    public final f5 p() {
        return this.f;
    }

    public final byte q() {
        return this.a;
    }

    public final Handler s() {
        return this.d;
    }

    public final WatermarkData t() {
        return this.g;
    }

    public final Boolean u() {
        return this.b;
    }

    public final boolean v() {
        PublisherCallbacks publisherCallbacks = this.c;
        return publisherCallbacks != null && publisherCallbacks.getType() == 1;
    }

    public void w() {
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "submitAdLoadCalled " + this);
        }
        Q0 q0J = j();
        if (q0J != null) {
            q0J.t0();
        }
    }

    public final void a(f5 f5Var) {
        this.f = f5Var;
    }

    public final void b(Q0 q0, InMobiAdRequestStatus inMobiAdRequestStatus) {
        wh.p.g(inMobiAdRequestStatus, "status");
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onLoadFailure " + this);
        }
        f5 f5Var2 = this.f;
        if (f5Var2 != null) {
            String str2 = i;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).d(str2, "AdManager state - LOAD_FAILED");
        }
        this.a = (byte) 3;
        this.d.post(new z6.l1(q0, this, inMobiAdRequestStatus));
    }

    public final byte o() {
        if (v()) {
            return (byte) 2;
        }
        return (byte) 1;
    }

    public static final void a(Q0 q0, Mc mc, InMobiAdRequestStatus inMobiAdRequestStatus) {
        wh.p.g(mc, "this$0");
        wh.p.g(inMobiAdRequestStatus, "$status");
        if (q0 != null) {
            q0.b((byte) 1);
        }
        f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "callback - onAdLoadFailed");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdLoadFailed(inMobiAdRequestStatus);
        }
        f5 f5Var2 = mc.f;
        if (f5Var2 != null) {
            ((g5) f5Var2).a();
        }
    }

    public static final void c(Mc mc) {
        wh.p.g(mc, "this$0");
        f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "callback - onUserLeftApplication");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onUserLeftApplication();
        }
    }

    public void b(AdMetaInfo adMetaInfo) {
        Q0 q0J;
        wh.p.g(adMetaInfo, "info");
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onAdFetchSuccess " + this);
        }
        f5 f5Var2 = this.f;
        if (f5Var2 != null) {
            String str2 = i;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).d(str2, "AdManager state - FETCHED");
        }
        this.a = (byte) 7;
        if (!v() || (q0J = j()) == null) {
            return;
        }
        q0J.b((byte) 2);
    }

    public void a(InMobiAdRequestStatus inMobiAdRequestStatus) {
        wh.p.g(inMobiAdRequestStatus, "status");
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onAdFetchFailed " + this);
        }
        this.a = (byte) 3;
        this.d.post(new z6.g1(this, inMobiAdRequestStatus));
    }

    public static final void a(Mc mc, InMobiAdRequestStatus inMobiAdRequestStatus) {
        wh.p.g(mc, "this$0");
        wh.p.g(inMobiAdRequestStatus, "$status");
        f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "callback - onAdFetchFailed");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdFetchFailed(inMobiAdRequestStatus);
        }
        f5 f5Var2 = mc.f;
        if (f5Var2 != null) {
            ((g5) f5Var2).a();
        }
    }

    public static final void b(Mc mc) {
        wh.p.g(mc, "this$0");
        f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "callback - onAdWillShow");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdWillDisplay();
        }
    }

    @CallSuper
    public void a(AdMetaInfo adMetaInfo) {
        wh.p.g(adMetaInfo, "info");
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onAdDisplayed " + this);
        }
        if (this.a != 5) {
            this.e = adMetaInfo;
            this.d.post(new z6.j1(this, adMetaInfo));
            f5 f5Var2 = this.f;
            if (f5Var2 != null) {
                String str2 = i;
                wh.p.f(str2, "TAG");
                ((g5) f5Var2).d(str2, "AdManager state - DISPLAYED");
            }
            this.a = (byte) 5;
        }
    }

    public void b(Map<Object, ? extends Object> map) {
        wh.p.g(map, "rewards");
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onAdRewardActionCompleted " + this);
        }
        this.d.post(new z6.h1(this, map));
    }

    public static final void b(Mc mc, Map map) {
        wh.p.g(mc, "this$0");
        wh.p.g(map, "$rewards");
        f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "callback - onRewardsUnlocked");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onRewardsUnlocked(map);
        }
    }

    public void b(InMobiAdRequestStatus inMobiAdRequestStatus) {
        wh.p.g(inMobiAdRequestStatus, "reason");
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onRequestCreationFailed " + this);
        }
        this.d.post(new z6.f1(this, inMobiAdRequestStatus));
    }

    public static final void a(Mc mc, AdMetaInfo adMetaInfo) {
        wh.p.g(mc, "this$0");
        wh.p.g(adMetaInfo, "$info");
        f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "callback - onAdDisplayed");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDisplayed(adMetaInfo);
        }
    }

    public static final void b(Mc mc, InMobiAdRequestStatus inMobiAdRequestStatus) {
        wh.p.g(mc, "this$0");
        wh.p.g(inMobiAdRequestStatus, "$reason");
        f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "callback - onRequestPayloadCreationFailed");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onRequestPayloadCreationFailed(inMobiAdRequestStatus);
        }
        f5 f5Var2 = mc.f;
        if (f5Var2 != null) {
            ((g5) f5Var2).a();
        }
    }

    public void a(Q0 q0, InMobiAdRequestStatus inMobiAdRequestStatus) {
        wh.p.g(inMobiAdRequestStatus, "status");
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onAdLoadFailed " + this);
        }
        b(q0, inMobiAdRequestStatus);
    }

    public void b() {
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onAdDismissed " + this);
        }
        this.d.post(new z6.i1(this));
        f5 f5Var2 = this.f;
        if (f5Var2 != null) {
            ((g5) f5Var2).a();
        }
    }

    public void a(Map<Object, ? extends Object> map) {
        wh.p.g(map, "params");
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onAdInteraction " + this);
        }
        this.d.post(new z6.b1(this, map));
    }

    public static final void a(Mc mc, Map map) {
        wh.p.g(mc, "this$0");
        wh.p.g(map, "$params");
        f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "callback - onAdClicked");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdClicked(map);
        }
    }

    public final void a(PublisherCallbacks publisherCallbacks) {
        wh.p.g(publisherCallbacks, "callbacks");
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "getSignals " + this);
        }
        if (j() != null) {
            Q0 q0J = j();
            if (q0J != null) {
                q0J.y0();
            }
            this.c = publisherCallbacks;
            Q0 q0J2 = j();
            if (q0J2 != null) {
                q0J2.P();
            }
        }
    }

    public void a(byte[] bArr, PublisherCallbacks publisherCallbacks) {
        Q0 q0J;
        Q0 q0J2;
        wh.p.g(publisherCallbacks, "callbacks");
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "load " + this);
        }
        if (wh.p.b(this.b, Boolean.TRUE)) {
            I6.a((byte) 1, "InMobi", "Cannot call load(byte[]) API after load() API is called");
            f5 f5Var2 = this.f;
            if (f5Var2 != null) {
                String str2 = i;
                wh.p.f(str2, "TAG");
                ((g5) f5Var2).a(str2, "Cannot call load(byte[]) API after load() API is called");
            }
            b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            Q0 q0J3 = j();
            if (q0J3 != null) {
                q0J3.a((short) 2140);
                return;
            }
            return;
        }
        this.b = Boolean.FALSE;
        this.a = (byte) 1;
        f5 f5Var3 = this.f;
        if (f5Var3 != null && (q0J2 = j()) != null) {
            q0J2.a(f5Var3);
        }
        if (j() == null || (q0J = j()) == null || !q0J.e((byte) 1)) {
            return;
        }
        f5 f5Var4 = this.f;
        if (f5Var4 != null) {
            String str3 = i;
            wh.p.f(str3, "TAG");
            ((g5) f5Var4).a(str3, "load starting. Started INTERNAL_LOAD_TIMER");
        }
        this.c = publisherCallbacks;
        Q0 q0J4 = j();
        if (q0J4 != null) {
            q0J4.a(bArr);
        }
    }

    public void a(byte[] bArr) {
        wh.p.g(bArr, "request");
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onRequestCreated " + this);
        }
        this.d.post(new z6.k1(this, bArr));
    }

    public static final void a(Mc mc, byte[] bArr) {
        wh.p.g(mc, "this$0");
        wh.p.g(bArr, "$request");
        f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "callback - onRequestPayloadCreated");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onRequestPayloadCreated(bArr);
        }
        f5 f5Var2 = mc.f;
        if (f5Var2 != null) {
            ((g5) f5Var2).a();
        }
    }

    public void a(WatermarkData watermarkData) {
        wh.p.g(watermarkData, "watermarkData");
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            StringBuilder sbA = j6.a(str, "TAG", "setWatermark - ");
            sbA.append(watermarkData.getWatermarkBase64EncodedString());
            ((g5) f5Var).c(str, sbA.toString());
        }
        this.g = watermarkData;
    }

    @SuppressLint({"SwitchIntDef"})
    public final boolean a(String str, String str2, PublisherCallbacks publisherCallbacks) {
        wh.p.g(str, "tag");
        wh.p.g(str2, "placementString");
        f5 f5Var = this.f;
        if (f5Var != null) {
            ((g5) f5Var).c(str, "canProceedToLoad " + this);
        }
        PublisherCallbacks publisherCallbacks2 = this.c;
        if (publisherCallbacks2 != null && publisherCallbacks != null && publisherCallbacks2.getType() != publisherCallbacks.getType()) {
            String str3 = i;
            wh.p.f(str3, "TAG");
            I6.a((byte) 1, str3, l);
            f5 f5Var2 = this.f;
            if (f5Var2 != null) {
                ((g5) f5Var2).b(str, l);
            }
            Q0 q0J = j();
            if (q0J != null) {
                q0J.a((short) 2005);
            }
            b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            return false;
        }
        byte b = this.a;
        if (b == 8) {
            I6.a((byte) 1, str, n + str2);
            f5 f5Var3 = this.f;
            if (f5Var3 != null) {
                ((g5) f5Var3).b(str, g0.a(n, str2));
            }
            Q0 q0J2 = j();
            if (q0J2 == null) {
                return false;
            }
            q0J2.a((short) 2002);
            return false;
        }
        if (b == 1) {
            I6.a((byte) 1, str, n + str2);
            f5 f5Var4 = this.f;
            if (f5Var4 != null) {
                ((g5) f5Var4).b(str, g0.a(n, str2));
            }
            Q0 q0J3 = j();
            if (q0J3 == null) {
                return false;
            }
            q0J3.a((short) 2001);
            return false;
        }
        if (b != 5) {
            if (b != 0) {
            }
            return true;
        }
        I6.a((byte) 1, str, j + str2);
        f5 f5Var5 = this.f;
        if (f5Var5 != null) {
            ((g5) f5Var5).b(str, g0.a(j, str2));
        }
        b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
        Q0 q0J4 = j();
        if (q0J4 == null) {
            return false;
        }
        q0J4.b((short) 2003);
        return false;
    }

    public final boolean a(String str, String str2) throws IllegalStateException {
        wh.p.g(str, "tag");
        wh.p.g(str2, "placementString");
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str3 = i;
            wh.p.f(str3, "TAG");
            ((g5) f5Var).c(str3, "canRender " + this);
        }
        byte b = this.a;
        if (b == 1) {
            I6.a((byte) 1, str, n + str2);
            f5 f5Var2 = this.f;
            if (f5Var2 != null) {
                String str4 = i;
                wh.p.f(str4, "TAG");
                ((g5) f5Var2).b(str4, "adload in progress");
            }
            Q0 q0J = j();
            if (q0J == null) {
                return false;
            }
            q0J.b((short) 2129);
            return false;
        }
        if (b == 8) {
            I6.a((byte) 1, str, n + str2);
            f5 f5Var3 = this.f;
            if (f5Var3 != null) {
                String str5 = i;
                wh.p.f(str5, "TAG");
                ((g5) f5Var3).b(str5, "ad loading into view is in progress");
            }
            Q0 q0J2 = j();
            if (q0J2 == null) {
                return false;
            }
            q0J2.b((short) 2164);
            return false;
        }
        if (b != 5) {
            if (b == 7) {
                return true;
            }
            f5 f5Var4 = this.f;
            if (f5Var4 != null) {
                String str6 = i;
                wh.p.f(str6, "TAG");
                ((g5) f5Var4).b(str6, "ad in illegal state");
            }
            Q0 q0J3 = j();
            if (q0J3 != null) {
                q0J3.b((short) 2165);
            }
            Q0 q0J4 = j();
            if (q0J4 != null) {
                q0J4.m0();
            }
            b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            throw new IllegalStateException(m);
        }
        I6.a((byte) 1, str, j + str2);
        f5 f5Var5 = this.f;
        if (f5Var5 != null) {
            String str7 = i;
            wh.p.f(str7, "TAG");
            ((g5) f5Var5).b(str7, "ad active before renderAd");
        }
        Q0 q0J5 = j();
        if (q0J5 != null) {
            q0J5.b((short) 2130);
        }
        Q0 q0J6 = j();
        if (q0J6 != null) {
            q0J6.m0();
        }
        b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
        return false;
    }

    public static final void a(Mc mc) {
        wh.p.g(mc, "this$0");
        f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "callback - onAdDismissed");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDismissed();
            return;
        }
        f5 f5Var2 = mc.f;
        if (f5Var2 != null) {
            String str2 = i;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).b(str2, "callback is null");
        }
    }

    public void a(rc rcVar) {
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onAdImpression " + this);
        }
        this.d.post(new z6.m1(this, rcVar));
    }

    public static final void a(Mc mc, rc rcVar) {
        wh.p.g(mc, "this$0");
        if (mc.c == null) {
            f5 f5Var = mc.f;
            if (f5Var != null) {
                String str = i;
                wh.p.f(str, "TAG");
                ((g5) f5Var).b(str, "callback is null");
            }
            if (rcVar != null) {
                rcVar.c();
                return;
            }
            return;
        }
        f5 f5Var2 = mc.f;
        if (f5Var2 != null) {
            String str2 = i;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).a(str2, "callback - onAdImpression");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdImpression(rcVar);
        }
    }

    public void a(B1 b1) {
        wh.p.g(b1, "audioStatusInternal");
        this.d.post(new z6.e1(this, b1));
    }

    public static final void a(Mc mc, B1 b1) {
        wh.p.g(mc, "this$0");
        wh.p.g(b1, "$audioStatusInternal");
        f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            StringBuilder sbA = j6.a(str, "TAG", "callback - onAudioStatusChanged - ");
            sbA.append(b1.a);
            ((g5) f5Var).a(str, sbA.toString());
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAudioStatusChanged(b1);
        }
    }

    public void a(String str) {
        wh.p.g(str, "log");
        this.d.post(new z6.a1(this, str));
    }

    public static final void a(Mc mc, String str) {
        wh.p.g(mc, "this$0");
        wh.p.g(str, "$log");
        f5 f5Var = mc.f;
        if (f5Var != null) {
            String str2 = i;
            wh.p.f(str2, "TAG");
            ((g5) f5Var).a(str2, "callback - onImraidLog");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onImraidLog(str);
        }
    }

    public void a(short s) {
        f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "submitAdLoadDroppedAtSDK " + this);
        }
        Q0 q0J = j();
        if (q0J != null) {
            q0J.a(s);
        }
    }
}
