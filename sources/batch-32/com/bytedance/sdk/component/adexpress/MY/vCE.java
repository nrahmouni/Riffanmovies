package com.bytedance.sdk.component.adexpress.MY;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class vCE implements NV {
    private hp EO;
    private Context IlO;
    private IlO MY;

    public void IlO() {
    }

    public boolean IlO(final NV.IlO ilO) {
        this.EO.Cc().vCE();
        this.MY.IlO(new Bc() { // from class: com.bytedance.sdk.component.adexpress.MY.vCE.1
            public void IlO(View view, bWL bwl) {
                if (ilO.EO()) {
                    return;
                }
                ea eaVarMY = ilO.MY();
                if (eaVarMY != null) {
                    eaVarMY.IlO(vCE.this.MY, bwl);
                }
                ilO.IlO(true);
            }

            public void IlO(int i, String str) {
                ea eaVarMY = ilO.MY();
                if (eaVarMY != null) {
                    eaVarMY.a_(i);
                }
            }
        });
        return true;
    }

    public vCE(Context context, hp hpVar, IlO ilO) {
        this.IlO = context;
        this.MY = ilO;
        this.EO = hpVar;
    }

    public void IlO(EO eo) {
        this.MY.IlO(eo);
    }
}
