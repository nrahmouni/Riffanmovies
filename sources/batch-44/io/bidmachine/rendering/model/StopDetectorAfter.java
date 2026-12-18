package io.bidmachine.rendering.model;

import io.bidmachine.util.KeyHolder;
import io.bidmachine.util.UtilsKt;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public enum StopDetectorAfter implements KeyHolder {
    ValidCreative("valid_creative"),
    BrokenCreative("broken_creative"),
    AnyCreative("any_creative"),
    Never("never");

    public static final Companion Companion = new Companion(null);
    private final String a;

    StopDetectorAfter(String str) {
        this.a = str;
    }

    public static final StopDetectorAfter get(String str) {
        return Companion.get(str);
    }

    public String getKey() {
        return this.a;
    }

    public static final class Companion {
        private Companion() {
        }

        public final StopDetectorAfter get(String str) {
            return (StopDetectorAfter) UtilsKt.find(StopDetectorAfter.values(), str);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
