package e;

import android.app.Activity;
import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainWdNativeAdCallback;
import com.yk.e.util.AdLog;
import com.yk.e.util.IDUtil;

/* JADX INFO: compiled from: PangleWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a extends q {
    public Activity K;
    public MainWdNativeAdCallback L;
    public d.c M;
    public String N = "";
    public String O = "";
    public final C0003a P = new C0003a();
    public b Q = new b();

    /* JADX INFO: renamed from: e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PangleWorldNative.java */
    public class C0003a implements PAGNativeAdLoadListener {
        public final void onAdLoaded(Object obj) {
            int dimensionPixelOffset = a.this.K.getResources().getDimensionPixelOffset(IDUtil.getDimen(a.this.K, "dp_135"));
            a.this.M.e(a.this.Q);
            a.this.M.f();
            d.c cVar = a.this.M;
            Activity unused = a.this.K;
            cVar.d((PAGNativeAd) obj, -1, dimensionPixelOffset, -1, dimensionPixelOffset);
        }

        public C0003a() {
        }

        public final void onError(int i, String str) {
            a.this.B(i + ", " + str);
        }
    }

    /* JADX INFO: compiled from: PangleWorldNative.java */
    public class b implements d.c.a {
        public final void onVideoAdComplete() {
        }

        public final void onVideoAdPaused() {
        }

        public final void onVideoAdPlay() {
        }

        public b() {
        }

        public final void IL1Iii() {
            a aVar = a.this;
            aVar.L.onAdShow(aj.l.f(null, ((j.d) aVar).e));
        }

        public final void onAdClick() {
            a.this.L.onAdClick();
        }

        public final void onAdClose() {
            a.this.L.onAdClose();
        }

        public final void onAdLoaded(View view) {
            a.this.L.onAdLoaded(view);
        }

        public final void onVideoError() {
            a.this.D("");
        }
    }

    public final void O(Activity activity, j.n.a aVar) {
        this.K = activity;
        this.L = aVar;
        i.e eVar = ((j.d) this).j;
        this.N = eVar.a;
        this.O = eVar.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("appID ");
        sbIL1Iii.append(this.N);
        sbIL1Iii.append(", posID ");
        sbIL1Iii.append(this.O);
        AdLog.d(sbIL1Iii.toString());
        this.M = new d.c(activity);
        ILil.IL1Iii(activity.getApplicationContext(), new y(this, activity), this.N);
    }
}
