package f;

import android.app.Activity;
import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainBannerCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: PangleBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j extends l {
    public MainBannerCallBack C;
    public d.c D;
    public String E = "";
    public String F = "";
    public final a G = new a();
    public b H = new b();

    /* JADX INFO: compiled from: PangleBanner.java */
    public class a implements PAGNativeAdLoadListener {
        public final void onAdLoaded(Object obj) {
            int i;
            int i2;
            PAGNativeAd pAGNativeAd = (PAGNativeAd) obj;
            j jVar = j.this;
            i.e eVar = ((j.d) jVar).j;
            if (eVar == null || (i = eVar.d) == 0) {
                i = 1000;
            }
            if (eVar == null || (i2 = eVar.e) == 0) {
                i2 = 570;
            }
            int i3 = i2;
            d.c cVar = jVar.D;
            cVar.b = jVar.H;
            cVar.d(pAGNativeAd, i, i3, jVar.A, jVar.B);
        }

        public a() {
        }

        public final void onError(int i, String str) {
            j.this.B(i + ", " + str);
        }
    }

    /* JADX INFO: compiled from: PangleBanner.java */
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
            j jVar = j.this;
            jVar.C.onAdShow(aj.l.f(null, ((j.d) jVar).e));
        }

        public final void onAdClick() {
            j.this.C.onAdClick();
        }

        public final void onAdClose() {
            j.this.C.onAdClose();
        }

        public final void onAdLoaded(View view) {
            j.this.C.onAdLoaded(view);
        }

        public final void onVideoError() {
            j.this.D("");
        }
    }

    @Override // f.l
    public final void M(Activity activity, j.k.a aVar) {
        this.C = aVar;
        i.e eVar = ((j.d) this).j;
        this.E = eVar.a;
        this.F = eVar.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("appID ");
        sbIL1Iii.append(this.E);
        sbIL1Iii.append(", posID ");
        sbIL1Iii.append(this.F);
        AdLog.d(sbIL1Iii.toString());
        this.D = new d.c(activity);
        ILil.IL1Iii(activity.getApplicationContext(), new n(this, activity), this.E);
    }
}
