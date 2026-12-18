package wi;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.JsonObject;
import wh.v;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class r implements ri.b<JsonObject> {
    public static final r a = new r();
    public static final ti.f b = a.b;

    /* JADX INFO: compiled from: JsonElementSerializers.kt */
    public static final class a implements ti.f {
        public static final a b = new a();
        public static final String c = "kotlinx.serialization.json.JsonObject";
        public final /* synthetic */ ti.f a = si.a.k(si.a.H(v.a), JsonElementSerializer.a).getDescriptor();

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
    public JsonObject deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        i.b(eVar);
        return new JsonObject((Map) si.a.k(si.a.H(v.a), JsonElementSerializer.a).deserialize(eVar));
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public void serialize(ui.f fVar, JsonObject jsonObject) {
        wh.p.g(fVar, "encoder");
        wh.p.g(jsonObject, "value");
        i.c(fVar);
        si.a.k(si.a.H(v.a), JsonElementSerializer.a).serialize(fVar, jsonObject);
    }

    public ti.f getDescriptor() {
        return b;
    }
}
