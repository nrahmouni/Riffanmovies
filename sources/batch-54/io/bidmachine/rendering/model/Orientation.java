package io.bidmachine.rendering.model;

import io.bidmachine.util.KeyHolder;
import io.bidmachine.util.UtilsKt;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public enum Orientation implements KeyHolder {
    Portrait("portrait", 7),
    Landscape("landscape", 6);

    public static final Companion Companion = new Companion(null);
    private final String a;
    private final int b;

    Orientation(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public static final Orientation get(String str) {
        return Companion.get(str);
    }

    public final int getActivityOrientation() {
        return this.b;
    }

    @Override // io.bidmachine.util.KeyHolder
    public String getKey() {
        return this.a;
    }

    public static final class Companion {
        private Companion() {
        }

        public final Orientation get(String str) {
            return (Orientation) UtilsKt.find(Orientation.values(), str);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
