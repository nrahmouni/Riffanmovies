package com.bytedance.adsdk.ugeno.tV.tV;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class Cc extends IlO {
    public boolean IlO(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            int iIlO = com.bytedance.adsdk.ugeno.Bc.EO.IlO(String.valueOf(objArr[0]), 0);
            Map map = ((IlO) this).Cc;
            if (map == null || map.isEmpty() || iIlO == com.bytedance.adsdk.ugeno.Bc.EO.IlO((String) ((IlO) this).Cc.get("type"), 0)) {
                ((IlO) this).IlO.IlO(((IlO) this).MY, ((IlO) this).vCE, ((IlO) this).EO.MY());
            }
        }
        return false;
    }

    public Cc(Context context) {
        super(context);
    }
}
