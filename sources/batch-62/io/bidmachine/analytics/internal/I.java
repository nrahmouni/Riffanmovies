package io.bidmachine.analytics.internal;

import hi.e1;
import io.bidmachine.analytics.ReaderConfig;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class I {
    private final J a;
    private final G.a b;
    private Map<String, G> c;

    public static final class a implements G.a {
        private final J a;

        public G a() {
            return new G(this.a, new K(), hi.j0.a(e1.c(Executors.newSingleThreadExecutor())));
        }

        public a(J j) {
            this.a = j;
        }
    }

    public I(J j, G.a aVar) {
        this.a = j;
        this.b = aVar;
    }

    public final void a(i.a aVar) {
        List listC = aVar.c();
        ArrayList arrayList = new ArrayList(jh.t.r(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((ReaderConfig.Rule) it.next()).getPath());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ci.i.b(jh.k0.e(jh.t.r(arrayList, 10)), 16));
        for (Object obj : arrayList) {
            linkedHashMap.put(obj, this.b.a());
        }
        this.c = kotlin.collections.a.z(linkedHashMap);
    }

    public /* synthetic */ I(J j, G.a aVar, int i2, wh.i iVar) {
        this(j, (i2 & 2) != 0 ? new a(j) : aVar);
    }

    public final String a(ReaderConfig.Rule rule) throws FileNotFoundException {
        String strB = this.a.b(rule.getPath());
        if (strB != null) {
            return strB;
        }
        throw new FileNotFoundException();
    }

    public final void b() {
        Map<String, G> map = this.c;
        if (map != null) {
            for (Map.Entry<String, G> entry : map.entrySet()) {
                entry.getValue().a(entry.getKey());
            }
        }
    }

    public final void a() {
        Map<String, G> map = this.c;
        if (map != null) {
            Iterator<Map.Entry<String, G>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().a();
            }
        }
    }
}
