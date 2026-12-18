package com.ironsource.mediationsdk;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.a3;
import com.ironsource.cl;
import com.ironsource.dr;
import com.ironsource.ei;
import com.ironsource.er;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.n9;
import com.ironsource.pk;
import com.ironsource.qm;
import com.ironsource.wb;
import com.ironsource.x7;
import com.ironsource.y0;
import java.util.Date;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class r extends y implements RewardedVideoSmashListener, x7 {
    private b h;
    private cl i;
    private Timer j;
    private int k;
    private String l;
    private String m;
    private Placement n;
    private long o;
    private String p;
    private JSONObject q;
    private int r;
    private String s;
    private final Object t;
    private final Object u;
    private long v;
    private final ei.a w;

    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int i;
            boolean z;
            b bVar = r.this.h;
            b bVar2 = b.LOAD_IN_PROGRESS;
            String str = "Rewarded Video - load instance time out";
            if (bVar == bVar2 || r.this.h == b.INIT_IN_PROGRESS) {
                if (r.this.h == bVar2) {
                    i = 1025;
                } else {
                    i = 1032;
                    str = "Rewarded Video - init instance time out";
                }
                r.this.a(b.NOT_LOADED);
                z = true;
            } else {
                i = 510;
                z = false;
            }
            r.this.a(str);
            if (!z) {
                r.this.a(1208, new Object[][]{new Object[]{"errorCode", 1025}, new Object[]{"duration", Long.valueOf(r.this.v())}, new Object[]{"ext1", r.this.h.name()}});
                return;
            }
            r.this.a(dr.c.d, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i)}, new Object[]{"duration", Long.valueOf(r.this.v())}});
            r.this.a(1212, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i)}, new Object[]{com.ironsource.sdk.controller.f.b.f, str}, new Object[]{"duration", Long.valueOf(r.this.v())}});
            r.this.i.c(r.this);
        }
    }

    public enum b {
        NO_INIT,
        INIT_IN_PROGRESS,
        NOT_LOADED,
        LOAD_IN_PROGRESS,
        LOADED,
        SHOW_IN_PROGRESS,
        ENDED
    }

    public r(r rVar, cl clVar, AbstractAdapter abstractAdapter, int i, String str, JSONObject jSONObject, int i2, String str2) {
        this(rVar.l, rVar.m, ((y) rVar).b.h(), clVar, rVar.k, abstractAdapter, i);
        this.p = str;
        this.q = jSONObject;
        this.r = i2;
        this.s = str2;
    }

    public r(String str, String str2, NetworkSettings networkSettings, cl clVar, int i, AbstractAdapter abstractAdapter, int i2) {
        super(new a3(networkSettings, networkSettings.getRewardedVideoSettings(), IronSource.AD_UNIT.REWARDED_VIDEO), abstractAdapter);
        this.t = new Object();
        this.u = new Object();
        this.w = qm.M().e();
        this.l = str;
        this.m = str2;
        this.i = clVar;
        this.j = null;
        this.k = i;
        ((y) this).f = i2;
        this.h = b.NO_INIT;
        this.v = 0L;
        if (r()) {
            t();
        }
    }

    private void C() {
        try {
            String pluginType = ConfigFile.getConfigFile().getPluginType();
            if (TextUtils.isEmpty(pluginType)) {
                return;
            }
            ((y) this).a.setPluginData(pluginType);
        } catch (Throwable th) {
            n9.d().a(th);
            a("setCustomParams() " + th.getMessage());
        }
    }

    private void D() {
        synchronized (this.u) {
            Timer timer = new Timer();
            this.j = timer;
            timer.schedule(new a(), this.k * y0.a.b);
        }
    }

    private void E() {
        synchronized (this.u) {
            Timer timer = this.j;
            if (timer != null) {
                timer.cancel();
                this.j = null;
            }
        }
    }

    private void a(int i, Object[][] objArr, boolean z) {
        Placement placement;
        Map<String, Object> mapM = m();
        if (!TextUtils.isEmpty(this.p)) {
            mapM.put(d.c, this.p);
        }
        JSONObject jSONObject = this.q;
        if (jSONObject != null && jSONObject.length() > 0) {
            mapM.put(d.i, this.q);
        }
        if (z && (placement = this.n) != null && !TextUtils.isEmpty(placement.getPlacementName())) {
            mapM.put("placement", this.n.getPlacementName());
        }
        if (c(i)) {
            er.i().a(mapM, this.r, this.s);
        }
        mapM.put("sessionDepth", Integer.valueOf(((y) this).f));
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    mapM.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e) {
                n9.d().a(e);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, c() + " smash: RV sendProviderEvent " + Log.getStackTraceString(e), 3);
            }
        }
        er.i().a(new wb(i, new JSONObject(mapM)));
        if (i == 1203) {
            this.w.b(IronSource.AD_UNIT.REWARDED_VIDEO);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b bVar) {
        a("current state=" + this.h + ", new state=" + bVar);
        synchronized (this.t) {
            this.h = bVar;
        }
    }

    private void b(int i) {
        b(i, null);
    }

    private boolean c(int i) {
        return i == 1001 || i == 1002 || i == 1200 || i == 1212 || i == 1213 || i == 1005 || i == 1203 || i == 1201 || i == 1202 || i == 1006 || i == 1010;
    }

    private void t() {
        a("isBidder = " + p() + ", shouldEarlyInit = " + s());
        a(b.INIT_IN_PROGRESS);
        C();
        try {
            ((y) this).a.initRewardedVideoWithCallback(this.l, this.m, ((y) this).d, this);
        } catch (Throwable th) {
            n9.d().a(th);
            b("initForBidding exception: " + th.getLocalizedMessage());
            onRewardedVideoInitFailed(new IronSourceError(1040, th.getLocalizedMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long v() {
        return new Date().getTime() - this.o;
    }

    public boolean A() {
        if (this.h != b.LOADED) {
            return false;
        }
        try {
            return ((y) this).a.isRewardedVideoAvailable(((y) this).d);
        } catch (Throwable th) {
            n9.d().a(th);
            b("isReadyToShow exception: " + th.getLocalizedMessage());
            a(81322, new Object[][]{new Object[]{"errorCode", 5002}, new Object[]{com.ironsource.sdk.controller.f.b.f, th.getLocalizedMessage()}});
            return false;
        }
    }

    public void B() {
        a(1401);
    }

    public void a(int i) {
        a(i, null, false);
    }

    public void a(int i, Object[][] objArr) {
        a(i, objArr, false);
    }

    public void a(Placement placement) {
        E();
        a("showVideo()");
        this.n = placement;
        a(b.SHOW_IN_PROGRESS);
        b(dr.a.b);
        try {
            ((y) this).a.showRewardedVideo(((y) this).d, this);
        } catch (Throwable th) {
            n9.d().a(th);
            b("showVideo exception: " + th.getLocalizedMessage());
            onRewardedVideoAdShowFailed(new IronSourceError(1038, th.getLocalizedMessage()));
        }
    }

    public void a(String str, JSONObject jSONObject) {
        b bVar;
        b bVar2;
        a("loadVideo() auctionId: " + this.p + " state: " + this.h);
        ((y) this).g = null;
        a(false);
        synchronized (this.t) {
            bVar = this.h;
            bVar2 = b.LOAD_IN_PROGRESS;
            if (bVar != bVar2 && bVar != b.SHOW_IN_PROGRESS) {
                a(bVar2);
            }
        }
        if (bVar == bVar2) {
            a(81316, new Object[][]{new Object[]{"errorCode", 5003}, new Object[]{com.ironsource.sdk.controller.f.b.f, "load during load"}});
            return;
        }
        if (bVar == b.SHOW_IN_PROGRESS) {
            a(81316, new Object[][]{new Object[]{"errorCode", 5004}, new Object[]{com.ironsource.sdk.controller.f.b.f, "load during show"}});
            return;
        }
        D();
        this.o = new Date().getTime();
        a(1001);
        try {
            if (p()) {
                ((y) this).a.loadRewardedVideoForBidding(((y) this).d, jSONObject, str, this);
            } else {
                C();
                ((y) this).a.initAndLoadRewardedVideo(this.l, this.m, ((y) this).d, jSONObject, this);
            }
        } catch (Throwable th) {
            n9.d().a(th);
            b("loadVideo exception: " + th.getLocalizedMessage());
            a(81322, new Object[][]{new Object[]{"errorCode", Integer.valueOf(p() ? 5005 : 5008)}, new Object[]{com.ironsource.sdk.controller.f.b.f, th.getLocalizedMessage()}});
        }
    }

    public void b(int i, Object[][] objArr) {
        a(i, objArr, true);
    }

    public void b(boolean z) {
        Object[][] objArr = new Object[1][];
        Object[] objArr2 = new Object[2];
        objArr2[0] = "status";
        objArr2[1] = z ? com.ironsource.mediationsdk.metadata.a.g : com.ironsource.mediationsdk.metadata.a.h;
        objArr[0] = objArr2;
        b(1209, objArr);
    }

    @Override // com.ironsource.x7
    public void collectBiddingData(AdData adData, BiddingDataCallback biddingDataCallback) {
        a(1020);
        try {
            ((y) this).a.collectRewardedVideoBiddingData(((y) this).d, adData != null ? pk.a((Map<String, Object>) adData.getAdUnitData()) : null, biddingDataCallback);
        } catch (Throwable th) {
            n9.d().a(th);
            b("collectBiddingData exception: " + th.getLocalizedMessage());
            IronLog.INTERNAL.error(th.toString());
        }
    }

    public IronSource.AD_UNIT d() {
        return IronSource.AD_UNIT.REWARDED_VIDEO;
    }

    public String k() {
        return "LWSProgRvSmash";
    }

    public int l() {
        return 2;
    }

    public void onRewardedVideoAdClicked() {
        a("onRewardedVideoAdClicked");
        this.i.b(this, this.n);
        b(dr.a.f);
    }

    public void onRewardedVideoAdClosed() {
        a("onRewardedVideoAdClosed");
        synchronized (this.t) {
            if (this.h == b.SHOW_IN_PROGRESS) {
                a(b.ENDED);
                this.v = new Date().getTime();
                this.i.b(this);
            } else {
                b(dr.a.g);
                a(81316, new Object[][]{new Object[]{"errorCode", 5009}, new Object[]{com.ironsource.sdk.controller.f.b.f, "adClosed: " + this.h}});
            }
        }
    }

    public void onRewardedVideoAdEnded() {
        a("onRewardedVideoAdEnded");
        this.i.f(this);
        b(1205);
    }

    public void onRewardedVideoAdOpened() {
        a("onRewardedVideoAdOpened");
        this.i.d(this);
        b(dr.a.d);
    }

    public void onRewardedVideoAdRewarded() {
        a("onRewardedVideoAdRewarded");
        long time = new Date().getTime();
        this.i.a(this, this.n);
        Map<String, Object> mapM = m();
        Placement placement = this.n;
        if (placement != null) {
            mapM.put("placement", placement.getPlacementName());
            mapM.put("rewardName", this.n.getRewardName());
            mapM.put("rewardAmount", Integer.valueOf(this.n.getRewardAmount()));
        }
        if (!TextUtils.isEmpty(p.j().i())) {
            mapM.put("dynamicUserId", p.j().i());
        }
        if (p.j().p() != null) {
            for (String str : p.j().p().keySet()) {
                mapM.put("custom_" + str, p.j().p().get(str));
            }
        }
        if (!TextUtils.isEmpty(this.p)) {
            mapM.put(d.c, this.p);
        }
        JSONObject jSONObject = this.q;
        if (jSONObject != null && jSONObject.length() > 0) {
            mapM.put(d.i, this.q);
        }
        if (c(dr.a.i)) {
            er.i().a(mapM, this.r, this.s);
        }
        mapM.put("sessionDepth", Integer.valueOf(((y) this).f));
        wb wbVar = new wb(dr.a.i, new JSONObject(mapM));
        wbVar.a("transId", IronSourceUtils.getTransId(wbVar.d(), c()));
        long j = this.v;
        if (j != 0) {
            long j2 = time - j;
            a("onRewardedVideoAdRewarded timeAfterClosed=" + j2);
            wbVar.a("duration", Long.valueOf(j2));
        }
        er.i().a(wbVar);
    }

    public void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
        a("onRewardedVideoAdShowFailed error=" + ironSourceError.getErrorMessage());
        b(dr.a.c, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{com.ironsource.sdk.controller.f.b.f, ironSourceError.getErrorMessage()}});
        synchronized (this.t) {
            if (this.h == b.SHOW_IN_PROGRESS) {
                a(b.ENDED);
                this.i.a(ironSourceError, this);
            } else {
                a(81316, new Object[][]{new Object[]{"errorCode", 5006}, new Object[]{com.ironsource.sdk.controller.f.b.f, "showFailed: " + this.h}});
            }
        }
    }

    public void onRewardedVideoAdStarted() {
        a("onRewardedVideoAdStarted");
        this.i.a(this);
        b(1204);
    }

    public void onRewardedVideoAdVisible() {
        a("onRewardedVideoAdVisible");
        b(dr.a.e);
    }

    public void onRewardedVideoAvailabilityChanged(boolean z) {
        boolean z2;
        a("onRewardedVideoAvailabilityChanged available=" + z + " state=" + this.h.name());
        synchronized (this.t) {
            if (this.h == b.LOAD_IN_PROGRESS) {
                a(z ? b.LOADED : b.NOT_LOADED);
                z2 = false;
            } else {
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                a(1207, new Object[][]{new Object[]{"ext1", this.h.name()}});
                return;
            } else {
                a(1208, new Object[][]{new Object[]{"errorCode", 1034}, new Object[]{"duration", Long.valueOf(v())}, new Object[]{"ext1", this.h.name()}});
                return;
            }
        }
        E();
        a(z ? dr.c.c : dr.c.d, new Object[][]{new Object[]{"duration", Long.valueOf(v())}});
        if (z) {
            this.i.e(this);
        } else {
            this.i.c(this);
        }
    }

    public void onRewardedVideoInitFailed(IronSourceError ironSourceError) {
        a("onRewardedVideoInitFailed error=" + ironSourceError.getErrorMessage());
        E();
        a(dr.c.d, new Object[][]{new Object[]{"errorCode", 1033}, new Object[]{"duration", Long.valueOf(v())}});
        a(1212, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{com.ironsource.sdk.controller.f.b.f, ironSourceError.getErrorMessage()}, new Object[]{"duration", Long.valueOf(v())}});
        synchronized (this.t) {
            if (this.h == b.INIT_IN_PROGRESS) {
                a(b.NO_INIT);
                this.i.c(this);
            } else {
                a(81316, new Object[][]{new Object[]{"errorCode", 5008}, new Object[]{com.ironsource.sdk.controller.f.b.f, "initFailed: " + this.h}});
            }
        }
    }

    public void onRewardedVideoInitSuccess() {
        a("onRewardedVideoInitSuccess");
        synchronized (this.t) {
            if (this.h == b.INIT_IN_PROGRESS) {
                a(b.NOT_LOADED);
                return;
            }
            a(81316, new Object[][]{new Object[]{"errorCode", 5007}, new Object[]{com.ironsource.sdk.controller.f.b.f, "initSuccess: " + this.h}});
        }
    }

    public void onRewardedVideoLoadFailed(IronSourceError ironSourceError) {
        if (ironSourceError.getErrorCode() == 1058) {
            a(1213, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"duration", Long.valueOf(v())}});
            return;
        }
        if (ironSourceError.getErrorCode() == 1057) {
            ((y) this).g = Long.valueOf(System.currentTimeMillis());
        }
        a(1212, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{com.ironsource.sdk.controller.f.b.f, ironSourceError.getErrorMessage()}, new Object[]{"duration", Long.valueOf(v())}});
    }

    public void onRewardedVideoLoadSuccess() {
    }

    public String u() {
        return this.p;
    }

    public LoadWhileShowSupportState w() {
        try {
            return ((y) this).a.getLoadWhileShowSupportState(((y) this).d);
        } catch (Throwable th) {
            n9.d().a(th);
            b("Exception while calling adapter.getLoadWhileShowSupportState() - " + th.getLocalizedMessage());
            return LoadWhileShowSupportState.NONE;
        }
    }

    public Placement x() {
        return this.n;
    }

    public boolean y() {
        return this.h == b.LOADED;
    }

    public boolean z() {
        b bVar = this.h;
        return bVar == b.INIT_IN_PROGRESS || bVar == b.LOAD_IN_PROGRESS;
    }
}
