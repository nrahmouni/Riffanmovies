package io.bidmachine.nativead;

import androidx.annotation.Nullable;
import io.bidmachine.ImageData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface NativePublicData {
    String getCallToAction();

    String getDescription();

    @Nullable
    ImageData getIcon();

    @Nullable
    ImageData getMainImage();

    float getRating();

    String getTitle();

    boolean hasVideo();
}
