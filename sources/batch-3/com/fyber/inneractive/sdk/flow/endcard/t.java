package com.fyber.inneractive.sdk.flow.endcard;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.S;
import com.fyber.inneractive.sdk.flow.V;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.web.j0;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class t extends a implements ValueCallback {
    public final com.fyber.inneractive.sdk.flow.vast.a c;
    public com.fyber.inneractive.sdk.player.controller.d d;
    public String e;
    public boolean f;
    public ViewGroup g;
    public final s h;

    public q c() {
        return null;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.l
    public final View b() {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (!this.f) {
            return null;
        }
        j0 j0Var = d().a;
        com.fyber.inneractive.sdk.web.m mVar = j0Var == null ? null : ((com.fyber.inneractive.sdk.web.i) j0Var).b;
        if (mVar == null) {
            return null;
        }
        ViewGroup viewGroupA = a.a(mVar);
        this.g = viewGroupA;
        return viewGroupA;
    }

    public final com.fyber.inneractive.sdk.player.controller.d d() {
        com.fyber.inneractive.sdk.player.controller.d dVar = this.d;
        if (dVar == null) {
            b bVar = this.b;
            dVar = new com.fyber.inneractive.sdk.player.controller.d(bVar.c.a, this.c, bVar.h(), c());
            V v = this.b.c;
            j0 j0Var = dVar.a;
            if (j0Var != null) {
                if (((com.fyber.inneractive.sdk.web.i) j0Var).s == null) {
                    j0Var.setAdContent(v.b);
                }
                if (((com.fyber.inneractive.sdk.web.i) j0Var).r == null) {
                    j0Var.setAdRequest(v.c);
                }
                if (((com.fyber.inneractive.sdk.web.i) j0Var).t == null) {
                    j0Var.setAdResponse(v.d);
                }
            }
            this.d = dVar;
        }
        return dVar;
    }

    public void e() {
        String str = this.e;
        if (TextUtils.isEmpty(str)) {
            throw new com.fyber.inneractive.sdk.flow.vast.h("End-Card HTML not loaded", "No template");
        }
        com.fyber.inneractive.sdk.player.controller.d dVarD = d();
        j0 j0Var = dVarD.a;
        if (j0Var != null) {
            UnitDisplayType unitDisplayType = dVarD.c;
            if (!UnitDisplayType.INTERSTITIAL.equals(unitDisplayType) && !UnitDisplayType.REWARDED.equals(unitDisplayType)) {
                UnitDisplayType.VERTICAL.equals(unitDisplayType);
            }
            j0Var.l();
        }
        dVarD.a(str, this.h, !(this instanceof p));
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str = (String) obj;
        if (!TextUtils.isEmpty(str)) {
            IAlog.a("%s Playable detected: %s", new Object[]{this.a, str});
            try {
                this.b.a(new JSONArray(str));
            } catch (JSONException e) {
                IAlog.f("%s invalid playable detection method: %s", new Object[]{this.a, e.getMessage()});
            }
        }
        this.b.l();
    }

    public t(b bVar) {
        super(bVar);
        this.f = false;
        this.h = new s(this);
        V v = bVar.c;
        S s = v.b;
        InneractiveAdRequest inneractiveAdRequest = v.c;
        com.fyber.inneractive.sdk.response.g gVar = v.d;
        this.c = new com.fyber.inneractive.sdk.flow.vast.a(gVar.p, inneractiveAdRequest == null || inneractiveAdRequest.getAllowFullscreen(), gVar.e, gVar.f, ((com.fyber.inneractive.sdk.flow.x) s).d);
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.a, com.fyber.inneractive.sdk.flow.endcard.l
    public final void a() {
        com.fyber.inneractive.sdk.util.t.a(b());
        j0 j0Var = d().a;
        if (j0Var != null) {
            j0Var.a(false);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.a, com.fyber.inneractive.sdk.flow.endcard.l
    public final void destroy() {
        a();
        com.fyber.inneractive.sdk.player.controller.d dVarD = d();
        j0 j0Var = dVarD.a;
        if (j0Var != null) {
            j0Var.e();
            dVarD.a = null;
        }
    }

    public boolean f() {
        return IAConfigManager.h();
    }
}
