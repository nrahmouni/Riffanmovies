package com.bytedance.adsdk.ugeno.tV.tV;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class vCE extends IlO {
    private int EV;
    private int hp;
    private int rp;

    public boolean IlO(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            int iIlO = com.bytedance.adsdk.ugeno.Bc.EO.IlO(String.valueOf(objArr[0]), -1);
            int iIlO2 = com.bytedance.adsdk.ugeno.Bc.EO.IlO(String.valueOf(objArr[1]), -1);
            int iIlO3 = com.bytedance.adsdk.ugeno.Bc.EO.IlO(String.valueOf(objArr[2]), -1);
            Map map = ((IlO) this).Cc;
            if (map == null || map.isEmpty()) {
                HashMap map2 = new HashMap();
                map2.put("fromIndex", Integer.valueOf(iIlO));
                map2.put("toIndex", Integer.valueOf(iIlO2));
                map2.put(NotificationCompat.MessagingStyle.Message.KEY_DATA_MIME_TYPE, Integer.valueOf(iIlO3));
                Iterator it = ((IlO) this).EO.MY().iterator();
                while (it.hasNext()) {
                    ((com.bytedance.adsdk.ugeno.tV.vCE.IlO) it.next()).MY(map2);
                }
                ((IlO) this).IlO.IlO(((IlO) this).MY, ((IlO) this).vCE, ((IlO) this).EO.MY());
            } else {
                this.EV = com.bytedance.adsdk.ugeno.Bc.EO.IlO((String) ((IlO) this).Cc.get("fromIndex"), -1);
                this.rp = com.bytedance.adsdk.ugeno.Bc.EO.IlO((String) ((IlO) this).Cc.get("toIndex"), -1);
                int iIlO4 = com.bytedance.adsdk.ugeno.Bc.EO.IlO((String) ((IlO) this).Cc.get(NotificationCompat.MessagingStyle.Message.KEY_DATA_MIME_TYPE), -1);
                this.hp = iIlO4;
                if (iIlO == this.EV && iIlO2 == this.rp && iIlO3 == iIlO4) {
                    ((IlO) this).IlO.IlO(((IlO) this).MY, ((IlO) this).vCE, ((IlO) this).EO.MY());
                }
            }
        }
        return false;
    }

    public vCE(Context context) {
        super(context);
        this.EV = -1;
        this.rp = -1;
        this.hp = -1;
    }
}
