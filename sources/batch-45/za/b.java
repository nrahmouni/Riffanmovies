package za;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import wh.p;

/* JADX INFO: compiled from: SVGABitmapByteArrayDecoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b extends c<byte[]> {
    public static final b a = new b();

    @Override // za.c
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public Bitmap b(byte[] bArr, BitmapFactory.Options options) {
        p.h(bArr, "data");
        p.h(options, "ops");
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
    }
}
