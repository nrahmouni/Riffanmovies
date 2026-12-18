package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class BitmapPoolAdapter implements BitmapPool {
    public void clearMemory() {
    }

    public long getMaxSize() {
        return 0L;
    }

    public void setSizeMultiplier(float f) {
    }

    public void trimMemory(int i) {
    }

    @NonNull
    public Bitmap get(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @NonNull
    public Bitmap getDirty(int i, int i2, Bitmap.Config config) {
        return get(i, i2, config);
    }

    public void put(Bitmap bitmap) {
        bitmap.recycle();
    }
}
