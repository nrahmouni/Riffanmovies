package d;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.yk.e.util.ImageLoader;

/* JADX INFO: compiled from: InmobiNativeView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class k extends ImageLoader.ImageLoadCallBack {
    public final /* synthetic */ ImageView a;

    public k(ImageView imageView) {
        this.a = imageView;
    }

    public final void execute(Bitmap bitmap) {
        if (bitmap != null) {
            this.a.setImageBitmap(bitmap);
        }
    }
}
