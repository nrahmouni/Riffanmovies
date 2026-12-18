package gc;

import android.content.Context;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;

/* JADX INFO: compiled from: ScarBannerAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c extends a<AdView> {
    public RelativeLayout g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f125h;
    public int i;
    public AdView j;

    @Override // gc.a
    public void b(AdRequest adRequest, yb.b bVar) {
        AdView adView;
        RelativeLayout relativeLayout = this.g;
        if (relativeLayout == null || (adView = this.j) == null) {
            return;
        }
        relativeLayout.addView(adView);
        this.j.setAdSize(new AdSize(this.f125h, this.i));
        this.j.setAdUnitId(this.c.b());
        this.j.setAdListener(((d) this.f124e).d());
        this.j.loadAd(adRequest);
    }

    public void d() {
        AdView adView;
        RelativeLayout relativeLayout = this.g;
        if (relativeLayout == null || (adView = this.j) == null) {
            return;
        }
        relativeLayout.removeView(adView);
    }

    public c(Context context, RelativeLayout relativeLayout, fc.a aVar, yb.c cVar, int i, int i2, wb.c cVar2, wb.f fVar) {
        super(context, cVar, aVar, cVar2);
        this.g = relativeLayout;
        this.f125h = i;
        this.i = i2;
        this.j = new AdView(this.b);
        this.f124e = new d(fVar, this);
    }
}
