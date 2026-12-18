package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import wh.p;

/* JADX INFO: compiled from: BitmapDrawable.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class BitmapDrawableKt {
    public static final BitmapDrawable toDrawable(Bitmap bitmap, Resources resources) {
        p.g(bitmap, "<this>");
        p.g(resources, "resources");
        return new BitmapDrawable(resources, bitmap);
    }
}
