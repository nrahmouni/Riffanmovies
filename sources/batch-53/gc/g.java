package gc;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.rewarded.RewardedAd;

/* JADX INFO: compiled from: ScarRewardedAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class g extends a<RewardedAd> implements yb.a {
    @Override // gc.a
    public void b(AdRequest adRequest, yb.b bVar) {
        RewardedAd.load(this.b, this.c.b(), adRequest, ((h) this.f124e).e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void show(Activity activity) {
        T t = this.a;
        if (t != 0) {
            ((RewardedAd) t).show(activity, ((h) this.f124e).f());
        } else {
            this.f.handleError(wb.b.a(this.c));
        }
    }

    public g(Context context, fc.a aVar, yb.c cVar, wb.c cVar2, wb.h hVar) {
        super(context, cVar, aVar, cVar2);
        this.f124e = new h(hVar, this);
    }
}
