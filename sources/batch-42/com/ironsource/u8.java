package com.ironsource;

import android.content.Context;
import com.ironsource.sdk.service.Connectivity.BroadcastReceiverStrategy;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class u8 implements mf {
    private lf a;

    public u8(JSONObject jSONObject, Context context) {
        this.a = a(jSONObject, context);
        Logger.i(u8.class.getSimpleName(), "created ConnectivityAdapter with strategy " + this.a.getClass().getSimpleName());
    }

    private lf a(JSONObject jSONObject, Context context) {
        if (jSONObject.optInt("connectivityStrategy") != 1 && a4.c(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return new nn(this);
        }
        return new BroadcastReceiverStrategy(this);
    }

    public JSONObject a(Context context) {
        return this.a.c(context);
    }

    @Override // com.ironsource.mf
    public void a() {
    }

    @Override // com.ironsource.mf
    public void a(String str, JSONObject jSONObject) {
    }

    public void b() {
        this.a.a();
    }

    public void b(Context context) {
        this.a.b(context);
    }

    @Override // com.ironsource.mf
    public void b(String str, JSONObject jSONObject) {
    }

    public void c(Context context) {
        this.a.a(context);
    }
}
