package com.mbridge.msdk.foundation.download;

import com.mbridge.msdk.foundation.download.utils.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class DownloadResponse {
    private static final String UN_KNOWN = "unknown";
    private DownloadError _error;
    private boolean _isCancelled;
    private boolean _isSuccessful;
    private int from = 0;
    private boolean isFailed;
    private boolean isResponseStart;
    private boolean isTimeout;

    public void setError(DownloadError downloadError) {
        this._error = downloadError;
        setSuccessful(false);
    }

    public DownloadError getError() {
        return this._error;
    }

    public int getFrom() {
        return this.from;
    }

    public boolean isCancelled() {
        return this._isCancelled;
    }

    public boolean isFailed() {
        return this.isFailed;
    }

    public boolean isResponseStart() {
        return this.isResponseStart;
    }

    public boolean isSuccessful() {
        return this._isSuccessful;
    }

    public boolean isTimeout() {
        return this.isTimeout;
    }

    public void setCancelled(boolean z) {
        this._isCancelled = z;
    }

    public void setFailed(boolean z) {
        this.isFailed = z;
    }

    public void setFrom(int i) {
        this.from = i;
    }

    public void setResponseStart(boolean z) {
        this.isResponseStart = z;
    }

    public void setSuccessful(boolean z) {
        this._isSuccessful = z;
    }

    public void setTimeout(boolean z) {
        this.isTimeout = z;
    }

    public String getErrorMessage() {
        if (!Objects.isNull(getError()) && !Objects.isNull(getError().getException())) {
            return getError().getException().getMessage();
        }
        return UN_KNOWN;
    }

    public void setError(Exception exc) {
        setError(new DownloadError(exc));
    }
}
