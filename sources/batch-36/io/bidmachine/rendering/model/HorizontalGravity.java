package io.bidmachine.rendering.model;

import io.bidmachine.util.KeyHolder;
import io.bidmachine.util.UtilsKt;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public enum HorizontalGravity implements KeyHolder {
    Left("left", 3),
    Center("center", 1),
    Right("right", 5);

    public static final Companion Companion = new Companion(null);
    private final String a;
    private final int b;

    HorizontalGravity(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public static final HorizontalGravity get(String str) {
        return Companion.get(str);
    }

    public String getKey() {
        return this.a;
    }

    public final int getValue() {
        return this.b;
    }

    public static final class Companion {
        private Companion() {
        }

        public final HorizontalGravity get(String str) {
            return (HorizontalGravity) UtilsKt.find(HorizontalGravity.values(), str);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
