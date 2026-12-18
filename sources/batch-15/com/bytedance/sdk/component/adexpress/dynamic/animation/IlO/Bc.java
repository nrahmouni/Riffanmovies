package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class Bc extends tV {
    @SuppressLint({"ObjectAnimatorBinding"})
    public List<ObjectAnimator> IlO() {
        ((tV) this).EO.setTag(2097610709, Integer.valueOf(((tV) this).MY.EO()));
        ObjectAnimator duration = ObjectAnimator.ofFloat(((tV) this).EO, "marqueeValue", 0.0f, 1.0f).setDuration((int) (((tV) this).MY.NV() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(IlO(duration));
        return arrayList;
    }

    public Bc(View view, com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO) {
        super(view, ilO);
    }
}
