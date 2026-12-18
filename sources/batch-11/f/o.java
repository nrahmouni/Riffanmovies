package f;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.yk.e.I1I;
import com.yk.e.pl.PreloadDownloadHandler;
import com.yk.e.util.CoreUtils;
import com.yk.e.util.ImageLoader;
import java.util.Locale;

/* JADX INFO: compiled from: MainBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o extends PreloadDownloadHandler.OktFileDownloadListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e c;

    public o(e eVar, Activity activity, String str) {
        this.c = eVar;
        this.a = activity;
        this.b = str;
    }

    public final void a() {
        CoreUtils.addCacheImgAdsID(this.a, ((j.d) this.c).i);
        String lowerCase = e.R(this.c, this.b).toLowerCase(Locale.ROOT);
        ImageLoader imageLoader = new ImageLoader();
        if (!".gif".equals(lowerCase)) {
            Bitmap bitmapFromLocal = imageLoader.getBitmapFromLocal(this.a, this.b);
            if (bitmapFromLocal == null) {
                this.c.m("img is null");
                return;
            }
            this.c.S(bitmapFromLocal);
            e.U(this.c, bitmapFromLocal);
            this.c.G();
            return;
        }
        pl.droidsonroids.gif.c gifDrawable4Local = imageLoader.getGifDrawable4Local(this.a, this.b);
        if (gifDrawable4Local == null) {
            this.c.m("gif is null");
            return;
        }
        e eVar = this.c;
        e.P(eVar, ((j.d) eVar).i.imgUrl);
        e.U(this.c, gifDrawable4Local);
        this.c.G();
    }

    public final void completed(j7.a aVar) {
        super.completed(aVar);
        a();
    }

    public final void error(j7.a aVar, Throwable th) {
        super.error(aVar, th);
        e eVar = this.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("resource load failed, msg = ");
        sbIL1Iii.append(th.getMessage());
        eVar.m(sbIL1Iii.toString());
    }

    public final void fileExists() {
        super.fileExists();
        a();
    }
}
