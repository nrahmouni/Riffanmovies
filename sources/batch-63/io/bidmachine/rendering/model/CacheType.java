package io.bidmachine.rendering.model;

import io.bidmachine.util.KeyHolder;
import io.bidmachine.util.UtilsKt;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public enum CacheType implements KeyHolder {
    FullLoad("full_load"),
    PartialLoad("partial_load"),
    StreamLoad("stream_load");

    public static final Companion Companion = new Companion(null);
    private final String a;

    CacheType(String str) {
        this.a = str;
    }

    public static final CacheType get(String str) {
        return Companion.get(str);
    }

    public String getKey() {
        return this.a;
    }

    public static final class Companion {
        private Companion() {
        }

        public final CacheType get(String str) {
            return (CacheType) UtilsKt.find(CacheType.values(), str);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
