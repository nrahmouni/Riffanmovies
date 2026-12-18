package io.bidmachine.rendering.internal.animation;

import android.view.View;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.rendering.model.AnimationDirectionType;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.rendering.model.AnimationParams;
import io.bidmachine.rendering.model.AnimationStyleType;
import kotlin.NoWhenBranchMatchedException;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class k implements f {
    private final AdPhaseParams a;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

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
            int[] iArr3 = new int[AnimationDirectionType.values().length];
            try {
                iArr3[AnimationDirectionType.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[AnimationDirectionType.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[AnimationDirectionType.Top.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[AnimationDirectionType.Bottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            c = iArr3;
        }
    }

    public k(AdPhaseParams adPhaseParams) {
        p.g(adPhaseParams, "params");
        this.a = adPhaseParams;
    }

    private final e a(View view, AnimationDirectionType animationDirectionType) {
        float measuredWidth = view.getMeasuredWidth();
        int[] iArr = a.c;
        int i = iArr[animationDirectionType.ordinal()];
        if (i != 1) {
            measuredWidth = i != 2 ? view.getTranslationX() : -measuredWidth;
        }
        float measuredHeight = view.getMeasuredHeight();
        int i2 = iArr[animationDirectionType.ordinal()];
        if (i2 != 3) {
            measuredHeight = i2 != 4 ? view.getTranslationY() : -measuredHeight;
        }
        return new e(view.getAlpha(), measuredWidth, measuredHeight);
    }

    @Override // io.bidmachine.rendering.internal.animation.f
    public e b(View view, AnimationEventType animationEventType) {
        p.g(view, "view");
        p.g(animationEventType, "eventType");
        int i = a.a[animationEventType.ordinal()];
        if (i == 1) {
            AnimationParams animationParams = (AnimationParams) this.a.getAnimationParams().get(animationEventType);
            return a(view, animationParams != null ? animationParams.getStyle() : null, animationParams != null ? animationParams.getDirectionOrDefault() : null);
        }
        if (i == 2) {
            return new e(view);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final e a(View view, AnimationStyleType animationStyleType, AnimationDirectionType animationDirectionType) {
        e eVarA;
        int i = animationStyleType == null ? -1 : a.b[animationStyleType.ordinal()];
        if (i == 1) {
            return new e(0.0f, view.getTranslationX(), view.getTranslationY());
        }
        if (i != 2) {
            return new e(view);
        }
        return (animationDirectionType == null || (eVarA = a(view, animationDirectionType)) == null) ? new e(view) : eVarA;
    }

    @Override // io.bidmachine.rendering.internal.animation.f
    public e a(View view, AnimationEventType animationEventType) {
        AnimationDirectionType directionOrDefault;
        p.g(view, "view");
        p.g(animationEventType, "eventType");
        int i = a.a[animationEventType.ordinal()];
        if (i == 1) {
            return new e(1.0f, 0.0f, 0.0f);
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
        return a(view, style, animationDirectionTypeInverted);
    }
}
