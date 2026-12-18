package io.bidmachine.rendering.utils;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class Tag {
    private final String a;
    private String b;

    public Tag(@NonNull String str) {
        this.a = str;
    }

    @NonNull
    public String toString() {
        if (this.b == null) {
            this.b = this.a + " @" + Integer.toHexString(hashCode());
        }
        return this.b;
    }
}
