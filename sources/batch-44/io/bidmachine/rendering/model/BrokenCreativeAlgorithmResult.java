package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class BrokenCreativeAlgorithmResult {
    private final boolean a;
    private final BrokenCreativeAlgorithmParams b;
    private final long c;

    public BrokenCreativeAlgorithmResult(boolean z, BrokenCreativeAlgorithmParams brokenCreativeAlgorithmParams, long j2) {
        p.g(brokenCreativeAlgorithmParams, "algorithmParams");
        this.a = z;
        this.b = brokenCreativeAlgorithmParams;
        this.c = j2;
    }

    public final BrokenCreativeAlgorithmParams getAlgorithmParams() {
        return this.b;
    }

    public final long getDurationMs() {
        return this.c;
    }

    public final boolean isBroken() {
        return this.a;
    }
}
