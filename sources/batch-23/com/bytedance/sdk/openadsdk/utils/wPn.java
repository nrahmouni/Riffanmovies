package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class wPn implements com.bytedance.sdk.component.Cc.zPa {
    private final WeakReference<ImageView> IlO;

    public void IlO(com.bytedance.sdk.component.Cc.EV ev) {
        ImageView imageView = this.IlO.get();
        if (imageView == null) {
            return;
        }
        try {
            Object objMY = ev.MY();
            if (objMY instanceof Bitmap) {
                imageView.setImageBitmap((Bitmap) objMY);
                return;
            }
            if (!(objMY instanceof Drawable)) {
                imageView.setVisibility(8);
                return;
            }
            if (Build.VERSION.SDK_INT >= 28 && (objMY instanceof AnimatedImageDrawable)) {
                ((AnimatedImageDrawable) objMY).start();
            }
            imageView.setImageDrawable((Drawable) objMY);
        } catch (Throwable unused) {
            imageView.setVisibility(8);
        }
    }

    public wPn(ImageView imageView) {
        this.IlO = new WeakReference<>(imageView);
    }

    public void IlO(int i, String str, @Nullable Throwable th) {
        ImageView imageView = this.IlO.get();
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }
}
