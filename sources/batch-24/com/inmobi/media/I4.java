package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class I4 implements ud {
    public final /* synthetic */ M4 a;

    public I4(M4 m4) {
        this.a = m4;
    }

    public final void a(ArrayList arrayList, ArrayList arrayList2) {
        wh.p.g(arrayList, "visibleViews");
        wh.p.g(arrayList2, "invisibleViews");
        wh.p.f(this.a.d, "access$getTAG$p(...)");
        Objects.toString(arrayList);
        Objects.toString(arrayList2);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            K4 k4 = (K4) this.a.a.get(view);
            if (k4 == null) {
                this.a.a(view);
            } else {
                K4 k6 = (K4) this.a.b.get(view);
                if (!wh.p.b(k4.a, k6 != null ? k6.a : null)) {
                    k4.d = SystemClock.uptimeMillis();
                    this.a.b.put(view, k4);
                }
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            this.a.b.remove((View) it2.next());
        }
        M4 m4 = this.a;
        if (m4.e.hasMessages(0)) {
            return;
        }
        m4.e.postDelayed(m4.f, m4.g);
    }
}
