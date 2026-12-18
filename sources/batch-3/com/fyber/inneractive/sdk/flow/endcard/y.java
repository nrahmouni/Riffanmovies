package com.fyber.inneractive.sdk.flow.endcard;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.flow.V;
import com.fyber.inneractive.sdk.network.F;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.web.j0;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y extends c {
    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final void a(F f) {
        boolean zContainsKey;
        com.fyber.inneractive.sdk.model.vast.c cVar = this.g;
        if (cVar.a != com.fyber.inneractive.sdk.model.vast.i.Static) {
            String str = cVar.f;
            int i = com.fyber.inneractive.sdk.util.u.a[com.fyber.inneractive.sdk.util.w.Mraid.ordinal()];
            if (i == 1) {
                zContainsKey = com.fyber.inneractive.sdk.factories.d.a.a.containsKey(com.fyber.inneractive.sdk.response.a.RETURNED_ADTYPE_HTML);
            } else if (i != 2) {
                zContainsKey = false;
            } else {
                zContainsKey = com.fyber.inneractive.sdk.factories.d.a.a.containsKey(com.fyber.inneractive.sdk.response.a.RETURNED_ADTYPE_VAST);
            }
            if (!zContainsKey) {
                IAlog.f("%s MRAID required", new Object[]{this.a});
                return;
            }
            m();
            String strB = com.fyber.inneractive.sdk.util.o.b("fyb_iframe_endcard_tmpl.html");
            if (!TextUtils.isEmpty(strB)) {
                strB = strB.replace("$__SrcIframeUrl__$", str);
            }
            t tVar = (t) f();
            tVar.e = strB;
            tVar.e();
            return;
        }
        String str2 = cVar.f;
        String str3 = cVar.g;
        if (TextUtils.isEmpty(str3)) {
            com.fyber.inneractive.sdk.model.vast.b bVar = this.c.d.O;
            str3 = bVar != null ? bVar.b : null;
        }
        m();
        String strB2 = com.fyber.inneractive.sdk.util.o.b("fyb_static_endcard_tmpl.html");
        if (!TextUtils.isEmpty(strB2)) {
            strB2 = strB2.replace("$__IMGSRC__$", str2);
            if (str3 != null) {
                strB2 = strB2.replace("$__IMGHREF__$", str3.replace("\"", "\\\""));
            }
        }
        t tVar2 = (t) f();
        tVar2.e = strB2;
        if (TextUtils.isEmpty(strB2)) {
            throw new com.fyber.inneractive.sdk.flow.vast.h("End-Card HTML not loaded", "No template");
        }
        com.fyber.inneractive.sdk.player.controller.d dVarD = tVar2.d();
        dVarD.a();
        j0 j0Var = dVarD.a;
        if (j0Var != null) {
            j0Var.F = false;
        }
        dVarD.a(strB2, tVar2.h, !(tVar2 instanceof p));
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final l c() {
        return new t(this);
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final boolean j() {
        JSONArray jSONArray = this.b;
        return jSONArray != null && jSONArray.length() > 0;
    }

    public y(V v, com.fyber.inneractive.sdk.model.vast.c cVar, int i) {
        super(v, cVar, i);
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final void a(JSONArray jSONArray) {
        this.b = jSONArray;
    }
}
