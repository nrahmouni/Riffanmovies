package yc;

import android.content.Context;
import com.yk.e.I1I;
import com.yk.e.pl.PreloadDownloadHandler;
import com.yk.e.util.CoreUtils;

/* JADX INFO: compiled from: MainInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b extends PreloadDownloadHandler.OktFileDownloadListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ c0 b;

    public b(c0 c0Var, Context context) {
        this.b = c0Var;
        this.a = context;
    }

    public final void completed(j7.a aVar) {
        super.completed(aVar);
        CoreUtils.addCacheImgAdsID(this.a, ((j.d) this.b).i);
        this.b.G();
    }

    public final void error(j7.a aVar, Throwable th) {
        super.error(aVar, th);
        c0 c0Var = this.b;
        StringBuilder sbIL1Iii = I1I.IL1Iii("resource load failed, msg = ");
        sbIL1Iii.append(th.getMessage());
        c0Var.m(sbIL1Iii.toString());
    }

    public final void fileExists() {
        super.fileExists();
        CoreUtils.addCacheImgAdsID(this.a, ((j.d) this.b).i);
        this.b.G();
    }
}
