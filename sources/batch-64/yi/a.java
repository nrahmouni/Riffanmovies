package yi;

import java.util.List;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: SerializersModule.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: yi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SerializersModule.kt */
    public static final class C0003a extends a {
        public final ri.b<?> a;

        @Override // yi.a
        public ri.b<?> a(List<? extends ri.b<?>> list) {
            p.g(list, "typeArgumentsSerializers");
            return this.a;
        }

        public final ri.b<?> b() {
            return this.a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof C0003a) && p.b(((C0003a) obj).a, this.a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    /* JADX INFO: compiled from: SerializersModule.kt */
    public static final class b extends a {
        public final l<List<? extends ri.b<?>>, ri.b<?>> a;

        @Override // yi.a
        public ri.b<?> a(List<? extends ri.b<?>> list) {
            p.g(list, "typeArgumentsSerializers");
            return (ri.b) this.a.invoke(list);
        }

        public final l<List<? extends ri.b<?>>, ri.b<?>> b() {
            return this.a;
        }
    }

    public abstract ri.b<?> a(List<? extends ri.b<?>> list);
}
