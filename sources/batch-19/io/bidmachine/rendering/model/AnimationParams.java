package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class AnimationParams {
    private final AnimationEventType a;
    private final AnimationStyleType b;
    private final AnimationFunctionType c;
    private final long d;
    private final AnimationDirectionType e;

    public AnimationParams(AnimationEventType animationEventType, AnimationStyleType animationStyleType, AnimationFunctionType animationFunctionType, long j2, AnimationDirectionType animationDirectionType) {
        p.g(animationEventType, "event");
        p.g(animationStyleType, "style");
        this.a = animationEventType;
        this.b = animationStyleType;
        this.c = animationFunctionType;
        this.d = j2;
        this.e = animationDirectionType;
    }

    public final AnimationDirectionType getDirection() {
        return this.e;
    }

    public final AnimationDirectionType getDirectionOrDefault() {
        AnimationDirectionType animationDirectionType = this.e;
        return animationDirectionType == null ? AnimationDirectionType.Left : animationDirectionType;
    }

    public final long getDuration() {
        return this.d;
    }

    public final AnimationEventType getEvent() {
        return this.a;
    }

    public final AnimationFunctionType getFunction() {
        return this.c;
    }

    public final AnimationStyleType getStyle() {
        return this.b;
    }
}
