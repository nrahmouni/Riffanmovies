package sg.bigo.ads.ad.b.a;

import android.os.SystemClock;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import sg.bigo.ads.api.NativeAd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class g extends sg.bigo.ads.ad.b.d {
    public g(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
    }

    public final void a(@NonNull sg.bigo.ads.api.b.d.a<NativeAd> aVar, int i) {
        if (((sg.bigo.ads.ad.c) this).e || ((sg.bigo.ads.ad.c) this).f) {
            return;
        }
        super.a(aVar, i);
    }

    public final void a(@NonNull sg.bigo.ads.api.b.d.a<NativeAd> aVar, @NonNull sg.bigo.ads.api.core.c cVar, int i, boolean z) {
        String strA = ((sg.bigo.ads.ad.c) this).b.a.N().a();
        if (!URLUtil.isNetworkUrl(strA)) {
            strA = null;
        }
        if (strA != null) {
            aVar.a(this);
        } else {
            aVar.a(this, 1005, 1035, "Illegal Land Url");
        }
    }

    public final void destroyInMainThread() {
        super.destroyInMainThread();
        if (((sg.bigo.ads.ad.c) this).p) {
            return;
        }
        ((sg.bigo.ads.ad.c) this).p = true;
        sg.bigo.ads.core.d.b.a(f(), SystemClock.elapsedRealtime() - ((sg.bigo.ads.ad.c) this).j);
    }
}
