package c;

import android.app.Activity;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.out.RewardVideoListener;
import com.yk.e.ILil;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: MintegralRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a extends s {
    public MainRewardVideoAdCallBack A;
    public MBRewardVideoHandler B;
    public String C = "";
    public String D = "";
    public String E = "";
    public String F = "";
    public C0004a G = new C0004a();

    /* JADX INFO: renamed from: c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MintegralRewardVideo.java */
    public class C0004a implements RewardVideoListener {
        public final void onEndcardShow(MBridgeIds mBridgeIds) {
        }

        public final void onLoadSuccess(MBridgeIds mBridgeIds) {
        }

        public C0004a() {
        }

        public final void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
            a.this.A.onAdClose();
            if (rewardInfo.isCompleteView()) {
                a.this.A.onReward("");
            }
        }

        public final void onAdShow(MBridgeIds mBridgeIds) {
            a aVar = a.this;
            aVar.A.onAdShow(aj.l.f(null, ((j.d) aVar).e));
        }

        public final void onShowFail(MBridgeIds mBridgeIds, String str) {
            a.this.B(str);
        }

        public final void onVideoAdClicked(MBridgeIds mBridgeIds) {
            a.this.A.onAdClick();
        }

        public final void onVideoComplete(MBridgeIds mBridgeIds) {
            a.this.A.onAdVideoComplete();
        }

        public final void onVideoLoadFail(MBridgeIds mBridgeIds, String str) {
            a.this.B(str);
        }

        public final void onVideoLoadSuccess(MBridgeIds mBridgeIds) {
            a.this.A.onAdVideoCache();
        }
    }

    public final void L(Activity activity, int i, j.e.a aVar) {
        this.A = aVar;
        try {
            i.e eVar = ((j.d) this).j;
            String str = eVar.b;
            this.C = str;
            String str2 = eVar.a;
            this.D = str2;
            String str3 = eVar.c;
            this.E = str3;
            String str4 = eVar.f;
            this.F = str4;
            AdLog.i(String.format("appKey %s, appID %s, placementId %s, unitID %s", str, str2, str3, str4));
            ILil.IL1Iii(activity.getApplicationContext(), this.D, this.C, new a0(this, activity));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            B(e.getMessage());
        }
    }

    public final void M() {
        try {
            MBRewardVideoHandler mBRewardVideoHandler = this.B;
            if (mBRewardVideoHandler == null) {
                B("ad instance is null");
            } else if (mBRewardVideoHandler.isReady()) {
                this.B.show();
            } else {
                B("ad not ready");
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            B(e.getMessage());
        }
    }
}
