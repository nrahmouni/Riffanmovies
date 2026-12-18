package io.bidmachine.rendering.model;

import io.bidmachine.util.KeyHolder;
import io.bidmachine.util.UtilsKt;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public enum AnimationEventType implements KeyHolder {
    Appear("appear"),
    Disappear("disappear");

    public static final Companion Companion = new Companion(null);
    private final String a;

    AnimationEventType(String str) {
        this.a = str;
    }

    public static final AnimationEventType get(String str) {
        return Companion.get(str);
    }

    @Override // io.bidmachine.util.KeyHolder
    public String getKey() {
        return this.a;
    }

    public static final class Companion {
        private Companion() {
        }

        public final AnimationEventType get(String str) {
            return (AnimationEventType) UtilsKt.find(AnimationEventType.values(), str);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
