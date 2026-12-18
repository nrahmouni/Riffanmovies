package nc;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;

/* JADX INFO: compiled from: UCropImageEngine.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface c {

    /* JADX INFO: compiled from: UCropImageEngine.java */
    public interface a<T> {
        void a(T t);
    }

    void a(Context context, String str, ImageView imageView);

    void b(Context context, Uri uri, int i, int i2, a<Bitmap> aVar);
}
