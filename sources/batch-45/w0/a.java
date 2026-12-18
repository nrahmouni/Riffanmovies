package w0;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LogConfiguration.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a {
    public final int a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final int f;
    public final boolean g;
    public final a1.b h;
    public final d1.b i;
    public final c1.b j;
    public final f1.b k;
    public final e1.b l;
    public final z0.a m;
    public final Map<Class<?>, Object> n;
    public final List<g1.a> o;

    /* JADX INFO: renamed from: w0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LogConfiguration.java */
    public static class C0000a {
        public int a = Integer.MIN_VALUE;
        public String b = "X-LOG";
        public boolean c;
        public boolean d;
        public String e;
        public int f;
        public boolean g;
        public a1.b h;
        public d1.b i;
        public c1.b j;
        public f1.b k;
        public e1.b l;
        public z0.a m;
        public Map<Class<?>, Object> n;
        public List<g1.a> o;

        public final void q() {
            if (this.h == null) {
                this.h = h1.a.g();
            }
            if (this.i == null) {
                this.i = h1.a.k();
            }
            if (this.j == null) {
                this.j = h1.a.j();
            }
            if (this.k == null) {
                this.k = h1.a.i();
            }
            if (this.l == null) {
                this.l = h1.a.h();
            }
            if (this.m == null) {
                this.m = h1.a.c();
            }
            if (this.n == null) {
                this.n = new HashMap(h1.a.a());
            }
        }

        public C0000a r(String str) {
            this.b = str;
            return this;
        }

        public a p() {
            q();
            return new a(this);
        }
    }

    public a(C0000a c0000a) {
        this.a = c0000a.a;
        this.b = c0000a.b;
        this.c = c0000a.c;
        this.d = c0000a.d;
        this.e = c0000a.e;
        this.f = c0000a.f;
        this.g = c0000a.g;
        this.h = c0000a.h;
        this.i = c0000a.i;
        this.j = c0000a.j;
        this.k = c0000a.k;
        this.l = c0000a.l;
        this.m = c0000a.m;
        this.n = c0000a.n;
        this.o = c0000a.o;
    }
}
