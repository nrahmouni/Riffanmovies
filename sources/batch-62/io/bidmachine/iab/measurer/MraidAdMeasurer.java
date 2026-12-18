package io.bidmachine.iab.measurer;

import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import io.bidmachine.iab.IabError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface MraidAdMeasurer extends AdMeasurer<WebView> {
    /* synthetic */ void onAdClicked();

    /* synthetic */ void onAdShown();

    /* synthetic */ void onAdViewReady(@NonNull View view);

    /* synthetic */ void onError(@NonNull IabError iabError);

    @NonNull
    String prepareCreativeForMeasure(@NonNull String str);

    /* synthetic */ void registerAdContainer(@NonNull ViewGroup viewGroup);

    /* synthetic */ void registerAdView(@NonNull View view);
}
