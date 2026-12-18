package io.bidmachine.rendering.internal.groups;

import fi.b0;
import fi.y;
import ih.s;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import jh.t;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a implements b {
    private final List a;
    private final HashSet b;

    public a(List list) {
        p.g(list, "initial");
        this.a = list;
        this.b = new HashSet(list);
    }

    private final void b(String str) {
        if (this.b.contains(str)) {
            return;
        }
        this.b.add(str);
    }

    private final void c(String str) {
        if (y.O(str, "&", false, 2, null)) {
            String strSubstring = str.substring(1);
            p.f(strSubstring, "this as java.lang.String).substring(startIndex)");
            b(strSubstring);
        } else if (y.O(str, "!", false, 2, null)) {
            String strSubstring2 = str.substring(1);
            p.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
            e(strSubstring2);
        }
    }

    private final void e(String str) {
        if (p.b(str, "default")) {
            return;
        }
        this.b.remove(str);
    }

    @Override // io.bidmachine.rendering.internal.groups.b
    public boolean a(List list) {
        boolean z;
        p.g(list, "stateGroups");
        synchronized (this.b) {
            if (list.isEmpty()) {
                z = true;
            } else {
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (d((String) it.next())) {
                                z = true;
                            }
                        }
                    }
                }
                z = false;
            }
        }
        return z;
    }

    public boolean d(String str) {
        boolean z;
        p.g(str, "stateGroup");
        synchronized (this.b) {
            z = p.b(str, "default") || this.b.contains(str);
        }
        return z;
    }

    @Override // io.bidmachine.rendering.internal.groups.b
    public void a(String str) {
        p.g(str, "stateGroups");
        synchronized (this.b) {
            List listK0 = b0.K0(str, new String[]{" "}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList(t.r(listK0, 10));
            Iterator it = listK0.iterator();
            while (it.hasNext()) {
                arrayList.add(b0.e1((String) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!b0.k0((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                c((String) it2.next());
            }
            s sVar = s.a;
        }
    }
}
