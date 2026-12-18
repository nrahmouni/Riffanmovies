package com.fyber.inneractive.sdk.player.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.S;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.network.u;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.ui.IAsmoothProgressBar;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h0;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class i extends t {
    public final o A;
    public p B;
    public final S C;

    @Override // com.fyber.inneractive.sdk.player.ui.e, com.fyber.inneractive.sdk.player.ui.m
    public final boolean a() {
        p pVar = this.B;
        return pVar != null && pVar.a();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t, com.fyber.inneractive.sdk.player.ui.e, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.inneractive", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void e(boolean z) {
        if (a(this.B)) {
            this.B.e(z);
        } else {
            this.A.e(z);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void f(boolean z) {
        this.A.f(z);
        if (a(this.B)) {
            this.B.f(z);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void g(boolean z) {
        if (a(this.B)) {
            this.B.g(z);
        } else {
            this.A.g(z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00fb */
    public i(Context context, a aVar, com.fyber.inneractive.sdk.player.n nVar, com.fyber.inneractive.sdk.config.global.r rVar, String str) {
        boolean zA;
        p pVar;
        S s;
        S s2;
        super(context, rVar, null);
        this.C = null;
        this.C = nVar != null ? ((com.fyber.inneractive.sdk.player.f) nVar).b : null;
        com.fyber.inneractive.sdk.flow.g gVar = (context == null || nVar == null || (s2 = ((com.fyber.inneractive.sdk.player.f) nVar).b) == null) ? null : new com.fyber.inneractive.sdk.flow.g(context, false, ((x) s2).a, ((x) s2).b, rVar);
        if (nVar == null || (s = ((com.fyber.inneractive.sdk.player.f) nVar).b) == null) {
            zA = false;
        } else {
            com.fyber.inneractive.sdk.response.e eVar = ((x) s).b;
            zA = com.fyber.inneractive.sdk.player.f.a(rVar, eVar != null ? ((com.fyber.inneractive.sdk.response.e) ((com.fyber.inneractive.sdk.response.g) eVar)).H : com.fyber.inneractive.sdk.ignite.m.NONE);
        }
        o oVar = new o(context, gVar, aVar, rVar, zA, str);
        this.A = oVar;
        if (nVar == null) {
            IAlog.a("%s : flow manager is missing, unexpected and dynamic controls status are unknown", new Object[]{"IAVideoViewComposition"});
            com.fyber.inneractive.sdk.network.events.a.a(com.fyber.inneractive.sdk.network.t.VAST_ERROR_DVC_FAILURE, com.fyber.inneractive.sdk.network.events.b.TEMPLATE_CONTENT_ERROR, getAdRequest(), getAdResponse(), "Missing flow manager", "", null);
            pVar = null;
        } else {
            com.fyber.inneractive.sdk.model.vast.b bVar = nVar.p;
            if (bVar == null || !(!TextUtils.isEmpty(bVar.n))) {
                IAlog.a("%s : dynamic controls are not available", new Object[]{"IAVideoViewComposition"});
                pVar = null;
            } else {
                com.fyber.inneractive.sdk.player.ui.remote.g gVar2 = nVar.u;
                if ((gVar2 != null ? gVar2.a : null) == null) {
                    IAlog.a("%s : dynamic controls are not available", new Object[]{"IAVideoViewComposition"});
                    pVar = null;
                } else {
                    com.fyber.inneractive.sdk.player.ui.remote.d dVar = gVar2 != null ? gVar2.a : null;
                    if (dVar.h) {
                        IAlog.a("%s : dynamic controls are already destroyed", new Object[]{"IAVideoViewComposition"});
                        pVar = null;
                    } else if (dVar.g) {
                        IAlog.a("%s : dynamic controls load process timed out", new Object[]{"IAVideoViewComposition"});
                        com.fyber.inneractive.sdk.player.ui.remote.g gVar3 = nVar.u;
                        (gVar3 != null ? gVar3.a : null).a(com.fyber.inneractive.sdk.network.events.b.TEMPLATE_LOAD_TIMEOUT, "Template loading is timed out", true, null);
                        pVar = null;
                    } else if (dVar.b.j) {
                        pVar = new p(getContext().getApplicationContext(), aVar, dVar, oVar);
                    } else {
                        IAlog.a("%s : dynamic controls are not ready, yet", new Object[]{"IAVideoViewComposition"});
                        com.fyber.inneractive.sdk.player.ui.remote.g gVar4 = nVar.u;
                        (gVar4 != null ? gVar4.a : null).a(com.fyber.inneractive.sdk.network.events.b.TEMPLATE_ERROR, "Template isn't loaded yet", true, null);
                        pVar = null;
                    }
                }
            }
        }
        this.B = pVar;
        this.l = oVar.l;
        this.q = oVar.q;
        this.r = oVar.r;
        this.m = oVar.m;
        TextView textView = oVar.u;
        this.u = textView;
        a(textView, 10);
        a(this.m, 8);
        a(this.l, 7);
        a(this.q, -1);
        if (a()) {
            p pVar2 = this.B;
            IAsmoothProgressBar iAsmoothProgressBar = oVar.Q;
            f(iAsmoothProgressBar != null && iAsmoothProgressBar.getVisibility() == 0);
            ImageView imageView = oVar.O;
            d(imageView != null && imageView.getVisibility() == 0);
            oVar.g();
            attachViewToParent(pVar2, 0, new RelativeLayout.LayoutParams(-1, -1));
            u uVar = u.VAST_EVENT_DVC_IMPRESSION;
            InneractiveAdRequest adRequest = getAdRequest();
            com.fyber.inneractive.sdk.response.e adResponse = getAdResponse();
            com.fyber.inneractive.sdk.player.ui.remote.d dVar2 = pVar2.N;
            String str2 = dVar2.f;
            Boolean boolValueOf = Boolean.valueOf(dVar2.i);
            w wVar = new w(uVar, adRequest, adResponse);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("loaded_from_cache", boolValueOf);
            } catch (Exception unused) {
                IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"loaded_from_cache", boolValueOf});
            }
            try {
                jSONObject.put("templateURL", str2);
            } catch (Exception unused2) {
                IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"templateURL", str2});
            }
            wVar.f.put(jSONObject);
            wVar.a(null);
        }
        View view = this.A;
        attachViewToParent(view, 0, view.getLayoutParams());
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void a(com.fyber.inneractive.sdk.flow.endcard.d dVar, b bVar) {
        ViewGroup viewGroup;
        p pVar;
        this.A.a(dVar, bVar);
        if (!a(this.B) || (viewGroup = this.q) == null || viewGroup.getVisibility() != 0 || (pVar = this.B) == null) {
            return;
        }
        pVar.destroy();
        this.B = null;
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void b(boolean z) {
        this.A.b(z);
        if (a(this.B)) {
            this.B.b(z);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void c(boolean z) {
        this.A.c(z);
        if (a(this.B)) {
            this.B.c(z);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void d(boolean z) {
        this.A.d(z);
        if (a(this.B)) {
            this.B.d(z);
        }
    }

    public InneractiveAdRequest getAdRequest() {
        S s = this.C;
        if (s != null) {
            return ((x) s).a;
        }
        return null;
    }

    public com.fyber.inneractive.sdk.response.e getAdResponse() {
        S s = this.C;
        if (s != null) {
            return ((x) s).b;
        }
        return null;
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public View getEndCardView() {
        return this.A.getEndCardView();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public View[] getTrackingFriendlyView() {
        return a(this.B) ? this.B.getTrackingFriendlyView() : this.A.getTrackingFriendlyView();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public View[] getTrackingFriendlyViewObstructionPurposeOther() {
        return a(this.B) ? this.B.getTrackingFriendlyViewObstructionPurposeOther() : this.A.getTrackingFriendlyViewObstructionPurposeOther();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final boolean i() {
        return a(this.B) ? this.B.N.n : this.A.i();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void j() {
        this.A.j();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void k() {
        this.A.k();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final boolean l() {
        return a(this.B) ? this.B.N.m : this.A.l();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void m() {
        this.A.m();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void n() {
        this.A.n();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void o() {
        this.A.o();
        this.t = this.A.t;
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public void setAppInfoButtonRound(TextView textView) {
        this.A.setAppInfoButtonRound(textView);
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public void setMuteButtonState(boolean z) {
        this.A.setMuteButtonState(z);
        if (a(this.B)) {
            this.B.setMuteButtonState(z);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public void setRemainingTime(String str) {
        this.A.setRemainingTime(str);
        if (a(this.B)) {
            this.B.setRemainingTime(str);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public void setSkipText(String str) {
        this.A.setSkipText(str);
        if (a(this.B)) {
            this.B.setSkipText(str);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.e
    public void setListener(n nVar) {
        super.setListener(nVar);
        this.A.setListener(nVar);
        if (a(this.B)) {
            this.B.setListener(nVar);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.e
    public void setUnitConfig(T t) {
        super.setUnitConfig(t);
        this.A.setUnitConfig(t);
        if (a(this.B)) {
            this.B.setUnitConfig(t);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void e() {
        o oVar = this.A;
        oVar.p();
        oVar.D = true;
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void f() {
        this.A.f();
        if (a(this.B)) {
            this.B.f();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void g() {
        this.A.g();
        if (a(this.B)) {
            this.B.g();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void a(boolean z, com.fyber.inneractive.sdk.ignite.m mVar) {
        if (!a(this.B)) {
            this.A.a(z, mVar);
        } else {
            this.B.a(z, mVar);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void a(boolean z, String str) {
        this.A.a(z, str);
        if (a(this.B)) {
            this.B.a(z, str);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void a(boolean z, int i, int i2) {
        this.n = i;
        this.o = i2;
        this.p = z;
        o oVar = this.A;
        oVar.n = i;
        oVar.o = i2;
        oVar.p = z;
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void a(com.fyber.inneractive.sdk.flow.endcard.b bVar, b bVar2) {
        this.A.a(bVar, bVar2);
        p pVar = this.B;
        if (pVar != null) {
            pVar.destroy();
            this.B = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void a(boolean z) {
        if (a(this.B)) {
            this.B.a(z);
        } else {
            this.A.a(z);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.t
    public final void a(int i, int i2) {
        this.A.a(i, i2);
        if (a(this.B)) {
            this.B.a(i, i2);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.e
    public final void a(h0 h0Var, int i, int i2) {
        this.A.a(h0Var, i, i2);
    }

    public static boolean a(p pVar) {
        return (pVar == null || pVar.N.h || !pVar.a()) ? false : true;
    }
}
