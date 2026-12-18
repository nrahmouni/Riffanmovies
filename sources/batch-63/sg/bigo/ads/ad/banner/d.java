package sg.bigo.ads.ad.banner;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.api.BannerAd;
import sg.bigo.ads.api.InnerBannerAd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d {
    @Nullable
    public static BannerAd a(@NonNull sg.bigo.ads.api.core.g gVar) {
        try {
            return new h(gVar);
        } catch (Exception e) {
            sg.bigo.ads.core.d.b.a(3000, 10100, Log.getStackTraceString(e));
            return null;
        }
    }

    @Nullable
    public static InnerBannerAd b(@NonNull sg.bigo.ads.api.core.g gVar) {
        if (gVar.a.w() == 3) {
            return new e(gVar);
        }
        if (gVar.a.w() == 2 || gVar.a.w() == 1) {
            return new sg.bigo.ads.ad.c.d(gVar);
        }
        return null;
    }
}
