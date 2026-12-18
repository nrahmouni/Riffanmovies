package com.mbridge.msdk.foundation.download;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class DownloadError {
    private Exception exception;

    public Exception getException() {
        return this.exception;
    }

    public DownloadError(Exception exc) {
        this.exception = exc;
    }
}
