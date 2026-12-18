package sg.bigo.ads.ad.e;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.i;
import sg.bigo.ads.ad.interstitial.k;
import sg.bigo.ads.ad.interstitial.w;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class f extends sg.bigo.ads.ad.interstitial.i.a {

    @Nullable
    public h c;
    private boolean d;
    private boolean e;

    public f(@NonNull Activity activity) {
        super(activity);
        this.d = true;
        this.e = false;
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void N() {
        super.N();
        k kVar = ((i) this).y;
        if (kVar == null) {
            return;
        }
        if (kVar instanceof h) {
            this.c = (h) kVar;
        }
        if (this.c == null || !ac()) {
            a("Illegal VPAID content.");
        }
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void W() {
        if (this.d) {
            d(true);
        }
    }

    public final int Y() {
        return 2;
    }

    public final void a() {
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton != null) {
            adCountDownButton.setShowCloseButtonInCountdown(false);
        }
        super.a();
    }

    public final void d(boolean z) {
        if (((i) this).A.getVisibility() == 0) {
            AdCountDownButton adCountDownButton = ((i) this).A;
            if (adCountDownButton.c) {
                if (!this.e) {
                    adCountDownButton.d();
                    h hVar = this.c;
                    if (hVar != null) {
                        this.e = true;
                        hVar.H();
                    }
                }
                super.d(true);
            }
        }
    }

    public final void m() {
        super.m();
        w wVar = ((sg.bigo.ads.ad.interstitial.i.a) this).a;
        if (wVar != null) {
            wVar.c = 15;
            wVar.f = true;
            wVar.g = false;
        }
    }
}
