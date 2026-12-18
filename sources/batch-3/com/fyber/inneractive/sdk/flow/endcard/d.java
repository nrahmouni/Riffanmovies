package com.fyber.inneractive.sdk.flow.endcard;

import android.view.View;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.V;
import com.fyber.inneractive.sdk.network.F;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d extends b {
    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final void a(ViewGroup viewGroup, com.fyber.inneractive.sdk.player.ui.b bVar) {
        f fVar = (f) f();
        fVar.a(bVar, null);
        ViewGroup viewGroup2 = fVar.c;
        com.fyber.inneractive.sdk.util.t.a(viewGroup2);
        viewGroup.addView(viewGroup2);
        a(this.e, this.c);
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final void a(F f) {
        throw null;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final boolean k() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final l c() {
        return new f(this);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029 */
    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final com.fyber.inneractive.sdk.player.ui.c d() {
        boolean z;
        V v = this.c;
        com.fyber.inneractive.sdk.config.global.features.w wVar = v.g;
        com.fyber.inneractive.sdk.config.global.features.i iVar = v.h;
        View viewB = f().b();
        com.fyber.inneractive.sdk.player.ui.c cVarD = super.d();
        cVarD.g = viewB;
        if (wVar == null) {
            z = false;
        } else {
            Boolean boolC = wVar.c("cta_text_all_caps");
            if (boolC != null ? boolC.booleanValue() : false) {
                z = true;
            } else {
                z = false;
            }
        }
        cVarD.c = z;
        boolean zB = b.b(wVar);
        Integer numValueOf = Integer.valueOf(b.a(wVar));
        if (zB) {
            cVarD.f = numValueOf;
        }
        com.fyber.inneractive.sdk.config.global.features.v vVarE = wVar != null ? wVar.e() : com.fyber.inneractive.sdk.config.global.features.w.f;
        int i = 500;
        if (wVar != null) {
            Integer numA = wVar.a("endcard_animation_duration");
            int iIntValue = numA != null ? numA.intValue() : 500;
            if (iIntValue >= 500 && iIntValue <= 3000) {
                i = iIntValue;
            }
        }
        cVarD.i = vVarE;
        cVarD.j = i;
        if (iVar != null) {
            Boolean boolC2 = iVar.c("should_show_hand");
            cVarD.a = boolC2 != null ? boolC2.booleanValue() : false;
            Double dA = iVar.a();
            float fDoubleValue = (float) (dA != null ? dA.doubleValue() : 1.2999999523162842d);
            if (fDoubleValue > 1.7f || fDoubleValue < 1.1f) {
                fDoubleValue = 1.3f;
            }
            cVarD.d = fDoubleValue;
        }
        return cVarD;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final com.fyber.inneractive.sdk.util.g g() {
        return com.fyber.inneractive.sdk.util.g.DEFAULT_ENDCARD;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final com.fyber.inneractive.sdk.model.vast.i h() {
        return com.fyber.inneractive.sdk.model.vast.i.Default_End_Card;
    }

    public d(int i, V v) {
        super(i, v);
    }

    public final void a(int i, V v) {
        com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.VAST_DEFAULT_COMPANION_DISPLAYED;
        InneractiveAdRequest inneractiveAdRequest = v.c;
        com.fyber.inneractive.sdk.response.g gVar = v.d;
        JSONArray jSONArray = v.f;
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(gVar);
        wVar.c = uVar;
        wVar.a = inneractiveAdRequest;
        wVar.d = jSONArray;
        wVar.a(null);
    }
}
