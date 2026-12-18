package io.bidmachine.rendering.internal.groups;

import io.bidmachine.rendering.internal.event.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jh.t;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements e {
    private final b a;

    public c(b bVar) {
        p.g(bVar, "stateGroupController");
        this.a = bVar;
    }

    public boolean a(List list) {
        p.g(list, "params");
        if (list.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList(t.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        return !this.a.a(arrayList);
    }
}
