package z6;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.Cd;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ AdConfig.WebAssetCacheConfig a;
    public final /* synthetic */ Cd b;
    public final /* synthetic */ Context c;

    public /* synthetic */ l(AdConfig.WebAssetCacheConfig webAssetCacheConfig, Cd cd, Context context) {
        this.a = webAssetCacheConfig;
        this.b = cd;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Cd.a(this.a, this.b, this.c);
    }
}
