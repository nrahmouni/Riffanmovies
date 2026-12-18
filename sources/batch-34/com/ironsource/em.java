package com.ironsource;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class em {
    public static final a c = new a(null);
    public static final String d = "revenue";
    public static final String e = "precision";
    private final double a;
    private final String b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final em a(JSONObject jSONObject) {
            wh.p.g(jSONObject, "json");
            try {
                double d = jSONObject.getDouble(em.d);
                String string = jSONObject.getString(em.e);
                wh.p.f(string, em.e);
                return new em(d, string);
            } catch (Exception e) {
                n9.d().a(e);
                au.a(e);
                return null;
            }
        }
    }

    public em(double d2, String str) {
        wh.p.g(str, e);
        this.a = d2;
        this.b = str;
    }

    public static /* synthetic */ em a(em emVar, double d2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            d2 = emVar.a;
        }
        if ((i & 2) != 0) {
            str = emVar.b;
        }
        return emVar.a(d2, str);
    }

    public static final em a(JSONObject jSONObject) {
        return c.a(jSONObject);
    }

    public final double a() {
        return this.a;
    }

    public final em a(double d2, String str) {
        wh.p.g(str, e);
        return new em(d2, str);
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.b;
    }

    public final double d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof em)) {
            return false;
        }
        em emVar = (em) obj;
        return Double.compare(this.a, emVar.a) == 0 && wh.p.b(this.b, emVar.b);
    }

    public int hashCode() {
        return (Double.hashCode(this.a) * 31) + this.b.hashCode();
    }

    public String toString() {
        return "LoadArmData(revenue=" + this.a + ", precision=" + this.b + ')';
    }
}
