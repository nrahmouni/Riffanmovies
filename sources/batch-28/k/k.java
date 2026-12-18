package k;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainSplashAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: PangleSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class k extends t {
    public Activity B;
    public MainSplashAdCallBack C;
    public PAGAppOpenAd E;
    public int D = 10000;
    public String F = "";
    public String G = "";
    public a H = new a();
    public b I = new b();

    /* JADX INFO: compiled from: PangleSplash.java */
    public class a implements PAGAppOpenAdLoadListener {
        public a() {
        }

        public final void onAdLoaded(Object obj) {
            k kVar = k.this;
            kVar.E = (PAGAppOpenAd) obj;
            kVar.C.onAdLoaded();
        }

        public final void onError(int i, String str) {
            k.this.D(i + ", " + str);
        }
    }

    /* JADX INFO: compiled from: PangleSplash.java */
    public class b extends PAGAppOpenAdInteractionCallback {
        public b() {
        }

        public final void onAdClicked() {
            super.onAdClicked();
            k.this.C.onAdClick();
        }

        public final void onAdDismissed() {
            super.onAdDismissed();
            k.this.C.onAdClose();
        }

        public final void onAdShowFailed(@NonNull PAGErrorModel pAGErrorModel) {
            super.onAdShowFailed(pAGErrorModel);
            k.this.B(pAGErrorModel.getErrorCode() + ", " + pAGErrorModel.getErrorMessage());
        }

        public final void onAdShowed() {
            super.onAdShowed();
            k.this.C.onAdShow(k.this.n(null));
        }
    }

    @Override // k.t
    public final void L(Activity activity, ViewGroup viewGroup, j.h.a aVar) {
        this.B = activity;
        this.C = aVar;
        i.e eVar = ((j.d) this).j;
        this.F = eVar.a;
        this.G = eVar.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("appID ");
        sbIL1Iii.append(this.F);
        sbIL1Iii.append(", posID ");
        sbIL1Iii.append(this.G);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity.getApplicationContext(), new l(this), this.F);
    }

    @Override // k.t
    public final void N() {
        try {
            PAGAppOpenAd pAGAppOpenAd = this.E;
            if (pAGAppOpenAd == null) {
                B("channelAppOpenAd is null");
                return;
            }
            pAGAppOpenAd.setAdInteractionListener(this.I);
            Activity activity = this.B;
            if (activity == null || activity.isFinishing()) {
                B("SplashAD activity is finish!");
            } else {
                this.E.show(this.B);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
