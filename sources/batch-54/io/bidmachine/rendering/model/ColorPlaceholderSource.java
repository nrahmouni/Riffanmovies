package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ColorPlaceholderSource implements PlaceholderSource {
    private final Color a;

    public ColorPlaceholderSource(Color color) {
        p.g(color, "color");
        this.a = color;
    }

    public final Color getColor() {
        return this.a;
    }
}
