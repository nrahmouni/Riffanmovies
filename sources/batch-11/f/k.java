package f;

import android.app.Activity;
import android.os.Handler;
import androidx.annotation.NonNull;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.yk.e.callBack.MainBannerCallBack;
import com.yk.e.util.AdLog;
import java.util.ArrayList;

/* JADX INFO: compiled from: InmobiBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k extends l {
    public Activity C;
    public MainBannerCallBack D;
    public final ArrayList E = new ArrayList();
    public boolean F = false;
    public boolean G = false;
    public String H = "";
    public String I = "";
    public long J = 0L;

    /* JADX INFO: compiled from: InmobiBanner.java */
    public final class a extends NativeAdEventListener {
        public a() {
        }

        public final void onAdFullScreenDismissed(InMobiNative inMobiNative) {
        }

        public final void onAdFullScreenDisplayed(InMobiNative inMobiNative) {
        }

        public final void onAdFullScreenWillDisplay(InMobiNative inMobiNative) {
        }

        public final void onAdStatusChanged(InMobiNative inMobiNative) {
        }

        public final void onUserWillLeaveApplication(InMobiNative inMobiNative) {
        }

        public /* synthetic */ a(k kVar, int i) {
            this();
        }

        public final void onAdClicked(InMobiNative inMobiNative) {
            k.this.D.onAdClick();
        }

        public final void onAdImpression(@NonNull Object obj) {
            k kVar = k.this;
            kVar.D.onAdShow(aj.l.f((InMobiNative) obj, ((j.d) kVar).e));
        }

        public final void onAdLoadFailed(Object obj, InMobiAdRequestStatus inMobiAdRequestStatus) {
            k.this.B(inMobiAdRequestStatus.getStatusCode() + ", " + inMobiAdRequestStatus.getMessage());
        }

        public final void onAdLoadSucceeded(@NonNull Object obj, @NonNull AdMetaInfo adMetaInfo) {
            int i;
            int i2;
            InMobiNative inMobiNative = (InMobiNative) obj;
            try {
                k kVar = k.this;
                if (kVar.G) {
                    return;
                }
                kVar.F = true;
                i.e eVar = ((j.d) kVar).j;
                if (eVar == null || (i = eVar.d) == 0) {
                    i = 1000;
                }
                if (eVar == null || (i2 = eVar.e) == 0) {
                    i2 = 570;
                }
                d.e eVar2 = new d.e(kVar.C, inMobiNative);
                k kVar2 = k.this;
                Activity activity = kVar2.C;
                eVar2.d(i, i2, kVar2.A, kVar2.B);
                aj.w.a(eVar2.b);
                k.this.D.onAdLoaded(eVar2.b);
            } catch (Exception e2) {
                k.this.z(e2);
            }
        }
    }

    public final void B(String str) {
        if (this.G) {
            return;
        }
        this.G = true;
        super.B(str);
    }

    @Override // f.l
    public final void M(Activity activity, j.k.a aVar) {
        this.C = activity;
        this.D = aVar;
        try {
            i.e eVar = ((j.d) this).j;
            this.I = eVar.a;
            this.J = Long.parseLong(eVar.c);
            activity.runOnUiThread(new v(this, activity));
            new Handler().postDelayed(new y(this), ((j.f) this).w);
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            v(e2);
        }
    }
}
