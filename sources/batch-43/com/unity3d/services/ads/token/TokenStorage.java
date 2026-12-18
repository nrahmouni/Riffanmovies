package com.unity3d.services.ads.token;

import ih.s;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: TokenStorage.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface TokenStorage {
    void appendTokens(JSONArray jSONArray) throws JSONException;

    void createTokens(JSONArray jSONArray) throws JSONException;

    void deleteTokens();

    s getNativeGeneratedToken();

    String getToken();

    void setInitToken(String str);
}
