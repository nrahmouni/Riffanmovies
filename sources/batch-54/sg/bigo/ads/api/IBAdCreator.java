package sg.bigo.ads.api;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import sg.bigo.ads.ad.interstitial.k;
import sg.bigo.ads.ad.interstitial.n;
import sg.bigo.ads.api.core.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@Keep
public class IBAdCreator implements k.a<n> {
    public n getAdInstance(@NonNull g gVar) {
        return gVar.a.x() == 20 ? new sg.bigo.ads.ad.d.c(gVar) : new n(gVar);
    }
}
