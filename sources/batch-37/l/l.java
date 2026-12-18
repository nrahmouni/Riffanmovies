package l;

import android.app.Activity;
import android.os.Handler;
import androidx.annotation.NonNull;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.inmobi.ads.listeners.VideoEventListener;
import com.yk.e.callBack.MainNativeAdCallBack;
import com.yk.e.util.AdLog;
import java.util.ArrayList;

/* JADX INFO: compiled from: InmobiNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class l extends r {
    public Activity A;
    public MainNativeAdCallBack B;
    public int C;
    public int D;
    public final ArrayList E = new ArrayList();
    public boolean F = false;
    public boolean G = false;
    public String H = "";
    public String I = "";
    public long J = 0L;

    /* JADX INFO: compiled from: InmobiNative.java */
    public final class b extends NativeAdEventListener {
        public b() {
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

        public /* synthetic */ b(l lVar, int i) {
            this();
        }

        public final void onAdClicked(InMobiNative inMobiNative) {
            l.this.B.onAdClick();
        }

        public final void onAdImpression(@NonNull Object obj) {
            l lVar = l.this;
            lVar.B.onAdShow(aj.l.f((InMobiNative) obj, ((j.d) lVar).e));
        }

        public final void onAdLoadFailed(Object obj, InMobiAdRequestStatus inMobiAdRequestStatus) {
            l.this.B(inMobiAdRequestStatus.getStatusCode() + ", " + inMobiAdRequestStatus.getMessage());
        }

        public final void onAdLoadSucceeded(@NonNull Object obj, @NonNull AdMetaInfo adMetaInfo) {
            int i;
            int i2;
            InMobiNative inMobiNative = (InMobiNative) obj;
            try {
                l lVar = l.this;
                if (lVar.G) {
                    return;
                }
                lVar.F = true;
                i.e eVar = ((j.d) lVar).j;
                if (eVar == null || (i = eVar.d) == 0) {
                    i = 1056;
                }
                if (eVar == null || (i2 = eVar.e) == 0) {
                    i2 = 465;
                }
                d.e eVar2 = new d.e(lVar.A, inMobiNative);
                l lVar2 = l.this;
                Activity activity = lVar2.A;
                eVar2.d(i, i2, lVar2.C, lVar2.D);
                aj.w.a(eVar2.b);
                l.this.B.onAdLoaded(eVar2.b);
            } catch (Exception e) {
                l.this.z(e);
            }
        }
    }

    /* JADX INFO: compiled from: InmobiNative.java */
    public class a extends VideoEventListener {
        public final void onAudioStateChanged(@NonNull InMobiNative inMobiNative, boolean z) {
            super.onAudioStateChanged(inMobiNative, z);
        }

        public final void onVideoCompleted(@NonNull InMobiNative inMobiNative) {
            super.onVideoCompleted(inMobiNative);
        }

        public final void onVideoSkipped(@NonNull InMobiNative inMobiNative) {
            super.onVideoSkipped(inMobiNative);
        }
    }

    public final void B(String str) {
        if (this.G) {
            return;
        }
        this.G = true;
        super.B(str);
    }

    public final void L(Activity activity, int i, int i2, j.j.a aVar) {
        this.A = activity;
        this.B = aVar;
        this.C = i;
        this.D = i2;
        try {
            i.e eVar = ((j.d) this).j;
            this.I = eVar.a;
            this.J = Long.parseLong(eVar.c);
            activity.runOnUiThread(new s(this, activity));
            new Handler().postDelayed(new i(this), ((j.f) this).w);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            v(e);
        }
    }

    public l() {
        new a();
    }
}
