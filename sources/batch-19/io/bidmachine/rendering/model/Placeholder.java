package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Placeholder {
    private final PlaceholderSource a;

    public Placeholder(PlaceholderSource placeholderSource) {
        p.g(placeholderSource, "source");
        this.a = placeholderSource;
    }

    public final PlaceholderSource getSource() {
        return this.a;
    }
}
