package com.vungle.ads.internal.privacy;

/* JADX INFO: compiled from: COPPA.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public enum COPPA {
    COPPA_ENABLED(Boolean.TRUE),
    COPPA_DISABLED(Boolean.FALSE),
    COPPA_NOTSET(null);

    private final Boolean value;

    public final Boolean getValue() {
        return this.value;
    }

    COPPA(Boolean bool) {
        this.value = bool;
    }
}
