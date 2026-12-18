package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.mmj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MY implements mmj {
    public List<tV> IlO = new ArrayList();

    public void IlO() {
        Iterator<tV> it = this.IlO.iterator();
        while (it.hasNext()) {
            try {
                it.next().EO();
            } catch (Exception unused) {
            }
        }
    }

    public void MY() {
        Iterator<tV> it = this.IlO.iterator();
        while (it.hasNext()) {
            try {
                it.next().MY();
            } catch (Exception unused) {
            }
        }
    }

    public MY(View view, List<com.bytedance.sdk.component.adexpress.dynamic.tV.IlO> list) {
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.IlO> it = list.iterator();
        while (it.hasNext()) {
            tV tVVarIlO = EO.IlO().IlO(view, it.next());
            if (tVVarIlO != null) {
                this.IlO.add(tVVarIlO);
            }
        }
    }
}
