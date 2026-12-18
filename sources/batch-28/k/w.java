package k;

import android.app.Activity;
import android.view.ViewGroup;
import com.mbridge.msdk.out.MBSplashHandler;
import com.mbridge.msdk.out.MBSplashLoadListener;
import com.mbridge.msdk.out.MBSplashShowListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.yk.e.ILil;
import com.yk.e.callBack.MainSplashAdCallBack;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;

/* JADX INFO: compiled from: MintegralSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class w extends t {
    public Activity B;
    public MainSplashAdCallBack C;
    public ViewGroup E;
    public MBSplashHandler J;
    public int D = 10;
    public String F = "";
    public String G = "";
    public String H = "";
    public String I = "";
    public a K = new a();
    public b L = new b();

    /* JADX INFO: compiled from: MintegralSplash.java */
    public class a implements MBSplashLoadListener {
        public a() {
        }

        public final void isSupportZoomOut(MBridgeIds mBridgeIds, boolean z) {
            AdLog.d("isSupportZoomOut " + z);
        }

        public final void onLoadFailed(MBridgeIds mBridgeIds, String str, int i) {
            w.this.B(str);
        }

        public final void onLoadSuccessed(MBridgeIds mBridgeIds, int i) {
            w.this.C.onAdLoaded();
        }
    }

    /* JADX INFO: compiled from: MintegralSplash.java */
    public class b implements MBSplashShowListener {
        public b() {
        }

        public final void onAdClicked(MBridgeIds mBridgeIds) {
            MainSplashAdCallBack mainSplashAdCallBack = w.this.C;
            if (mainSplashAdCallBack != null) {
                mainSplashAdCallBack.onAdClick();
            }
        }

        public final void onAdTick(MBridgeIds mBridgeIds, long j) {
            AdLog.d("onAdTick");
        }

        public final void onDismiss(MBridgeIds mBridgeIds, int i) {
            MainSplashAdCallBack mainSplashAdCallBack = w.this.C;
            if (mainSplashAdCallBack != null) {
                mainSplashAdCallBack.onAdClose();
            }
        }

        public final void onShowFailed(MBridgeIds mBridgeIds, String str) {
            w.this.B(str);
        }

        public final void onShowSuccessed(MBridgeIds mBridgeIds) {
            w wVar = w.this;
            MainSplashAdCallBack mainSplashAdCallBack = wVar.C;
            if (mainSplashAdCallBack != null) {
                mainSplashAdCallBack.onAdShow(aj.l.f(null, ((j.d) wVar).e));
            }
        }

        public final void onZoomOutPlayFinish(MBridgeIds mBridgeIds) {
            AdLog.d("onZoomOutPlayFinish");
        }

        public final void onZoomOutPlayStart(MBridgeIds mBridgeIds) {
            AdLog.d("onZoomOutPlayStart");
        }
    }

    @Override // k.t
    public final void L(Activity activity, ViewGroup viewGroup, j.h.a aVar) {
        this.B = activity;
        this.C = aVar;
        this.E = viewGroup;
        i.e eVar = ((j.d) this).j;
        String str = eVar.a;
        this.G = str;
        String str2 = eVar.b;
        this.F = str2;
        String str3 = eVar.c;
        this.H = str3;
        String str4 = eVar.f;
        this.I = str4;
        AdLog.i(String.format("appKey %s, appID %s, placementId %s, unitID %s", str2, str, str3, str4));
        try {
            ILil.IL1Iii(activity.getApplicationContext(), this.G, this.F, new i0(this, activity));
            Constant.addFragmentListener(activity, new q(this));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            B(e.getMessage());
        }
    }

    @Override // k.t
    public final void N() {
        try {
            Activity activity = this.B;
            if (activity == null || activity.isFinishing()) {
                B("SplashAD activity is finish!");
            } else if (this.J.isReady()) {
                this.J.show(this.E);
            } else {
                this.J.loadAndShow(this.E);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
