package io.bidmachine.rendering.model;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class Border {
    private final int a;
    private final int b;

    public Border(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int getStrokeColor() {
        return this.b;
    }

    public final int getStrokeWidthPx() {
        return this.a;
    }
}
