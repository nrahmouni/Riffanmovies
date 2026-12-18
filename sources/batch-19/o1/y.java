package o1;

import android.os.Handler;
import com.facebook.GraphRequest;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: GraphRequestBatch.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class y extends AbstractList<GraphRequest> {
    public static final b g = new b(null);
    public static final AtomicInteger h = new AtomicInteger();
    public Handler a;
    public int b;
    public final String c;
    public List<GraphRequest> d;
    public List<a> e;
    public String f;

    /* JADX INFO: compiled from: GraphRequestBatch.kt */
    public interface a {
        void a(y yVar);
    }

    /* JADX INFO: compiled from: GraphRequestBatch.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(wh.i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: GraphRequestBatch.kt */
    public interface c extends a {
        void b(y yVar, long j2, long j4);
    }

    public y(Collection<GraphRequest> collection) {
        wh.p.g(collection, "requests");
        this.c = String.valueOf(Integer.valueOf(h.incrementAndGet()));
        this.e = new ArrayList();
        this.d = new ArrayList(collection);
    }

    public final void A(Handler handler) {
        this.a = handler;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public void add(int i, GraphRequest graphRequest) {
        wh.p.g(graphRequest, "element");
        this.d.add(i, graphRequest);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return g((GraphRequest) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public boolean add(GraphRequest graphRequest) {
        wh.p.g(graphRequest, "element");
        return this.d.add(graphRequest);
    }

    public final void f(a aVar) {
        wh.p.g(aVar, "callback");
        if (this.e.contains(aVar)) {
            return;
        }
        this.e.add(aVar);
    }

    public final List<z> i() {
        return GraphRequest.n.j(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return u((GraphRequest) obj);
        }
        return -1;
    }

    public final x l() {
        return GraphRequest.n.m(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return v((GraphRequest) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
    public GraphRequest get(int i) {
        return this.d.get(i);
    }

    public final String n() {
        return this.f;
    }

    public final Handler o() {
        return this.a;
    }

    public final List<a> p() {
        return this.e;
    }

    public final String q() {
        return this.c;
    }

    public final List<GraphRequest> r() {
        return this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return x((GraphRequest) obj);
        }
        return false;
    }

    public int s() {
        return this.d.size();
    }

    public final int t() {
        return this.b;
    }

    public GraphRequest y(int i) {
        return this.d.remove(i);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: z, reason: from bridge method before code generation */
    public GraphRequest set(int i, GraphRequest graphRequest) {
        wh.p.g(graphRequest, "element");
        return this.d.set(i, graphRequest);
    }

    public /* bridge */ boolean g(GraphRequest graphRequest) {
        return super.contains(graphRequest);
    }

    public final List<z> h() {
        return i();
    }

    public final x j() {
        return l();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return s();
    }

    public /* bridge */ int u(GraphRequest graphRequest) {
        return super.indexOf(graphRequest);
    }

    public /* bridge */ int v(GraphRequest graphRequest) {
        return super.lastIndexOf(graphRequest);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public final /* bridge */ GraphRequest remove(int i) {
        return y(i);
    }

    public /* bridge */ boolean x(GraphRequest graphRequest) {
        return super.remove(graphRequest);
    }

    public y(GraphRequest... graphRequestArr) {
        wh.p.g(graphRequestArr, "requests");
        this.c = String.valueOf(Integer.valueOf(h.incrementAndGet()));
        this.e = new ArrayList();
        this.d = new ArrayList(jh.l.d(graphRequestArr));
    }
}
