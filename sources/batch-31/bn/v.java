package bn;

import android.graphics.Bitmap;
import com.yk.e.util.ImageLoader;

/* JADX INFO: compiled from: MainPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class v extends ImageLoader.ImageLoadCallBack {
    public final /* synthetic */ o a;

    public final void execute(Bitmap bitmap) {
        if (bitmap == null) {
            this.a.m("image is null");
            return;
        }
        o.U(this.a, bitmap);
        o.W(this.a, bitmap);
        this.a.G();
    }

    public v(o oVar) {
        this.a = oVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void execute(pl.droidsonroids.gif.c cVar) {
        if (cVar == 0) {
            this.a.m("image is null");
            return;
        }
        if (cVar instanceof Bitmap) {
            o.U(this.a, (Bitmap) cVar);
            o.W(this.a, cVar);
            this.a.G();
        } else {
            o oVar = this.a;
            o.X(oVar, ((j.d) oVar).i.imgUrl);
            o.W(this.a, cVar);
            this.a.G();
        }
    }
}
