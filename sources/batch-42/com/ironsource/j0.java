package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class j0 {
    private final int a;
    private final List<h0> b = new CopyOnWriteArrayList();

    public j0(int i) {
        this.a = i;
    }

    private final boolean a() {
        return c() && this.b.size() >= this.a;
    }

    private final boolean b() {
        return this.a == 0;
    }

    private final boolean c() {
        return this.a != -1;
    }

    public final void a(h0 h0Var) {
        if (b()) {
            return;
        }
        if (a()) {
            jh.x.C(this.b);
        }
        if (h0Var == null) {
            h0Var = new h0(o1.a.f);
        }
        this.b.add(h0Var);
    }

    public final String d() {
        List<h0> list = this.b;
        ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((h0) it.next()).b().ordinal()));
        }
        return jh.b0.f0(arrayList, ",", null, null, 0, null, null, 62, null);
    }
}
