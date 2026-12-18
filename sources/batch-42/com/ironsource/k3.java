package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.unity3d.ironsourceads.AdSize;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class k3 {
    public static final k3 a = new k3();

    public static final class a implements l3 {
        private final IronSource.AD_UNIT a;

        public a(IronSource.AD_UNIT ad_unit) {
            wh.p.g(ad_unit, "value");
            this.a = ad_unit;
        }

        public static /* synthetic */ a a(a aVar, IronSource.AD_UNIT ad_unit, int i, Object obj) {
            if ((i & 1) != 0) {
                ad_unit = aVar.a;
            }
            return aVar.a(ad_unit);
        }

        private final IronSource.AD_UNIT a() {
            return this.a;
        }

        public final a a(IronSource.AD_UNIT ad_unit) {
            wh.p.g(ad_unit, "value");
            return new a(ad_unit);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put(com.ironsource.mediationsdk.d.w, Integer.valueOf(au.b(this.a)));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.a == ((a) obj).a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "AdFormatEntity(value=" + this.a + ')';
        }
    }

    public static final class b implements l3 {
        private final String a;

        public b(String str) {
            wh.p.g(str, "value");
            this.a = str;
        }

        public static /* synthetic */ b a(b bVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.a;
            }
            return bVar.a(str);
        }

        private final String a() {
            return this.a;
        }

        public final b a(String str) {
            wh.p.g(str, "value");
            return new b(str);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("ironsourceAdObjectId", this.a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && wh.p.b(this.a, ((b) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "AdIdentifier(value=" + this.a + ')';
        }
    }

    public static final class c implements l3 {
        private final AdSize a;

        public c(AdSize adSize) {
            wh.p.g(adSize, sh.f);
            this.a = adSize;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x004d */
        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            int i;
            wh.p.g(map, "bundle");
            String sizeDescription = this.a.getSizeDescription();
            int iHashCode = sizeDescription.hashCode();
            if (iHashCode != -96588539) {
                if (iHashCode != 72205083) {
                    if (iHashCode != 446888797) {
                        if (iHashCode == 1951953708 && sizeDescription.equals("BANNER")) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                    } else if (sizeDescription.equals("LEADERBOARD")) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                } else if (sizeDescription.equals("LARGE")) {
                    i = 2;
                } else {
                    i = 0;
                }
            } else if (sizeDescription.equals("MEDIUM_RECTANGLE")) {
                i = 3;
            } else {
                i = 0;
            }
            map.put("bannerAdSize", Integer.valueOf(i));
        }
    }

    public static final class d implements l3 {
        private final String a;

        public d(String str) {
            wh.p.g(str, com.ironsource.mediationsdk.d.c);
            this.a = str;
        }

        public static /* synthetic */ d a(d dVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dVar.a;
            }
            return dVar.a(str);
        }

        private final String a() {
            return this.a;
        }

        public final d a(String str) {
            wh.p.g(str, com.ironsource.mediationsdk.d.c);
            return new d(str);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put(com.ironsource.mediationsdk.d.c, this.a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && wh.p.b(this.a, ((d) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "AuctionId(auctionId=" + this.a + ')';
        }
    }

    public static final class e implements l3 {
        private final int a;

        public e(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public static /* synthetic */ e a(e eVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = eVar.a;
            }
            return eVar.a(i);
        }

        public final e a(int i) {
            return new e(i);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("isDemandOnly", Integer.valueOf(this.a));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && this.a == ((e) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        public String toString() {
            return "DemandOnly(value=" + this.a + ')';
        }
    }

    public static final class f implements l3 {
        private final long a;

        public f(long j) {
            this.a = j;
        }

        private final long a() {
            return this.a;
        }

        public static /* synthetic */ f a(f fVar, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = fVar.a;
            }
            return fVar.a(j);
        }

        public final f a(long j) {
            return new f(j);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("duration", Long.valueOf(this.a));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && this.a == ((f) obj).a;
        }

        public int hashCode() {
            return Long.hashCode(this.a);
        }

        public String toString() {
            return "Duration(duration=" + this.a + ')';
        }
    }

    public static final class g implements l3 {
        private final String a;

        public g(String str) {
            wh.p.g(str, "dynamicSourceId");
            this.a = str;
        }

        public static /* synthetic */ g a(g gVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = gVar.a;
            }
            return gVar.a(str);
        }

        private final String a() {
            return this.a;
        }

        public final g a(String str) {
            wh.p.g(str, "dynamicSourceId");
            return new g(str);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put(p0.a, this.a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && wh.p.b(this.a, ((g) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "DynamicDemandSourceId(dynamicSourceId=" + this.a + ')';
        }
    }

    public static final class h implements l3 {
        private final String a;

        public h(String str) {
            wh.p.g(str, "sourceId");
            this.a = str;
        }

        public static /* synthetic */ h a(h hVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = hVar.a;
            }
            return hVar.a(str);
        }

        private final String a() {
            return this.a;
        }

        public final h a(String str) {
            wh.p.g(str, "sourceId");
            return new h(str);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put(p0.a, this.a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && wh.p.b(this.a, ((h) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "DynamicSourceId(sourceId=" + this.a + ')';
        }
    }

    public static final class i implements l3 {
        public static final i a = new i();

        private i() {
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
        }
    }

    public static final class j implements l3 {
        private final int a;

        public j(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public static /* synthetic */ j a(j jVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = jVar.a;
            }
            return jVar.a(i);
        }

        public final j a(int i) {
            return new j(i);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("errorCode", Integer.valueOf(this.a));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof j) && this.a == ((j) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        public String toString() {
            return "ErrorCode(code=" + this.a + ')';
        }
    }

    public static final class k implements l3 {
        private final String a;

        public k(String str) {
            this.a = str;
        }

        public static /* synthetic */ k a(k kVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = kVar.a;
            }
            return kVar.a(str);
        }

        private final String a() {
            return this.a;
        }

        public final k a(String str) {
            return new k(str);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            String str = this.a;
            if (str == null || str.length() == 0) {
                return;
            }
            map.put(com.ironsource.sdk.controller.f.b.f, this.a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof k) && wh.p.b(this.a, ((k) obj).a);
        }

        public int hashCode() {
            String str = this.a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "ErrorReason(reason=" + this.a + ')';
        }
    }

    public static final class l implements l3 {
        private final String a;

        public l(String str) {
            wh.p.g(str, "value");
            this.a = str;
        }

        public static /* synthetic */ l a(l lVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = lVar.a;
            }
            return lVar.a(str);
        }

        private final String a() {
            return this.a;
        }

        public final l a(String str) {
            wh.p.g(str, "value");
            return new l(str);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("ext1", this.a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && wh.p.b(this.a, ((l) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Ext1(value=" + this.a + ')';
        }
    }

    public static final class m implements l3 {
        private final JSONObject a;

        public m(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        public static /* synthetic */ m a(m mVar, JSONObject jSONObject, int i, Object obj) {
            if ((i & 1) != 0) {
                jSONObject = mVar.a;
            }
            return mVar.a(jSONObject);
        }

        private final JSONObject a() {
            return this.a;
        }

        public final m a(JSONObject jSONObject) {
            return new m(jSONObject);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            JSONObject jSONObject = this.a;
            if (jSONObject == null) {
                return;
            }
            map.put(com.ironsource.mediationsdk.d.i, jSONObject);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof m) && wh.p.b(this.a, ((m) obj).a);
        }

        public int hashCode() {
            JSONObject jSONObject = this.a;
            if (jSONObject == null) {
                return 0;
            }
            return jSONObject.hashCode();
        }

        public String toString() {
            return "GenericParams(genericParams=" + this.a + ')';
        }
    }

    public static final class n implements l3 {
        private final int a;

        public n(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public static /* synthetic */ n a(n nVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = nVar.a;
            }
            return nVar.a(i);
        }

        public final n a(int i) {
            return new n(i);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("instanceType", Integer.valueOf(this.a));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof n) && this.a == ((n) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        public String toString() {
            return "InstanceType(instanceType=" + this.a + ')';
        }
    }

    public static final class o implements l3 {
        private final int a;

        public o(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public static /* synthetic */ o a(o oVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = oVar.a;
            }
            return oVar.a(i);
        }

        public final o a(int i) {
            return new o(i);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("isMultipleAdObjects", Integer.valueOf(this.a));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof o) && this.a == ((o) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        public String toString() {
            return "MultipleAdObjects(value=" + this.a + ')';
        }
    }

    public static final class p implements l3 {
        private final int a;

        public p(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public static /* synthetic */ p a(p pVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = pVar.a;
            }
            return pVar.a(i);
        }

        public final p a(int i) {
            return new p(i);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("isOneFlow", Integer.valueOf(this.a));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof p) && this.a == ((p) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        public String toString() {
            return "OneFlow(value=" + this.a + ')';
        }
    }

    public static final class q implements l3 {
        private final String a;

        public q(String str) {
            wh.p.g(str, "value");
            this.a = str;
        }

        public static /* synthetic */ q a(q qVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = qVar.a;
            }
            return qVar.a(str);
        }

        private final String a() {
            return this.a;
        }

        public final q a(String str) {
            wh.p.g(str, "value");
            return new q(str);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("placement", this.a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof q) && wh.p.b(this.a, ((q) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Placement(value=" + this.a + ')';
        }
    }

    public static final class r implements l3 {
        private final int a;

        public r(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public static /* synthetic */ r a(r rVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = rVar.a;
            }
            return rVar.a(i);
        }

        public final r a(int i) {
            return new r(i);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("programmatic", Integer.valueOf(this.a));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof r) && this.a == ((r) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        public String toString() {
            return "Programmatic(programmatic=" + this.a + ')';
        }
    }

    public static final class s implements l3 {
        private final String a;

        public s(String str) {
            wh.p.g(str, "sourceName");
            this.a = str;
        }

        public static /* synthetic */ s a(s sVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = sVar.a;
            }
            return sVar.a(str);
        }

        private final String a() {
            return this.a;
        }

        public final s a(String str) {
            wh.p.g(str, "sourceName");
            return new s(str);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("provider", this.a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof s) && wh.p.b(this.a, ((s) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Provider(sourceName=" + this.a + ')';
        }
    }

    public static final class t implements l3 {
        private final int a;

        public t(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public static /* synthetic */ t a(t tVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = tVar.a;
            }
            return tVar.a(i);
        }

        public final t a(int i) {
            return new t(i);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("rewardAmount", Integer.valueOf(this.a));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof t) && this.a == ((t) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        public String toString() {
            return "RewardAmount(value=" + this.a + ')';
        }
    }

    public static final class u implements l3 {
        private final String a;

        public u(String str) {
            wh.p.g(str, "value");
            this.a = str;
        }

        public static /* synthetic */ u a(u uVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = uVar.a;
            }
            return uVar.a(str);
        }

        private final String a() {
            return this.a;
        }

        public final u a(String str) {
            wh.p.g(str, "value");
            return new u(str);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("rewardName", this.a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof u) && wh.p.b(this.a, ((u) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "RewardName(value=" + this.a + ')';
        }
    }

    public static final class v implements l3 {
        private final String a;

        public v(String str) {
            wh.p.g(str, "version");
            this.a = str;
        }

        public static /* synthetic */ v a(v vVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = vVar.a;
            }
            return vVar.a(str);
        }

        private final String a() {
            return this.a;
        }

        public final v a(String str) {
            wh.p.g(str, "version");
            return new v(str);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("providerSDKVersion", this.a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof v) && wh.p.b(this.a, ((v) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "SdkVersion(version=" + this.a + ')';
        }
    }

    public static final class w implements l3 {
        private final int a;

        public w(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public static /* synthetic */ w a(w wVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = wVar.a;
            }
            return wVar.a(i);
        }

        public final w a(int i) {
            return new w(i);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("sessionDepth", Integer.valueOf(this.a));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof w) && this.a == ((w) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        public String toString() {
            return "SessionDepth(sessionDepth=" + this.a + ')';
        }
    }

    public static final class x implements l3 {
        private final String a;

        public x(String str) {
            wh.p.g(str, "subProviderId");
            this.a = str;
        }

        public static /* synthetic */ x a(x xVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = xVar.a;
            }
            return xVar.a(str);
        }

        private final String a() {
            return this.a;
        }

        public final x a(String str) {
            wh.p.g(str, "subProviderId");
            return new x(str);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put(eo.b, this.a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof x) && wh.p.b(this.a, ((x) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "SubProviderId(subProviderId=" + this.a + ')';
        }
    }

    public static final class y implements l3 {
        private final String a;

        public y(String str) {
            wh.p.g(str, "value");
            this.a = str;
        }

        public static /* synthetic */ y a(y yVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = yVar.a;
            }
            return yVar.a(str);
        }

        private final String a() {
            return this.a;
        }

        public final y a(String str) {
            wh.p.g(str, "value");
            return new y(str);
        }

        @Override // com.ironsource.l3
        public void a(Map<String, Object> map) {
            wh.p.g(map, "bundle");
            map.put("transId", this.a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof y) && wh.p.b(this.a, ((y) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "TransId(value=" + this.a + ')';
        }
    }

    private k3() {
    }
}
