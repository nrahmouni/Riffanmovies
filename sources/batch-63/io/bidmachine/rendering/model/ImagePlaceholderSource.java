package io.bidmachine.rendering.model;

import kf.b;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class ImagePlaceholderSource implements PlaceholderSource {
    private final Image a;

    public ImagePlaceholderSource(Image image) {
        p.g(image, b.TAG_IMAGE);
        this.a = image;
    }

    public final Image getImage() {
        return this.a;
    }
}
