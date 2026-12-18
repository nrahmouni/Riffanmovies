package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO extends tV {
    public List<ObjectAnimator> IlO() {
        float fCL = ((tV) this).MY.cL() / 100.0f;
        float fEs = ((tV) this).MY.es() / 100.0f;
        if ("reverse".equals(((tV) this).MY.zPa()) && ((tV) this).MY.bWL() <= 0.0d) {
            fEs = fCL;
            fCL = fEs;
        }
        ((tV) this).EO.setAlpha(fCL);
        ObjectAnimator duration = ObjectAnimator.ofFloat(((tV) this).EO, "alpha", fCL, fEs).setDuration((int) (((tV) this).MY.NV() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(IlO(duration));
        return arrayList;
    }

    public IlO(View view, com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO) {
        super(view, ilO);
    }
}
