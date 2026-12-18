package zm;

import android.graphics.Bitmap;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: IRenderView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface a {
    void a(int i, int i2);

    Bitmap b();

    void c(@NonNull xyz.doikki.videoplayer.player.a aVar);

    View getView();

    void release();

    void setScaleType(int i);

    void setVideoRotation(int i);
}
