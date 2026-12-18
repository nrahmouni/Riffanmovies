package com.applovin.impl.sdk;

import com.applovin.impl.q2;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class g {
    private final k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f202b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f203c = new Object();
    private final Map d = new HashMap();
    private final Object e = new Object();

    public static class b {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f205c;
        private final String d;
        private final String e;
        private final String f;
        private final String g;
        private long h;
        private final ArrayDeque i;

        private b(q2 q2Var, c cVar) {
            this.i = new ArrayDeque();
            this.a = q2Var.getAdUnitId();
            this.f204b = q2Var.getFormat().getLabel();
            this.f205c = q2Var.c();
            this.d = q2Var.b();
            this.e = q2Var.z();
            this.f = q2Var.C();
            this.g = q2Var.getCreativeId();
            a(cVar);
        }

        public String a() {
            return this.a;
        }

        public String b() {
            return this.d;
        }

        public String c() {
            return this.f205c;
        }

        public String d() {
            return this.e;
        }

        public String e() {
            return this.f;
        }

        public String f() {
            return this.g;
        }

        public String g() {
            return this.f204b;
        }

        public String h() {
            return this.f;
        }

        public c i() {
            return (c) this.i.getLast();
        }

        public String toString() {
            return "AdInfo{state='" + i() + "', adUnitId='" + this.a + "', format='" + this.f204b + "', adapterName='" + this.f205c + "', adapterClass='" + this.d + "', adapterVersion='" + this.e + "', bCode='" + this.f + "', creativeId='" + this.g + "', updated=" + this.h + '}';
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(c cVar) {
            this.h = System.currentTimeMillis();
            this.i.add(cVar);
        }
    }

    public enum c {
        LOADING("loading"),
        LOAD("load"),
        SHOW("show"),
        HIDE("hide"),
        CLICK("click"),
        DESTROY("destroy"),
        SHOW_ERROR("show_error");

        private final String a;

        @Override // java.lang.Enum
        public String toString() {
            return this.a;
        }

        c(String str) {
            this.a = str;
        }
    }

    public interface d {
        void a(b bVar);
    }

    public void a(q2 q2Var, c cVar) {
        synchronized (this.e) {
            String strC = q2Var.C();
            b bVar = (b) this.d.get(strC);
            if (bVar == null) {
                if (cVar == c.DESTROY) {
                    return;
                }
                bVar = new b(q2Var, cVar);
                this.d.put(strC, bVar);
            } else if (bVar.i() == cVar) {
                return;
            } else {
                bVar.a(cVar);
            }
            if (cVar == c.DESTROY) {
                this.d.remove(strC);
            }
            a(bVar, cVar);
        }
    }

    public g(k kVar) {
        this.a = kVar;
        a();
    }

    public void a() {
        synchronized (this.f203c) {
            for (c cVar : c.values()) {
                this.f202b.put(cVar, new HashSet());
            }
        }
    }

    public void a(d dVar, Set set) {
        synchronized (this.f203c) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                a((c) it.next()).add(dVar);
            }
        }
    }

    public void a(d dVar) {
        synchronized (this.f203c) {
            Iterator it = this.f202b.keySet().iterator();
            while (it.hasNext()) {
                a((c) it.next()).remove(dVar);
            }
        }
    }

    private Set a(c cVar) {
        synchronized (this.f203c) {
            Set set = (Set) this.f202b.get(cVar);
            if (com.applovin.impl.g1.a(set)) {
                return set;
            }
            return new HashSet();
        }
    }

    private void a(b bVar, c cVar) {
        synchronized (this.f203c) {
            Iterator it = a(cVar).iterator();
            while (it.hasNext()) {
                ((d) it.next()).a(bVar);
            }
        }
    }
}
