package io.bidmachine.rendering.measurer;

import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.rendering.model.Error;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface HtmlMeasurer extends Measurer<WebView> {
    /* synthetic */ void destroy(@Nullable Runnable runnable);

    /* synthetic */ void onClicked();

    /* synthetic */ void onError(@NonNull Error error);

    /* synthetic */ void onShown();

    /* synthetic */ void onViewAddedToContainer(@NonNull View view, @NonNull ViewGroup viewGroup);

    /* synthetic */ void onViewCreated(@NonNull View view);

    /* synthetic */ void onViewReady(@NonNull View view);

    @NonNull
    String prepareCreativeForMeasure(@NonNull String str);
}
