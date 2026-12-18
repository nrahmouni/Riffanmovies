package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class Image {
    private final ScaleType a;
    private final Resource b;

    public Image(ScaleType scaleType, Resource resource) {
        p.g(scaleType, "scaleType");
        p.g(resource, "resource");
        this.a = scaleType;
        this.b = resource;
    }

    public final Resource getResource() {
        return this.b;
    }

    public final ScaleType getScaleType() {
        return this.a;
    }
}
