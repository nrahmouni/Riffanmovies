package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class GradientColorSource implements ColorSource {
    private final Gradient a;

    public GradientColorSource(Gradient gradient) {
        p.g(gradient, "gradient");
        this.a = gradient;
    }

    public final Gradient getGradient() {
        return this.a;
    }
}
