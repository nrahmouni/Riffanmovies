package com.bytedance.sdk.component.vCE.IlO.IlO;

import android.text.TextUtils;
import com.bytedance.sdk.component.vCE.IlO.lEW;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MY extends IlO {
    private final Queue<String> EO;
    private final tV IlO;
    private final EO MY;

    public synchronized void IlO(com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO, int i) {
        tV tVVar;
        if (i != 5 && lEW.Bc().zPa().IlO(lEW.Bc().vCE()) && (tVVar = this.IlO) != null && ilO != null) {
            tVVar.IlO(ilO, i);
        }
        EO eo = this.MY;
        if (eo != null && ilO != null) {
            eo.IlO(ilO, i);
        }
    }

    public MY() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.EO = concurrentLinkedQueue;
        this.IlO = new vCE(concurrentLinkedQueue);
        this.MY = new EO();
    }

    public synchronized void IlO(int i, List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> list) {
        Iterator<com.bytedance.sdk.component.vCE.IlO.tV.IlO> it = list.iterator();
        while (it.hasNext()) {
            this.EO.remove(it.next().EO());
        }
        tV tVVar = this.IlO;
        if (tVVar != null) {
            tVVar.IlO(i, list);
        }
        EO eo = this.MY;
        if (eo != null) {
            eo.IlO(i, list);
        }
    }

    public synchronized List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> IlO(int i, int i2, List<String> list) {
        List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> listMY;
        boolean z;
        List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> listIlO = this.IlO.IlO(i, i2, list);
        if (listIlO != null && listIlO.size() != 0) {
            listIlO.size();
            if ((i == 1 || i == 2) && (listMY = this.MY.MY((com.bytedance.sdk.component.vCE.IlO.tV.IlO) listIlO.get(0), listIlO.size())) != null && listMY.size() != 0) {
                listMY.size();
                HashMap map = new HashMap();
                for (com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO : listMY) {
                    map.put(ilO.EO(), ilO);
                }
                ArrayList arrayList = new ArrayList(this.EO);
                for (com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO2 : listMY) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (TextUtils.equals(ilO2.EO(), (String) it.next())) {
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        map.remove(ilO2.EO());
                    }
                }
                for (com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO3 : listIlO) {
                    map.put(ilO3.EO(), ilO3);
                }
                listIlO.clear();
                Iterator it2 = map.keySet().iterator();
                while (it2.hasNext()) {
                    listIlO.add(map.get((String) it2.next()));
                }
                listMY.clear();
            }
        } else {
            ArrayList<String> arrayList2 = new ArrayList(this.EO);
            if (list != null && !list.isEmpty()) {
                arrayList2.addAll(list);
            }
            List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> listIlO2 = this.MY.IlO(i, i2, arrayList2);
            if (listIlO2 != null && listIlO2.size() != 0) {
                HashMap map2 = new HashMap();
                for (com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO4 : listIlO2) {
                    map2.put(ilO4.EO(), ilO4);
                }
                arrayList2.size();
                if (arrayList2.size() != 0) {
                    for (String str : arrayList2) {
                        if (map2.get(str) != null) {
                            map2.remove(str);
                        }
                    }
                }
                listIlO2.clear();
                Iterator it3 = map2.keySet().iterator();
                while (it3.hasNext()) {
                    listIlO2.add(map2.get((String) it3.next()));
                }
            }
            listIlO = listIlO2;
        }
        if (listIlO != null && !listIlO.isEmpty()) {
            Iterator it4 = listIlO.iterator();
            while (it4.hasNext()) {
                this.EO.offer(((com.bytedance.sdk.component.vCE.IlO.tV.IlO) it4.next()).EO());
            }
            return listIlO;
        }
        return new ArrayList();
    }

    public synchronized boolean IlO(int i, boolean z) {
        if (this.IlO.IlO(i, z)) {
            com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.dY(), 1);
            return true;
        }
        if ((i != 1 && i != 2) || !this.MY.IlO(i, z)) {
            return false;
        }
        com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.lMM(), 1);
        return true;
    }

    public void IlO(int i, long j) {
        this.MY.IlO(i, j);
        this.IlO.IlO(i, j);
    }
}
