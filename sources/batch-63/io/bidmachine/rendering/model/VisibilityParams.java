package io.bidmachine.rendering.model;

import io.bidmachine.rendering.utils.RelativePercent;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class VisibilityParams {
    private final float a;
    private final boolean b;
    private final boolean c;

    public static final class Builder {
        private float a = 0.5f;
        private boolean b;
        private boolean c;

        public final VisibilityParams build() {
            return new VisibilityParams(this.a, this.b, this.c);
        }

        public final Builder setIgnoreOverlap(boolean z) {
            this.c = z;
            return this;
        }

        public final Builder setIgnoreWindowFocus(boolean z) {
            this.b = z;
            return this;
        }

        public final Builder setVisibilityPercent(@RelativePercent float f) {
            this.a = f;
            return this;
        }
    }

    public VisibilityParams() {
        this(0.0f, false, false, 7, null);
    }

    public final float getVisibilityPercent() {
        return this.a;
    }

    public final boolean isIgnoreOverlap() {
        return this.c;
    }

    public final boolean isIgnoreWindowFocus() {
        return this.b;
    }

    public VisibilityParams(@RelativePercent float f, boolean z, boolean z2) {
        this.a = f;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ VisibilityParams(float f, boolean z, boolean z2, int i, i iVar) {
        this((i & 1) != 0 ? 0.5f : f, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
    }
}
