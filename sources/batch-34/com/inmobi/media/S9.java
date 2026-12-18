package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Window;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class S9 extends T1 {
    public final Window b;
    public final AtomicBoolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S9(Window window, AdConfig.AdQualityConfig adQualityConfig) {
        super(adQualityConfig);
        wh.p.g(window, "window");
        wh.p.g(adQualityConfig, "config");
        this.b = window;
        this.c = new AtomicBoolean(false);
    }

    public static final void a(Ref.BooleanRef booleanRef, S9 s9, int i) {
        wh.p.g(booleanRef, "$isSuccess");
        wh.p.g(s9, "this$0");
        if (i == 0) {
            booleanRef.element = true;
        }
        String str = "capture result - success - " + booleanRef.element;
        wh.p.g("PixelCopyScreenShotProcess", "tag");
        wh.p.g(str, "message");
        Log.i("PixelCopyScreenShotProcess", str);
        s9.c.set(true);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final Bitmap a() throws InterruptedException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int width = this.b.getDecorView().getWidth();
        int height = this.b.getDecorView().getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        wh.p.f(bitmapCreateBitmap, "createBitmap(...)");
        Rect rect = new Rect(0, 0, width, height);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        int layerType = this.b.getDecorView().getLayerType();
        this.b.getDecorView().setLayerType(0, null);
        com.applovin.impl.c9.a(this.b, rect, bitmapCreateBitmap, new z6.y2(booleanRef, this), new Handler(Looper.getMainLooper()));
        while (!this.c.get()) {
            Thread.sleep(500L);
        }
        String str = "success - " + booleanRef.element + " - time - " + (System.currentTimeMillis() - jCurrentTimeMillis);
        wh.p.g("PixelCopyScreenShotProcess", "tag");
        wh.p.g(str, "message");
        Log.i("PixelCopyScreenShotProcess", str);
        this.b.getDecorView().setLayerType(layerType, null);
        if (!booleanRef.element) {
            return null;
        }
        wh.p.g("PixelCopyScreenShotProcess", "tag");
        wh.p.g(com.ironsource.a9.f.d, "message");
        Log.i("PixelCopyScreenShotProcess", com.ironsource.a9.f.d);
        return a(bitmapCreateBitmap);
    }
}
