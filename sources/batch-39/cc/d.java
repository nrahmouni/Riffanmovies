package cc;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: compiled from: ScarBannerAdListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class d extends b {
    public final wb.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f21c;
    public final AdListener d = new a();

    /* JADX INFO: compiled from: ScarBannerAdListener.java */
    public class a extends AdListener {
        public a() {
        }

        public void onAdClicked() {
            super.onAdClicked();
            d.this.b.onAdClicked();
        }

        public void onAdClosed() {
            super.onAdClosed();
            d.this.b.onAdClosed();
        }

        public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
            super.onAdFailedToLoad(loadAdError);
            d.this.f21c.d();
            d.this.b.onAdFailedToLoad(loadAdError.getCode(), loadAdError.getMessage());
        }

        public void onAdImpression() {
            super.onAdImpression();
            d.this.b.onAdImpression();
        }

        public void onAdLoaded() {
            super.onAdLoaded();
            d.this.b.onAdLoaded();
        }

        public void onAdOpened() {
            super.onAdOpened();
            d.this.b.onAdOpened();
        }
    }

    public AdListener d() {
        return this.d;
    }

    public d(wb.f fVar, c cVar) {
        this.b = fVar;
        this.f21c = cVar;
    }
}
