package vi;

/* JADX INFO: compiled from: InlineClassDescriptor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class m0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: InlineClassDescriptor.kt */
    public static final class a<T> implements g0<T> {
        public final /* synthetic */ ri.b<T> a;

        /* JADX WARN: Multi-variable type inference failed */
        public ri.b<?>[] childSerializers() {
            return new ri.b[]{this.a};
        }

        public a(ri.b<T> bVar) {
            this.a = bVar;
        }

        public T deserialize(ui.e eVar) {
            wh.p.g(eVar, "decoder");
            throw new IllegalStateException("unsupported".toString());
        }

        public ti.f getDescriptor() {
            throw new IllegalStateException("unsupported".toString());
        }

        public void serialize(ui.f fVar, T t3) {
            wh.p.g(fVar, "encoder");
            throw new IllegalStateException("unsupported".toString());
        }

        public ri.b<?>[] typeParametersSerializers() {
            return g0.a.a(this);
        }
    }

    public static final <T> ti.f a(String str, ri.b<T> bVar) {
        wh.p.g(str, "name");
        wh.p.g(bVar, "primitiveSerializer");
        return new l0(str, new a(bVar));
    }
}
