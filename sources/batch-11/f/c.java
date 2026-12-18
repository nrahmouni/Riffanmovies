package f;

import android.app.Activity;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: AdmobBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ i b;

    /* JADX INFO: compiled from: AdmobBanner.java */
    public class a implements NativeAd.OnNativeAdLoadedListener {
        public a() {
        }

        public final void onNativeAdLoaded(NativeAd nativeAd) {
            int i;
            int i2;
            c.this.b.D = nativeAd;
            c.this.b.G = System.currentTimeMillis();
            c.this.b.D.setOnPaidEventListener(c.this.b.I);
            c cVar = c.this;
            i iVar = cVar.b;
            i.e eVar = ((j.d) iVar).j;
            if (eVar == null || (i = eVar.d) == 0) {
                i = 1000;
            }
            int i3 = i;
            if (eVar == null || (i2 = eVar.e) == 0) {
                i2 = 570;
            }
            iVar.E = new d.b(cVar.a, nativeAd);
            d.b bVar = c.this.b.E;
            c cVar2 = c.this;
            Activity activity = cVar2.a;
            i iVar2 = cVar2.b;
            bVar.c(activity, i3, i2, iVar2.A, iVar2.B);
        }
    }

    public c(i iVar, Activity activity) {
        this.b = iVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.D(str);
    }

    public final void onSuccess() {
        new AdLoader.Builder(this.a, this.b.H).withNativeAdOptions(new NativeAdOptions.Builder().setVideoOptions(new VideoOptions.Builder().setStartMuted(false).build()).build()).forNativeAd(new a()).withAdListener(this.b.J).withNativeAdOptions(new NativeAdOptions.Builder().setAdChoicesPlacement(2).build()).build().loadAd(new AdRequest.Builder().build());
    }
}
