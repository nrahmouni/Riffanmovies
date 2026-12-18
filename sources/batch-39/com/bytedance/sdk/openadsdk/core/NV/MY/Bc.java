package com.bytedance.sdk.openadsdk.core.NV.MY;

import android.content.Context;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.ea;
import com.bytedance.sdk.component.adexpress.MY.NV;
import com.bytedance.sdk.component.adexpress.MY.bWL;
import com.bytedance.sdk.component.adexpress.MY.hp;
import com.bytedance.sdk.component.adexpress.MY.lEW;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.openadsdk.utils.mmj;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class Bc implements NV {
    private AtomicBoolean Cc = new AtomicBoolean(false);
    private hp EO;
    private Context IlO;
    private com.bytedance.sdk.openadsdk.core.NV.Cc.EO MY;
    private ScheduledFuture<?> tV;

    public class IlO implements Runnable {
        private int EO;
        public NV.IlO IlO;

        public IlO(int i, NV.IlO ilO) {
            this.EO = i;
            this.IlO = ilO;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.EO == 1) {
                Bc.this.MY.IlO(true);
                Bc.this.IlO(this.IlO, 137, "real time out" + Bc.this.EO.vCE());
            }
        }
    }

    public void IlO() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY() {
        try {
            ScheduledFuture<?> scheduledFuture = this.tV;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.tV.cancel(false);
            this.tV = null;
        } catch (Throwable th) {
            oeT.EO("RenderInterceptor", new Object[]{"remove ugen time out task fail", th.getMessage()});
        }
    }

    public Bc(Context context, com.bytedance.sdk.openadsdk.core.NV.Cc.EO eo, lEW lew, hp hpVar) {
        this.IlO = context;
        this.MY = eo;
        this.EO = hpVar;
        this.MY.IlO(lew);
    }

    public boolean IlO(final NV.IlO ilO) {
        int iVCE = this.EO.vCE();
        if (iVCE < 0) {
            IlO(ilO, 137, "time is ".concat(String.valueOf(iVCE)));
        } else {
            this.tV = mmj.IlO().schedule(new IlO(1, ilO), iVCE, TimeUnit.MILLISECONDS);
            this.MY.IlO(new com.bytedance.sdk.component.adexpress.MY.Bc() { // from class: com.bytedance.sdk.openadsdk.core.NV.MY.Bc.1
                public void IlO(View view, bWL bwl) {
                    Bc.this.MY();
                    if (ilO.EO()) {
                        return;
                    }
                    ea eaVar = new ea();
                    eaVar.IlO(0);
                    ((com.bytedance.sdk.openadsdk.core.NV.Cc.IlO) Bc.this.EO).dY().IlO(eaVar);
                    Bc.this.EO.Cc().NV();
                    com.bytedance.sdk.component.adexpress.MY.ea eaVarMY = ilO.MY();
                    if (eaVarMY == null) {
                        return;
                    }
                    eaVarMY.IlO(Bc.this.MY, bwl);
                    ilO.IlO(true);
                }

                public void IlO(int i, String str) {
                    Bc.this.IlO(ilO, i, str);
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(NV.IlO ilO, int i, String str) {
        com.bytedance.sdk.component.adexpress.MY.ea eaVarMY;
        if (ilO.EO() || this.Cc.get()) {
            return;
        }
        MY();
        ea eaVar = new ea();
        eaVar.IlO(i);
        eaVar.IlO(str);
        ((com.bytedance.sdk.openadsdk.core.NV.Cc.IlO) this.EO).dY().IlO(eaVar);
        if (ilO.MY(this)) {
            ilO.IlO(this);
        } else {
            if (ilO.EO() || (eaVarMY = ilO.MY()) == null) {
                return;
            }
            ilO.IlO(true);
            eaVarMY.a_(i);
        }
        this.Cc.getAndSet(true);
    }
}
