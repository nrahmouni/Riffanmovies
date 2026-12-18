package com.applovin.impl.sdk;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class AppLovinError {
    public static final AppLovinError NO_FILL = new AppLovinError(204, "No Fill");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f173a;
    private final String b;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AppLovinError)) {
            return false;
        }
        AppLovinError appLovinError = (AppLovinError) obj;
        if (!appLovinError.canEqual(this) || getCode() != appLovinError.getCode()) {
            return false;
        }
        String message = getMessage();
        String message2 = appLovinError.getMessage();
        return message != null ? message.equals(message2) : message2 == null;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof AppLovinError;
    }

    public int getCode() {
        return this.f173a;
    }

    @Nullable
    public String getMessage() {
        return this.b;
    }

    public String toString() {
        return "AppLovinError(code=" + getCode() + ", message=" + getMessage() + ")";
    }

    public AppLovinError(int i, @Nullable String str) {
        this.f173a = i;
        this.b = str;
    }

    public int hashCode() {
        int iHashCode;
        int code = getCode() + 59;
        String message = getMessage();
        int i = code * 59;
        if (message == null) {
            iHashCode = 43;
        } else {
            iHashCode = message.hashCode();
        }
        return i + iHashCode;
    }
}
