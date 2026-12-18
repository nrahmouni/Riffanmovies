package com.ironsource;

import com.inmobi.media.C0023h;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface s3 {
    public static final b a = b.a;

    public interface a extends s3 {

        /* JADX INFO: renamed from: com.ironsource.s3$a$a, reason: collision with other inner class name */
        public static final class C0012a implements a {
            private final String b;
            private final String c;
            private final ih.e d;
            private final String e;
            private final String f;
            private final C0013a g;
            private final int h;
            private final int i;

            /* JADX INFO: renamed from: com.ironsource.s3$a$a$a, reason: collision with other inner class name */
            public static final class C0013a {
                private final int a;
                private final int b;

                public C0013a(int i, int i2) {
                    this.a = i;
                    this.b = i2;
                }

                public static /* synthetic */ C0013a a(C0013a c0013a, int i, int i2, int i3, Object obj) {
                    if ((i3 & 1) != 0) {
                        i = c0013a.a;
                    }
                    if ((i3 & 2) != 0) {
                        i2 = c0013a.b;
                    }
                    return c0013a.a(i, i2);
                }

                public final int a() {
                    return this.a;
                }

                public final C0013a a(int i, int i2) {
                    return new C0013a(i, i2);
                }

                public final int b() {
                    return this.b;
                }

                public final int c() {
                    return this.a;
                }

                public final int d() {
                    return this.b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0013a)) {
                        return false;
                    }
                    C0013a c0013a = (C0013a) obj;
                    return this.a == c0013a.a && this.b == c0013a.b;
                }

                public int hashCode() {
                    return (Integer.hashCode(this.a) * 31) + Integer.hashCode(this.b);
                }

                public String toString() {
                    return "Coordinates(x=" + this.a + ", y=" + this.b + ')';
                }
            }

            public C0012a(String str, String str2, ih.e eVar, String str3, String str4, C0013a c0013a, int i, int i2) {
                wh.p.g(str, "successCallback");
                wh.p.g(str2, "failCallback");
                wh.p.g(eVar, a9.h.m);
                wh.p.g(str3, "demandSourceName");
                wh.p.g(str4, a9.h.H);
                wh.p.g(c0013a, "coordinates");
                this.b = str;
                this.c = str2;
                this.d = eVar;
                this.e = str3;
                this.f = str4;
                this.g = c0013a;
                this.h = i;
                this.i = i2;
            }

            public final C0012a a(String str, String str2, ih.e eVar, String str3, String str4, C0013a c0013a, int i, int i2) {
                wh.p.g(str, "successCallback");
                wh.p.g(str2, "failCallback");
                wh.p.g(eVar, a9.h.m);
                wh.p.g(str3, "demandSourceName");
                wh.p.g(str4, a9.h.H);
                wh.p.g(c0013a, "coordinates");
                return new C0012a(str, str2, eVar, str3, str4, c0013a, i, i2);
            }

            @Override // com.ironsource.s3
            public String a() {
                return this.c;
            }

            @Override // com.ironsource.s3
            public ih.e b() {
                return this.d;
            }

            @Override // com.ironsource.s3
            public String c() {
                return this.b;
            }

            @Override // com.ironsource.s3
            public String d() {
                return this.e;
            }

            public final String e() {
                return this.b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0012a)) {
                    return false;
                }
                C0012a c0012a = (C0012a) obj;
                return wh.p.b(this.b, c0012a.b) && wh.p.b(this.c, c0012a.c) && this.d == c0012a.d && wh.p.b(this.e, c0012a.e) && wh.p.b(this.f, c0012a.f) && wh.p.b(this.g, c0012a.g) && this.h == c0012a.h && this.i == c0012a.i;
            }

            public final String f() {
                return this.c;
            }

            public final ih.e g() {
                return this.d;
            }

            @Override // com.ironsource.s3.a
            public String getUrl() {
                return this.f;
            }

            public final String h() {
                return this.e;
            }

            public int hashCode() {
                return (((((((((((((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + Integer.hashCode(this.h)) * 31) + Integer.hashCode(this.i);
            }

            public final String i() {
                return this.f;
            }

            public final C0013a j() {
                return this.g;
            }

            public final int k() {
                return this.h;
            }

            public final int l() {
                return this.i;
            }

            public final int m() {
                return this.h;
            }

            public final C0013a n() {
                return this.g;
            }

            public final int o() {
                return this.i;
            }

            public String toString() {
                return "Click(successCallback=" + this.b + ", failCallback=" + this.c + ", productType=" + this.d + ", demandSourceName=" + this.e + ", url=" + this.f + ", coordinates=" + this.g + ", action=" + this.h + ", metaState=" + this.i + ')';
            }
        }

        public static final class b implements a {
            private final String b;
            private final String c;
            private final ih.e d;
            private final String e;
            private final String f;

            public b(String str, String str2, ih.e eVar, String str3, String str4) {
                wh.p.g(str, "successCallback");
                wh.p.g(str2, "failCallback");
                wh.p.g(eVar, a9.h.m);
                wh.p.g(str3, "demandSourceName");
                wh.p.g(str4, a9.h.H);
                this.b = str;
                this.c = str2;
                this.d = eVar;
                this.e = str3;
                this.f = str4;
            }

            public static /* synthetic */ b a(b bVar, String str, String str2, ih.e eVar, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = bVar.b;
                }
                if ((i & 2) != 0) {
                    str2 = bVar.c;
                }
                String str5 = str2;
                if ((i & 4) != 0) {
                    eVar = bVar.d;
                }
                ih.e eVar2 = eVar;
                if ((i & 8) != 0) {
                    str3 = bVar.e;
                }
                String str6 = str3;
                if ((i & 16) != 0) {
                    str4 = bVar.f;
                }
                return bVar.a(str, str5, eVar2, str6, str4);
            }

            public final b a(String str, String str2, ih.e eVar, String str3, String str4) {
                wh.p.g(str, "successCallback");
                wh.p.g(str2, "failCallback");
                wh.p.g(eVar, a9.h.m);
                wh.p.g(str3, "demandSourceName");
                wh.p.g(str4, a9.h.H);
                return new b(str, str2, eVar, str3, str4);
            }

            @Override // com.ironsource.s3
            public String a() {
                return this.c;
            }

            @Override // com.ironsource.s3
            public ih.e b() {
                return this.d;
            }

            @Override // com.ironsource.s3
            public String c() {
                return this.b;
            }

            @Override // com.ironsource.s3
            public String d() {
                return this.e;
            }

            public final String e() {
                return this.b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return wh.p.b(this.b, bVar.b) && wh.p.b(this.c, bVar.c) && this.d == bVar.d && wh.p.b(this.e, bVar.e) && wh.p.b(this.f, bVar.f);
            }

            public final String f() {
                return this.c;
            }

            public final ih.e g() {
                return this.d;
            }

            @Override // com.ironsource.s3.a
            public String getUrl() {
                return this.f;
            }

            public final String h() {
                return this.e;
            }

            public int hashCode() {
                return (((((((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
            }

            public final String i() {
                return this.f;
            }

            public String toString() {
                return "Impression(successCallback=" + this.b + ", failCallback=" + this.c + ", productType=" + this.d + ", demandSourceName=" + this.e + ", url=" + this.f + ')';
            }
        }

        String getUrl();
    }

    public static final class b {
        public static final /* synthetic */ b a = new b();

        private b() {
        }

        private final a a(JSONObject jSONObject) throws JSONException {
            String string = jSONObject.getString(a9.f.d);
            String string2 = jSONObject.getString(a9.f.e);
            String string3 = jSONObject.getString("demandSourceName");
            String string4 = jSONObject.getString(a9.h.m);
            wh.p.f(string4, "json.getString(ParametersKeys.PRODUCT_TYPE)");
            ih.e eVarValueOf = ih.e.valueOf(string4);
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            String string5 = jSONObject2.getString(a9.h.H);
            String strOptString = jSONObject2.optString("type");
            if (wh.p.b(strOptString, C0023h.CLICK_BEACON)) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("coordinates");
                int i = jSONObject3.getInt("screenX");
                int i2 = jSONObject3.getInt("screenY");
                int iOptInt = jSONObject2.optInt(a9.h.h, 0);
                int iOptInt2 = jSONObject2.optInt("metaState", 0);
                wh.p.f(string, "successCallback");
                wh.p.f(string2, "failCallback");
                wh.p.f(string3, "demandSourceName");
                wh.p.f(string5, a9.h.H);
                return new a.C0012a(string, string2, eVarValueOf, string3, string5, new a.C0012a.C0013a(i, i2), iOptInt, iOptInt2);
            }
            if (!wh.p.b(strOptString, C0023h.IMPRESSION_BEACON)) {
                throw new IllegalArgumentException("JSON does not contain valid type: " + jSONObject2.optString("type"));
            }
            wh.p.f(string, "successCallback");
            wh.p.f(string2, "failCallback");
            wh.p.f(string3, "demandSourceName");
            wh.p.f(string5, a9.h.H);
            return new a.b(string, string2, eVarValueOf, string3, string5);
        }

        public final s3 a(String str) {
            wh.p.g(str, "jsonString");
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(str);
            String strOptString = jSONObjectJsonObjectInit.optString("type", a9.h.E);
            if (wh.p.b(strOptString, "attribution")) {
                return a(jSONObjectJsonObjectInit);
            }
            throw new IllegalArgumentException("unsupported message type: " + strOptString);
        }
    }

    static s3 a(String str) {
        return a.a(str);
    }

    String a();

    ih.e b();

    String c();

    String d();
}
