package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Gb extends T1 {
    public final WeakReference b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gb(View view, AdConfig.AdQualityConfig adQualityConfig) {
        super(adQualityConfig);
        wh.p.g(view, "adView");
        wh.p.g(adQualityConfig, "adQualityConfig");
        this.b = new WeakReference(view);
    }

    public final Object a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        View view = (View) this.b.get();
        if (view != null) {
            wh.p.g(view, "adView");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            wh.p.f(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Drawable background = view.getBackground();
            if (background != null) {
                background.draw(canvas);
            } else {
                canvas.drawColor(-1);
            }
            view.draw(canvas);
            if (bitmapCreateBitmap != null) {
                String str = "success - time taken - " + (System.currentTimeMillis() - jCurrentTimeMillis);
                wh.p.g("ScreenShotProcess", "tag");
                wh.p.g(str, "message");
                Log.i("ScreenShotProcess", str);
                return a(bitmapCreateBitmap);
            }
        } else {
            wh.p.g("ScreenShotProcess", "tag");
            wh.p.g("view reference lost. aborting...", "message");
            Log.i("ScreenShotProcess", "view reference lost. aborting...");
            String str2 = "fail - time taken - " + (System.currentTimeMillis() - jCurrentTimeMillis);
            wh.p.g("ScreenShotProcess", "tag");
            wh.p.g(str2, "message");
            Log.i("ScreenShotProcess", str2);
        }
        return null;
    }
}
