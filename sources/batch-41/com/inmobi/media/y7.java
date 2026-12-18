package com.inmobi.media;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class y7 implements ud {
    public final /* synthetic */ z7 a;

    public y7(z7 z7Var) {
        this.a = z7Var;
    }

    public final void a(ArrayList arrayList, ArrayList arrayList2) {
        wh.p.g(arrayList, "visibleViews");
        wh.p.g(arrayList2, "invisibleViews");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            rd rdVar = (rd) this.a.f.get(view);
            if (rdVar != null) {
                rdVar.a(view, true);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            View view2 = (View) it2.next();
            rd rdVar2 = (rd) this.a.f.get(view2);
            if (rdVar2 != null) {
                rdVar2.a(view2, false);
            }
        }
    }
}
