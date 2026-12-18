package com.ironsource;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class vs implements di, di.a {
    private final Map<String, Integer> a = new HashMap();
    private final Map<String, Integer> b = new HashMap();

    public void a(di.b bVar) {
        wh.p.g(bVar, "smash");
        synchronized (this) {
            String strC = bVar.c();
            if (this.a.containsKey(strC)) {
                Map<String, Integer> map = this.a;
                Integer num = map.get(strC);
                wh.p.d(num);
                map.put(strC, Integer.valueOf(num.intValue() + 1));
            }
            ih.s sVar = ih.s.a;
        }
    }

    public void a(List<? extends di.b> list) {
        wh.p.g(list, "smashes");
        for (di.b bVar : list) {
            this.a.put(bVar.c(), 0);
            this.b.put(bVar.c(), Integer.valueOf(bVar.b()));
        }
    }

    public boolean a() {
        for (String str : this.b.keySet()) {
            Integer num = this.a.get(str);
            wh.p.d(num);
            int iIntValue = num.intValue();
            Integer num2 = this.b.get(str);
            wh.p.d(num2);
            if (iIntValue < num2.intValue()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0029 */
    public boolean b(di.b bVar) {
        boolean z;
        wh.p.g(bVar, "smash");
        synchronized (this) {
            String strC = bVar.c();
            if (this.a.containsKey(strC)) {
                Integer num = this.a.get(strC);
                wh.p.d(num);
                if (num.intValue() >= bVar.b()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        return z;
    }
}
