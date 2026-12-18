package io.bidmachine.rendering.model;

import android.content.Context;
import io.bidmachine.util.UtilsKt;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AppearanceParams {
    public static final Companion Companion = new Companion(null);
    private static final HorizontalGravity r = HorizontalGravity.Center;
    private final Background a;
    private final Integer b;
    private final Boolean c;
    private final Boolean d;
    private final Float e;
    private final Float f;
    private final FontStyleType g;
    private final Boolean h;
    private final Float i;
    private final Integer j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Integer f3k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Padding f4l;
    private final Float m;
    private final Integer n;
    private final Float o;
    private final HorizontalGravity p;
    private final Integer q;

    public static final class Builder {
        private Background a;
        private Integer b;
        private Boolean c;
        private Boolean d;
        private Float e;
        private Float f;
        private FontStyleType g;
        private Boolean h;
        private Float i;
        private Integer j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Integer f5k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Integer f6l;
        private Padding m;
        private Float n;
        private Integer o;
        private Float p;
        private HorizontalGravity q;

        public final AppearanceParams build() {
            Background background = this.a;
            Integer num = this.b;
            Boolean bool = this.c;
            Boolean bool2 = this.d;
            Float f = this.e;
            Float f2 = this.f;
            FontStyleType fontStyleType = this.g;
            Boolean bool3 = this.h;
            Float f3 = this.i;
            Integer num2 = this.j;
            Integer num3 = this.f5k;
            Integer num4 = this.f6l;
            Padding padding = this.m;
            Float f4 = this.n;
            Integer num5 = this.o;
            Float f5 = this.p;
            HorizontalGravity horizontalGravity = this.q;
            if (horizontalGravity == null) {
                horizontalGravity = AppearanceParams.r;
            }
            return new AppearanceParams(background, num, bool, bool2, f, f2, fontStyleType, bool3, f3, num2, num3, num4, padding, f4, num5, f5, horizontalGravity);
        }

        public final Builder setBackground(Background background) {
            this.a = background;
            return this;
        }

        public final Builder setBackgroundColor(Integer num) {
            this.b = num;
            return this;
        }

        public final Builder setClickable(Boolean bool) {
            this.d = bool;
            return this;
        }

        public final Builder setCornerRadius(Float f) {
            this.n = f;
            return this;
        }

        public final Builder setFillColor(Integer num) {
            this.f5k = num;
            return this;
        }

        public final Builder setFontSize(Float f) {
            this.f = f;
            return this;
        }

        public final Builder setFontStyleType(FontStyleType fontStyleType) {
            this.g = fontStyleType;
            return this;
        }

        public final Builder setOpacity(Float f) {
            this.e = f;
            return this;
        }

        public final Builder setOutlined(Boolean bool) {
            this.h = bool;
            return this;
        }

        public final Builder setPadding(Padding padding) {
            this.m = padding;
            return this;
        }

        public final Builder setShadowColor(Integer num) {
            this.f6l = num;
            return this;
        }

        public final Builder setStrokeColor(Integer num) {
            this.j = num;
            return this;
        }

        public final Builder setStrokeWidth(Float f) {
            this.i = f;
            return this;
        }

        public final Builder setTextHorizontalGravity(HorizontalGravity horizontalGravity) {
            this.q = horizontalGravity;
            return this;
        }

        public final Builder setTextLineSpacing(Float f) {
            this.p = f;
            return this;
        }

        public final Builder setTextMaxLines(Integer num) {
            this.o = num;
            return this;
        }

        public final Builder setVisible(Boolean bool) {
            this.c = bool;
            return this;
        }
    }

    public AppearanceParams() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    public static /* synthetic */ void getBackgroundColor$annotations() {
    }

    public static /* synthetic */ int getBackgroundOrDefault$default(AppearanceParams appearanceParams, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return appearanceParams.getBackgroundOrDefault(i);
    }

    public static /* synthetic */ int getCornerRadiusPxOrDefault$default(AppearanceParams appearanceParams, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return appearanceParams.getCornerRadiusPxOrDefault(context, i);
    }

    public final Background getBackground() {
        return this.a;
    }

    public final Integer getBackgroundColor() {
        return this.b;
    }

    public final int getBackgroundOrDefault(int i) {
        Integer num = this.b;
        return num != null ? num.intValue() : i;
    }

    public final Border getBorder(Context context) {
        Integer strokeWidthPx;
        p.g(context, "context");
        if (!p.b(this.h, Boolean.TRUE) || this.j == null || (strokeWidthPx = getStrokeWidthPx(context)) == null || strokeWidthPx.intValue() <= 0) {
            return null;
        }
        return new Border(strokeWidthPx.intValue(), this.j.intValue());
    }

    public final Boolean getClickable() {
        return this.d;
    }

    public final Float getCornerRadius() {
        return this.m;
    }

    public final Integer getCornerRadiusPx(Context context) {
        p.g(context, "context");
        Float f = this.m;
        if (f == null) {
            return null;
        }
        f.floatValue();
        return Integer.valueOf(UtilsKt.dpToPx(context, this.m.floatValue()));
    }

    public final int getCornerRadiusPxOrDefault(Context context, int i) {
        p.g(context, "context");
        Float f = this.m;
        if (f == null) {
            return i;
        }
        f.floatValue();
        return UtilsKt.dpToPx(context, this.m.floatValue());
    }

    public final Integer getFillColor() {
        return this.q;
    }

    public final Float getFontSize() {
        return this.f;
    }

    public final FontStyleType getFontStyleType() {
        return this.g;
    }

    public final Float getOpacity() {
        return this.e;
    }

    public final Padding getPadding() {
        return this.f4l;
    }

    public final Integer getShadowColor() {
        return this.f3k;
    }

    public final Integer getStrokeColor() {
        return this.j;
    }

    public final Float getStrokeWidth() {
        return this.i;
    }

    public final Integer getStrokeWidthPx(Context context) {
        p.g(context, "context");
        Float f = this.i;
        if (f == null) {
            return null;
        }
        f.floatValue();
        return Integer.valueOf(UtilsKt.dpToPx(context, this.i.floatValue()));
    }

    public final HorizontalGravity getTextHorizontalGravity() {
        return this.p;
    }

    public final Float getTextLineSpacing() {
        return this.o;
    }

    public final Integer getTextLineSpacingPx(Context context) {
        p.g(context, "context");
        Float f = this.o;
        if (f == null) {
            return null;
        }
        f.floatValue();
        return Integer.valueOf(UtilsKt.dpToPx(context, this.o.floatValue()));
    }

    public final Integer getTextMaxLines() {
        return this.n;
    }

    public final Boolean getVisible() {
        return this.c;
    }

    public final Boolean isOutlined() {
        return this.h;
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public AppearanceParams(Background background, Integer num, Boolean bool, Boolean bool2, Float f, Float f2, FontStyleType fontStyleType, Boolean bool3, Float f3, Integer num2, Integer num3, Integer num4, Padding padding, Float f4, Integer num5, Float f5, HorizontalGravity horizontalGravity) {
        p.g(horizontalGravity, "textHorizontalGravity");
        this.a = background;
        Integer num6 = num;
        this.b = num6;
        this.c = bool;
        this.d = bool2;
        this.e = f;
        this.f = f2;
        this.g = fontStyleType;
        this.h = bool3;
        this.i = f3;
        this.j = num2;
        this.f3k = num4;
        this.f4l = padding;
        this.m = f4;
        this.n = num5;
        this.o = f5;
        this.p = horizontalGravity;
        this.q = num3 != null ? num3 : num6;
    }

    public /* synthetic */ AppearanceParams(Background background, Integer num, Boolean bool, Boolean bool2, Float f, Float f2, FontStyleType fontStyleType, Boolean bool3, Float f3, Integer num2, Integer num3, Integer num4, Padding padding, Float f4, Integer num5, Float f5, HorizontalGravity horizontalGravity, int i, i iVar) {
        this((i & 1) != 0 ? null : background, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? null : f, (i & 32) != 0 ? null : f2, (i & 64) != 0 ? null : fontStyleType, (i & 128) != 0 ? null : bool3, (i & 256) != 0 ? null : f3, (i & 512) != 0 ? null : num2, (i & 1024) != 0 ? null : num3, (i & 2048) != 0 ? null : num4, (i & 4096) != 0 ? null : padding, (i & 8192) != 0 ? null : f4, (i & 16384) != 0 ? null : num5, (i & 32768) != 0 ? null : f5, (i & 65536) != 0 ? r : horizontalGravity);
    }
}
