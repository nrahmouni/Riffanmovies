package com.facebook.login;

import java.util.Arrays;

/* JADX INFO: compiled from: DefaultAudience.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public enum DefaultAudience {
    NONE(null),
    ONLY_ME("only_me"),
    FRIENDS("friends"),
    EVERYONE("everyone");

    private final String nativeProtocolAudience;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static DefaultAudience[] valuesCustom() {
        DefaultAudience[] defaultAudienceArrValuesCustom = values();
        return (DefaultAudience[]) Arrays.copyOf(defaultAudienceArrValuesCustom, defaultAudienceArrValuesCustom.length);
    }

    public final String getNativeProtocolAudience() {
        return this.nativeProtocolAudience;
    }

    DefaultAudience(String str) {
        this.nativeProtocolAudience = str;
    }
}
