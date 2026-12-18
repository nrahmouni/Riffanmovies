package io.bidmachine.iab.vast;

import androidx.annotation.FloatRange;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface VastPlaybackListener extends Serializable {
    void onVideoCompleted();

    void onVideoFirstQuartile();

    void onVideoMidpoint();

    void onVideoPaused();

    void onVideoResumed();

    void onVideoSkipped();

    void onVideoStarted(float f, @FloatRange(from = 0.0d, to = 1.0d) float f3);

    void onVideoThirdQuartile();

    void onVideoVolumeChanged(@FloatRange(from = 0.0d, to = 1.0d) float f);
}
