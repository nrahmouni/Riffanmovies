package com.unity3d.ads.adplayer;

/* JADX INFO: compiled from: HandlerType.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public enum HandlerType {
    CALLBACK("handleCallback"),
    INVOCATION("handleInvocation"),
    EVENT("handleEvent");

    private final String jsPath;

    public final String getJsPath() {
        return this.jsPath;
    }

    HandlerType(String str) {
        this.jsPath = str;
    }
}
