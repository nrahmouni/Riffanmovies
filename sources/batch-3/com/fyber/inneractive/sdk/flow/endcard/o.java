package com.fyber.inneractive.sdk.flow.endcard;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.network.F;
import com.fyber.inneractive.sdk.network.L;
import com.fyber.inneractive.sdk.network.U;
import com.fyber.inneractive.sdk.network.V;
import com.fyber.inneractive.sdk.network.c0;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.web.j0;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o extends b {
    public final String g;
    public com.fyber.inneractive.sdk.web.a h;
    public F i;
    public final ArrayList j;

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final void a(F f) {
        Context context = this.c.a;
        this.i = f;
        String str = this.g;
        if (!TextUtils.isEmpty(str)) {
            IAlog.c("%s load FMP End-Card HTML %s", new Object[]{this.a, "COMPANION_TYPE"});
            ((L) f).b(new V(new n(this, (p) f()), context, new com.fyber.inneractive.sdk.cache.c(str)));
        }
        ((p) f()).j = null;
        com.fyber.inneractive.sdk.model.vast.o oVar = this.c.e.f;
        if (oVar == null) {
            throw new com.fyber.inneractive.sdk.flow.vast.h("ErrorNoMediaFiles", "assets required");
        }
        for (String str2 : oVar.b) {
            if (!TextUtils.isEmpty(str2)) {
                IAlog.c("%s load FMP End-Card icon %s", new Object[]{this.a, str2});
                c0 c0Var = new c0(new m(this, (p) f()), str2, ((com.fyber.inneractive.sdk.flow.x) this.c.b).c);
                this.j.add(((U) c0Var).g);
                ((L) f).b(c0Var);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final l c() {
        return new p(this);
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final com.fyber.inneractive.sdk.util.g g() {
        com.fyber.inneractive.sdk.web.a aVar = this.h;
        com.fyber.inneractive.sdk.util.g gVar = com.fyber.inneractive.sdk.util.g.FMP_ENDCARD;
        gVar.a(aVar.a);
        gVar.a(aVar.b);
        return gVar;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final com.fyber.inneractive.sdk.model.vast.i h() {
        return com.fyber.inneractive.sdk.model.vast.i.FMP_End_Card;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final boolean i() {
        return this.e > 1;
    }

    public o(com.fyber.inneractive.sdk.flow.V v, String str, int i) {
        super(i, v);
        this.h = new com.fyber.inneractive.sdk.web.a(null, 0);
        this.j = new ArrayList();
        this.g = str;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final com.fyber.inneractive.sdk.player.ui.c d() {
        View viewB = f().b();
        com.fyber.inneractive.sdk.player.ui.c cVarD = super.d();
        cVarD.g = viewB;
        return cVarD;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b, com.fyber.inneractive.sdk.flow.endcard.l
    public final void destroy() {
        super.destroy();
        if (this.i != null) {
            for (String str : this.j) {
                this.i.getClass();
            }
        }
        this.j.clear();
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final boolean k() {
        p pVar = (p) f();
        if (pVar.f && pVar.b() != null) {
            return true;
        }
        return false;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final void a(ViewGroup viewGroup, com.fyber.inneractive.sdk.player.ui.b bVar) {
        p pVar = (p) f();
        View viewB = pVar.b();
        if (viewB != null) {
            com.fyber.inneractive.sdk.util.t.a(viewB);
            viewGroup.addView(viewB);
            j0 j0Var = pVar.d().a;
            if (j0Var != null) {
                j0Var.a(true);
            }
        }
        a(this.e, this.c);
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final void a(InneractiveInfrastructureError inneractiveInfrastructureError) {
        if (inneractiveInfrastructureError.isErrorAlreadyReported(com.fyber.inneractive.sdk.network.t.FMP_COMPANION_FAILED_LOADING)) {
            return;
        }
        a(inneractiveInfrastructureError.getCause(), false);
    }

    public final void a(Throwable th, boolean z) {
        String message;
        q qVar;
        IAlog.a("%s sending FMP_COMPANION_FAILED_LOADING event", new Object[]{this.a});
        JSONObject jSONObject = new JSONObject();
        if (th == null) {
            message = null;
        } else {
            do {
                message = th.getMessage();
                th = th.getCause();
            } while (th != null);
        }
        if (!TextUtils.isEmpty(message)) {
            try {
                jSONObject.put("error", message);
            } catch (Exception unused) {
                IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"error", message});
            }
        }
        com.fyber.inneractive.sdk.web.b bVar = (com.fyber.inneractive.sdk.web.b) ((p) f()).d().a;
        String str = (bVar == null || (qVar = bVar.N) == null) ? null : qVar.c;
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put("version", str);
            } catch (Exception unused2) {
                IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"version", str});
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        try {
            jSONObject.put("loaded_from_cache", boolValueOf);
        } catch (Exception unused3) {
            IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"loaded_from_cache", boolValueOf});
        }
        com.fyber.inneractive.sdk.flow.V v = this.c;
        com.fyber.inneractive.sdk.network.t tVar = com.fyber.inneractive.sdk.network.t.FMP_COMPANION_FAILED_LOADING;
        InneractiveAdRequest inneractiveAdRequest = v.c;
        com.fyber.inneractive.sdk.response.g gVar = v.d;
        JSONArray jSONArray = v.f;
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(gVar);
        wVar.b = tVar;
        wVar.a = inneractiveAdRequest;
        wVar.d = jSONArray;
        wVar.f.put(jSONObject);
        wVar.a(null);
    }

    public final void a(int i, com.fyber.inneractive.sdk.flow.V v) {
        q qVar;
        com.fyber.inneractive.sdk.web.b bVar = (com.fyber.inneractive.sdk.web.b) ((p) f()).d().a;
        String str = (bVar == null || (qVar = bVar.N) == null) ? null : qVar.c;
        this.h = new com.fyber.inneractive.sdk.web.a(str, i);
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put("version", str);
            } catch (Exception unused) {
                IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"version", str});
            }
        }
        Boolean boolValueOf = Boolean.valueOf(((p) f()).k);
        try {
            jSONObject.put("loaded_from_cache", boolValueOf);
        } catch (Exception unused2) {
            IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"loaded_from_cache", boolValueOf});
        }
        com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.FMP_COMPANION_SUCCESSFULLY_SHOWN;
        InneractiveAdRequest inneractiveAdRequest = v.c;
        com.fyber.inneractive.sdk.response.g gVar = v.d;
        JSONArray jSONArray = v.f;
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(gVar);
        wVar.c = uVar;
        wVar.a = inneractiveAdRequest;
        wVar.d = jSONArray;
        wVar.f.put(jSONObject);
        wVar.a(null);
    }
}
