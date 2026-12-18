package com.bumptech.glide.util;

import android.annotation.TargetApi;
import android.os.SystemClock;
import com.explorestack.protobuf.adcom.CreativeAttribute;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class LogTime {
    private static final double MILLIS_MULTIPLIER = 1.0d / Math.pow(10.0d, 6.0d);

    private LogTime() {
    }

    public static double getElapsedMillis(long j) {
        return (getLogTime() - j) * MILLIS_MULTIPLIER;
    }

    @TargetApi(CreativeAttribute.CREATIVE_ATTRIBUTE_ADOBE_FLASH_VALUE)
    public static long getLogTime() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
