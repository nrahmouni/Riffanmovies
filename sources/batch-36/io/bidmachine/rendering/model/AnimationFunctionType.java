package io.bidmachine.rendering.model;

import io.bidmachine.util.KeyHolder;
import io.bidmachine.util.UtilsKt;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public enum AnimationFunctionType implements KeyHolder {
    Linear("linear"),
    EaseIn("ease_in"),
    EaseOut("ease_out"),
    EaseInOut("ease_in_out");

    public static final Companion Companion = new Companion(null);
    private final String a;

    AnimationFunctionType(String str) {
        this.a = str;
    }

    public static final AnimationFunctionType get(String str) {
        return Companion.get(str);
    }

    public String getKey() {
        return this.a;
    }

    public static final class Companion {
        private Companion() {
        }

        public final AnimationFunctionType get(String str) {
            return (AnimationFunctionType) UtilsKt.find(AnimationFunctionType.values(), str);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
