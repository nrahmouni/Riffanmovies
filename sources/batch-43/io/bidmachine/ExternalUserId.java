package io.bidmachine;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ExternalUserId {
    private final String sourceId;
    private final String value;

    @NonNull
    public String getSourceId() {
        return this.sourceId;
    }

    @NonNull
    public String getValue() {
        return this.value;
    }

    public ExternalUserId(@NonNull String str, @NonNull String str2) {
        this.sourceId = str;
        this.value = str2;
    }
}
