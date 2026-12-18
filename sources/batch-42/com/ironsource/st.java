package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class st extends ga {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st(u1 u1Var, iw iwVar) {
        super(u1Var, iwVar);
        wh.p.g(u1Var, "adUnitData");
        wh.p.g(iwVar, "waterfallInstances");
    }

    private final int a(iw iwVar) {
        Integer num;
        List<z> listB = iwVar.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (((z) obj).v()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(b((z) it.next()));
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(b((z) it.next()));
                if (numValueOf.compareTo(numValueOf2) > 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return Integer.MAX_VALUE;
    }

    private final int b(z zVar) {
        return zVar.h().l();
    }

    @Override // com.ironsource.f0
    public boolean a(z zVar, iw iwVar) {
        wh.p.g(zVar, l5.p);
        wh.p.g(iwVar, "waterfallInstances");
        return a(iwVar) < b(zVar);
    }
}
