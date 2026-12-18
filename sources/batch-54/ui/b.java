package ui;

import kotlinx.serialization.SerializationException;
import ri.g;
import vi.e1;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: AbstractEncoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class b implements f, d {
    public boolean H(ti.f fVar, int i) {
        p.g(fVar, "descriptor");
        return true;
    }

    public d b(ti.f fVar) {
        p.g(fVar, "descriptor");
        return this;
    }

    @Override // ui.d
    public void c(ti.f fVar) {
        p.g(fVar, "descriptor");
    }

    public abstract void f(byte b);

    public abstract void k(short s);

    public abstract void p(int i);

    public f s(ti.f fVar) {
        p.g(fVar, "descriptor");
        return this;
    }

    public abstract void w(long j4);

    @Override // ui.d
    public final void D(ti.f fVar, int i, long j4) {
        p.g(fVar, "descriptor");
        if (H(fVar, i)) {
            w(j4);
        }
    }

    @Override // ui.d
    public final void E(ti.f fVar, int i, String str) {
        p.g(fVar, "descriptor");
        p.g(str, "value");
        if (H(fVar, i)) {
            q(str);
        }
    }

    @Override // ui.d
    public final void F(ti.f fVar, int i, boolean z) {
        p.g(fVar, "descriptor");
        if (H(fVar, i)) {
            l(z);
        }
    }

    @Override // ui.d
    public <T> void G(ti.f fVar, int i, g<? super T> gVar, T t) {
        p.g(fVar, "descriptor");
        p.g(gVar, "serializer");
        if (H(fVar, i)) {
            I(gVar, t);
        }
    }

    @Override // ui.d
    public final void e(ti.f fVar, int i, char c) {
        p.g(fVar, "descriptor");
        if (H(fVar, i)) {
            B(c);
        }
    }

    @Override // ui.d
    public final f g(ti.f fVar, int i) {
        p.g(fVar, "descriptor");
        return H(fVar, i) ? s(fVar.d(i)) : e1.a;
    }

    @Override // ui.d
    public final void i(ti.f fVar, int i, float f) {
        p.g(fVar, "descriptor");
        if (H(fVar, i)) {
            m(f);
        }
    }

    @Override // ui.d
    public final void n(ti.f fVar, int i, double d) {
        p.g(fVar, "descriptor");
        if (H(fVar, i)) {
            u(d);
        }
    }

    @Override // ui.d
    public final void r(ti.f fVar, int i, byte b) {
        p.g(fVar, "descriptor");
        if (H(fVar, i)) {
            f(b);
        }
    }

    public void t(ti.f fVar, int i) {
        p.g(fVar, "enumDescriptor");
        J(Integer.valueOf(i));
    }

    @Override // ui.d
    public final void v(ti.f fVar, int i, int i2) {
        p.g(fVar, "descriptor");
        if (H(fVar, i)) {
            p(i2);
        }
    }

    public void x() {
        throw new SerializationException("'null' is not supported by default");
    }

    @Override // ui.d
    public <T> void y(ti.f fVar, int i, g<? super T> gVar, T t) {
        p.g(fVar, "descriptor");
        p.g(gVar, "serializer");
        if (H(fVar, i)) {
            j(gVar, t);
        }
    }

    @Override // ui.d
    public final void z(ti.f fVar, int i, short s) {
        p.g(fVar, "descriptor");
        if (H(fVar, i)) {
            k(s);
        }
    }

    public d A(ti.f fVar, int i) {
        return f.a.a(this, fVar, i);
    }

    public void B(char c) {
        J(Character.valueOf(c));
    }

    public void C() {
        f.a.b(this);
    }

    public <T> void I(g<? super T> gVar, T t) {
        f.a.c(this, gVar, t);
    }

    public void J(Object obj) {
        p.g(obj, "value");
        throw new SerializationException("Non-serializable " + s.b(obj.getClass()) + " is not supported by " + s.b(getClass()) + " encoder");
    }

    @Override // ui.d
    public boolean h(ti.f fVar, int i) {
        return d.a.a(this, fVar, i);
    }

    public <T> void j(g<? super T> gVar, T t) {
        f.a.d(this, gVar, t);
    }

    public void l(boolean z) {
        J(Boolean.valueOf(z));
    }

    public void m(float f) {
        J(Float.valueOf(f));
    }

    public void q(String str) {
        p.g(str, "value");
        J(str);
    }

    public void u(double d) {
        J(Double.valueOf(d));
    }
}
