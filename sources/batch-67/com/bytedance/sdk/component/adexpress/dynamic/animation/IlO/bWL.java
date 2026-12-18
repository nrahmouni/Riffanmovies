package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.animation.ObjectAnimator;
import android.view.View;
import androidx.constraintlayout.motion.widget.Key;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class bWL extends tV {
    public List<ObjectAnimator> IlO() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(((tV) this).EO, Key.ROTATION, 0.0f, ((tV) this).MY.Cc(), 0.0f, ((tV) this).MY.Cc(), 0.0f).setDuration((int) (((tV) this).MY.NV() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(IlO(duration));
        return arrayList;
    }

    public bWL(View view, com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO) {
        super(view, ilO);
    }
}
