package a;

import com.yk.e.I1I;
import com.yk.e.callBack.MainPreloadAdCallback;
import com.yk.e.callBack.MainRefreshCallback;

/* JADX INFO: compiled from: AdCacheRefreshUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b implements MainRefreshCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainPreloadAdCallback f1a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ d d;

    public b(d dVar, MainPreloadAdCallback mainPreloadAdCallback, int i, String str) {
        this.d = dVar;
        this.f1a = mainPreloadAdCallback;
        this.b = i;
        this.c = str;
    }

    public final void onFinish() {
        if (this.f1a == null) {
            return;
        }
        if (d.o(this.d, this.b, this.c)) {
            this.f1a.onSucceeded();
            d dVar = this.d;
            StringBuilder sbIL1Iii = I1I.IL1Iii("preloadAd succ, adType = ");
            sbIL1Iii.append(this.d.e(this.b));
            d.i(dVar, sbIL1Iii.toString());
            return;
        }
        this.f1a.onFailed();
        d dVar2 = this.d;
        StringBuilder sbIL1Iii2 = I1I.IL1Iii("preloadAd fail, adType = ");
        sbIL1Iii2.append(this.d.e(this.b));
        d.i(dVar2, sbIL1Iii2.toString());
    }
}
