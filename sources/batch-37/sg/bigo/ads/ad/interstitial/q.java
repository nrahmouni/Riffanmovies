package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.R;
import sg.bigo.ads.api.VideoController;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class q extends i<s> {
    public static final sg.bigo.ads.core.adview.h F = new sg.bigo.ads.core.adview.h() { // from class: sg.bigo.ads.ad.interstitial.q.1
        public final void a(int i, int i2, int i3, int i4, int i5, int i6) {
            sg.bigo.ads.common.t.a.a(0, 4, "emptyClick", "emptyClick stop event Propagation");
        }
    };

    @Nullable
    public sg.bigo.ads.ad.b.c C;

    @Nullable
    public ViewGroup D;

    @Nullable
    public Button E;
    private t a;

    public q(@NonNull Activity activity) {
        super(activity);
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public void D() {
        super.D();
        VideoController videoControllerAa = aa();
        if (videoControllerAa != null) {
            videoControllerAa.setVideoLifeCallback(null);
            videoControllerAa.setLoadHTMLCallback(null);
            videoControllerAa.setProgressChangeListener(null);
        }
    }

    public int Y() {
        return 1;
    }

    @NonNull
    public final t Z() {
        if (this.a == null) {
            this.a = aq() ? sg.bigo.ads.ad.interstitial.d.a.a(this.C) : sg.bigo.ads.ad.interstitial.d.a.a(this.C, n());
        }
        return this.a;
    }

    @Nullable
    public final VideoController aa() {
        sg.bigo.ads.ad.b.c cVar = this.C;
        if (cVar != null) {
            return cVar.getVideoController();
        }
        return null;
    }

    public final boolean ab() {
        T t3 = this.y;
        return t3 != 0 && ((s) t3).y();
    }

    public final boolean ac() {
        T t3 = this.y;
        return t3 != 0 && ((s) t3).F();
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public void g(@LayoutRes int i) {
        ViewGroup viewGroup = (ViewGroup) o(R.id.inter_native_ad_view);
        this.D = viewGroup;
        if (viewGroup == null) {
            a("can not find ad root view.");
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    @CallSuper
    public void h() {
        super.h();
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialPage", "performResume");
        t tVar = this.a;
        if (tVar != null) {
            tVar.b();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    @CallSuper
    public void j() {
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialPage", "performPause");
        t tVar = this.a;
        if (tVar != null) {
            tVar.c();
        }
        if (ab()) {
            h(true);
        } else {
            super.j();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    @CallSuper
    public void m() {
        this.C = ((s) this.y).x;
    }

    public abstract int n();
}
