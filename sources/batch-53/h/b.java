package h;

import android.app.Activity;
import android.widget.LinearLayout;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: AdmobMREC.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ a c;

    public b(a aVar, Activity activity, LinearLayout linearLayout) {
        this.c = aVar;
        this.a = activity;
        this.b = linearLayout;
    }

    public final void onFailed(int i, String str) {
        this.c.D(str);
    }

    public final void onSuccess() {
        int i;
        int i2;
        a.U(this.c, new AdView(this.a));
        a.S(this.c).setAdUnitId(a.V(this.c));
        a.S(this.c).setAdSize(AdSize.LARGE_BANNER);
        a aVar = this.c;
        i.e eVar = ((j.d) aVar).j;
        if (eVar == null || (i = eVar.d) == 0) {
            i = 1000;
        }
        if (eVar == null || (i2 = eVar.e) == 0) {
            i2 = 570;
        }
        a.T(aVar, this.a, i, i2);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.b.getLayoutParams();
        a aVar2 = this.c;
        layoutParams.width = aVar2.A;
        layoutParams.height = aVar2.B;
        a.Y(aVar2).setLayoutParams(layoutParams);
        this.b.removeAllViews();
        this.b.addView(a.S(this.c));
        a.S(this.c).setAdListener(a.X(this.c));
        a.S(this.c).loadAd(new AdRequest.Builder().build());
    }
}
