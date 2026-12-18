package yc;

import android.app.Activity;
import com.mbridge.msdk.newinterstitial.out.MBNewInterstitialHandler;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.yk.e.ILil;
import com.yk.e.callBack.MainInterstitialAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: MintegralInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class y extends u {
    public MainInterstitialAdCallBack B;
    public MBNewInterstitialHandler C;
    public String D = "";
    public String E = "";
    public String F = "";
    public String G = "";
    public a H = new a();

    /* JADX INFO: compiled from: MintegralInterstitial.java */
    public class a implements NewInterstitialListener {
        public final void onAdCloseWithNIReward(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
        }

        public final void onEndcardShow(MBridgeIds mBridgeIds) {
        }

        public final void onVideoComplete(MBridgeIds mBridgeIds) {
        }

        public a() {
        }

        public final void onAdClicked(MBridgeIds mBridgeIds) {
            y.this.B.onAdClick();
        }

        public final void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
            y.this.B.onAdClose();
        }

        public final void onAdShow(MBridgeIds mBridgeIds) {
            y yVar = y.this;
            yVar.B.onAdShow(aj.l.f(mBridgeIds, ((j.d) yVar).e));
        }

        public final void onLoadCampaignSuccess(MBridgeIds mBridgeIds) {
            AdLog.d("MintegralInterstitial onLoadCampaignSuccess");
        }

        public final void onResourceLoadFail(MBridgeIds mBridgeIds, String str) {
            y.this.B(str);
        }

        public final void onResourceLoadSuccess(MBridgeIds mBridgeIds) {
            y.this.B.onAdLoaded();
        }

        public final void onShowFail(MBridgeIds mBridgeIds, String str) {
            y.this.B(str);
        }
    }

    public final boolean E() {
        try {
            MBNewInterstitialHandler mBNewInterstitialHandler = this.C;
            if (mBNewInterstitialHandler != null) {
                return true ^ mBNewInterstitialHandler.isReady();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
        return true;
    }

    public final void L(Activity activity, j.p.a aVar) {
        this.B = aVar;
        try {
            i.e eVar = ((j.d) this).j;
            String str = eVar.b;
            this.D = str;
            String str2 = eVar.a;
            this.E = str2;
            String str3 = eVar.c;
            this.F = str3;
            String str4 = eVar.f;
            this.G = str4;
            AdLog.i(String.format("appKey %s, appID %s, placementId %s, unitID %s", str, str2, str3, str4));
            ILil.IL1Iii(activity.getApplicationContext(), this.E, this.D, new yc.a(this, activity));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }

    public final void N() {
        try {
            MBNewInterstitialHandler mBNewInterstitialHandler = this.C;
            if (mBNewInterstitialHandler == null) {
                B("ad instance is null");
            } else if (mBNewInterstitialHandler.isReady()) {
                this.C.show();
            } else {
                B("ad not ready");
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            B(e.getMessage());
        }
    }
}
