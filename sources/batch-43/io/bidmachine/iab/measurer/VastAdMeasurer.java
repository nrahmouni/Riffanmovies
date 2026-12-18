package io.bidmachine.iab.measurer;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.vast.VastRequest;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface VastAdMeasurer extends AdMeasurer<View> {
    /* synthetic */ void onAdClicked();

    /* synthetic */ void onAdShown();

    /* synthetic */ void onAdViewReady(@NonNull View view);

    /* synthetic */ void onError(@NonNull IabError iabError);

    void onVastModelLoaded(@NonNull VastRequest vastRequest);

    /* synthetic */ void registerAdContainer(@NonNull ViewGroup viewGroup);

    /* synthetic */ void registerAdView(@NonNull View view);
}
