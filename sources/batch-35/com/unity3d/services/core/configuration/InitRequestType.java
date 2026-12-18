package com.unity3d.services.core.configuration;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public enum InitRequestType {
    PRIVACY("privacy"),
    TOKEN("token_srr");

    private String _callType;

    public String getCallType() {
        return this._callType;
    }

    InitRequestType(String str) {
        this._callType = str;
    }
}
