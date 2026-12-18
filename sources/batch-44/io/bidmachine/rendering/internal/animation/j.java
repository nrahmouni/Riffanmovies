package io.bidmachine.rendering.internal.animation;

import android.content.Context;
import android.view.View;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.AnimationDirectionType;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.rendering.model.AnimationParams;
import io.bidmachine.rendering.model.AnimationStyleType;
import io.bidmachine.rendering.model.ElementLayoutParams;
import io.bidmachine.rendering.model.SideType;
import kotlin.NoWhenBranchMatchedException;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class j implements f {
    private final AdElementParams a;
    private final boolean b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[AnimationEventType.values().length];
            try {
                iArr[AnimationEventType.Appear.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimationEventType.Disappear.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[AnimationStyleType.values().length];
            try {
                iArr2[AnimationStyleType.Fade.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[AnimationStyleType.Slide.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
            int[] iArr3 = new int[SideType.values().length];
            try {
                iArr3[SideType.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[SideType.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[SideType.Top.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[SideType.Bottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            c = iArr3;
            int[] iArr4 = new int[AnimationDirectionType.values().length];
            try {
                iArr4[AnimationDirectionType.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[AnimationDirectionType.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr4[AnimationDirectionType.Top.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[AnimationDirectionType.Bottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            d = iArr4;
        }
    }

    public j(AdElementParams adElementParams, boolean z) {
        p.g(adElementParams, "params");
        this.a = adElementParams;
        this.b = z;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066 */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7 */
    private final e a(View view, ElementLayoutParams elementLayoutParams, AnimationDirectionType animationDirectionType) {
        float translationX;
        int i;
        float translationY;
        Context context = view.getContext();
        p.f(context, "context");
        float marginLeftPx = elementLayoutParams.getMarginLeftPx(context);
        float marginRightPx = elementLayoutParams.getMarginRightPx(context);
        float marginTopPx = elementLayoutParams.getMarginTopPx(context);
        float marginBottomPx = elementLayoutParams.getMarginBottomPx(context);
        float widthPx = elementLayoutParams.getWidthPx(context);
        float heightPx = elementLayoutParams.getHeightPx(context);
        int[] iArr = a.d;
        int i2 = iArr[animationDirectionType.ordinal()];
        if (i2 == 1) {
            SideType sideTypeA = g.a(elementLayoutParams);
            int i3 = sideTypeA == null ? -1 : a.c[sideTypeA.ordinal()];
            if (i3 == 1) {
                translationX = (-widthPx) - marginRightPx;
            } else if (i3 != 2) {
                translationX = view.getTranslationX();
            } else {
                translationX = widthPx - marginRightPx;
            }
        } else if (i2 == 2) {
            SideType sideTypeA2 = g.a(elementLayoutParams);
            int i4 = sideTypeA2 == null ? -1 : a.c[sideTypeA2.ordinal()];
            if (i4 == 1) {
                translationX = (-widthPx) - marginLeftPx;
            } else if (i4 != 2) {
                translationX = view.getTranslationX();
            } else {
                translationX = widthPx - marginLeftPx;
            }
        } else {
            translationX = view.getTranslationX();
        }
        int i5 = iArr[animationDirectionType.ordinal()];
        if (i5 == 3) {
            SideType sideTypeB = g.b(elementLayoutParams);
            i = sideTypeB != null ? a.c[sideTypeB.ordinal()] : -1;
            if (i == 3 || i == 4) {
                translationY = heightPx - marginBottomPx;
            } else {
                translationY = view.getTranslationY();
            }
        } else if (i5 == 4) {
            SideType sideTypeB2 = g.b(elementLayoutParams);
            i = sideTypeB2 != null ? a.c[sideTypeB2.ordinal()] : -1;
            if (i == 3 || i == 4) {
                translationY = (-heightPx) - marginTopPx;
            } else {
                translationY = view.getTranslationY();
            }
        } else {
            translationY = view.getTranslationY();
        }
        return new e(view.getAlpha(), translationX, translationY);
    }

    @Override // io.bidmachine.rendering.internal.animation.f
    public e b(View view, AnimationEventType animationEventType) {
        p.g(view, "view");
        p.g(animationEventType, "eventType");
        int i = a.a[animationEventType.ordinal()];
        if (i == 1) {
            AnimationParams animationParams = (AnimationParams) this.a.getAnimationParams().get(animationEventType);
            return a(view, this.a.getElementLayoutParams(), animationParams != null ? animationParams.getStyle() : null, animationParams != null ? animationParams.getDirectionOrDefault() : null);
        }
        if (i == 2) {
            return a(view);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final e a(View view, ElementLayoutParams elementLayoutParams, AnimationStyleType animationStyleType, AnimationDirectionType animationDirectionType) {
        e eVarA;
        int i = animationStyleType == null ? -1 : a.b[animationStyleType.ordinal()];
        if (i != 1) {
            return (i != 2 || animationDirectionType == null || (eVarA = a(view, elementLayoutParams, animationDirectionType)) == null) ? a(view) : eVarA;
        }
        return new e(0.0f, view.getTranslationX(), view.getTranslationY());
    }

    @Override // io.bidmachine.rendering.internal.animation.f
    public e a(View view, AnimationEventType animationEventType) {
        AnimationDirectionType directionOrDefault;
        p.g(view, "view");
        p.g(animationEventType, "eventType");
        ElementLayoutParams elementLayoutParams = this.a.getElementLayoutParams();
        int i = a.a[animationEventType.ordinal()];
        if (i == 1) {
            Float opacity = this.a.getAppearanceParams().getOpacity();
            float fFloatValue = opacity != null ? opacity.floatValue() : 1.0f;
            Context context = view.getContext();
            p.f(context, "context");
            return new e(fFloatValue, elementLayoutParams.getTranslationXPx(context), elementLayoutParams.getTranslationYPx(context));
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        AnimationParams animationParams = (AnimationParams) this.a.getAnimationParams().get(animationEventType);
        AnimationDirectionType animationDirectionTypeInverted = null;
        AnimationStyleType style = animationParams != null ? animationParams.getStyle() : null;
        if (animationParams != null && (directionOrDefault = animationParams.getDirectionOrDefault()) != null) {
            animationDirectionTypeInverted = directionOrDefault.inverted();
        }
        return a(view, elementLayoutParams, style, animationDirectionTypeInverted);
    }

    private final e a(View view) {
        return new e(this.b ? 0.0f : view.getAlpha(), view.getTranslationX(), view.getTranslationY());
    }
}
