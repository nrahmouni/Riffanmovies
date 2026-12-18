package si;

import di.c;
import ih.m;
import ih.n;
import ih.s;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlinx.serialization.internal.MapEntrySerializer;
import kotlinx.serialization.internal.PairSerializer;
import kotlinx.serialization.internal.TripleSerializer;
import ri.b;
import vi.a0;
import vi.b0;
import vi.d2;
import vi.e0;
import vi.e2;
import vi.f;
import vi.f0;
import vi.f1;
import vi.g2;
import vi.h;
import vi.h2;
import vi.i;
import vi.j2;
import vi.k2;
import vi.l;
import vi.m2;
import vi.n2;
import vi.o0;
import vi.o2;
import vi.p0;
import vi.r;
import vi.s1;
import vi.t0;
import vi.x1;
import vi.y0;
import vi.y1;
import vi.z;
import vi.z0;
import vi.z1;
import wh.d;
import wh.e;
import wh.j;
import wh.k;
import wh.o;
import wh.p;
import wh.q;
import wh.u;
import wh.v;

/* JADX INFO: compiled from: BuiltinSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class a {
    public static final b<Byte> A(d dVar) {
        p.g(dVar, "<this>");
        return l.a;
    }

    public static final b<Character> B(e eVar) {
        p.g(eVar, "<this>");
        return r.a;
    }

    public static final b<Double> C(j jVar) {
        p.g(jVar, "<this>");
        return a0.a;
    }

    public static final b<Float> D(k kVar) {
        p.g(kVar, "<this>");
        return f0.a;
    }

    public static final b<Integer> E(o oVar) {
        p.g(oVar, "<this>");
        return p0.a;
    }

    public static final b<Long> F(q qVar) {
        p.g(qVar, "<this>");
        return z0.a;
    }

    public static final b<Short> G(u uVar) {
        p.g(uVar, "<this>");
        return y1.a;
    }

    public static final b<String> H(v vVar) {
        p.g(vVar, "<this>");
        return z1.a;
    }

    public static final <T, E extends T> b<E[]> a(c<T> cVar, b<E> bVar) {
        p.g(cVar, "kClass");
        p.g(bVar, "elementSerializer");
        return new s1(cVar, bVar);
    }

    public static final b<boolean[]> b() {
        return h.c;
    }

    public static final b<byte[]> c() {
        return vi.k.c;
    }

    public static final b<char[]> d() {
        return vi.q.c;
    }

    public static final b<double[]> e() {
        return z.c;
    }

    public static final b<float[]> f() {
        return e0.c;
    }

    public static final b<int[]> g() {
        return o0.c;
    }

    public static final <T> b<List<T>> h(b<T> bVar) {
        p.g(bVar, "elementSerializer");
        return new f(bVar);
    }

    public static final b<long[]> i() {
        return y0.c;
    }

    public static final <K, V> b<Map.Entry<K, V>> j(b<K> bVar, b<V> bVar2) {
        p.g(bVar, "keySerializer");
        p.g(bVar2, "valueSerializer");
        return new MapEntrySerializer(bVar, bVar2);
    }

    public static final <K, V> b<Map<K, V>> k(b<K> bVar, b<V> bVar2) {
        p.g(bVar, "keySerializer");
        p.g(bVar2, "valueSerializer");
        return new t0(bVar, bVar2);
    }

    public static final <K, V> b<Pair<K, V>> l(b<K> bVar, b<V> bVar2) {
        p.g(bVar, "keySerializer");
        p.g(bVar2, "valueSerializer");
        return new PairSerializer(bVar, bVar2);
    }

    public static final b<short[]> m() {
        return x1.c;
    }

    public static final <A, B, C> b<Triple<A, B, C>> n(b<A> bVar, b<B> bVar2, b<C> bVar3) {
        p.g(bVar, "aSerializer");
        p.g(bVar2, "bSerializer");
        p.g(bVar3, "cSerializer");
        return new TripleSerializer(bVar, bVar2, bVar3);
    }

    public static final b<ih.k> o() {
        return d2.c;
    }

    public static final b<m> p() {
        return g2.c;
    }

    public static final b<ih.o> q() {
        return j2.c;
    }

    public static final b<ih.r> r() {
        return m2.c;
    }

    public static final <T> b<T> s(b<T> bVar) {
        p.g(bVar, "<this>");
        return bVar.getDescriptor().b() ? bVar : new f1(bVar);
    }

    public static final b<gi.b> t(gi.b.a aVar) {
        p.g(aVar, "<this>");
        return b0.a;
    }

    public static final b<ih.j> u(ih.j.a aVar) {
        p.g(aVar, "<this>");
        return e2.a;
    }

    public static final b<ih.l> v(ih.l.a aVar) {
        p.g(aVar, "<this>");
        return h2.a;
    }

    public static final b<n> w(n.a aVar) {
        p.g(aVar, "<this>");
        return k2.a;
    }

    public static final b<ih.q> x(ih.q.a aVar) {
        p.g(aVar, "<this>");
        return n2.a;
    }

    public static final b<s> y(s sVar) {
        p.g(sVar, "<this>");
        return o2.b;
    }

    public static final b<Boolean> z(wh.c cVar) {
        p.g(cVar, "<this>");
        return i.a;
    }
}
