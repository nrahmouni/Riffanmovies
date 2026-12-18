package io.bidmachine.iab.mraid;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class MraidResizeProperties {
    public boolean allowOffscreen;

    @NonNull
    public ViewPosition customClosePosition;
    public int height;
    public int offsetX;
    public int offsetY;
    public int width;

    public MraidResizeProperties() {
        this(0, 0, 0, 0, ViewPosition.TopRight, true);
    }

    @NonNull
    public String toString() {
        return "MRAIDResizeProperties{width=" + this.width + ", height=" + this.height + ", offsetX=" + this.offsetX + ", offsetY=" + this.offsetY + ", customClosePosition=" + this.customClosePosition + ", allowOffscreen=" + this.allowOffscreen + '}';
    }

    public MraidResizeProperties(int i2, int i4, int i5, int i7, @NonNull ViewPosition viewPosition, boolean z) {
        this.width = i2;
        this.height = i4;
        this.offsetX = i5;
        this.offsetY = i7;
        this.customClosePosition = viewPosition;
        this.allowOffscreen = z;
    }
}
