package j;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.yk.e.callBack.MainAdCallBack;
import com.yk.e.callBack.MainFloatViewCallback;
import com.yk.e.object.AdSdkStateCode;
import com.yk.e.object.MainParams;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.IDUtil;
import com.yk.e.util.LogUtil;
import com.yk.e.util.StringUtil;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BaseLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a {
    public long I11L;
    public JSONArray I1I;
    public Activity IL1Iii;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f1IL;
    public String adPlcID;
    public long llliI;
    public int ILil = 0;
    public long Ilil = 0L;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f12lLi1LL = 0L;
    public String curAdType = "";

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String f7iILLL1 = "";

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f2IiL = false;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f5L11I = false;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f13il = false;
    public boolean ILL = false;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f4Ll1 = false;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f8lIiI = false;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f0ILl = false;
    public boolean Lil = false;
    public boolean LlLI1 = false;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean f11llL1ii = false;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f10lIlii = false;
    public boolean iIi1 = false;
    public boolean iIlLiL = false;
    public int I11li1 = 1;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int f14lL = 0;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public MainParams f15l = new MainParams();
    public i.e thirdParams = null;
    public String platform = "";

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public String f171 = "";

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public String f6LlLLL = "";

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public double f9lIII = 0.0d;
    public boolean LL1IL = false;

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public int f3L111 = 0;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final Handler f16LLlI1 = new Handler(Looper.getMainLooper(), new C0006a());

    /* JADX INFO: renamed from: j.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseLoader.java */
    public class C0006a implements Handler.Callback {
        public C0006a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            JSONObject jSONObject = (JSONObject) message.obj;
            a aVar = a.this;
            aVar.ILL = false;
            aVar.f4Ll1 = false;
            aVar.f5L11I = false;
            aVar.f8lIiI = false;
            aVar.f13il = false;
            aVar.f2IiL = false;
            aVar.f0ILl = false;
            aVar.Lil = false;
            aVar.LlLI1 = false;
            aVar.f11llL1ii = false;
            aVar.f10lIlii = false;
            aVar.iIi1 = false;
            aVar.iIlLiL = false;
            aVar.ILil(jSONObject);
            a.this.IL1Iii(jSONObject);
            return false;
        }
    }

    /* JADX INFO: compiled from: BaseLoader.java */
    public class b implements Runnable {
        public final /* synthetic */ MainAdCallBack a;

        public b(MainAdCallBack mainAdCallBack) {
            this.a = mainAdCallBack;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AdLog.e("Ad platform is null!!!");
            a aVar = a.this;
            a.this.IL1Iii(AdSdkStateCode.MAIN_LOGIC_ERROR, String.format("platform:%s, msg:%s", aVar.platform, IDUtil.getString(aVar.IL1Iii, "main_ad_load_err")), this.a);
        }
    }

    public final void IL1Iii(int i, String str, MainFloatViewCallback mainFloatViewCallback) {
        this.iIlLiL = false;
        AdLog.subAd(this.curAdType + " sdk获取数据失败");
        if (mainFloatViewCallback != null) {
            mainFloatViewCallback.onAdFail(i, str);
        }
    }

    public void IL1Iii(JSONObject jSONObject) {
    }

    public final void ILil() {
        this.llliI = System.currentTimeMillis() - this.f12lLi1LL;
        AdLog.subAd(this.curAdType + " 加载广告耗时 = " + this.llliI + "ms");
    }

    public int getApiAdType() {
        return 0;
    }

    public String getSubPlatform() {
        return "";
    }

    public boolean isExpired() {
        return true;
    }

    public boolean isSupportAdCache() {
        return false;
    }

    public void onAdBidLose() {
    }

    public void onAdBidWin() {
    }

    public void setNativeViewWH(int i, int i2) {
    }

    public void collectErrMsg(Context context, String str, String str2, String str3) {
        aj.l.n(context, this.adPlcID, this.platform, str, str2, str3);
    }

    public int getLoadTimeOut() {
        return this.f3L111;
    }

    public double getRevenue() {
        return this.f9lIII;
    }

    public i.e getThirdParams() {
        return this.thirdParams;
    }

    public void loadAd() {
        if (this.iIlLiL) {
            return;
        }
        this.iIlLiL = true;
        AdLog.subAd(this.curAdType + " 连接sdk获取数据");
        this.Ilil = new Date().getTime();
        this.f7iILLL1 = StringUtil.getUUID();
        this.ILL = false;
        this.f4Ll1 = false;
        this.f5L11I = false;
        this.f8lIiI = false;
        this.f13il = false;
        this.f2IiL = false;
        this.f0ILl = false;
        this.Lil = false;
        this.LlLI1 = false;
        this.f11llL1ii = false;
        this.f10lIlii = false;
        this.iIi1 = false;
        this.iIlLiL = false;
    }

    public void setLoadTimeOut(int i) {
        this.f3L111 = i;
    }

    public void setRefreshAdCache(boolean z) {
        this.LL1IL = z;
    }

    public void setRevenue(double d) {
        this.f9lIII = d;
    }

    public void startLoadData(Object... objArr) {
        long time = new Date().getTime();
        this.f12lLi1LL = time;
        this.I11L = time - this.Ilil;
        AdLog.subAd(this.curAdType + " 连接服务器耗时 = " + this.I11L + "ms");
        this.I11li1 = ((Integer) objArr[0]).intValue();
        JSONArray jSONArray = (JSONArray) objArr[1];
        this.I1I = jSONArray;
        if (jSONArray.length() > 0) {
            if (this.f1IL == 1) {
                this.I11li1 = 1;
            }
            for (int i = 0; i < this.I11li1 && i < this.I1I.length(); i++) {
                this.ILil = i;
                JSONArray jSONArray2 = this.I1I;
                Message messageObtainMessage = this.f16LLlI1.obtainMessage();
                messageObtainMessage.obj = jSONArray2.opt(i);
                messageObtainMessage.sendToTarget();
            }
        }
    }

    public final void IL1Iii(int i, String str, MainAdCallBack mainAdCallBack) {
        try {
            String strValueOf = String.valueOf(IL1Iii(i, str));
            String strValueOf2 = String.valueOf(this.LL1IL ? AdSdkStateCode.REFRESH_ERR_4_API : 0);
            collectErrMsg(this.IL1Iii, i + ", " + str, strValueOf, strValueOf2);
            int length = this.I1I.length();
            this.f14lL = this.f14lL + 1;
            AdLog.subAd("失败个数：" + this.f14lL);
            int i2 = this.ILil;
            if (i2 < length - 1) {
                int i3 = i2 + 1;
                this.ILil = i3;
                JSONArray jSONArray = this.I1I;
                Message messageObtainMessage = this.f16LLlI1.obtainMessage();
                messageObtainMessage.obj = jSONArray.opt(i3);
                messageObtainMessage.sendToTarget();
                return;
            }
            if (this.f8lIiI || this.f14lL != length) {
                return;
            }
            this.f8lIiI = true;
            this.iIlLiL = false;
            if (mainAdCallBack != null) {
                mainAdCallBack.onAdFail(i, str);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public final void ILil(JSONObject jSONObject) {
        try {
            this.platform = jSONObject.optString("platform");
            this.f171 = jSONObject.optString("adID");
            this.f6LlLLL = jSONObject.optString("sourceID");
            String strOptString = jSONObject.optString("offline_adv");
            if (!"wx".equals(this.platform) && TextUtils.isEmpty(strOptString)) {
                this.thirdParams = new i.e();
                this.thirdParams.a = jSONObject.optString("thirdAppID");
                this.thirdParams.b = jSONObject.optString("thirdAppKey");
                this.thirdParams.c = jSONObject.optString("thirdPosID");
                this.thirdParams.d = jSONObject.optInt("gWidth", 0);
                this.thirdParams.e = jSONObject.optInt("gHeight", 0);
                this.thirdParams.f = jSONObject.optString("thirdUnitID", "");
                this.thirdParams.g = jSONObject.optString("webPrice", "0");
                this.thirdParams.h = jSONObject.optString("autoFlush", "0");
            } else {
                MainParams mainParams = this.f15l;
                mainParams.platform = this.platform;
                mainParams.adID = this.f171;
                mainParams.sourceID = this.f6LlLLL;
                mainParams.logoUrl = jSONObject.optString("logoUrl");
                this.f15l.title = jSONObject.optString("title");
                this.f15l.name = jSONObject.optString("name");
                this.f15l.summary = jSONObject.optString("summary");
                this.f15l.type = jSONObject.optInt("type");
                this.f15l.clickUrl = jSONObject.optString("clickUrl");
                this.f15l.webUrl = jSONObject.optString("webUrl");
                this.f15l.packageName = jSONObject.optString("package");
                this.f15l.imgUrl = jSONObject.optString("imgUrl");
                this.f15l.videoUrl = jSONObject.optString("videoUrl");
                this.f15l.countDownTime = jSONObject.optInt("countDownTime");
                this.f15l.skipTime = jSONObject.optInt("skipTime");
                this.f15l.adAreaType = jSONObject.optInt("adAreaType");
                this.f15l.materialId = jSONObject.optString("materialId");
                this.f15l.videoWidth = jSONObject.optInt("videoWidth");
                this.f15l.videoHeight = jSONObject.optInt("videoHeight");
                this.f15l.adTitle = jSONObject.optString("adTitle");
                this.f15l.adDes = jSONObject.optString("adDes");
                this.f15l.adContent = jSONObject.optString("adContent");
                this.f15l.adTags = aj.l.q(jSONObject.optJSONArray("adTags"));
                this.f15l.forceClick = jSONObject.optInt("forceClick");
                this.f15l.fcDelayTime = jSONObject.optInt("fcDelayTime");
                this.f15l.m3u8Url = jSONObject.optString("m3u8Url");
                this.f15l.playable = jSONObject.optString("playable");
                this.f15l.playableUrl = jSONObject.optString("playable_url");
                this.f15l.webPrice = jSONObject.optString("webPrice", "0");
                IL1Iii(this.adPlcID, this.f15l.materialId);
                aj.l.s(this.IL1Iii, this.curAdType, this.f171);
            }
        } catch (Exception e) {
            LogUtil.printException(e);
        }
    }

    public static int IL1Iii(int i, String str) {
        int iIndexOf;
        int iIndexOf2;
        try {
            if (i == AdSdkStateCode.MAIN_RENDER_FAILED && i == AdSdkStateCode.THIRD_RENDER_FAILED && (iIndexOf = str.indexOf("msg:")) != -1 && (iIndexOf2 = str.indexOf(",", iIndexOf + 4)) != -1) {
                String str2 = str.substring(iIndexOf2 + 1).trim().split(", ")[0];
                if (!TextUtils.isEmpty(str2)) {
                    return Integer.parseInt(str2);
                }
            }
        } catch (NumberFormatException unused) {
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
        return 0;
    }

    public final void IL1Iii(MainAdCallBack mainAdCallBack) {
        this.IL1Iii.runOnUiThread(new b(mainAdCallBack));
    }

    public final void IL1Iii() {
        AdLog.subAd(this.curAdType + " platform = " + this.platform + " , 浮屏广告实例为空，请先实例化浮屏广告");
    }

    public static void IL1Iii(String str, String str2) {
        AdLog.d("addHistoryID adPlcID = " + str + ", materialId = " + str2);
        if (TextUtils.isEmpty(str2) || "0".equals(str2)) {
            return;
        }
        HashMap map = new HashMap();
        map.put(str, str2);
        Constant.historyMidList.add(map);
        AdLog.d("historyMidHashMap " + Constant.historyMidList.toString());
    }
}
