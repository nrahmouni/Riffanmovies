package d;

import android.graphics.Bitmap;
import com.yk.e.util.ImageLoader;

/* JADX INFO: compiled from: PangleNativeView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class f extends ImageLoader.ImageLoadCallBack {
    public final /* synthetic */ c a;

    public f(c cVar) {
        this.a = cVar;
    }

    public final void execute(Bitmap bitmap) {
        if (bitmap != null) {
            this.a.f.setImageBitmap(bitmap);
        }
    }
}
