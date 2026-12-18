package io.bidmachine.iab.vast;

import androidx.annotation.NonNull;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.vast.processor.VastAd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface VastVideoLoadedListener {
    void onError(@NonNull VastRequest vastRequest, @NonNull IabError iabError);

    void onSuccess(@NonNull VastRequest vastRequest, @NonNull VastAd vastAd);
}
