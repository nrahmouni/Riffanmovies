package io.bidmachine.rendering.model;

import io.bidmachine.util.KeyHolder;
import io.bidmachine.util.UtilsKt;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public enum AnimationStyleType implements KeyHolder {
    Fade("fade"),
    Slide("slide");

    public static final Companion Companion = new Companion(null);
    private final String a;

    AnimationStyleType(String str) {
        this.a = str;
    }

    public static final AnimationStyleType get(String str) {
        return Companion.get(str);
    }

    public String getKey() {
        return this.a;
    }

    public static final class Companion {
        private Companion() {
        }

        public final AnimationStyleType get(String str) {
            return (AnimationStyleType) UtilsKt.find(AnimationStyleType.values(), str);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
