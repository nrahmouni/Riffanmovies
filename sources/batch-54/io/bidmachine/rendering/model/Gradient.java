package io.bidmachine.rendering.model;

import java.util.List;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class Gradient {
    private final GradientType a;
    private final GradientDirection b;
    private final List c;

    public Gradient(GradientType gradientType, GradientDirection gradientDirection, List<Integer> list) {
        p.g(gradientType, "type");
        p.g(gradientDirection, "direction");
        p.g(list, "colors");
        this.a = gradientType;
        this.b = gradientDirection;
        this.c = list;
    }

    public final List<Integer> getColors() {
        return this.c;
    }

    public final GradientDirection getDirection() {
        return this.b;
    }

    public final GradientType getType() {
        return this.a;
    }
}
