package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class lEW extends tV {
    @SuppressLint({"ObjectAnimatorBinding"})
    public List<ObjectAnimator> IlO() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(((tV) this).EO, "rippleValue", 0.0f, 1.0f).setDuration((int) (((tV) this).MY.NV() * 1000.0d));
        ((ViewGroup) ((tV) this).EO.getParent()).setClipChildren(false);
        ((ViewGroup) ((tV) this).EO.getParent().getParent()).setClipChildren(false);
        ((ViewGroup) ((tV) this).EO.getParent().getParent().getParent()).setClipChildren(false);
        ((tV) this).EO.setTag(2097610712, ((tV) this).MY.lEW());
        ArrayList arrayList = new ArrayList();
        arrayList.add(IlO(duration));
        return arrayList;
    }

    public lEW(View view, com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO) {
        super(view, ilO);
    }
}
