package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.component.embedapplog.IDefaultEncrypt;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class oeT implements IDefaultEncrypt {
    private final PangleEncryptConstant.CryptDataScene IlO;

    @Override // com.bytedance.sdk.component.embedapplog.IDefaultEncrypt
    public JSONObject encrypt(JSONObject jSONObject, int i) {
        vAh.IlO(1, this.IlO, i);
        return com.bytedance.sdk.component.utils.IlO.IlO(jSONObject);
    }

    public oeT(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        this.IlO = cryptDataScene;
    }
}
