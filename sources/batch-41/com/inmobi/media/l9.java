package com.inmobi.media;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class l9 {
    public final String a;
    public final String b;
    public final Kc c;
    public boolean d;
    public final f5 e;
    public final String f;
    public final boolean g;
    public final String h;
    public final HashMap i;
    public final HashMap j;
    public final HashMap k;
    public JSONObject l;
    public String m;
    public m9 n;
    public boolean o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public lb w;
    public boolean x;

    public l9(String str, String str2, Kc kc, boolean z, f5 f5Var, String str3, boolean z2) {
        wh.p.g(str, "requestType");
        wh.p.g(str3, "requestContentType");
        this.a = str;
        this.b = str2;
        this.c = kc;
        this.d = z;
        this.e = f5Var;
        this.f = str3;
        this.g = z2;
        this.h = l9.class.getSimpleName();
        this.i = new HashMap();
        this.m = Kb.b();
        this.p = 60000;
        this.q = 60000;
        this.r = true;
        this.t = true;
        this.u = true;
        this.v = true;
        this.x = true;
        if (wh.p.b("GET", str)) {
            this.j = new HashMap();
        } else if (wh.p.b("POST", str)) {
            this.k = new HashMap();
            this.l = new JSONObject();
        }
    }

    public final void a(vh.l lVar) {
        wh.p.g(lVar, "onResponse");
        f5 f5Var = this.e;
        if (f5Var != null) {
            String str = this.h;
            StringBuilder sbA = j6.a(str, "TAG", "executeAsync: ");
            sbA.append(this.b);
            ((g5) f5Var).a(str, sbA.toString());
        }
        e();
        if (!this.d) {
            f5 f5Var2 = this.e;
            if (f5Var2 != null) {
                String str2 = this.h;
                wh.p.f(str2, "TAG");
                ((g5) f5Var2).c(str2, "Dropping REQUEST FOR GDPR");
            }
            m9 m9Var = new m9();
            m9Var.c = new i9(c4.j, "Network Request dropped as current request is not GDPR compliant.");
            lVar.invoke(m9Var);
            return;
        }
        mb mbVarA = a();
        k9 k9Var = new k9(this, lVar);
        wh.p.g(k9Var, "responseListener");
        mbVarA.l = k9Var;
        Set set = ob.a;
        wh.p.g(mbVarA, "request");
        wh.p.g(mbVarA, "request");
        ob.a.add(mbVarA);
        ob.a(mbVarA, 0L);
    }

    public final m9 b() {
        qb qbVarA;
        i9 i9Var;
        f5 f5Var = this.e;
        if (f5Var != null) {
            String str = this.h;
            StringBuilder sbA = j6.a(str, "TAG", "Executing network request to URL: ");
            sbA.append(this.b);
            ((g5) f5Var).c(str, sbA.toString());
        }
        e();
        if (!this.d) {
            f5 f5Var2 = this.e;
            if (f5Var2 != null) {
                String str2 = this.h;
                wh.p.f(str2, "TAG");
                ((g5) f5Var2).c(str2, "Dropping REQUEST FOR GDPR");
            }
            m9 m9Var = new m9();
            m9Var.c = new i9(c4.j, "Network Request dropped as current request is not GDPR compliant.");
            return m9Var;
        }
        if (this.n != null) {
            f5 f5Var3 = this.e;
            if (f5Var3 != null) {
                String str3 = this.h;
                StringBuilder sbA2 = j6.a(str3, "TAG", "response has been failed before execute - ");
                m9 m9Var2 = this.n;
                sbA2.append(m9Var2 != null ? m9Var2.c : null);
                ((g5) f5Var3).c(str3, sbA2.toString());
            }
            m9 m9Var3 = this.n;
            wh.p.d(m9Var3);
            return m9Var3;
        }
        mb mbVarA = a();
        f5 f5Var4 = this.e;
        if (f5Var4 != null) {
            String str4 = this.h;
            StringBuilder sbA3 = j6.a(str4, "TAG", "Making network request to: ");
            sbA3.append(mbVarA.a);
            ((g5) f5Var4).c(str4, sbA3.toString());
        }
        wh.p.g(mbVarA, "request");
        do {
            qbVarA = h9.a(mbVarA, (vh.p) null);
            i9Var = qbVarA.a;
        } while ((i9Var != null ? i9Var.a : null) == c4.m);
        wh.p.g(qbVarA, "<this>");
        m9 m9Var4 = new m9();
        byte[] bArr = qbVarA.c;
        if (bArr != null) {
            wh.p.g(bArr, "value");
            if (bArr.length == 0) {
                m9Var4.b = new byte[0];
            } else {
                byte[] bArr2 = new byte[bArr.length];
                m9Var4.b = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            }
        }
        m9Var4.e = qbVarA.b;
        m9Var4.d = qbVarA.e;
        m9Var4.c = qbVarA.a;
        wh.p.g(m9Var4, "response");
        wh.p.g(this, "request");
        return m9Var4;
    }

    public final String c() {
        String str = this.f;
        if (wh.p.b(str, "application/json")) {
            return String.valueOf(this.l);
        }
        if (!wh.p.b(str, "application/x-www-form-urlencoded")) {
            return "";
        }
        boolean z = p9.a;
        p9.a(this.k);
        return p9.a("&", (Map) this.k);
    }

    public final String d() {
        String strConcat = this.b;
        HashMap map = this.j;
        if (map != null) {
            p9.a(map);
            String strA = p9.a("&", (Map) this.j);
            f5 f5Var = this.e;
            if (f5Var != null) {
                String str = this.h;
                ((g5) f5Var).c(str, k6.a(str, "TAG", "Get params: ", strA));
            }
            int length = strA.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = wh.p.i(strA.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            if (strA.subSequence(i, length + 1).toString().length() > 0) {
                if (strConcat != null && !fi.b0.U(strConcat, "?", false, 2, null)) {
                    strConcat = strConcat.concat("?");
                }
                if (strConcat != null && !fi.y.A(strConcat, "&", false, 2, null) && !fi.y.A(strConcat, "?", false, 2, null)) {
                    strConcat = strConcat.concat("&");
                }
                strConcat = strConcat + strA;
            }
        }
        wh.p.d(strConcat);
        return strConcat;
    }

    public void f() {
        HashMap map;
        JSONObject jSONObjectC;
        HashMap map2;
        t4 t4Var = t4.a;
        t4Var.j();
        this.d = t4Var.a(this.d);
        if (wh.p.b("GET", this.a)) {
            HashMap map3 = this.j;
            if (this.t) {
                if (map3 != null) {
                    map3.putAll(c1.e);
                }
                if (map3 != null) {
                    map3.putAll(E3.a.a(this.o));
                }
                if (map3 != null) {
                    map3.putAll(G4.a());
                }
            }
            HashMap map4 = this.j;
            if (this.u) {
                a(map4);
            }
        } else if (wh.p.b("POST", this.a)) {
            HashMap map5 = this.k;
            if (this.t) {
                if (map5 != null) {
                    map5.putAll(c1.e);
                }
                if (map5 != null) {
                    map5.putAll(E3.a.a(this.o));
                }
                if (map5 != null) {
                    map5.putAll(G4.a());
                }
            }
            HashMap map6 = this.k;
            if (this.u) {
                a(map6);
            }
        }
        if (this.v && (jSONObjectC = t4.c()) != null) {
            if (wh.p.b("GET", this.a)) {
                HashMap map7 = this.j;
                if (map7 != null) {
                    String string = jSONObjectC.toString();
                    wh.p.f(string, "toString(...)");
                }
            } else if (wh.p.b("POST", this.a) && (map2 = this.k) != null) {
                String string2 = jSONObjectC.toString();
                wh.p.f(string2, "toString(...)");
            }
        }
        if (this.x) {
            if (wh.p.b("GET", this.a)) {
                HashMap map8 = this.j;
                if (map8 != null) {
                    return;
                }
                return;
            }
            if (!wh.p.b("POST", this.a) || (map = this.k) == null) {
                return;
            }
        }
    }

    public final void e() {
        f();
        this.i.put("User-Agent", Kb.k());
        if (wh.p.b("POST", this.a)) {
            this.i.put("Content-Type", this.f);
            if (this.g) {
                this.i.put("Content-Encoding", "gzip");
            } else {
                this.i.put("Content-Length", String.valueOf(c().length()));
            }
        }
    }

    public final mb a() {
        String str = this.a;
        wh.p.g(str, "type");
        jb jbVar = (!wh.p.b(str, "GET") && wh.p.b(str, "POST")) ? jb.POST : jb.GET;
        String str2 = this.b;
        wh.p.d(str2);
        wh.p.g(str2, "url");
        wh.p.g(jbVar, "method");
        ib ibVar = new ib(str2, jbVar);
        boolean z = p9.a;
        p9.a(this.i);
        HashMap map = this.i;
        wh.p.g(map, "header");
        ibVar.c = map;
        ibVar.h = Integer.valueOf(this.p);
        ibVar.i = Integer.valueOf(this.q);
        ibVar.f = Boolean.valueOf(this.r);
        ibVar.j = Boolean.valueOf(this.s);
        lb lbVar = this.w;
        if (lbVar != null) {
            wh.p.g(lbVar, "retryPolicy");
            ibVar.g = lbVar;
        }
        int iOrdinal = jbVar.ordinal();
        if (iOrdinal == 0) {
            HashMap map2 = this.j;
            if (map2 != null) {
                f5 f5Var = this.e;
                if (f5Var != null) {
                    String str3 = this.h;
                    wh.p.f(str3, "TAG");
                    ((g5) f5Var).c(str3, "getParams " + map2);
                }
                wh.p.g(map2, "queryParams");
                ibVar.d = map2;
            }
        } else if (iOrdinal == 1) {
            String strC = c();
            f5 f5Var2 = this.e;
            if (f5Var2 != null) {
                String str4 = this.h;
                ((g5) f5Var2).c(str4, k6.a(str4, "TAG", "httpPostBody ", strC));
            }
            wh.p.g(strC, "postBody");
            ibVar.e = strC;
        }
        return new mb(ibVar);
    }

    public /* synthetic */ l9(String str, String str2, Kc kc, boolean z, f5 f5Var, String str3, int i) {
        this(str, str2, kc, (i & 8) != 0 ? false : z, f5Var, (i & 32) != 0 ? "application/x-www-form-urlencoded" : str3, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l9(String str, f5 f5Var) {
        this("GET", str, (Kc) null, false, f5Var, "application/x-www-form-urlencoded", 64);
        wh.p.g("GET", "requestType");
        wh.p.g(str, "url");
        this.v = false;
    }

    public final void a(HashMap map) {
        T0 t0B;
        String strA;
        Kc kc = this.c;
        if (kc == null || map == null) {
            return;
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        try {
            if (kc.a.a() && (t0B = Jc.a.b()) != null && (strA = t0B.a()) != null) {
                wh.p.d(strA);
                map3.put("GPID", strA);
            }
        } catch (Exception unused) {
            wh.p.f(Kc.class.getSimpleName(), "getSimpleName(...)");
        }
        String string = new JSONObject(map3).toString();
        wh.p.f(string, "toString(...)");
        map2.put("u-id-map", string);
        map.putAll(map2);
    }
}
