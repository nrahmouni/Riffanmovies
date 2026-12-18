package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.Resource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
final class NonOwnedDrawableResource extends DrawableResource<Drawable> {
    public void recycle() {
    }

    @Nullable
    public static Resource<Drawable> newInstance(@Nullable Drawable drawable) {
        if (drawable != null) {
            return new NonOwnedDrawableResource(drawable);
        }
        return null;
    }

    @NonNull
    public Class<Drawable> getResourceClass() {
        return ((DrawableResource) this).drawable.getClass();
    }

    public int getSize() {
        return Math.max(1, ((DrawableResource) this).drawable.getIntrinsicWidth() * ((DrawableResource) this).drawable.getIntrinsicHeight() * 4);
    }

    private NonOwnedDrawableResource(Drawable drawable) {
        super(drawable);
    }
}
