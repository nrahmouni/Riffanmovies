package sg.bigo.ads.ad.interstitial.i;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.c;
import sg.bigo.ads.ad.interstitial.q;
import sg.bigo.ads.ad.interstitial.s;
import sg.bigo.ads.ad.interstitial.t;
import sg.bigo.ads.ad.interstitial.w;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.a.m;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a extends q {
    public w a;

    @Nullable
    public m b;
    private final sg.bigo.ads.common.e.a.a c;
    private boolean d;

    public a(@NonNull Activity activity) {
        super(activity);
        this.c = new sg.bigo.ads.common.e.a.a() { // from class: sg.bigo.ads.ad.interstitial.i.a.1
            public final void a(boolean z) {
                a aVar = a.this;
                if (z) {
                    aVar.U();
                } else {
                    aVar.V();
                }
            }
        };
        this.d = true;
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public int R() {
        return R.layout.bigo_ad_activity_interstitial_vpaid;
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public final boolean S() {
        return true;
    }

    public void a() {
        if (this.A == null) {
            return;
        }
        int i = this.a.c;
        if (((s) this.y).f().x() != 4) {
            i = 0;
        }
        this.A.a(i, null);
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public final boolean f() {
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.i
    public void g(int i) {
        super.g(i);
        if (this.D == null) {
            a("can not find ad root view.");
            return;
        }
        if (this.y == 0) {
            a("Illegal InterstitialAd.");
            return;
        }
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton != null) {
            sg.bigo.ads.common.e.a.a(adCountDownButton, this.c);
            this.A.setShowCloseButtonInCountdown(false);
            this.A.setTakeoverTickEvent(false);
            if (this.A.getVisibility() != 0) {
                this.A.setVisibility(0);
                c.b(this.A);
            }
            a();
        }
        ViewGroup viewGroup = this.D;
        if (viewGroup != null && this.C != null) {
            TextView textView = (TextView) viewGroup.findViewById(R.id.inter_advertiser);
            TextView textView2 = (TextView) this.D.findViewById(R.id.inter_ad_label);
            String advertiser = this.C.getAdvertiser();
            if (textView != null && textView2 != null) {
                boolean z = !TextUtils.isEmpty(advertiser);
                textView.setVisibility(z ? 0 : 8);
                if (z) {
                    textView.setText(advertiser);
                    textView2.setText(R.string.bigo_ad_tag);
                }
            }
        }
        t tVarZ = Z();
        ViewGroup viewGroup2 = this.D;
        tVarZ.a(viewGroup2, viewGroup2, Y(), 12, this.a.i, new View[]{this.A});
    }

    @Override // sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.i
    public final void h() {
        super.h();
        VideoController videoControllerAa = aa();
        if (videoControllerAa != null && videoControllerAa.isPaused() && this.d) {
            videoControllerAa.play();
            this.d = false;
        }
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton == null || adCountDownButton.c) {
            return;
        }
        adCountDownButton.c();
    }

    @Override // sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.i
    @CallSuper
    public final void j() {
        VideoController videoControllerAa = aa();
        boolean z = videoControllerAa != null && videoControllerAa.isPlaying();
        this.d = z;
        if (z) {
            videoControllerAa.pause();
        }
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton != null && !adCountDownButton.c) {
            adCountDownButton.b();
        }
        super.j();
    }

    @Override // sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.i
    public void m() {
        super.m();
        this.b = ((s) this.y).f().e();
        w wVar = new w();
        m mVar = this.b;
        if (mVar != null) {
            wVar.f = mVar.c("video_play_page.media_view_clickable_switch");
            wVar.g = this.b.c("video_play_page.other_space_clickable_switch");
            wVar.i = this.b.a("video_play_page.click_type");
            wVar.c = this.b.a("video_play_page.force_staying_time");
        }
        this.a = wVar;
    }

    @Override // sg.bigo.ads.ad.interstitial.q
    public final int n() {
        return 0;
    }
}
