package com.bytedance.sdk.component.Cc.tV.EO;

import com.bytedance.sdk.component.Cc.EV;
import com.bytedance.sdk.component.Cc.xF;
import com.bytedance.sdk.component.Cc.zPa;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO<T> {
    private EO IlO;
    private xF MY;

    public void IlO(EV<T> ev) {
        try {
            xF xFVar = this.MY;
            if (xFVar != null) {
                xFVar.IlO("success", this.IlO);
            }
            String strXF = this.IlO.xF();
            Map<String, List<EO>> mapDmF = this.IlO.cl().DmF();
            List<EO> list = mapDmF.get(strXF);
            if (list == null) {
                zPa zpaLEW = this.IlO.lEW();
                if (zpaLEW != null) {
                    zpaLEW.toString();
                    this.IlO.NV();
                    zpaLEW.IlO(ev);
                }
            } else {
                synchronized (list) {
                    list.size();
                    for (EO eo : list) {
                        zPa zpaLEW2 = eo.lEW();
                        if (zpaLEW2 != null) {
                            zpaLEW2.toString();
                            eo.NV();
                            zpaLEW2.IlO(ev);
                        }
                    }
                    list.clear();
                    mapDmF.remove(strXF);
                }
            }
            xF xFVar2 = this.MY;
            if (xFVar2 != null) {
                xFVar2.MY("success", this.IlO);
            }
        } catch (Throwable unused) {
        }
    }

    public IlO(EO eo, xF xFVar) {
        this.IlO = eo;
        this.MY = xFVar;
    }

    public void IlO(int i, String str, Throwable th) {
        try {
            xF xFVar = this.MY;
            if (xFVar != null) {
                xFVar.IlO("failed", this.IlO);
            }
            String strXF = this.IlO.xF();
            Map<String, List<EO>> mapDmF = this.IlO.cl().DmF();
            List<EO> list = mapDmF.get(strXF);
            if (list == null) {
                zPa zpaLEW = this.IlO.lEW();
                if (zpaLEW != null) {
                    zpaLEW.IlO(i, str, th);
                }
            } else {
                synchronized (list) {
                    Iterator<EO> it = list.iterator();
                    while (it.hasNext()) {
                        zPa zpaLEW2 = it.next().lEW();
                        if (zpaLEW2 != null) {
                            zpaLEW2.toString();
                            zpaLEW2.IlO(i, str, th);
                        }
                    }
                    list.clear();
                    mapDmF.remove(strXF);
                }
            }
            xF xFVar2 = this.MY;
            if (xFVar2 != null) {
                xFVar2.MY("failed", this.IlO);
            }
        } catch (Throwable unused) {
        }
    }
}
