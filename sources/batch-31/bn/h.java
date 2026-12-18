package bn;

import android.app.Activity;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.yk.e.callBack.MainMaterialCallback;
import com.yk.e.util.AdLog;
import java.util.ArrayList;

/* JADX INFO: compiled from: InmobiPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class h extends q {
    public Activity E;
    public MainMaterialCallback F;
    public d.e H;
    public final ArrayList G = new ArrayList();
    public boolean I = false;
    public boolean J = false;
    public String K = "";
    public String L = "";
    public long M = 0L;
    public a N = new a();

    /* JADX INFO: compiled from: InmobiPauseInterstitial.java */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            h.this.Q();
            h.this.F.onAdClose();
        }
    }

    /* JADX INFO: compiled from: InmobiPauseInterstitial.java */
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

        public /* synthetic */ b(h hVar, int i) {
            this();
        }

        public final void onAdClicked(InMobiNative inMobiNative) {
            h.this.F.onAdClick();
            h hVar = h.this;
            if (hVar.C) {
                hVar.Q();
                h.this.F.onAdClose();
            }
        }

        public final void onAdImpression(@NonNull Object obj) {
            h hVar = h.this;
            hVar.F.onAdShow(aj.l.f((InMobiNative) obj, ((j.d) hVar).e));
        }

        public final void onAdLoadFailed(Object obj, InMobiAdRequestStatus inMobiAdRequestStatus) {
            h.this.B(inMobiAdRequestStatus.getStatusCode() + ", " + inMobiAdRequestStatus.getMessage());
        }

        public final void onAdLoadSucceeded(@NonNull Object obj, @NonNull AdMetaInfo adMetaInfo) {
            int i;
            int i2;
            InMobiNative inMobiNative = (InMobiNative) obj;
            try {
                h hVar = h.this;
                if (hVar.J) {
                    return;
                }
                hVar.I = true;
                i.e eVar = ((j.d) hVar).j;
                if (eVar == null || (i = eVar.d) == 0) {
                    i = 1000;
                }
                if (eVar == null || (i2 = eVar.e) == 0) {
                    i2 = 570;
                }
                hVar.H = new d.e(hVar.E, inMobiNative);
                ImageView imageView = h.this.H.g;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                h hVar2 = h.this;
                d.e eVar2 = hVar2.H;
                a aVar = hVar2.N;
                ImageView imageView2 = eVar2.g;
                if (imageView2 != null) {
                    imageView2.setOnClickListener(aVar);
                }
                h hVar3 = h.this;
                hVar3.H.d(i, i2, hVar3.A, hVar3.B);
                aj.w.a(h.this.H.b);
                h hVar4 = h.this;
                hVar4.F.onAdLoaded(hVar4.H.b);
            } catch (Exception e) {
                h.this.z(e);
            }
        }
    }

    public final void B(String str) {
        if (this.J) {
            return;
        }
        this.J = true;
        super.B(str);
    }

    @Override // bn.q
    public final void N(Activity activity, j.m.a aVar) {
        this.E = activity;
        this.F = aVar;
        try {
            i.e eVar = ((j.d) this).j;
            this.L = eVar.a;
            this.M = Long.parseLong(eVar.c);
            activity.runOnUiThread(new m(this, activity));
            new Handler().postDelayed(new r(this), ((j.f) this).w);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            v(e);
        }
    }

    @Override // bn.q
    public final void Q() {
        try {
            d.e eVar = this.H;
            if (eVar != null) {
                aj.w.a(eVar.b());
                if (this.G.get(0) != null) {
                    ((InMobiNative) this.G.get(0)).destroy();
                }
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }
}
