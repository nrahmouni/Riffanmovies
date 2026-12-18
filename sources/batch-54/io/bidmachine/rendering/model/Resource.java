package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class Resource {
    private final ResourceSource a;

    public Resource(ResourceSource resourceSource) {
        p.g(resourceSource, "source");
        this.a = resourceSource;
    }

    public final ResourceSource getSource() {
        return this.a;
    }
}
