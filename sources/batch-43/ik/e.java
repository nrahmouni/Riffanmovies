package ik;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.eclipse.jetty.util.StringMap;

/* JADX INFO: compiled from: BufferCache.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e {
    public final HashMap a = new HashMap();
    public final StringMap b = new StringMap(true);
    public final ArrayList c = new ArrayList();

    /* JADX INFO: compiled from: BufferCache.java */
    public static class a extends h.a {
        public final int o;
        public HashMap p;

        public a d(Object obj) {
            HashMap map = this.p;
            if (map == null) {
                return null;
            }
            return (a) map.get(obj);
        }

        public int e() {
            return this.o;
        }

        public void f(Object obj, a aVar) {
            if (this.p == null) {
                this.p = new HashMap();
            }
            this.p.put(obj, aVar);
        }

        public a(String str, int i) {
            super(str);
            this.p = null;
            this.o = i;
        }
    }

    public a a(String str, int i) {
        a aVar = new a(str, i);
        this.a.put(aVar, aVar);
        this.b.put(str, (Object) aVar);
        while (i - this.c.size() >= 0) {
            this.c.add(null);
        }
        if (this.c.get(i) == null) {
            this.c.add(i, aVar);
        }
        return aVar;
    }

    public a b(d dVar) {
        return (a) this.a.get(dVar);
    }

    public a c(String str) {
        return (a) this.b.get(str);
    }

    public a d(byte[] bArr, int i, int i2) {
        Map.Entry bestEntry = this.b.getBestEntry(bArr, i, i2);
        if (bestEntry != null) {
            return (a) bestEntry.getValue();
        }
        return null;
    }

    public int e(d dVar) {
        if (dVar instanceof a) {
            return ((a) dVar).e();
        }
        d dVarG = g(dVar);
        if (dVarG == null || !(dVarG instanceof a)) {
            return -1;
        }
        return ((a) dVarG).e();
    }

    public int f(String str) {
        a aVar = (a) this.b.get(str);
        if (aVar == null) {
            return -1;
        }
        return aVar.e();
    }

    public d g(d dVar) {
        if (dVar instanceof a) {
            return dVar;
        }
        a aVarB = b(dVar);
        if (aVarB == null) {
            return dVar instanceof d.a ? dVar : new h.a(dVar.D(), 0, dVar.length(), 0);
        }
        return aVarB;
    }

    public String toString() {
        return "CACHE[bufferMap=" + this.a + ",stringMap=" + this.b + ",index=" + this.c + "]";
    }

    public d h(String str) {
        a aVarC = c(str);
        if (aVarC == null) {
            return new a(str, -1);
        }
        return aVarC;
    }
}
