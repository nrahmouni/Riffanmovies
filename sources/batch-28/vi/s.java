package vi;

/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class s<T> implements v1<T> {
    public final vh.l<di.c<?>, ri.b<T>> a;
    public final a b;

    /* JADX INFO: compiled from: Caching.kt */
    public static final class a extends ClassValue<m<T>> {
        public final /* synthetic */ s<T> a;

        public a(s<T> sVar) {
            this.a = sVar;
        }

        @Override // java.lang.ClassValue
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public m<T> computeValue(Class<?> cls) {
            wh.p.g(cls, "type");
            return new m<>((ri.b) this.a.a.invoke(uh.a.c(cls)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s(vh.l<? super di.c<?>, ? extends ri.b<T>> lVar) {
        wh.p.g(lVar, "compute");
        this.a = lVar;
        this.b = c();
    }

    public ri.b<T> a(di.c<Object> cVar) {
        wh.p.g(cVar, "key");
        return this.b.get(uh.a.a(cVar)).a;
    }

    public final a c() {
        return new a(this);
    }
}
