package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class rp extends tV {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.IlO.tV
    @SuppressLint({"ObjectAnimatorBinding"})
    public List<ObjectAnimator> IlO() {
        int i;
        int i2;
        this.EO.setTag(2097610711, Integer.valueOf(this.MY.tV()));
        View view = this.EO;
        if (view == null || !com.bytedance.sdk.component.adexpress.tV.MY.IlO(view.getContext())) {
            i = 1;
            i2 = 0;
        } else {
            i2 = 1;
            i = 0;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.EO, "shineValue", i2, i).setDuration((int) (this.MY.NV() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(IlO(duration));
        return arrayList;
    }

    public rp(View view, com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO) {
        super(view, ilO);
    }
}
