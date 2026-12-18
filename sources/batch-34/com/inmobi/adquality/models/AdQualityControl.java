package com.inmobi.adquality.models;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@Keep
public final class AdQualityControl {
    private String beacon;
    private boolean enableSdkAdQuality;
    private float screenshotDelayInSeconds;
    private boolean takeScreenshot;

    public final String getBeacon() {
        return this.beacon;
    }

    public final boolean getEnableSdkAdQuality() {
        return this.enableSdkAdQuality;
    }

    public final float getScreenshotDelayInSeconds() {
        return this.screenshotDelayInSeconds;
    }

    public final boolean getTakeScreenshot() {
        return this.takeScreenshot;
    }

    public final void setBeacon(String str) {
        this.beacon = str;
    }

    public final void setEnableSdkAdQuality(boolean z) {
        this.enableSdkAdQuality = z;
    }

    public final void setScreenshotDelayInSeconds(float f) {
        this.screenshotDelayInSeconds = f;
    }

    public final void setTakeScreenshot(boolean z) {
        this.takeScreenshot = z;
    }
}
