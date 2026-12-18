package l;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.yk.e.I1I;
import com.yk.e.pl.PreloadDownloadHandler;
import com.yk.e.util.CoreUtils;
import com.yk.e.util.ImageLoader;
import java.util.Locale;

/* JADX INFO: compiled from: MainNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class m extends PreloadDownloadHandler.OktFileDownloadListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ t c;

    public m(t tVar, Activity activity, String str) {
        this.c = tVar;
        this.a = activity;
        this.b = str;
    }

    public final void a() {
        CoreUtils.addCacheImgAdsID(this.a, ((j.d) this.c).i);
        String lowerCase = t.P(this.c, this.b).toLowerCase(Locale.ROOT);
        ImageLoader imageLoader = new ImageLoader();
        if (!".gif".equals(lowerCase)) {
            Bitmap bitmapFromLocal = imageLoader.getBitmapFromLocal(this.a, this.b);
            if (bitmapFromLocal == null) {
                this.c.m("img is null");
                return;
            }
            this.c.Q(bitmapFromLocal);
            t.S(this.c, bitmapFromLocal);
            this.c.G();
            return;
        }
        pl.droidsonroids.gif.c gifDrawable4Local = imageLoader.getGifDrawable4Local(this.a, this.b);
        if (gifDrawable4Local == null) {
            this.c.m("gif is null");
            return;
        }
        t tVar = this.c;
        t.N(tVar, ((j.d) tVar).i.imgUrl);
        t.S(this.c, gifDrawable4Local);
        this.c.G();
    }

    public final void completed(j7.a aVar) {
        super.completed(aVar);
        a();
    }

    public final void error(j7.a aVar, Throwable th) {
        super.error(aVar, th);
        t tVar = this.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("resource load failed, msg = ");
        sbIL1Iii.append(th.getMessage());
        tVar.m(sbIL1Iii.toString());
    }

    public final void fileExists() {
        super.fileExists();
        a();
    }
}
