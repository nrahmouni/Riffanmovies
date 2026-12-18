package io.bidmachine.rendering.model;

import android.content.Context;
import io.bidmachine.rendering.utils.RelativePercent;
import io.bidmachine.util.UtilsKt;
import okio.internal._BufferKt;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ElementLayoutParams {
    private final float a;
    private final float b;
    private final float c;
    private final float d;
    private final SideBindParams e;
    private final SideBindParams f;
    private final SideBindParams g;
    private final SideBindParams h;
    private final float i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f12j;
    private final float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f13l;
    private final float m;
    private final float n;

    public static final class Builder {
        private float a;
        private float b;
        private float c;
        private float d;
        private SideBindParams e;
        private SideBindParams f;
        private SideBindParams g;
        private SideBindParams h;
        private float i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f14j;
        private float k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f15l;
        private float m;
        private float n;

        public final ElementLayoutParams build() {
            return new ElementLayoutParams(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.f14j, this.k, this.f15l, this.m, this.n);
        }

        public final Builder setBottomSideBindParams(SideBindParams sideBindParams) {
            this.h = sideBindParams;
            return this;
        }

        public final Builder setHeight(float f) {
            this.b = f;
            return this;
        }

        public final Builder setHeightPercent(@RelativePercent float f) {
            this.d = f;
            return this;
        }

        public final Builder setLeftSideBindParams(SideBindParams sideBindParams) {
            this.e = sideBindParams;
            return this;
        }

        public final Builder setMarginBottom(float f) {
            this.f15l = f;
            return this;
        }

        public final Builder setMarginLeft(float f) {
            this.i = f;
            return this;
        }

        public final Builder setMarginRight(float f) {
            this.k = f;
            return this;
        }

        public final Builder setMarginTop(float f) {
            this.f14j = f;
            return this;
        }

        public final Builder setRightSideBindParams(SideBindParams sideBindParams) {
            this.g = sideBindParams;
            return this;
        }

        public final Builder setTopSideBindParams(SideBindParams sideBindParams) {
            this.f = sideBindParams;
            return this;
        }

        public final Builder setTranslationX(float f) {
            this.m = f;
            return this;
        }

        public final Builder setTranslationY(float f) {
            this.n = f;
            return this;
        }

        public final Builder setWidth(float f) {
            this.a = f;
            return this;
        }

        public final Builder setWidthPercent(@RelativePercent float f) {
            this.c = f;
            return this;
        }
    }

    public ElementLayoutParams() {
        this(0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 16383, null);
    }

    public final SideBindParams getBottomSideBindParams() {
        return this.h;
    }

    public final float getHeight() {
        return this.b;
    }

    public final float getHeightPercent() {
        return this.d;
    }

    public final int getHeightPx(Context context) {
        p.g(context, "context");
        return UtilsKt.dpToPx(context, this.b);
    }

    public final SideBindParams getLeftSideBindParams() {
        return this.e;
    }

    public final float getMarginBottom() {
        return this.f13l;
    }

    public final int getMarginBottomPx(Context context) {
        p.g(context, "context");
        return UtilsKt.dpToPx(context, this.f13l);
    }

    public final float getMarginLeft() {
        return this.i;
    }

    public final int getMarginLeftPx(Context context) {
        p.g(context, "context");
        return UtilsKt.dpToPx(context, this.i);
    }

    public final float getMarginRight() {
        return this.k;
    }

    public final int getMarginRightPx(Context context) {
        p.g(context, "context");
        return UtilsKt.dpToPx(context, this.k);
    }

    public final float getMarginTop() {
        return this.f12j;
    }

    public final int getMarginTopPx(Context context) {
        p.g(context, "context");
        return UtilsKt.dpToPx(context, this.f12j);
    }

    public final SideBindParams getRightSideBindParams() {
        return this.g;
    }

    public final SideBindParams getTopSideBindParams() {
        return this.f;
    }

    public final float getTranslationX() {
        return this.m;
    }

    public final int getTranslationXPx(Context context) {
        p.g(context, "context");
        return UtilsKt.dpToPx(context, this.m);
    }

    public final float getTranslationY() {
        return this.n;
    }

    public final int getTranslationYPx(Context context) {
        p.g(context, "context");
        return UtilsKt.dpToPx(context, this.n);
    }

    public final float getWidth() {
        return this.a;
    }

    public final float getWidthPercent() {
        return this.c;
    }

    public final int getWidthPx(Context context) {
        p.g(context, "context");
        return UtilsKt.dpToPx(context, this.a);
    }

    public ElementLayoutParams(float f, float f2, @RelativePercent float f3, @RelativePercent float f4, SideBindParams sideBindParams, SideBindParams sideBindParams2, SideBindParams sideBindParams3, SideBindParams sideBindParams4, float f5, float f6, float f7, float f8, float f9, float f10) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = sideBindParams;
        this.f = sideBindParams2;
        this.g = sideBindParams3;
        this.h = sideBindParams4;
        this.i = f5;
        this.f12j = f6;
        this.k = f7;
        this.f13l = f8;
        this.m = f9;
        this.n = f10;
    }

    public /* synthetic */ ElementLayoutParams(float f, float f2, float f3, float f4, SideBindParams sideBindParams, SideBindParams sideBindParams2, SideBindParams sideBindParams3, SideBindParams sideBindParams4, float f5, float f6, float f7, float f8, float f9, float f10, int i, i iVar) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4, (i & 16) != 0 ? null : sideBindParams, (i & 32) != 0 ? null : sideBindParams2, (i & 64) != 0 ? null : sideBindParams3, (i & 128) == 0 ? sideBindParams4 : null, (i & 256) != 0 ? 0.0f : f5, (i & 512) != 0 ? 0.0f : f6, (i & 1024) != 0 ? 0.0f : f7, (i & 2048) != 0 ? 0.0f : f8, (i & _BufferKt.SEGMENTING_THRESHOLD) != 0 ? 0.0f : f9, (i & 8192) == 0 ? f10 : 0.0f);
    }
}
