package l;

import android.app.Activity;
import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainNativeAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: PangleNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a extends r {
    public MainNativeAdCallBack A;
    public d.c B;
    public int C;
    public int D;
    public String E = "";
    public String F = "";
    public final C0008a G = new C0008a();
    public b H = new b();

    /* JADX INFO: renamed from: l.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PangleNative.java */
    public class C0008a implements PAGNativeAdLoadListener {
        public final void onAdLoaded(Object obj) {
            int i;
            int i2;
            PAGNativeAd pAGNativeAd = (PAGNativeAd) obj;
            a aVar = a.this;
            i.e eVar = ((j.d) aVar).j;
            if (eVar == null || (i = eVar.d) == 0) {
                i = 1056;
            }
            if (eVar == null || (i2 = eVar.e) == 0) {
                i2 = 465;
            }
            int i3 = i2;
            d.c cVar = aVar.B;
            cVar.b = aVar.H;
            cVar.d(pAGNativeAd, i, i3, aVar.C, aVar.D);
        }

        public C0008a() {
        }

        public final void onError(int i, String str) {
            a.this.B(i + ", " + str);
        }
    }

    /* JADX INFO: compiled from: PangleNative.java */
    public class b implements d.c.a {
        public final void onVideoAdPaused() {
        }

        public b() {
        }

        public final void IL1Iii() {
            a aVar = a.this;
            aVar.A.onAdShow(aj.l.f(null, ((j.d) aVar).e));
        }

        public final void onAdClick() {
            a.this.A.onAdClick();
        }

        public final void onAdClose() {
            a.this.A.onAdClose();
        }

        public final void onAdLoaded(View view) {
            a.this.A.onAdLoaded(view);
        }

        public final void onVideoAdComplete() {
            a.this.A.onAdVideoComplete();
        }

        public final void onVideoAdPlay() {
            a.this.A.onAdVideoStart();
        }

        public final void onVideoError() {
            a.this.D("");
        }
    }

    @Override // l.r
    public final void L(Activity activity, int i, int i2, j.j.a aVar) {
        this.A = aVar;
        this.C = i;
        this.D = i2;
        i.e eVar = ((j.d) this).j;
        this.E = eVar.a;
        this.F = eVar.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("appID ");
        sbIL1Iii.append(this.E);
        sbIL1Iii.append(", posID ");
        sbIL1Iii.append(this.F);
        AdLog.d(sbIL1Iii.toString());
        this.B = new d.c(activity);
        ILil.IL1Iii(activity.getApplicationContext(), new z(this, activity), this.E);
    }
}
