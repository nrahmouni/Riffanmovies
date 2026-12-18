package com.facebook.login;

import java.util.Arrays;

/* JADX INFO: compiled from: CodeChallengeMethod.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public enum CodeChallengeMethod {
    S256("S256"),
    PLAIN("plain");

    CodeChallengeMethod(String str) {
    }

    /* synthetic */ CodeChallengeMethod(String str, int i, wh.i iVar) {
        this((i & 1) != 0 ? "S256" : str);
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static CodeChallengeMethod[] valuesCustom() {
        CodeChallengeMethod[] codeChallengeMethodArrValuesCustom = values();
        return (CodeChallengeMethod[]) Arrays.copyOf(codeChallengeMethodArrValuesCustom, codeChallengeMethodArrValuesCustom.length);
    }
}
