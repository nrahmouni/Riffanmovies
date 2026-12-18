package vi;

/* JADX INFO: compiled from: NullableSerializer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f1<T> implements ri.b<T> {
    public final ri.b<T> a;
    public final ti.f b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && wh.p.b(wh.s.b(f1.class), wh.s.b(obj.getClass())) && wh.p.b(this.a, ((f1) obj).a);
    }

    public f1(ri.b<T> bVar) {
        wh.p.g(bVar, "serializer");
        this.a = bVar;
        this.b = new t1(bVar.getDescriptor());
    }

    public T deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return eVar.G() ? (T) eVar.e(this.a) : (T) eVar.h();
    }

    public ti.f getDescriptor() {
        return this.b;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public void serialize(ui.f fVar, T t) {
        wh.p.g(fVar, "encoder");
        if (t == null) {
            fVar.x();
        } else {
            fVar.C();
            fVar.j(this.a, t);
        }
    }
}
