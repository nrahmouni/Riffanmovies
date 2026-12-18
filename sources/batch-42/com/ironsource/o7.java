package com.ironsource;

import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.t2;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class o7<Listener extends t2> extends l7<Listener> implements AdapterAdRewardListener {
    private fb r;

    public class a extends lr {
        public a() {
        }

        @Override // com.ironsource.lr
        public void a() {
            o7.this.U();
        }
    }

    public o7(xp xpVar, k1 k1Var, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, a3 a3Var, l5 l5Var, Listener listener) {
        super(xpVar, k1Var, baseAdAdapter, a3Var, l5Var, listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        if (this.g == null) {
            IronLog.INTERNAL.verbose(a("placement is null "));
            c2 c2Var = this.d;
            if (c2Var != null) {
                c2Var.k.g("mCurrentPlacement is null state = " + this.e);
                return;
            }
            return;
        }
        IronLog.INTERNAL.verbose(a("placement name = " + j()));
        if (this.d != null) {
            HashMap map = new HashMap();
            if (com.ironsource.mediationsdk.p.j().p() != null) {
                for (String str : com.ironsource.mediationsdk.p.j().p().keySet()) {
                    map.put("custom_" + str, com.ironsource.mediationsdk.p.j().p().get(str));
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.d.j.a(j(), this.g.getRewardName(), this.g.getRewardAmount(), jCurrentTimeMillis, IronSourceUtils.getTransId(jCurrentTimeMillis, c()), fb.a(this.r), map, com.ironsource.mediationsdk.p.j().i());
        }
        ((t2) this.b).a((o7<?>) this, this.g);
    }

    @Override // com.ironsource.l7
    public void onAdClosed() {
        this.r = new fb();
        super.onAdClosed();
    }

    @Override // com.ironsource.p7
    public void onAdOpened() {
        this.r = null;
        super.onAdOpened();
    }

    public void onAdRewarded() {
        if (u().c()) {
            u().a(new a());
        } else {
            U();
        }
    }
}
