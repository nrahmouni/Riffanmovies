package io.bidmachine.nativead;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface NativeMediaPublicData {
    @Nullable
    Drawable getIconDrawable();

    @Nullable
    Uri getIconUri();

    @Nullable
    Drawable getImageDrawable();

    @Nullable
    Uri getImageUri();

    @Nullable
    Uri getVideoUri();
}
