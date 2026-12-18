package xi;

/* JADX INFO: compiled from: Composers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class j {
    public final h0 a;
    public boolean b;

    public void b() {
        this.b = true;
    }

    public void c() {
        this.b = false;
    }

    public void o() {
    }

    public void p() {
    }

    public j(h0 h0Var) {
        wh.p.g(h0Var, "writer");
        this.a = h0Var;
        this.b = true;
    }

    public final boolean a() {
        return this.b;
    }

    public void d(byte b) {
        this.a.writeLong(b);
    }

    public final void e(char c) {
        this.a.a(c);
    }

    public void f(double d) {
        this.a.c(String.valueOf(d));
    }

    public void g(float f) {
        this.a.c(String.valueOf(f));
    }

    public void h(int i) {
        this.a.writeLong(i);
    }

    public void i(long j) {
        this.a.writeLong(j);
    }

    public final void j(String str) {
        wh.p.g(str, "v");
        this.a.c(str);
    }

    public void k(short s) {
        this.a.writeLong(s);
    }

    public void l(boolean z2) {
        this.a.c(String.valueOf(z2));
    }

    public final void m(String str) {
        wh.p.g(str, "value");
        this.a.b(str);
    }

    public final void n(boolean z2) {
        this.b = z2;
    }
}
