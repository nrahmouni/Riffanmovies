package k;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.yk.e.I1I;
import com.yk.e.pl.PreloadDownloadHandler;
import com.yk.e.util.CoreUtils;
import com.yk.e.util.ImageLoader;
import java.util.Locale;

/* JADX INFO: compiled from: MainSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e0 extends PreloadDownloadHandler.OktFileDownloadListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ x c;

    public e0(x xVar, Activity activity, String str) {
        this.c = xVar;
        this.a = activity;
        this.b = str;
    }

    public final void a() {
        CoreUtils.addCacheImgAdsID(this.a, x.V(this.c));
        String lowerCase = aj.l.p(this.b).toLowerCase(Locale.ROOT);
        ImageLoader imageLoader = new ImageLoader();
        if (".gif".equals(lowerCase)) {
            pl.droidsonroids.gif.c gifDrawable4Local = imageLoader.getGifDrawable4Local(this.a, this.b);
            if (gifDrawable4Local == null) {
                x.T(this.c);
                return;
            }
            x.a0(this.c).setImageDrawable(gifDrawable4Local);
            x.a0(this.c).setVisibility(0);
            x.O(this.c).setVisibility(8);
            x xVar = this.c;
            xVar.N = true;
            x.Z(xVar);
            return;
        }
        Bitmap bitmapFromLocal = imageLoader.getBitmapFromLocal(this.a, this.b);
        if (bitmapFromLocal == null) {
            x.W(this.c);
            return;
        }
        x.a0(this.c).setImageBitmap(bitmapFromLocal);
        x.a0(this.c).setVisibility(0);
        x.O(this.c).setVisibility(8);
        x xVar2 = this.c;
        xVar2.N = true;
        x.U(xVar2);
    }

    @Override // j7.m, j7.i
    public final void completed(j7.a aVar) {
        super.completed(aVar);
        a();
    }

    @Override // j7.m, j7.i
    public final void error(j7.a aVar, Throwable th) {
        super.error(aVar, th);
        x xVar = this.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("resource load failed, msg = ");
        sbIL1Iii.append(th.getMessage());
        x.R(xVar, sbIL1Iii.toString());
    }

    public final void fileExists() {
        super.fileExists();
        a();
    }
}
