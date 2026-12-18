package io.bidmachine.nativead;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.iab.vast.VastRequest;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface NativeMediaPrivateData extends NativeMediaPublicData {
    @Nullable
    /* synthetic */ Drawable getIconDrawable();

    @Nullable
    /* synthetic */ Uri getIconUri();

    @Nullable
    /* synthetic */ Drawable getImageDrawable();

    @Nullable
    /* synthetic */ Uri getImageUri();

    VastRequest getVastRequest();

    @Nullable
    /* synthetic */ Uri getVideoUri();

    void setIconBitmap(Bitmap bitmap);

    void setIconUri(Uri uri);

    void setImageBitmap(Bitmap bitmap);

    void setImageUri(Uri uri);

    void setVastRequest(VastRequest vastRequest);

    void setVideoUri(Uri uri);
}
