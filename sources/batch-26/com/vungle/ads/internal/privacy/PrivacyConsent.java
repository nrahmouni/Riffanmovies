package com.vungle.ads.internal.privacy;

/* JADX INFO: compiled from: PrivacyConsent.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public enum PrivacyConsent {
    OPT_IN("opted_in"),
    OPT_OUT("opted_out");

    private final String value;

    public final String getValue() {
        return this.value;
    }

    PrivacyConsent(String str) {
        this.value = str;
    }
}
