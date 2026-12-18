package sg.bigo.ads.ad.e;

import android.app.Activity;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.i;
import sg.bigo.ads.ad.interstitial.k;
import sg.bigo.ads.ad.interstitial.m;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
class a extends m {

    @Nullable
    public b a;
    private boolean b;
    private boolean c;

    public a(@NonNull Activity activity) {
        super(activity);
        this.b = true;
        this.c = false;
    }

    public static /* synthetic */ boolean c(a aVar) {
        aVar.c = true;
        return true;
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void N() {
        super.N();
        k kVar = ((i) this).y;
        if (kVar == null) {
            return;
        }
        if (kVar instanceof b) {
            this.a = (b) kVar;
        }
        if (this.a == null) {
            a("Illegal reward banner content.");
        }
        if (((i) this).A.getVisibility() != 0) {
            ((i) this).A.setVisibility(0);
            sg.bigo.ads.ad.interstitial.c.b(((i) this).A);
        }
        ((i) this).A.a(15, new AdCountDownButton.b() { // from class: sg.bigo.ads.ad.e.a.1
            public final void a() {
                sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.e.a.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) a.this).A.d();
                        a aVar = a.this;
                        if (aVar.a == null || aVar.c) {
                            sg.bigo.ads.common.t.a.a(2, "", "Failed to claim reward because of null RewardVideoAd.");
                        } else {
                            a.c(a.this);
                            a.this.a.C();
                        }
                    }
                });
            }
        });
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void W() {
        if (this.b) {
            d(true);
        }
    }

    public final void d(boolean z) {
        if (((i) this).A.getVisibility() == 0) {
            AdCountDownButton adCountDownButton = ((i) this).A;
            if (adCountDownButton.c) {
                if (!this.c) {
                    adCountDownButton.d();
                    b bVar = this.a;
                    if (bVar != null) {
                        this.c = true;
                        bVar.C();
                    }
                }
                super.d(true);
            }
        }
    }

    public final void g(@LayoutRes int i) {
        super.g(i);
    }
}
