package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a3 implements J2 {
    public final void a(Config config) {
        List listH;
        AdConfig.ContextualDataConfig contextualData;
        wh.p.g(config, "config");
        synchronized (this) {
            c3 c3Var = c3.a;
            wh.p.f("c3", "<get-TAG>(...)");
            c3.e = (AdConfig) config;
            String str = c3.g;
            AdConfig adConfig = c3.e;
            if (adConfig == null || (contextualData = adConfig.getContextualData()) == null || (listH = contextualData.getSkipFields()) == null) {
                listH = jh.s.h();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(d3.j);
            arrayList.removeAll(listH);
            String strF0 = jh.b0.f0(arrayList, ",", null, null, 0, null, null, 62, null);
            c3.g = strF0;
            if (!wh.p.b(strF0, str)) {
                c3Var.e();
            }
            c3.a();
            ih.s sVar = ih.s.a;
        }
    }
}
