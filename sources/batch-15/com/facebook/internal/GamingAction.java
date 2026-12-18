package com.facebook.internal;

import java.util.Arrays;

/* JADX INFO: compiled from: FacebookGamingAction.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public enum GamingAction {
    ContextChoose("context_choose"),
    JoinTournament("join_tournament");

    private final String rawValue;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static GamingAction[] valuesCustom() {
        GamingAction[] gamingActionArrValuesCustom = values();
        return (GamingAction[]) Arrays.copyOf(gamingActionArrValuesCustom, gamingActionArrValuesCustom.length);
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    GamingAction(String str) {
        this.rawValue = str;
    }
}
