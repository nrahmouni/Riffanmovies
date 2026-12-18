package j;

import android.app.Activity;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.yk.e.I1I;
import com.yk.e.object.AdInfo;
import com.yk.e.object.MainParams;
import com.yk.e.util.AdLog;
import com.yk.e.util.LogUtil;
import com.yk.e.util.UsLocalSaveHelper;
import java.util.ArrayList;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: compiled from: BaseAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class d {
    public String a;
    public String b;
    public long c;
    public long d;
    public String e;
    public int f;
    public String g;
    public String h;
    public MainParams i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i.e f36j;
    public JSONObject k;
    public String l;
    public long m;
    public ArrayList n;
    public String o;
    public String p;
    public Activity q;
    public boolean r = false;

    public final void g(AdInfo adInfo, boolean z) {
        c(0, adInfo, z, 0L, 0L, null);
    }

    public void i(JSONObject jSONObject, int i, String str, String str2, String str3) {
        this.i = new MainParams();
        this.f = i;
        this.h = str;
        this.e = str2;
        this.l = str3;
        this.n = new ArrayList();
        try {
            this.k = jSONObject;
            this.g = jSONObject.optString("platform");
            this.a = this.k.optString("adID");
            this.b = this.k.optString("sourceID");
            String strOptString = this.k.optString("offline_adv");
            if ("wx".equals(this.g) || !TextUtils.isEmpty(strOptString)) {
                MainParams mainParams = this.i;
                mainParams.platform = this.g;
                mainParams.adID = this.a;
                mainParams.sourceID = this.b;
                mainParams.logoUrl = this.k.optString("logoUrl");
                this.i.title = this.k.optString("title");
                this.i.name = this.k.optString(RewardPlus.NAME);
                this.i.summary = this.k.optString("summary");
                this.i.type = this.k.optInt("type");
                this.i.clickUrl = this.k.optString("clickUrl");
                this.i.webUrl = this.k.optString("webUrl");
                this.i.packageName = this.k.optString("package");
                this.i.imgUrl = this.k.optString("imgUrl");
                this.i.videoUrl = this.k.optString("videoUrl");
                this.i.countDownTime = this.k.optInt("countDownTime");
                this.i.skipTime = this.k.optInt("skipTime");
                this.i.adAreaType = this.k.optInt("adAreaType");
                this.i.materialId = this.k.optString("materialId");
                this.i.videoWidth = this.k.optInt("videoWidth");
                this.i.videoHeight = this.k.optInt("videoHeight");
                this.i.adTitle = this.k.optString("adTitle");
                this.i.adDes = this.k.optString("adDes");
                this.i.adContent = this.k.optString("adContent");
                this.i.adTags = aj.l.q(this.k.optJSONArray("adTags"));
                this.i.forceClick = this.k.optInt("forceClick");
                this.i.fcDelayTime = this.k.optInt("fcDelayTime");
                this.i.m3u8Url = this.k.optString("m3u8Url");
                this.i.playable = this.k.optString("playable");
                this.i.playableUrl = this.k.optString("playable_url");
                this.i.webPrice = this.k.optString("webPrice", "0");
            } else {
                i.e eVar = new i.e();
                this.f36j = eVar;
                eVar.a = this.k.optString("thirdAppID");
                this.f36j.b = this.k.optString("thirdAppKey");
                this.f36j.c = this.k.optString("thirdPosID");
                this.f36j.d = this.k.optInt("gWidth", 0);
                this.f36j.e = this.k.optInt("gHeight", 0);
                this.f36j.f = this.k.optString("thirdUnitID", "");
                this.f36j.g = this.k.optString("webPrice", "0");
                this.f36j.h = this.k.optString("autoFlush", "0");
            }
            AdLog.subAd(this.h + " platform = " + this.g + " , 开始加载广告");
            this.c = new Date().getTime();
            e(9, this.r);
        } catch (Exception e) {
            LogUtil.printException(e);
        }
    }

    public final String a() {
        try {
            return this.k.optString("videoWebUrl", "");
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("getStringValue2 error, msg = "), e);
            return "";
        }
    }

    public final void b(int i) {
        this.d = new Date().getTime();
        AdLog.subAd(this.h + " platform = " + this.g + ", " + (i == 1 ? "成功" : "失败") + "：加载sdk内容耗时 = " + this.m + "ms");
    }

    public final void c(int i, AdInfo adInfo, boolean z, long j2, long j3, e.a.e eVar) {
        if (this.n.contains(Integer.valueOf(i))) {
            return;
        }
        this.n.add(Integer.valueOf(i));
        i.d dVar = new i.d();
        dVar.a = this.e;
        dVar.e = this.g;
        dVar.d = this.b;
        dVar.b = this.f;
        dVar.c = this.a;
        dVar.f = i;
        dVar.g = this.o;
        dVar.h = this.p;
        dVar.i = this.l;
        dVar.j = this.i.materialId;
        dVar.o = adInfo.getRevenue();
        dVar.n = adInfo.getRevenuePrecision();
        dVar.p = adInfo.getNetworkName();
        dVar.k = z ? 1 : 0;
        dVar.l = j2;
        dVar.m = j3;
        aj.j.d().s(dVar, new b(eVar));
    }

    public final void d(int i, e.a.e eVar) {
        c(i, new AdInfo(), false, 0L, 0L, eVar);
    }

    public final void f(Activity activity) {
        this.q = activity;
    }

    public final void h(String str) {
        AdLog.subAd(this.h + " platform = " + this.g + " , " + str);
    }

    public final void j(boolean z) {
        this.r = z;
    }

    public final void k() {
        AdLog.d("setAdCostTime");
        if (this.d == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.d = jCurrentTimeMillis;
            this.m = jCurrentTimeMillis - this.c;
        }
    }

    public final void e(int i, boolean z) {
        long adApiCostTime = UsLocalSaveHelper.getInstance().getAdApiCostTime(this.e);
        c(i, new AdInfo(), z, this.m, adApiCostTime, null);
    }
}
