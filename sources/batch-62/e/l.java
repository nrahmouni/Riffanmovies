package e;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.yk.e.I1I;
import com.yk.e.pl.PreloadDownloadHandler;
import com.yk.e.util.ImageLoader;
import java.util.Locale;

/* JADX INFO: compiled from: MainWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class l extends PreloadDownloadHandler.OktFileDownloadListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ s c;

    public l(s sVar, String str, Activity activity) {
        this.c = sVar;
        this.a = str;
        this.b = activity;
    }

    public final void a() {
        String lowerCase = s.Y(this.c, this.a).toLowerCase(Locale.ROOT);
        ImageLoader imageLoader = new ImageLoader();
        if (!".gif".equals(lowerCase)) {
            Bitmap bitmapFromLocal = imageLoader.getBitmapFromLocal(this.b, this.a);
            if (bitmapFromLocal == null) {
                this.c.m("img is null");
                return;
            }
            this.c.Z(bitmapFromLocal);
            s sVar = this.c;
            s.c0(sVar, ((j.d) sVar).i, bitmapFromLocal);
            this.c.G();
            return;
        }
        pl.droidsonroids.gif.c gifDrawable4Local = imageLoader.getGifDrawable4Local(this.b, this.a);
        if (gifDrawable4Local == null) {
            this.c.m("gif is null");
            return;
        }
        s sVar2 = this.c;
        s.X(sVar2, ((j.d) sVar2).i.imgUrl);
        s sVar3 = this.c;
        s.c0(sVar3, ((j.d) sVar3).i, gifDrawable4Local);
        this.c.G();
    }

    public final void completed(j7.a aVar) {
        super.completed(aVar);
        a();
    }

    public final void error(j7.a aVar, Throwable th) {
        super.error(aVar, th);
        s sVar = this.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("resource load failed, msg = ");
        sbIL1Iii.append(th.getMessage());
        sVar.m(sbIL1Iii.toString());
    }

    public final void fileExists() {
        super.fileExists();
        a();
    }
}
