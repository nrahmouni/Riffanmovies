package io.bidmachine.rendering.model;

import io.bidmachine.util.KeyHolder;
import io.bidmachine.util.UtilsKt;
import kotlin.NoWhenBranchMatchedException;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public enum AnimationDirectionType implements KeyHolder {
    Left("left"),
    Top("top"),
    Right("right"),
    Bottom("bottom");

    public static final Companion Companion = new Companion(null);
    private final String a;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimationDirectionType.values().length];
            try {
                iArr[AnimationDirectionType.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimationDirectionType.Top.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnimationDirectionType.Right.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AnimationDirectionType.Bottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    AnimationDirectionType(String str) {
        this.a = str;
    }

    public static final AnimationDirectionType get(String str) {
        return Companion.get(str);
    }

    public String getKey() {
        return this.a;
    }

    public final AnimationDirectionType inverted() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return Right;
        }
        if (i == 2) {
            return Bottom;
        }
        if (i == 3) {
            return Left;
        }
        if (i == 4) {
            return Top;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final class Companion {
        private Companion() {
        }

        public final AnimationDirectionType get(String str) {
            return (AnimationDirectionType) UtilsKt.find(AnimationDirectionType.values(), str);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
