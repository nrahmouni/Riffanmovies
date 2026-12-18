package e;

import android.app.Activity;
import android.os.Handler;
import androidx.annotation.NonNull;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.yk.e.callBack.MainWdNativeAdCallback;
import com.yk.e.util.AdLog;
import com.yk.e.util.IDUtil;
import java.util.ArrayList;

/* JADX INFO: compiled from: InmobiWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class k extends q {
    public Activity K;
    public MainWdNativeAdCallback L;
    public final ArrayList M = new ArrayList();
    public boolean N = false;
    public boolean O = false;
    public String P = "";
    public String Q = "";
    public long R = 0L;

    /* JADX INFO: compiled from: InmobiWorldNative.java */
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
            k.this.L.onAdClick();
        }

        public final void onAdImpression(@NonNull Object obj) {
            k kVar = k.this;
            kVar.L.onAdShow(aj.l.f((InMobiNative) obj, ((j.d) kVar).e));
        }

        public final void onAdLoadFailed(Object obj, InMobiAdRequestStatus inMobiAdRequestStatus) {
            k.this.B(inMobiAdRequestStatus.getStatusCode() + ", " + inMobiAdRequestStatus.getMessage());
        }

        public final void onAdLoadSucceeded(@NonNull Object obj, @NonNull AdMetaInfo adMetaInfo) {
            InMobiNative inMobiNative = (InMobiNative) obj;
            try {
                if (k.this.O) {
                    return;
                }
                k.this.N = true;
                int dimensionPixelOffset = k.this.K.getResources().getDimensionPixelOffset(IDUtil.getDimen(k.this.K, "dp_135"));
                d.e eVar = new d.e(k.this.K, inMobiNative);
                Activity unused = k.this.K;
                eVar.d(-1, dimensionPixelOffset, -1, dimensionPixelOffset);
                aj.w.a(eVar.b());
                k.this.L.onAdLoaded(eVar.b());
            } catch (Exception e2) {
                k.this.z(e2);
            }
        }
    }

    public final void B(String str) {
        if (this.O) {
            return;
        }
        this.O = true;
        super.B(str);
    }

    public final void O(Activity activity, j.n.a aVar) {
        this.K = activity;
        this.L = aVar;
        try {
            i.e eVar = ((j.d) this).j;
            this.Q = eVar.a;
            this.R = Long.parseLong(eVar.c);
            activity.runOnUiThread(new r(this, activity));
            new Handler().postDelayed(new h(this), ((j.f) this).w);
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            v(e2);
        }
    }
}
