package com.bytedance.adsdk.ugeno.tV.tV;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class EV extends IlO {
    private Map<Integer, Boolean> EV;

    public boolean IlO(Object... objArr) {
        Map map = ((IlO) this).Cc;
        int i = map != null ? Integer.parseInt((String) map.get("interval")) : -1;
        if (((Integer) objArr[0]).intValue() < i) {
            return true;
        }
        Boolean bool = this.EV.get(Integer.valueOf(i));
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        this.EV.put(Integer.valueOf(i), Boolean.TRUE);
        ((IlO) this).IlO.IlO(((IlO) this).MY, ((IlO) this).vCE, ((IlO) this).EO.MY());
        return true;
    }

    public EV(Context context) {
        super(context);
        this.EV = new HashMap();
    }
}
