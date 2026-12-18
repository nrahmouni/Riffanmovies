package ui;

import kotlinx.serialization.SerializationException;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: AbstractDecoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class a implements e, c {
    public boolean G() {
        return true;
    }

    public abstract byte H();

    public c b(ti.f fVar) {
        p.g(fVar, "descriptor");
        return this;
    }

    @Override // ui.c
    public void c(ti.f fVar) {
        p.g(fVar, "descriptor");
    }

    public e f(ti.f fVar) {
        p.g(fVar, "descriptor");
        return this;
    }

    public Void h() {
        return null;
    }

    public abstract long i();

    public abstract short k();

    public abstract int w();

    @Override // ui.c
    public <T> T A(ti.f fVar, int i, ri.a<T> aVar, T t) {
        p.g(fVar, "descriptor");
        p.g(aVar, "deserializer");
        return (T) I(aVar, t);
    }

    @Override // ui.c
    public final byte B(ti.f fVar, int i) {
        p.g(fVar, "descriptor");
        return H();
    }

    public int E(ti.f fVar) {
        p.g(fVar, "enumDescriptor");
        Object objJ = J();
        p.e(objJ, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objJ).intValue();
    }

    @Override // ui.c
    public final boolean F(ti.f fVar, int i) {
        p.g(fVar, "descriptor");
        return C();
    }

    public <T> T I(ri.a<T> aVar, T t) {
        p.g(aVar, "deserializer");
        return (T) e(aVar);
    }

    public Object J() {
        throw new SerializationException(s.b(getClass()) + " can't retrieve untyped values");
    }

    @Override // ui.c
    public final double g(ti.f fVar, int i) {
        p.g(fVar, "descriptor");
        return l();
    }

    @Override // ui.c
    public final float m(ti.f fVar, int i) {
        p.g(fVar, "descriptor");
        return z();
    }

    @Override // ui.c
    public final char n(ti.f fVar, int i) {
        p.g(fVar, "descriptor");
        return o();
    }

    @Override // ui.c
    public final long r(ti.f fVar, int i) {
        p.g(fVar, "descriptor");
        return i();
    }

    @Override // ui.c
    public e s(ti.f fVar, int i) {
        p.g(fVar, "descriptor");
        return f(fVar.d(i));
    }

    @Override // ui.c
    public final short t(ti.f fVar, int i) {
        p.g(fVar, "descriptor");
        return k();
    }

    @Override // ui.c
    public final String u(ti.f fVar, int i) {
        p.g(fVar, "descriptor");
        return q();
    }

    @Override // ui.c
    public final <T> T x(ti.f fVar, int i, ri.a<T> aVar, T t) {
        p.g(fVar, "descriptor");
        p.g(aVar, "deserializer");
        return (aVar.getDescriptor().b() || G()) ? (T) I(aVar, t) : (T) h();
    }

    @Override // ui.c
    public final int y(ti.f fVar, int i) {
        p.g(fVar, "descriptor");
        return w();
    }

    public boolean C() {
        Object objJ = J();
        p.e(objJ, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objJ).booleanValue();
    }

    @Override // ui.c
    public int D(ti.f fVar) {
        return c.a.a(this, fVar);
    }

    public <T> T e(ri.a<T> aVar) {
        return (T) e.a.a(this, aVar);
    }

    @Override // ui.c
    public boolean j() {
        return c.a.b(this);
    }

    public double l() {
        Object objJ = J();
        p.e(objJ, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) objJ).doubleValue();
    }

    public char o() {
        Object objJ = J();
        p.e(objJ, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) objJ).charValue();
    }

    public String q() {
        Object objJ = J();
        p.e(objJ, "null cannot be cast to non-null type kotlin.String");
        return (String) objJ;
    }

    public float z() {
        Object objJ = J();
        p.e(objJ, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objJ).floatValue();
    }
}
