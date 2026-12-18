package s2;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.formats.NativeAd;

/* JADX INFO: compiled from: InMobiNativeMappedImage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class m extends NativeAd.Image {
    public final Drawable a;
    public final Uri b;
    public final double c;

    @NonNull
    public Drawable getDrawable() {
        return this.a;
    }

    public double getScale() {
        return this.c;
    }

    @NonNull
    public Uri getUri() {
        return this.b;
    }

    public m(Drawable drawable, Uri uri, double d) {
        this.a = drawable;
        this.b = uri;
        this.c = d;
    }
}
