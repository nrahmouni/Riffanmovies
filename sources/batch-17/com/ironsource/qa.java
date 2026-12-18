package com.ironsource;

import java.util.Map;
import kotlin.Pair;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface qa {

    public static final class a {
        private final Map<String, Object> a;

        public a(String str) {
            wh.p.g(str, "providerName");
            this.a = kotlin.collections.a.m(new Pair[]{ih.i.a("provider", str), ih.i.a("isDemandOnly", 1)});
        }

        public final Map<String, Object> a() {
            return kotlin.collections.a.z(this.a);
        }

        public final void a(String str, Object obj) {
            wh.p.g(str, "key");
            wh.p.g(obj, "value");
            this.a.put(str, obj);
        }
    }

    public static final class b implements qa {
        private final vf a;
        private final a b;

        public b(vf vfVar, a aVar) {
            wh.p.g(vfVar, "eventManager");
            wh.p.g(aVar, "eventBaseData");
            this.a = vfVar;
            this.b = aVar;
        }

        @Override // com.ironsource.qa
        public void a(int i, es esVar) {
            Map<String, Object> mapA = this.b.a();
            if (esVar != null) {
                mapA.put("ext1", esVar.toString());
            }
            this.a.a(new wb(i, new JSONObject(kotlin.collections.a.x(mapA))));
        }

        @Override // com.ironsource.qa
        public void a(int i, String str) {
            wh.p.g(str, "instanceId");
            Map<String, Object> mapA = this.b.a();
            mapA.put("spId", str);
            this.a.a(new wb(i, new JSONObject(kotlin.collections.a.x(mapA))));
        }
    }

    void a(int i, es esVar);

    void a(int i, String str);
}
