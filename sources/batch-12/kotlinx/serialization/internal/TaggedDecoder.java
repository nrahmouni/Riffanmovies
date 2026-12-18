package kotlinx.serialization.internal;

import java.util.ArrayList;
import jh.b0;
import jh.s;
import ri.a;
import ti.f;
import ui.c;
import ui.e;
import wh.p;

/* JADX INFO: compiled from: Tagged.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class TaggedDecoder<Tag> implements e, c {
    public final ArrayList<Tag> a = new ArrayList<>();
    public boolean b;

    public abstract boolean G();

    public abstract boolean J(Tag tag);

    public abstract byte K(Tag tag);

    public abstract char L(Tag tag);

    public abstract double M(Tag tag);

    public abstract int N(Tag tag, f fVar);

    public abstract float O(Tag tag);

    public abstract int Q(Tag tag);

    public abstract long R(Tag tag);

    public abstract short S(Tag tag);

    public abstract String T(Tag tag);

    public abstract Tag V(f fVar, int i);

    public abstract <T> T e(a<T> aVar);

    public final Void h() {
        return null;
    }

    public final <T> T A(f fVar, int i, final a<T> aVar, final T t) {
        p.g(fVar, "descriptor");
        p.g(aVar, "deserializer");
        return (T) Y(V(fVar, i), new vh.a<T>(this) { // from class: kotlinx.serialization.internal.TaggedDecoder$decodeSerializableElement$1
            public final /* synthetic */ TaggedDecoder<Tag> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            public final T invoke() {
                return (T) this.this$0.I(aVar, t);
            }
        });
    }

    public final byte B(f fVar, int i) {
        p.g(fVar, "descriptor");
        return K(V(fVar, i));
    }

    public final int E(f fVar) {
        p.g(fVar, "enumDescriptor");
        return N(W(), fVar);
    }

    public final boolean F(f fVar, int i) {
        p.g(fVar, "descriptor");
        return J(V(fVar, i));
    }

    public <T> T I(a<T> aVar, T t) {
        p.g(aVar, "deserializer");
        return (T) e(aVar);
    }

    public e P(Tag tag, f fVar) {
        p.g(fVar, "inlineDescriptor");
        X(tag);
        return this;
    }

    public final Tag U() {
        return (Tag) b0.i0(this.a);
    }

    public final Tag W() {
        ArrayList<Tag> arrayList = this.a;
        Tag tagRemove = arrayList.remove(s.j(arrayList));
        this.b = true;
        return tagRemove;
    }

    public final void X(Tag tag) {
        this.a.add(tag);
    }

    public final e f(f fVar) {
        p.g(fVar, "descriptor");
        return P(W(), fVar);
    }

    public final double g(f fVar, int i) {
        p.g(fVar, "descriptor");
        return M(V(fVar, i));
    }

    public final float m(f fVar, int i) {
        p.g(fVar, "descriptor");
        return O(V(fVar, i));
    }

    public final char n(f fVar, int i) {
        p.g(fVar, "descriptor");
        return L(V(fVar, i));
    }

    public final long r(f fVar, int i) {
        p.g(fVar, "descriptor");
        return R(V(fVar, i));
    }

    public final e s(f fVar, int i) {
        p.g(fVar, "descriptor");
        return P(V(fVar, i), fVar.d(i));
    }

    public final short t(f fVar, int i) {
        p.g(fVar, "descriptor");
        return S(V(fVar, i));
    }

    public final String u(f fVar, int i) {
        p.g(fVar, "descriptor");
        return T(V(fVar, i));
    }

    public final <T> T x(f fVar, int i, final a<T> aVar, final T t) {
        p.g(fVar, "descriptor");
        p.g(aVar, "deserializer");
        return (T) Y(V(fVar, i), new vh.a<T>(this) { // from class: kotlinx.serialization.internal.TaggedDecoder$decodeNullableSerializableElement$1
            public final /* synthetic */ TaggedDecoder<Tag> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            public final T invoke() {
                return this.this$0.G() ? (T) this.this$0.I(aVar, t) : (T) this.this$0.h();
            }
        });
    }

    public final int y(f fVar, int i) {
        p.g(fVar, "descriptor");
        return Q(V(fVar, i));
    }

    public final boolean C() {
        return J(W());
    }

    public int D(f fVar) {
        return c.a.a(this, fVar);
    }

    public final byte H() {
        return K(W());
    }

    public final <E> E Y(Tag tag, vh.a<? extends E> aVar) {
        X(tag);
        E e = (E) aVar.invoke();
        if (!this.b) {
            W();
        }
        this.b = false;
        return e;
    }

    public final long i() {
        return R(W());
    }

    public boolean j() {
        return c.a.b(this);
    }

    public final short k() {
        return S(W());
    }

    public final double l() {
        return M(W());
    }

    public final char o() {
        return L(W());
    }

    public final String q() {
        return T(W());
    }

    public final int w() {
        return Q(W());
    }

    public final float z() {
        return O(W());
    }
}
