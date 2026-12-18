package io.bidmachine.rendering.model;

import java.util.List;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class BrokenCreativeDetectorParams {
    private final long a;
    private final double b;
    private final boolean c;
    private final boolean d;
    private final StopDetectorAfter e;
    private final double f;
    private final List g;

    public BrokenCreativeDetectorParams(long j4, double d, boolean z, boolean z2, StopDetectorAfter stopDetectorAfter, double d2, List<BrokenCreativeAlgorithmParams> list) {
        p.g(stopDetectorAfter, "stopAfter");
        p.g(list, "algorithms");
        this.a = j4;
        this.b = d;
        this.c = z;
        this.d = z2;
        this.e = stopDetectorAfter;
        this.f = d2;
        this.g = list;
    }

    public final List<BrokenCreativeAlgorithmParams> getAlgorithms() {
        return this.g;
    }

    public final double getDownscaleFactor() {
        return this.b;
    }

    public final StopDetectorAfter getStopAfter() {
        return this.e;
    }

    public final long getTimeout() {
        return this.a;
    }

    public final double getWeightThreshold() {
        return this.f;
    }

    public final boolean isAllowDuplicate() {
        return this.d;
    }

    public final boolean isErrorOnly() {
        return this.c;
    }
}
