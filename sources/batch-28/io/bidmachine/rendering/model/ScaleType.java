package io.bidmachine.rendering.model;

import io.bidmachine.util.KeyHolder;
import io.bidmachine.util.UtilsKt;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public enum ScaleType implements KeyHolder {
    None("none"),
    ToFill("to_fill"),
    AspectFill("aspect_fill"),
    AspectFit("aspect_fit");

    public static final Companion Companion = new Companion(null);
    private final String a;

    ScaleType(String str) {
        this.a = str;
    }

    public static final ScaleType get(String str) {
        return Companion.get(str);
    }

    public String getKey() {
        return this.a;
    }

    public static final class Companion {
        private Companion() {
        }

        public final ScaleType get(String str) {
            return (ScaleType) UtilsKt.find(ScaleType.values(), str);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
