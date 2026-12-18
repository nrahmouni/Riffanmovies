package com.bytedance.adsdk.MY.IlO.IlO;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class es implements hp, com.bytedance.adsdk.MY.IlO.MY.IlO.IlO {
    private final com.bytedance.adsdk.MY.IlO.MY.hp Cc;
    private final boolean EO;
    private final String MY;
    private final com.bytedance.adsdk.MY.DmF tV;
    private boolean vCE;
    private final Path IlO = new Path();
    private final MY Bc = new MY();

    private void MY() {
        this.vCE = false;
        this.tV.invalidateSelf();
    }

    public void IlO() {
        MY();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026 */
    /* JADX WARN: Code duplicated, block: B:12:0x002a */
    /* JADX WARN: Code duplicated, block: B:13:0x002c */
    /* JADX WARN: Code duplicated, block: B:21:0x0036 */
    public void IlO(List<EO> list, List<EO> list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            EO eo = list.get(i);
            if (eo instanceof oeT) {
                oeT oet = (oeT) eo;
                if (oet.MY() == com.bytedance.adsdk.MY.EO.MY.xF.IlO.IlO) {
                    this.Bc.IlO(oet);
                    oet.IlO(this);
                } else if (!(eo instanceof xF)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((xF) eo);
                }
            } else if (!(eo instanceof xF)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((xF) eo);
            }
        }
        this.Cc.IlO(arrayList);
    }

    public Path tV() {
        if (this.vCE) {
            return this.IlO;
        }
        this.IlO.reset();
        if (this.EO) {
            this.vCE = true;
            return this.IlO;
        }
        Path path = (Path) this.Cc.Bc();
        if (path == null) {
            return this.IlO;
        }
        this.IlO.set(path);
        this.IlO.setFillType(Path.FillType.EVEN_ODD);
        this.Bc.IlO(this.IlO);
        this.vCE = true;
        return this.IlO;
    }

    public es(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.EO.EO.IlO ilO, com.bytedance.adsdk.MY.EO.MY.cl clVar) {
        this.MY = clVar.IlO();
        this.EO = clVar.EO();
        this.tV = dmF;
        com.bytedance.adsdk.MY.IlO.MY.hp hpVarIlO = clVar.MY().IlO();
        this.Cc = hpVarIlO;
        ilO.IlO(hpVarIlO);
        hpVarIlO.IlO(this);
    }
}
