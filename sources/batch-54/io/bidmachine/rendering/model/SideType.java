package io.bidmachine.rendering.model;

import io.bidmachine.util.KeyHolder;
import io.bidmachine.util.UtilsKt;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public enum SideType implements KeyHolder {
    Left("left"),
    Top("top"),
    Right("right"),
    Bottom("bottom");

    public static final Companion Companion = new Companion(null);
    private final String a;

    SideType(String str) {
        this.a = str;
    }

    public static final SideType get(String str) {
        return Companion.get(str);
    }

    @Override // io.bidmachine.util.KeyHolder
    public String getKey() {
        return this.a;
    }

    public static final class Companion {
        private Companion() {
        }

        public final SideType get(String str) {
            return (SideType) UtilsKt.find(SideType.values(), str);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
