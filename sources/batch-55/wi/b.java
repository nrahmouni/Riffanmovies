package wi;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlinx.serialization.json.JsonElementSerializer;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b implements ri.b<kotlinx.serialization.json.a> {
    public static final b a = new b();
    public static final ti.f b = a.b;

    /* JADX INFO: compiled from: JsonElementSerializers.kt */
    public static final class a implements ti.f {
        public static final a b = new a();
        public static final String c = "kotlinx.serialization.json.JsonArray";
        public final /* synthetic */ ti.f a = si.a.h(JsonElementSerializer.a).getDescriptor();

        public boolean b() {
            return this.a.b();
        }

        public int c(String str) {
            wh.p.g(str, "name");
            return this.a.c(str);
        }

        public ti.f d(int i) {
            return this.a.d(i);
        }

        public int e() {
            return this.a.e();
        }

        public String f(int i) {
            return this.a.f(i);
        }

        public List<Annotation> g(int i) {
            return this.a.g(i);
        }

        public List<Annotation> getAnnotations() {
            return this.a.getAnnotations();
        }

        public ti.h getKind() {
            return this.a.getKind();
        }

        public boolean i(int i) {
            return this.a.i(i);
        }

        public boolean isInline() {
            return this.a.isInline();
        }

        public String h() {
            return c;
        }
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public kotlinx.serialization.json.a deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        i.b(eVar);
        return new kotlinx.serialization.json.a((List) si.a.h(JsonElementSerializer.a).deserialize(eVar));
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public void serialize(ui.f fVar, kotlinx.serialization.json.a aVar) {
        wh.p.g(fVar, "encoder");
        wh.p.g(aVar, "value");
        i.c(fVar);
        si.a.h(JsonElementSerializer.a).serialize(fVar, aVar);
    }

    public ti.f getDescriptor() {
        return b;
    }
}
