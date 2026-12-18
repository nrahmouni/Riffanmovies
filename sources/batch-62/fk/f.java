package fk;

import ek.h;
import ek.i;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import org.eclipse.jetty.client.HttpDestination;
import tk.o;

/* JADX INFO: compiled from: SecurityListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class f extends h {
    public static final vk.c n = vk.b.a(f.class);
    public HttpDestination h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i f53i;
    public boolean j;
    public boolean k;
    public boolean l;
    public int m;

    public void f() throws IOException {
        this.j = true;
        if (!this.l) {
            vk.c cVar = n;
            if (cVar.f()) {
                cVar.i("onRequestComplete, delegating to super with Request complete=" + this.j + ", response complete=" + this.k + " " + this.f53i, new Object[0]);
            }
            super.f();
            return;
        }
        if (!this.k) {
            vk.c cVar2 = n;
            if (cVar2.f()) {
                cVar2.i("onRequestComplete, Response not yet complete onRequestComplete, calling super for " + this.f53i, new Object[0]);
            }
            super.f();
            return;
        }
        vk.c cVar3 = n;
        if (cVar3.f()) {
            cVar3.i("onRequestComplete, Both complete: Resending from onResponseComplete " + this.f53i, new Object[0]);
        }
        this.k = false;
        this.j = false;
        m(true);
        n(true);
        this.h.r(this.f53i);
    }

    public void k() throws IOException {
        this.k = true;
        if (!this.l) {
            vk.c cVar = n;
            if (cVar.f()) {
                cVar.i("OnResponseComplete, delegating to super with Request complete=" + this.j + ", response complete=" + this.k + " " + this.f53i, new Object[0]);
            }
            super.k();
            return;
        }
        if (!this.j) {
            vk.c cVar2 = n;
            if (cVar2.f()) {
                cVar2.i("onResponseComplete, Request not yet complete from onResponseComplete,  calling super " + this.f53i, new Object[0]);
            }
            super.k();
            return;
        }
        vk.c cVar3 = n;
        if (cVar3.f()) {
            cVar3.i("onResponseComplete, Both complete: Resending from onResponseComplete" + this.f53i, new Object[0]);
        }
        this.k = false;
        this.j = false;
        n(true);
        m(true);
        this.h.r(this.f53i);
    }

    public void a(ik.d dVar, int i2, ik.d dVar2) throws IOException {
        vk.c cVar = n;
        if (cVar.f()) {
            cVar.i("SecurityListener:Response Status: " + i2, new Object[0]);
        }
        if (i2 != 401 || this.m >= this.h.h().O0()) {
            n(true);
            m(true);
            this.l = false;
        } else {
            n(false);
            this.l = true;
        }
        super.a(dVar, i2, dVar2);
    }

    public void c() {
        this.m++;
        m(true);
        n(true);
        this.j = false;
        this.k = false;
        this.l = false;
        super.c();
    }

    public void j(ik.d dVar, ik.d dVar2) throws IOException {
        vk.c cVar = n;
        if (cVar.f()) {
            cVar.i("SecurityListener:Header: " + dVar.toString() + " / " + dVar2.toString(), new Object[0]);
        }
        if (!l() && hk.i.d.e(dVar) == 51) {
            String string = dVar2.toString();
            String strP = p(string);
            Map<String, String> mapO = o(string);
            e eVarG0 = this.h.h().G0();
            if (eVarG0 != null) {
                d dVarA = eVarG0.a(mapO.get("realm"), this.h, "/");
                if (dVarA == null) {
                    cVar.g("Unknown Security Realm: " + mapO.get("realm"), new Object[0]);
                } else if ("digest".equalsIgnoreCase(strP)) {
                    this.h.b("/", new c(dVarA, mapO));
                } else if ("basic".equalsIgnoreCase(strP)) {
                    this.h.b("/", new b(dVarA));
                }
            }
        }
        super.j(dVar, dVar2);
    }

    public Map<String, String> o(String str) {
        HashMap map = new HashMap();
        StringTokenizer stringTokenizer = new StringTokenizer(str.substring(str.indexOf(" ") + 1, str.length()), ",");
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            String[] strArrSplit = strNextToken.split("=");
            if (strArrSplit.length == 2) {
                map.put(strArrSplit[0].trim(), o.i(strArrSplit[1].trim()));
            } else {
                n.i("SecurityListener: missed scraping authentication details - " + strNextToken, new Object[0]);
            }
        }
        return map;
    }

    public String p(String str) {
        return str.indexOf(" ") == -1 ? str.trim() : str.substring(0, str.indexOf(" ")).trim();
    }

    public f(HttpDestination httpDestination, i iVar) {
        super(iVar.k(), true);
        this.m = 0;
        this.h = httpDestination;
        this.f53i = iVar;
    }
}
