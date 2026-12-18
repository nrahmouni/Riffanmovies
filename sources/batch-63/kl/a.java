package kl;

import java.util.LinkedHashMap;
import java.util.Map;
import ql.l;
import tl.d;

/* JADX INFO: compiled from: GENASubscription.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a<S extends l> {
    public S a;
    public String b;
    public int c;
    public int d;
    public org.fourthline.cling.model.types.b e;
    public Map<String, d<S>> f;

    public a(S s2) {
        this.c = 1800;
        this.f = new LinkedHashMap();
        this.a = s2;
    }

    public synchronized Map<String, d<S>> C() {
        return this.f;
    }

    public synchronized int G() {
        return this.c;
    }

    public synchronized S H() {
        return this.a;
    }

    public synchronized String I() {
        return this.b;
    }

    public synchronized void J(int i) {
        this.d = i;
    }

    public synchronized void K(String str) {
        this.b = str;
    }

    public abstract void b();

    public abstract void j();

    public synchronized int k() {
        return this.d;
    }

    public synchronized org.fourthline.cling.model.types.b t() {
        return this.e;
    }

    public String toString() {
        return "(GENASubscription, SID: " + I() + ", SEQUENCE: " + t() + ")";
    }

    public a(S s2, int i) {
        this(s2);
        this.c = i;
    }
}
