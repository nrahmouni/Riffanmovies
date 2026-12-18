package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class Color {
    private final ColorSource a;

    public Color(ColorSource colorSource) {
        p.g(colorSource, "source");
        this.a = colorSource;
    }

    public final ColorSource getSource() {
        return this.a;
    }
}
