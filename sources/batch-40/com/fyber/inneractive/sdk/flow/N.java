package com.fyber.inneractive.sdk.flow;

import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.u0;
import com.fyber.inneractive.sdk.util.w0;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class N extends A implements com.fyber.inneractive.sdk.interfaces.f {
    public com.fyber.inneractive.sdk.interfaces.e k;
    public Runnable l;
    public w0 m;
    public Runnable n;
    public w0 o;
    public long r;
    public K v;
    public boolean p = false;
    public boolean q = false;
    public boolean s = false;
    public boolean t = false;
    public final com.fyber.inneractive.sdk.util.a u = new com.fyber.inneractive.sdk.util.a();

    public abstract boolean G();

    public abstract int I();

    public abstract int J();

    public abstract long K();

    public abstract boolean L();

    public abstract long a(long j);

    public void a(com.fyber.inneractive.sdk.interfaces.e eVar, Activity activity) throws InneractiveUnitController.AdDisplayError {
        if (this.a == null) {
            IAlog.f("%sYou must set the spot to render before calling renderAd", new Object[]{IAlog.a(this)});
            throw new InneractiveUnitController.AdDisplayError("No spot ad to render");
        }
        if (eVar != null) {
            this.k = eVar;
        } else {
            IAlog.f("%srenderAd called with a null activity!", new Object[]{IAlog.a(this)});
            throw new InneractiveUnitController.AdDisplayError("Activity is null");
        }
    }

    public void b(boolean z) {
    }

    public abstract boolean b(x xVar);

    public final void d(boolean z) {
        com.fyber.inneractive.sdk.network.w wVar;
        this.p = true;
        if (z) {
            if (this.b == null) {
                com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.FAIL_SAFE_ACTIVATED;
                wVar = new com.fyber.inneractive.sdk.network.w(null);
                wVar.c = uVar;
                wVar.a = null;
                wVar.d = null;
            } else {
                com.fyber.inneractive.sdk.network.u uVar2 = com.fyber.inneractive.sdk.network.u.FAIL_SAFE_ACTIVATED;
                x xVar = this.b;
                InneractiveAdRequest inneractiveAdRequest = xVar.a;
                com.fyber.inneractive.sdk.response.e eVarC = xVar.c();
                JSONArray jSONArrayB = this.b.c.b();
                wVar = new com.fyber.inneractive.sdk.network.w(eVarC);
                wVar.c = uVar2;
                wVar.a = inneractiveAdRequest;
                wVar.d = jSONArrayB;
            }
            JSONObject jSONObject = new JSONObject();
            Boolean boolValueOf = Boolean.valueOf(L());
            try {
                jSONObject.put("is_endcard", boolValueOf);
            } catch (Exception unused) {
                IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"is_endcard", boolValueOf});
            }
            wVar.f.put(jSONObject);
            wVar.a(null);
        }
        com.fyber.inneractive.sdk.interfaces.e eVar = this.k;
        if (eVar != null) {
            eVar.showCloseButton(z, J(), I());
            if (z) {
                return;
            }
            com.fyber.inneractive.sdk.util.a aVar = this.u;
            aVar.d = 0L;
            aVar.e = 0L;
            aVar.f = 0L;
            aVar.b = false;
            aVar.a(false);
        }
    }

    public final void H() {
        if (this.l == null) {
            long jK = K();
            this.r = jK;
            this.l = new J(this, jK);
            IAlog.a("%senabling close with delay %d", new Object[]{IAlog.a(this), Long.valueOf(this.r)});
            x xVar = this.b;
            boolean zB = xVar != null ? b(xVar) : false;
            if (zB && !G()) {
                if (zB) {
                    com.fyber.inneractive.sdk.interfaces.e eVar = this.k;
                    if (eVar != null) {
                        eVar.showCloseCountdown();
                    }
                    K k = new K(this, this.r + 100);
                    this.v = k;
                    k.start();
                    return;
                }
                return;
            }
            if (this.q) {
                return;
            }
            this.q = true;
            w0 w0Var = new w0(TimeUnit.MILLISECONDS, this.r);
            this.m = w0Var;
            w0Var.e = new L(this);
            u0 u0Var = new u0(w0Var);
            w0Var.c = u0Var;
            w0Var.d = false;
            u0Var.sendEmptyMessage(1932593528);
        }
    }

    public final void c(boolean z) {
        com.fyber.inneractive.sdk.network.w wVar;
        if (this.b == null) {
            com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.MRAID_CUSTOM_CLOSE_DETECTED;
            wVar = new com.fyber.inneractive.sdk.network.w(null);
            wVar.c = uVar;
            wVar.a = null;
            wVar.d = null;
        } else {
            com.fyber.inneractive.sdk.network.u uVar2 = com.fyber.inneractive.sdk.network.u.MRAID_CUSTOM_CLOSE_DETECTED;
            x xVar = this.b;
            InneractiveAdRequest inneractiveAdRequest = xVar.a;
            com.fyber.inneractive.sdk.response.e eVarC = xVar.c();
            JSONArray jSONArrayB = this.b.c.b();
            wVar = new com.fyber.inneractive.sdk.network.w(eVarC);
            wVar.c = uVar2;
            wVar.a = inneractiveAdRequest;
            wVar.d = jSONArrayB;
        }
        JSONObject jSONObject = new JSONObject();
        Boolean boolValueOf = Boolean.valueOf(z);
        try {
            jSONObject.put("fyber_close_enabled", boolValueOf);
        } catch (Exception unused) {
            IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"fyber_close_enabled", boolValueOf});
        }
        wVar.f.put(jSONObject);
        wVar.a(null);
    }

    @Override // com.fyber.inneractive.sdk.flow.A
    public void destroy() {
        Runnable runnable = this.l;
        if (runnable != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnable);
            this.l = null;
        }
        Runnable runnable2 = this.n;
        if (runnable2 != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnable2);
            this.n = null;
        }
        com.fyber.inneractive.sdk.interfaces.e eVar = this.k;
        if (eVar != null) {
            eVar.destroy();
        }
        this.k = null;
        K k = this.v;
        if (k != null) {
            k.cancel();
            this.v = null;
        }
        w0 w0Var = this.o;
        if (w0Var != null) {
            w0Var.e = null;
            this.o = null;
        }
        w0 w0Var2 = this.m;
        if (w0Var2 != null) {
            w0Var2.e = null;
            this.m = null;
        }
        super.destroy();
    }

    public void m() {
        w0 w0Var = this.m;
        if (w0Var != null) {
            w0Var.d = false;
            w0Var.a(SystemClock.uptimeMillis());
        }
        w0 w0Var2 = this.o;
        if (w0Var2 != null) {
            w0Var2.d = false;
            w0Var2.a(SystemClock.uptimeMillis());
        }
    }

    public void r() {
        w0 w0Var = this.m;
        if (w0Var != null) {
            w0Var.d = true;
            u0 u0Var = w0Var.c;
            if (u0Var != null) {
                u0Var.removeMessages(1932593528);
            }
        }
        w0 w0Var2 = this.o;
        if (w0Var2 != null) {
            w0Var2.d = true;
            u0 u0Var2 = w0Var2.c;
            if (u0Var2 != null) {
                u0Var2.removeMessages(1932593528);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.A
    public final View x() {
        com.fyber.inneractive.sdk.interfaces.e eVar = this.k;
        if (eVar != null) {
            return eVar.getLayout();
        }
        return null;
    }

    @Override // com.fyber.inneractive.sdk.flow.A
    public final int y() {
        com.fyber.inneractive.sdk.interfaces.e eVar = this.k;
        if (eVar == null || eVar.getLayout() == null) {
            return 1;
        }
        return this.k.getLayout().getHeight();
    }

    @Override // com.fyber.inneractive.sdk.flow.A
    public final int z() {
        com.fyber.inneractive.sdk.interfaces.e eVar = this.k;
        if (eVar == null || eVar.getLayout() == null) {
            return 1;
        }
        return this.k.getLayout().getWidth();
    }

    public boolean b(com.fyber.inneractive.sdk.flow.storepromo.observer.a aVar) {
        IAlog.f("InneractiveFullscreenAdRendererImpl : registerObserver: %s doesnt support Store Promo", new Object[]{getClass().getName()});
        return false;
    }

    @Override // com.fyber.inneractive.sdk.flow.A
    public final void initialize(InneractiveAdSpot inneractiveAdSpot) {
        super.initialize(inneractiveAdSpot);
        this.u.a = inneractiveAdSpot;
    }

    public void a(com.fyber.inneractive.sdk.flow.storepromo.observer.a aVar) {
        IAlog.f("InneractiveFullscreenAdRendererImpl : unregisterObserver: %s doesnt support Store Promo", new Object[]{getClass().getName()});
    }
}
