package io.bidmachine.rendering.model;

import io.bidmachine.util.KeyHolder;
import io.bidmachine.util.UtilsKt;
import kotlin.NoWhenBranchMatchedException;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum GradientType implements KeyHolder {
    Linear("linear"),
    Radial("radial");

    public static final Companion Companion = new Companion(null);
    private final String a;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GradientType.values().length];
            try {
                iArr[GradientType.Linear.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GradientType.Radial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    GradientType(String str) {
        this.a = str;
    }

    public static final GradientType get(String str) {
        return Companion.get(str);
    }

    public String getKey() {
        return this.a;
    }

    public final int toDrawableGradientType() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final class Companion {
        private Companion() {
        }

        public final GradientType get(String str) {
            return (GradientType) UtilsKt.find(GradientType.values(), str);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
