package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ui {
    public static final ui a = new ui();

    private ui() {
    }

    public static final JSONObject a() throws JSONException {
        new dk().b(ContextProvider.getInstance().getApplicationContext());
        JSONObject jSONObjectPut = IronSourceVideoBridge.jsonObjectInit().put(vi.a, IronSourceAES.encode(jb.b().c(), new ti().a().toString()));
        wh.p.f(jSONObjectPut, "InitProvider()\n        .…ATA_KEY, encryptedData) }");
        return jSONObjectPut;
    }
}
