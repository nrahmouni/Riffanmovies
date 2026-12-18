package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class NamePlaceholderSource implements PlaceholderSource {
    private final String a;

    public NamePlaceholderSource(String str) {
        p.g(str, "name");
        this.a = str;
    }

    public final String getName() {
        return this.a;
    }
}
