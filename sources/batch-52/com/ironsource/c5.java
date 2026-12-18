package com.ironsource;

import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c5 implements bp {
    private final u2 a;
    private final com.ironsource.mediationsdk.e b;
    private boolean c;

    public c5(u2 u2Var, com.ironsource.mediationsdk.e eVar) {
        wh.p.g(u2Var, "adTools");
        wh.p.g(eVar, "auctionHandler");
        this.a = u2Var;
        this.b = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(c5 c5Var, ImpressionDataListener impressionDataListener, ImpressionData impressionData) {
        wh.p.g(c5Var, "this$0");
        wh.p.g(impressionDataListener, "$listener");
        IronLog.CALLBACK.verbose(m1.a(c5Var.a, "onImpressionSuccess " + impressionDataListener.getClass().getSimpleName() + ": " + impressionData, null, 2, null));
        impressionDataListener.onImpressionSuccess(impressionData);
    }

    private final void a(tk tkVar, l5 l5Var, String str) {
        if (l5Var == null) {
            IronLog.INTERNAL.error(m1.a(this.a, "reportImpressionDataToPublisher - no auctionResponseItem or listener", null, 2, null));
            this.a.e().h().g("reportImpressionDataToPublisher - no auctionResponseItem or listener");
            return;
        }
        ImpressionData impressionDataA = l5Var.a(str);
        if (impressionDataA != null) {
            Iterator it = new HashSet(tkVar.a()).iterator();
            while (it.hasNext()) {
                this.a.e(new ex(this, (ImpressionDataListener) it.next(), impressionDataA));
            }
        }
    }

    @Override // com.ironsource.bp
    public void a(z zVar, String str, tk tkVar) {
        wh.p.g(zVar, "instance");
        wh.p.g(tkVar, "publisherDataHolder");
        this.b.a(zVar.h(), zVar.q(), zVar.l(), str);
        a(tkVar, zVar.h(), str);
    }

    @Override // com.ironsource.bp
    public void a(List<? extends z> list, z zVar) {
        wh.p.g(list, "waterfallInstances");
        wh.p.g(zVar, "winnerInstance");
        if (this.c) {
            return;
        }
        this.c = true;
        l5 l5VarH = zVar.h();
        this.b.a(l5VarH, zVar.q(), zVar.l());
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (z zVar2 : list) {
            arrayList.add(zVar2.o());
            concurrentHashMap.put(zVar2.o(), zVar2.h());
        }
        this.b.a(arrayList, concurrentHashMap, zVar.q(), zVar.l(), l5VarH);
    }
}
