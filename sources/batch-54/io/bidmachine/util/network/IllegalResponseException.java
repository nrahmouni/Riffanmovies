package io.bidmachine.util.network;

import java.io.IOException;

/* JADX INFO: compiled from: IllegalResponseException.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class IllegalResponseException extends IOException {
    private final int responseCode;

    public IllegalResponseException(int i) {
        super("Server returned " + i + " code");
        this.responseCode = i;
    }

    public final int getResponseCode() {
        return this.responseCode;
    }
}
