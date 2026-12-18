package com.ironsource;

import android.app.Activity;
import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.environment.ContextProvider;
import com.ironsource.l7;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class k7<Smash extends l7<?>, Listener extends AdapterAdInteractionListener> extends m7<Smash, Listener> implements h2 {

    public class a extends lr {
        public final /* synthetic */ Activity a;
        public final /* synthetic */ Placement b;

        public a(Activity activity, Placement placement) {
            this.a = activity;
            this.b = placement;
        }

        public void a() {
            k7.this.b(this.a, this.b);
        }
    }

    public k7(bg bgVar, ag agVar, t0 t0Var, tk tkVar, IronSourceSegment ironSourceSegment) {
        super(bgVar, agVar, t0Var, tkVar, ironSourceSegment);
    }

    public k7(t0 t0Var, tk tkVar, IronSourceSegment ironSourceSegment) {
        super(t0Var, tkVar, ironSourceSegment);
    }

    private String a(List<Smash> list) {
        StringBuilder sb = new StringBuilder();
        for (Smash smash : list) {
            if (smash.e() != null) {
                sb.append(smash.c());
                sb.append(":");
                sb.append(smash.e());
                sb.append(",");
            }
        }
        return sb.toString();
    }

    private void a(Activity activity, l7<?> l7Var, Placement placement) {
        if (((m7) this).o.h().e()) {
            ((m7) this).r.a();
        }
        l7Var.a(activity, placement);
    }

    private void a(Smash smash, List<Smash> list) {
        for (Smash smash2 : list) {
            if (smash != null && smash2 == smash) {
                smash.b(true);
                return;
            }
            smash2.b(false);
            IronLog.INTERNAL.verbose(b(smash2.k() + " - not ready to show"));
        }
    }

    private void a(IronSourceError ironSourceError, l7<?> l7Var, String str) {
        ((m7) this).s.j.a(n(), ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), str);
        ((m7) this).q.g();
        ((m7) this).t.a(ironSourceError, l7Var != null ? l7Var.f() : null);
        if (((m7) this).o.h().e()) {
            b(false);
        }
    }

    private void a(IronSourceError ironSourceError, String str) {
        a(ironSourceError, (l7<?>) null, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Activity activity, Placement placement) {
        l7<?> l7Var;
        IronSourceError ironSourceError;
        String strA;
        IronLog.INTERNAL.verbose(b("state = " + ((m7) this).p));
        synchronized (((m7) this).x) {
            ((m7) this).i = placement;
            ((m7) this).s.j.a(activity, n());
            m7.f fVar = ((m7) this).p;
            m7.f fVar2 = m7.f.f;
            l7Var = null;
            if (fVar == fVar2) {
                ironSourceError = new IronSourceError(y1.g(((m7) this).o.b()), "can't show ad while an ad is already showing");
            } else if (fVar != m7.f.e) {
                ironSourceError = new IronSourceError(509, "show called while no ads are available");
            } else if (placement == null) {
                ironSourceError = new IronSourceError(y1.b(((m7) this).o.b()), "empty default placement");
            } else if (((m7) this).E.b(ContextProvider.getInstance().getApplicationContext(), placement, ((m7) this).o.b())) {
                ironSourceError = new IronSourceError(y1.f(((m7) this).o.b()), "placement " + placement.getPlacementName() + " is capped");
            } else {
                ironSourceError = null;
            }
            if (ironSourceError != null) {
                IronLog.API.error(b(ironSourceError.getErrorMessage()));
                strA = RootConfig.DEFAULT_URL;
            } else {
                List listB = ((m7) this).a.b();
                ow owVar = new ow(((m7) this).o);
                l7Var = (l7) owVar.c(listB);
                a(l7Var, (List<l7<?>>) owVar.b(listB));
                if (l7Var != null) {
                    a(fVar2);
                    i(l7Var);
                } else {
                    ironSourceError = ErrorBuilder.buildNoAdsToShowError(((m7) this).o.b().toString());
                    strA = a(listB);
                }
            }
            a(ironSourceError, strA);
        }
        if (l7Var != null) {
            a(activity, l7Var, ((m7) this).i);
        }
    }

    public void a(Activity activity, Placement placement) {
        if (c()) {
            a(new a(activity, placement));
        } else {
            b(activity, placement);
        }
    }

    public void a(l7<?> l7Var) {
        IronLog.INTERNAL.verbose(b(l7Var.k()));
        if (((m7) this).p == m7.f.f) {
            a(m7.f.b);
        }
        ((m7) this).q.f();
        ((m7) this).t.a(l7Var.f());
    }

    public void a(IronSourceError ironSourceError, l7<?> l7Var) {
        IronLog.INTERNAL.verbose(b(l7Var.k() + " - error = " + ironSourceError));
        ((m7) this).b.put(l7Var.c(), com.ironsource.mediationsdk.h.a.d);
        a(m7.f.b);
        a(ironSourceError, l7Var, RootConfig.DEFAULT_URL);
    }

    public void b(l7<?> l7Var) {
        IronLog.INTERNAL.verbose(b(l7Var.k()));
        ((m7) this).t.g(l7Var.f());
    }

    public void c(l7<?> l7Var) {
        IronLog.INTERNAL.verbose(b(l7Var.k()));
        ((m7) this).t.a();
    }

    public String d() {
        StringBuilder sb = new StringBuilder();
        if (((m7) this).p == m7.f.e) {
            for (l7 l7Var : ((m7) this).a.b()) {
                if (l7Var.y()) {
                    sb.append(l7Var.c());
                    sb.append(";");
                }
            }
        }
        return sb.toString();
    }

    public void d(l7<?> l7Var) {
        IronLog.INTERNAL.verbose(b(l7Var.k()));
        ((m7) this).t.b();
    }

    public boolean u() {
        if (!x()) {
            return false;
        }
        if (((m7) this).j && !IronSourceUtils.isNetworkConnected(ContextProvider.getInstance().getApplicationContext())) {
            return false;
        }
        Iterator it = ((m7) this).a.b().iterator();
        while (it.hasNext()) {
            if (((l7) it.next()).B()) {
                return true;
            }
        }
        return false;
    }

    public boolean v() {
        return false;
    }
}
