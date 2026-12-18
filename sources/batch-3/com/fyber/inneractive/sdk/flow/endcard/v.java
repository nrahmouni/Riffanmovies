package com.fyber.inneractive.sdk.flow.endcard;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.V;
import com.fyber.inneractive.sdk.network.E;
import com.fyber.inneractive.sdk.network.d0;
import com.fyber.inneractive.sdk.util.IAlog;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v implements E {
    public final x a;
    public final /* synthetic */ w b;

    public v(w wVar, x xVar) {
        this.b = wVar;
        this.a = xVar;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d9 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.lang.Throwable] */
    public final void a(Object obj, Exception exc, boolean z) {
        Bitmap bitmap;
        d0 d0Var = (d0) obj;
        if (exc == 0 && d0Var != null && d0Var.b == null && (bitmap = d0Var.a) != null) {
            x xVar = this.a;
            Bitmap bitmap2 = xVar.c;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            xVar.c = bitmap;
            xVar.d.setImageBitmap(bitmap);
            this.b.l();
            return;
        }
        String message = d0Var != null ? d0Var.b : null;
        w wVar = this.b;
        boolean zEqualsIgnoreCase = true;
        IAlog.a("%s sending VAST_COMPANION_FAILED_LOADING event", new Object[]{wVar.a});
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(message)) {
            if (exc == 0) {
                message = null;
            } else {
                do {
                    message = exc.getMessage();
                    exc = exc.getCause();
                } while (exc != 0);
            }
        }
        if (!TextUtils.isEmpty(message)) {
            try {
                jSONObject.put("reason", message);
            } catch (Exception unused) {
                IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"reason", message});
            }
        }
        JSONObject jSONObjectA = wVar.g.a();
        try {
            jSONObject.put("companion_data", jSONObjectA);
        } catch (Exception unused2) {
            IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"companion_data", jSONObjectA});
        }
        V v = wVar.c;
        com.fyber.inneractive.sdk.network.t tVar = com.fyber.inneractive.sdk.network.t.VAST_COMPANION_FAILED_LOADING;
        InneractiveAdRequest inneractiveAdRequest = v.c;
        com.fyber.inneractive.sdk.response.g gVar = v.d;
        JSONArray jSONArray = v.f;
        com.fyber.inneractive.sdk.network.w wVar2 = new com.fyber.inneractive.sdk.network.w(gVar);
        wVar2.b = tVar;
        wVar2.a = inneractiveAdRequest;
        wVar2.d = jSONArray;
        wVar2.f.put(jSONObject);
        wVar2.a(null);
        w wVar3 = this.b;
        String str = wVar3.g.f;
        com.fyber.inneractive.sdk.model.vast.k kVar = wVar3.h;
        if (TextUtils.isEmpty(str)) {
            zEqualsIgnoreCase = false;
        } else {
            String strSubstring = str.substring(str.lastIndexOf(46) + 1);
            if (!kVar.extension.equalsIgnoreCase(strSubstring)) {
                com.fyber.inneractive.sdk.model.vast.k kVar2 = com.fyber.inneractive.sdk.model.vast.k.Jpeg;
                if (kVar == kVar2) {
                    zEqualsIgnoreCase = com.fyber.inneractive.sdk.model.vast.k.Jpg.extension.equalsIgnoreCase(strSubstring);
                } else if (kVar == com.fyber.inneractive.sdk.model.vast.k.Jpg) {
                    zEqualsIgnoreCase = kVar2.extension.equalsIgnoreCase(strSubstring);
                } else {
                    zEqualsIgnoreCase = false;
                }
            }
        }
        if (zEqualsIgnoreCase) {
            return;
        }
        V v2 = this.b.c;
        com.fyber.inneractive.sdk.network.t tVar2 = com.fyber.inneractive.sdk.network.t.VAST_COMPANION_INCOMPATIBLE_MIMETYPE;
        InneractiveAdRequest inneractiveAdRequest2 = v2.c;
        com.fyber.inneractive.sdk.response.g gVar2 = v2.d;
        JSONArray jSONArray2 = v2.f;
        com.fyber.inneractive.sdk.network.w wVar4 = new com.fyber.inneractive.sdk.network.w(gVar2);
        wVar4.b = tVar2;
        wVar4.a = inneractiveAdRequest2;
        wVar4.d = jSONArray2;
        wVar4.a(null);
    }
}
