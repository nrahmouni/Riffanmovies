package io.bidmachine.rendering.measurer;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.rendering.model.Error;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface VideoMeasurer extends Measurer<View> {
    /* synthetic */ void destroy(@Nullable Runnable runnable);

    /* synthetic */ void onClicked();

    /* synthetic */ void onError(@NonNull Error error);

    void onMediaCompleted();

    void onMediaFirstQuartile();

    void onMediaMidpoint();

    void onMediaPaused();

    void onMediaResumed();

    void onMediaSkipped();

    void onMediaStarted(float f, @FloatRange(from = 0.0d, to = 1.0d) float f2);

    void onMediaThirdQuartile();

    void onMediaVolumeChanged(@FloatRange(from = 0.0d, to = 1.0d) float f);

    /* synthetic */ void onShown();

    /* synthetic */ void onViewAddedToContainer(@NonNull View view, @NonNull ViewGroup viewGroup);

    /* synthetic */ void onViewCreated(@NonNull View view);

    /* synthetic */ void onViewReady(@NonNull View view);
}
