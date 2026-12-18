package io.bidmachine.nativead;

import androidx.annotation.Nullable;
import io.bidmachine.ImageData;
import io.bidmachine.LabelData;
import io.bidmachine.PrivacySheetData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public interface NativeData extends NativePublicData {
    @Nullable
    LabelData getAdLabelData();

    /* synthetic */ String getCallToAction();

    @Nullable
    String getClickUrl();

    /* synthetic */ String getDescription();

    @Nullable
    /* synthetic */ ImageData getIcon();

    @Nullable
    /* synthetic */ ImageData getMainImage();

    @Nullable
    PrivacySheetData getPrivacySheetData();

    /* synthetic */ float getRating();

    /* synthetic */ String getTitle();

    @Nullable
    String getVideoAdm();

    @Nullable
    String getVideoUrl();

    /* synthetic */ boolean hasVideo();
}
