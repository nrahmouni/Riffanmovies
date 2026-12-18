package com.bytedance.adsdk.ugeno.tV.tV;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class MY extends IlO implements com.bytedance.adsdk.ugeno.tV.IlO.tV {
    private com.bytedance.adsdk.ugeno.tV.IlO.EO EV;

    public boolean IlO(Object... objArr) {
        com.bytedance.adsdk.ugeno.tV.IlO.IlO ilOZLG = ((IlO) this).MY.zLG();
        if (ilOZLG == null) {
            return false;
        }
        com.bytedance.adsdk.ugeno.tV.IlO.EO eoIlO = ilOZLG.IlO(((IlO) this).vCE);
        this.EV = eoIlO;
        if (eoIlO != null) {
            eoIlO.IlO(this);
            return false;
        }
        ilOZLG.IlO(((IlO) this).vCE, new com.bytedance.adsdk.ugeno.tV.IlO.MY());
        return false;
    }

    public MY(Context context) {
        super(context);
    }

    public void IlO(String str) {
        Log.d("UGBaseEventMonitor", "receive: ");
        ((IlO) this).IlO.IlO(((IlO) this).MY, ((IlO) this).vCE, ((IlO) this).EO.MY());
    }
}
