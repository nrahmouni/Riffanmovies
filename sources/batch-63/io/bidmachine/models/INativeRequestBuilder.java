package io.bidmachine.models;

import androidx.annotation.NonNull;
import io.bidmachine.MediaAssetType;
import io.bidmachine.models.INativeRequestBuilder;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface INativeRequestBuilder<SelfType extends INativeRequestBuilder> {
    SelfType setMediaAssetTypes(@NonNull MediaAssetType... mediaAssetTypeArr);
}
