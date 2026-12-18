package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class k3 {
    private final List a = Collections.synchronizedList(new ArrayList());

    public interface a {
        void a(q2 q2Var);
    }

    public void a(a aVar) {
        this.a.add(aVar);
    }

    public void a(q2 q2Var) {
        Iterator it = new ArrayList(this.a).iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(q2Var);
        }
    }

    public void b(a aVar) {
        this.a.remove(aVar);
    }
}
