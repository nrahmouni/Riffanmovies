package vi;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class f<E> extends v<E, List<? extends E>, ArrayList<E>> {
    public final ti.f b;

    @Override // vi.a
    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public List<E> l(ArrayList<E> arrayList) {
        wh.p.g(arrayList, "<this>");
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ri.b<E> bVar) {
        super(bVar);
        wh.p.g(bVar, "element");
        this.b = new e(bVar.getDescriptor());
    }

    @Override // vi.u
    public ti.f getDescriptor() {
        return this.b;
    }

    @Override // vi.u
    public void insert(ArrayList<E> arrayList, int i, E e) {
        wh.p.g(arrayList, "<this>");
        arrayList.add(i, e);
    }

    @Override // vi.a
    /* JADX INFO: renamed from: p, reason: from bridge method before code generation */
    public ArrayList<E> a() {
        return new ArrayList<>();
    }

    @Override // vi.a
    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public int b(ArrayList<E> arrayList) {
        wh.p.g(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // vi.a
    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void c(ArrayList<E> arrayList, int i) {
        wh.p.g(arrayList, "<this>");
        arrayList.ensureCapacity(i);
    }

    @Override // vi.a
    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public ArrayList<E> k(List<? extends E> list) {
        wh.p.g(list, "<this>");
        ArrayList<E> arrayList = list instanceof ArrayList ? (ArrayList) list : null;
        return arrayList == null ? new ArrayList<>(list) : arrayList;
    }
}
