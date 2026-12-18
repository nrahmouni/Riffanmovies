package androidx.core.graphics.drawable;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import androidx.core.view.MotionEventCompat;
import wh.p;

/* JADX INFO: compiled from: Icon.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class IconKt {
    @RequiresApi(MotionEventCompat.AXIS_SCROLL)
    public static final Icon toIcon(Bitmap bitmap) {
        p.g(bitmap, "<this>");
        Icon iconCreateWithBitmap = Icon.createWithBitmap(bitmap);
        p.f(iconCreateWithBitmap, "createWithBitmap(this)");
        return iconCreateWithBitmap;
    }

    @RequiresApi(MotionEventCompat.AXIS_SCROLL)
    public static final Icon toAdaptiveIcon(Bitmap bitmap) {
        p.g(bitmap, "<this>");
        Icon iconA = b.a(bitmap);
        p.f(iconA, "createWithAdaptiveBitmap(this)");
        return iconA;
    }

    @RequiresApi(MotionEventCompat.AXIS_SCROLL)
    public static final Icon toIcon(Uri uri) {
        p.g(uri, "<this>");
        Icon iconCreateWithContentUri = Icon.createWithContentUri(uri);
        p.f(iconCreateWithContentUri, "createWithContentUri(this)");
        return iconCreateWithContentUri;
    }

    @RequiresApi(MotionEventCompat.AXIS_SCROLL)
    public static final Icon toIcon(byte[] bArr) {
        p.g(bArr, "<this>");
        Icon iconCreateWithData = Icon.createWithData(bArr, 0, bArr.length);
        p.f(iconCreateWithData, "createWithData(this, 0, size)");
        return iconCreateWithData;
    }
}
