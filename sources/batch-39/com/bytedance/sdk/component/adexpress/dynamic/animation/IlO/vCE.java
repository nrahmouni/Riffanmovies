package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class vCE extends tV {
    public List<ObjectAnimator> IlO() {
        float f = ((tV) this).EO.getLayoutParams().width;
        ((tV) this).EO.setTranslationX(f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(((tV) this).EO, "translationX", f, 0.0f).setDuration((int) (((tV) this).MY.NV() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(((tV) this).EO, "alpha", 0.0f, 1.0f).setDuration((int) (((tV) this).MY.NV() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(IlO(duration));
        arrayList.add(IlO(duration2));
        return arrayList;
    }

    public vCE(View view, com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO) {
        super(view, ilO);
    }
}
