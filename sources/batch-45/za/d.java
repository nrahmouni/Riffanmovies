package za;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import wh.p;

/* JADX INFO: compiled from: SVGABitmapFileDecoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d extends c<String> {
    public static final d a = new d();

    @Override // za.c
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public Bitmap b(String str, BitmapFactory.Options options) {
        p.h(str, "data");
        p.h(options, "ops");
        return BitmapFactory.decodeFile(str, options);
    }
}
