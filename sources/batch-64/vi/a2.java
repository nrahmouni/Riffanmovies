package vi;

import java.util.ArrayList;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: Tagged.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a2<Tag> implements ui.f, ui.d {
    public final ArrayList<Tag> a = new ArrayList<>();

    public abstract void J(Tag tag, boolean z);

    public abstract void K(Tag tag, byte b);

    public abstract void L(Tag tag, char c);

    public abstract void M(Tag tag, double d);

    public abstract void N(Tag tag, ti.f fVar, int i);

    public abstract void O(Tag tag, float f);

    public abstract void Q(Tag tag, int i);

    public abstract void R(Tag tag, long j);

    public abstract void S(Tag tag, short s);

    public abstract void T(Tag tag, String str);

    public abstract void U(ti.f fVar);

    public abstract Tag X(ti.f fVar, int i);

    public abstract <T> void j(ri.g<? super T> gVar, T t);

    public final void D(ti.f fVar, int i, long j) {
        wh.p.g(fVar, "descriptor");
        R(X(fVar, i), j);
    }

    public final void E(ti.f fVar, int i, String str) {
        wh.p.g(fVar, "descriptor");
        wh.p.g(str, "value");
        T(X(fVar, i), str);
    }

    public final void F(ti.f fVar, int i, boolean z) {
        wh.p.g(fVar, "descriptor");
        J(X(fVar, i), z);
    }

    public <T> void G(ti.f fVar, int i, ri.g<? super T> gVar, T t) {
        wh.p.g(fVar, "descriptor");
        wh.p.g(gVar, "serializer");
        if (H(fVar, i)) {
            I(gVar, t);
        }
    }

    public ui.f P(Tag tag, ti.f fVar) {
        wh.p.g(fVar, "inlineDescriptor");
        Z(tag);
        return this;
    }

    public final Tag V() {
        return (Tag) jh.b0.h0(this.a);
    }

    public final Tag W() {
        return (Tag) jh.b0.i0(this.a);
    }

    public final Tag Y() {
        if (!(!this.a.isEmpty())) {
            throw new SerializationException("No tag in stack for requested element");
        }
        ArrayList<Tag> arrayList = this.a;
        return arrayList.remove(jh.s.j(arrayList));
    }

    public final void Z(Tag tag) {
        this.a.add(tag);
    }

    public final void c(ti.f fVar) {
        wh.p.g(fVar, "descriptor");
        if (!this.a.isEmpty()) {
            Y();
        }
        U(fVar);
    }

    public final void e(ti.f fVar, int i, char c) {
        wh.p.g(fVar, "descriptor");
        L(X(fVar, i), c);
    }

    public final ui.f g(ti.f fVar, int i) {
        wh.p.g(fVar, "descriptor");
        return P(X(fVar, i), fVar.d(i));
    }

    public final void i(ti.f fVar, int i, float f) {
        wh.p.g(fVar, "descriptor");
        O(X(fVar, i), f);
    }

    public final void n(ti.f fVar, int i, double d) {
        wh.p.g(fVar, "descriptor");
        M(X(fVar, i), d);
    }

    public final void q(String str) {
        wh.p.g(str, "value");
        T(Y(), str);
    }

    public final void r(ti.f fVar, int i, byte b) {
        wh.p.g(fVar, "descriptor");
        K(X(fVar, i), b);
    }

    public final ui.f s(ti.f fVar) {
        wh.p.g(fVar, "descriptor");
        return P(Y(), fVar);
    }

    public final void t(ti.f fVar, int i) {
        wh.p.g(fVar, "enumDescriptor");
        N(Y(), fVar, i);
    }

    public final void v(ti.f fVar, int i, int i2) {
        wh.p.g(fVar, "descriptor");
        Q(X(fVar, i), i2);
    }

    public <T> void y(ti.f fVar, int i, ri.g<? super T> gVar, T t) {
        wh.p.g(fVar, "descriptor");
        wh.p.g(gVar, "serializer");
        if (H(fVar, i)) {
            j(gVar, t);
        }
    }

    public final void z(ti.f fVar, int i, short s) {
        wh.p.g(fVar, "descriptor");
        S(X(fVar, i), s);
    }

    private final boolean H(ti.f fVar, int i) {
        Z(X(fVar, i));
        return true;
    }

    public ui.d A(ti.f fVar, int i) {
        return ui.f.a.a(this, fVar, i);
    }

    public final void B(char c) {
        L(Y(), c);
    }

    public <T> void I(ri.g<? super T> gVar, T t) {
        ui.f.a.c(this, gVar, t);
    }

    public final void f(byte b) {
        K(Y(), b);
    }

    public final void k(short s) {
        S(Y(), s);
    }

    public final void l(boolean z) {
        J(Y(), z);
    }

    public final void m(float f) {
        O(Y(), f);
    }

    public final void p(int i) {
        Q(Y(), i);
    }

    public final void u(double d) {
        M(Y(), d);
    }

    public final void w(long j) {
        R(Y(), j);
    }
}
