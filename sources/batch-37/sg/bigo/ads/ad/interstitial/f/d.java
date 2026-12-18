package sg.bigo.ads.ad.interstitial.f;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import sg.bigo.ads.R;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.controller.landing.LandingPageStyleConfig;
import sg.bigo.ads.core.landing.WebViewActivityImpl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class d extends sg.bigo.ads.controller.landing.c {
    public final LandingPageStyleConfig a;
    private m b;
    private View c;
    private ProgressBar d;
    private final int e;
    private boolean f;
    private boolean g;

    public d(@NonNull Activity activity) {
        super(activity);
        this.e = 5;
        this.f = false;
        this.g = true;
        Intent intent = activity.getIntent();
        this.a = intent == null ? null : (LandingPageStyleConfig) intent.getParcelableExtra("layout_style");
        sg.bigo.ads.api.core.c cVar = this.f48t;
        if (cVar != null) {
            this.b = cVar.e();
        }
    }

    private int a(String str, String str2, String str3) {
        LandingPageStyleConfig landingPageStyleConfig;
        str.hashCode();
        int i = 2;
        switch (str) {
            case "video_play_page.webview2_force_time":
                break;
            case "video_play_page.loading_timing":
            case "video_play_page.is_loading":
                i = 1;
                break;
            default:
                i = 0;
                break;
        }
        m mVar = this.b;
        if (mVar == null || (landingPageStyleConfig = this.a) == null) {
            return i;
        }
        int i2 = landingPageStyleConfig.c;
        if (i2 == 0) {
            return mVar.a(str);
        }
        if (i2 != 1) {
            return (i2 == 9 || i2 == 10) ? mVar.a(str2) : i;
        }
        return mVar.a(str3);
    }

    private void f() {
        ViewStub viewStub;
        View view;
        if (!this.f && x()) {
            if ((this.c == null || this.d == null) && (viewStub = (ViewStub) o(R.id.bigo_web_loading_container)) != null) {
                View viewInflate = viewStub.inflate();
                this.c = viewInflate;
                if (viewInflate != null) {
                    this.d = (ProgressBar) viewInflate.findViewById(R.id.bigo_ad_webview_loading_progress);
                }
            }
            View view2 = this.c;
            if (view2 != null) {
                view2.setVisibility(0);
                ProgressBar progressBar = this.d;
                if (progressBar != null) {
                    progressBar.setProgress(5);
                }
            }
            int iY = y();
            if (iY > 1 && (view = this.c) != null) {
                view.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.f.d.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (sg.bigo.ads.ad.c.a(d.this.s)) {
                            return;
                        }
                        d.this.g();
                    }
                }, ((long) iY) * 1000);
            }
            this.f = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        View view = this.c;
        if (view != null) {
            this.f = false;
            view.setVisibility(8);
        }
    }

    private boolean x() {
        return 1 == a("video_play_page.is_loading", "layer.is_loading", "endpage.is_loading");
    }

    private int y() {
        int iA = a("video_play_page.loading_timing", "layer.loading_timing", "endpage.loading_timing");
        if (iA == 2) {
            return 3;
        }
        if (iA == 3) {
            return 5;
        }
        if (iA != 4) {
            return iA;
        }
        return 10;
    }

    @Override // sg.bigo.ads.controller.landing.c
    public final void a(int i) {
        super.a(i);
        ProgressBar progressBar = this.d;
        if (progressBar == null || i <= 5) {
            return;
        }
        if (i > 95) {
            i = 95;
        }
        progressBar.setProgress(i);
    }

    @Override // sg.bigo.ads.controller.landing.c
    public void a(String str) {
        super.a(str);
        if (this.c == null || y() > 1) {
            return;
        }
        g();
    }

    @Override // sg.bigo.ads.controller.landing.c
    public void a(String str, boolean z) {
        f();
        super.a(str, z);
        if (this.g) {
            this.g = false;
            return;
        }
        this.w = true;
        q();
        int iA = a("video_play_page.webview2_force_time", "layer.webview2_force_time", "endpage.webview2_force_time");
        if (iA == 1 || iA == 2 || iA == 3 || iA == 4) {
            this.v = iA + 1;
        } else {
            this.v = 0;
        }
        w();
    }

    @Override // sg.bigo.ads.controller.landing.c
    public void b() {
        super.b();
        f();
        if (c()) {
            ProgressBar progressBar = ((WebViewActivityImpl) this).y;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            ImageView imageView = ((WebViewActivityImpl) this).A;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextView textView = ((WebViewActivityImpl) this).x;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
    }

    public final boolean c() {
        return 1 == a("video_play_page.support_browser", "layer.support_browser", "endpage.support_browser");
    }
}
