package vi;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class s1<ElementKlass, Element extends ElementKlass> extends u<Element, Element[], ArrayList<Element>> {
    public final di.c<ElementKlass> b;
    public final ti.f c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(di.c<ElementKlass> cVar, ri.b<Element> bVar) {
        super(bVar, null);
        wh.p.g(cVar, "kClass");
        wh.p.g(bVar, "eSerializer");
        this.b = cVar;
        this.c = new d(bVar.getDescriptor());
    }

    public ti.f getDescriptor() {
        return this.c;
    }

    public void insert(ArrayList<Element> arrayList, int i, Element element) {
        wh.p.g(arrayList, "<this>");
        arrayList.add(i, element);
    }

    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public ArrayList<Element> a() {
        return new ArrayList<>();
    }

    /* JADX INFO: renamed from: o, reason: from bridge method before code generation */
    public int b(ArrayList<Element> arrayList) {
        wh.p.g(arrayList, "<this>");
        return arrayList.size();
    }

    /* JADX INFO: renamed from: p, reason: from bridge method before code generation */
    public void c(ArrayList<Element> arrayList, int i) {
        wh.p.g(arrayList, "<this>");
        arrayList.ensureCapacity(i);
    }

    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public Iterator<Element> d(Element[] elementArr) {
        wh.p.g(elementArr, "<this>");
        return wh.b.a(elementArr);
    }

    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public int e(Element[] elementArr) {
        wh.p.g(elementArr, "<this>");
        return elementArr.length;
    }

    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public ArrayList<Element> k(Element[] elementArr) {
        wh.p.g(elementArr, "<this>");
        return new ArrayList<>(jh.l.d(elementArr));
    }

    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public Element[] l(ArrayList<Element> arrayList) {
        wh.p.g(arrayList, "<this>");
        return (Element[]) i1.n(arrayList, this.b);
    }
}
