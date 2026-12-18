package io.bidmachine.rendering.model;

import io.bidmachine.util.KeyHolder;
import io.bidmachine.util.UtilsKt;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public enum FontStyleType implements KeyHolder {
    Normal("normal", 0),
    Bold("bold", 1),
    Italic("italic", 2),
    BoldItalic("bold_italic", 3);

    public static final Companion Companion = new Companion(null);
    private final String a;
    private final int b;

    FontStyleType(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public static final FontStyleType get(String str) {
        return Companion.get(str);
    }

    public String getKey() {
        return this.a;
    }

    public final int getTypeface() {
        return this.b;
    }

    public static final class Companion {
        private Companion() {
        }

        public final FontStyleType get(String str) {
            return (FontStyleType) UtilsKt.find(FontStyleType.values(), str);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
