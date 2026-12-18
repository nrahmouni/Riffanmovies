package gc;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;

/* JADX INFO: compiled from: ScarInterstitialAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class e extends a<InterstitialAd> implements yb.a {
    @Override // gc.a
    public void b(AdRequest adRequest, yb.b bVar) {
        InterstitialAd.load(this.b, this.c.b(), adRequest, ((f) this.f124e).e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void show(Activity activity) {
        T t = this.a;
        if (t != 0) {
            ((InterstitialAd) t).show(activity);
        } else {
            this.f.handleError(wb.b.a(this.c));
        }
    }

    public e(Context context, fc.a aVar, yb.c cVar, wb.c cVar2, wb.g gVar) {
        super(context, cVar, aVar, cVar2);
        this.f124e = new f(gVar, this);
    }
}
