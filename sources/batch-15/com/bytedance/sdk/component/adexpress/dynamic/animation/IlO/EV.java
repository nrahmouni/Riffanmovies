package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class EV extends tV {
    public List<ObjectAnimator> IlO() {
        float f;
        float fEV = (float) ((tV) this).MY.EV();
        float fRp = (float) ((tV) this).MY.rp();
        String strZPa = ((tV) this).MY.zPa();
        float f2 = 1.0f;
        if ("reverse".equals(strZPa) || "alternate-reverse".equals(strZPa)) {
            f = 1.0f;
        } else {
            f = fRp;
            fRp = 1.0f;
            f2 = fEV;
            fEV = 1.0f;
        }
        ((tV) this).EO.setTag(2097610710, ((tV) this).MY.MY());
        ObjectAnimator duration = ObjectAnimator.ofFloat(((tV) this).EO, "scaleX", fEV, f2).setDuration((int) (((tV) this).MY.NV() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(((tV) this).EO, "scaleY", fRp, f).setDuration((int) (((tV) this).MY.NV() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(IlO(duration));
        arrayList.add(IlO(duration2));
        return arrayList;
    }

    public EV(View view, com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO) {
        super(view, ilO);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 != null && (viewGroup2 instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc)) {
                viewGroup2.setClipChildren(false);
                viewGroup2.setClipToPadding(false);
                ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
                if (viewGroup3 != null && (viewGroup3 instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc)) {
                    viewGroup3.setClipChildren(false);
                    viewGroup3.setClipToPadding(false);
                }
            }
        }
    }
}
