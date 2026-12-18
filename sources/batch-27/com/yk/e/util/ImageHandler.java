package com.yk.e.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import io.bidmachine.media3.common.PlaybackException;
import pl.droidsonroids.gif.GifImageView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ImageHandler {
    private final long timeout = 6000L;

    public interface IImageHandlerCallback {
        void onFailed(String str);

        void onSuccess(Drawable drawable);
    }

    public ImageHandler(Context context, String str, GifImageView gifImageView, String str2, final IImageHandlerCallback iImageHandlerCallback) {
        int drawable;
        try {
            if (TextUtils.isEmpty(str2)) {
                drawable = 0;
            } else {
                drawable = IDUtil.getDrawable(context, str2);
            }
            ((RequestBuilder) ((RequestBuilder) Glide.with(context).load(str).timeout(PlaybackException.ERROR_CODE_DRM_UNSPECIFIED)).error(drawable)).listener(new RequestListener<Drawable>() { // from class: com.yk.e.util.ImageHandler.1
                public /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, Target target, DataSource dataSource, boolean z) {
                    return onResourceReady((Drawable) obj, obj2, (Target<Drawable>) target, dataSource, z);
                }

                public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
                    IImageHandlerCallback iImageHandlerCallback2 = iImageHandlerCallback;
                    if (iImageHandlerCallback2 == null) {
                        return false;
                    }
                    iImageHandlerCallback2.onFailed(glideException != null ? glideException.getMessage() : "load img failed");
                    return false;
                }

                public boolean onResourceReady(Drawable drawable2, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
                    IImageHandlerCallback iImageHandlerCallback2 = iImageHandlerCallback;
                    if (iImageHandlerCallback2 == null) {
                        return false;
                    }
                    iImageHandlerCallback2.onSuccess(drawable2);
                    return false;
                }
            }).into(gifImageView);
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            if (iImageHandlerCallback != null) {
                iImageHandlerCallback.onFailed(e2.getMessage());
            }
        }
    }

    public void clearDiskCache(Context context) {
        Glide.get(context).clearDiskCache();
    }

    public void clearMemory(Context context) {
        Glide.get(context).clearMemory();
    }
}
