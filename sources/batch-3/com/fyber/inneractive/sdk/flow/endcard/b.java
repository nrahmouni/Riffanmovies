package com.fyber.inneractive.sdk.flow.endcard;

import android.view.View;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.flow.V;
import com.fyber.inneractive.sdk.network.F;
import com.fyber.inneractive.sdk.util.IAlog;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class b implements l {
    public final String a = IAlog.a(this);
    public JSONArray b = null;
    public final V c;
    public l d;
    public int e;
    public int f;

    @Override // com.fyber.inneractive.sdk.flow.endcard.l
    public final void a() {
        l lVar = this.d;
        if (lVar != null) {
            lVar.a();
        }
    }

    public abstract void a(ViewGroup viewGroup, com.fyber.inneractive.sdk.player.ui.b bVar);

    public abstract void a(F f);

    public void a(JSONArray jSONArray) {
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.l
    public final View b() {
        return f().b();
    }

    public abstract l c();

    public abstract com.fyber.inneractive.sdk.util.g g();

    public abstract com.fyber.inneractive.sdk.model.vast.i h();

    public boolean i() {
        return false;
    }

    public boolean j() {
        return false;
    }

    public abstract boolean k();

    public static boolean b(com.fyber.inneractive.sdk.config.global.features.w wVar) {
        if (wVar == null) {
            return false;
        }
        Boolean boolC = wVar.c("shouldEnableEndCardAutoClick");
        return boolC != null ? boolC.booleanValue() : false;
    }

    public com.fyber.inneractive.sdk.player.ui.c d() {
        com.fyber.inneractive.sdk.config.global.features.w wVar = this.c.g;
        com.fyber.inneractive.sdk.player.ui.c cVar = new com.fyber.inneractive.sdk.player.ui.c();
        cVar.b = k();
        cVar.h = h();
        boolean zB = b(wVar);
        Integer numValueOf = Integer.valueOf(a(wVar));
        if (zB) {
            cVar.f = numValueOf;
        }
        return cVar;
    }

    public final l f() {
        if (this.d == null) {
            this.d = c();
        }
        return this.d;
    }

    public b(int i, V v) {
        this.c = v;
        this.f = i;
    }

    public void a(InneractiveInfrastructureError inneractiveInfrastructureError) {
        IAlog.a("%s loading failed for %s", inneractiveInfrastructureError.getCause(), new Object[]{h(), this.a});
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.l
    public void destroy() {
        e();
        l lVar = this.d;
        if (lVar != null) {
            lVar.destroy();
            this.d = null;
        }
    }

    public void e() {
        a();
    }

    public void l() {
        IAlog.a("%s loading success for %s", new Object[]{h(), this.a});
    }

    public static int a(com.fyber.inneractive.sdk.config.global.features.w wVar) {
        if (wVar == null) {
            return 3;
        }
        Integer numA = wVar.a("autoClickDelay");
        int iIntValue = numA != null ? numA.intValue() : 3;
        if (iIntValue < 0 || iIntValue > 10) {
            return 3;
        }
        return iIntValue;
    }
}
