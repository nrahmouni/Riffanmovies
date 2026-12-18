package com.fyber.inneractive.sdk.network;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.fyber.inneractive.sdk.util.IAlog;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e0 extends U {
    public final String p;

    public final int e() {
        return 0;
    }

    public final boolean s() {
        return false;
    }

    public e0(com.fyber.inneractive.sdk.flow.endcard.v vVar, String str, com.fyber.inneractive.sdk.config.global.r rVar) {
        super(vVar, G.c.a(), rVar);
        this.p = str;
    }

    public final O a(l lVar, Map map, int i) {
        O o = new O();
        d0 d0Var = new d0();
        try {
            InputStream inputStream = lVar.c;
            if (inputStream != null) {
                int iA = U.a(map);
                AtomicInteger atomicInteger = new AtomicInteger(0);
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new com.fyber.inneractive.sdk.util.V(inputStream, atomicInteger));
                if (atomicInteger.get() != iA) {
                    bitmapDecodeStream = null;
                }
                if (bitmapDecodeStream != null) {
                    int width = bitmapDecodeStream.getWidth();
                    int height = bitmapDecodeStream.getHeight();
                    int i2 = width * height;
                    int[] iArr = new int[i2];
                    bitmapDecodeStream.getPixels(iArr, 0, width, 0, 0, width, height);
                    int i3 = -1;
                    for (int i4 = 0; i4 < i2; i4++) {
                        int i5 = iArr[i4];
                        if (i4 == 0) {
                            i3 = i5;
                        } else if (i5 != i3) {
                            d0Var.a = bitmapDecodeStream;
                            IAlog.a("SimpleImageLoader: Got a valid bitmap %s", new Object[]{this.p});
                        }
                    }
                    IAlog.a("SimpleImageLoader: Got an invalid bitmap", new Object[0]);
                    d0Var.b = "Got an invalid bitmap";
                } else {
                    IAlog.a("SimpleImageLoader: Got an invalid bitmap", new Object[0]);
                    d0Var.b = "Got an invalid bitmap";
                }
            }
        } catch (Exception e) {
            IAlog.c("SimpleImageLoader: Exception on load image %s %s", new Object[]{e.getMessage(), e.toString()});
            d0Var.b = e.getMessage();
        } catch (OutOfMemoryError e2) {
            IAlog.c("SimpleImageLoader: OutOfMemoryError on load image %s", new Object[]{e2.getMessage()});
            Bitmap bitmap = d0Var.a;
            if (bitmap != null) {
                bitmap.recycle();
            }
            d0Var.b = e2.getMessage();
        }
        o.a = d0Var;
        return o;
    }

    public final M k() {
        return M.GET;
    }

    public final g0 m() {
        return g0.LOW;
    }

    public final String p() {
        return this.p;
    }
}
