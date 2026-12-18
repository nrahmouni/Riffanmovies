package com.fyber.inneractive.sdk.mraid;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class y {
    public abstract String a();

    public final String toString() {
        String strA = a();
        if (strA == null) {
            return "";
        }
        return strA.replaceAll("[^a-zA-Z0-9_,:\\s\\{\\}\\'\\\"]", "");
    }
}
