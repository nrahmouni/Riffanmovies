package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class BrokenCreativeAlgorithmParams {
    private final BrokenCreativeAlgorithmType a;
    private final float b;
    private final float c;

    public BrokenCreativeAlgorithmParams(BrokenCreativeAlgorithmType brokenCreativeAlgorithmType, float f, float f2) {
        p.g(brokenCreativeAlgorithmType, "type");
        this.a = brokenCreativeAlgorithmType;
        this.b = f;
        this.c = f2;
    }

    public final float getThreshold() {
        return this.b;
    }

    public final BrokenCreativeAlgorithmType getType() {
        return this.a;
    }

    public final float getWeight() {
        return this.c;
    }
}
