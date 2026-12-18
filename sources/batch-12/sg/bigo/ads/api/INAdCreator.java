package sg.bigo.ads.api;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import sg.bigo.ads.ad.d.e;
import sg.bigo.ads.ad.interstitial.k;
import sg.bigo.ads.ad.interstitial.s;
import sg.bigo.ads.api.core.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Keep
public class INAdCreator implements k.a<s> {
    public s getAdInstance(@NonNull g gVar) {
        return gVar.a.x() == 20 ? new e(gVar) : new s(gVar);
    }
}
