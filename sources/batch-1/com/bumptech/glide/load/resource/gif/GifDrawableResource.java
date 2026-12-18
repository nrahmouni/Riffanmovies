package com.bumptech.glide.load.resource.gif;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.drawable.DrawableResource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class GifDrawableResource extends DrawableResource<GifDrawable> {
    @NonNull
    public Class<GifDrawable> getResourceClass() {
        return GifDrawable.class;
    }

    public int getSize() {
        return ((GifDrawable) ((DrawableResource) this).drawable).getSize();
    }

    public void initialize() {
        ((GifDrawable) ((DrawableResource) this).drawable).getFirstFrame().prepareToDraw();
    }

    public void recycle() {
        ((GifDrawable) ((DrawableResource) this).drawable).stop();
        ((GifDrawable) ((DrawableResource) this).drawable).recycle();
    }

    public GifDrawableResource(GifDrawable gifDrawable) {
        super(gifDrawable);
    }
}
