package wi;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class i {

    /* JADX INFO: compiled from: JsonElementSerializers.kt */
    public static final class a implements ti.f {
        public final ih.h a;

        public final ti.f a() {
            return (ti.f) this.a.getValue();
        }

        public int c(String str) {
            wh.p.g(str, "name");
            return a().c(str);
        }

        public a(vh.a<? extends ti.f> aVar) {
            this.a = kotlin.b.b(aVar);
        }

        public boolean b() {
            return ti.f.a.c(this);
        }

        public ti.f d(int i) {
            return a().d(i);
        }

        public int e() {
            return a().e();
        }

        public String f(int i) {
            return a().f(i);
        }

        public List<Annotation> g(int i) {
            return a().g(i);
        }

        public List<Annotation> getAnnotations() {
            return ti.f.a.a(this);
        }

        public ti.h getKind() {
            return a().getKind();
        }

        public String h() {
            return a().h();
        }

        public boolean i(int i) {
            return a().i(i);
        }

        public boolean isInline() {
            return ti.f.a.b(this);
        }
    }

    public static final f d(ui.e eVar) {
        wh.p.g(eVar, "<this>");
        f fVar = eVar instanceof f ? (f) eVar : null;
        if (fVar != null) {
            return fVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + wh.s.b(eVar.getClass()));
    }

    public static final j e(ui.f fVar) {
        wh.p.g(fVar, "<this>");
        j jVar = fVar instanceof j ? (j) fVar : null;
        if (jVar != null) {
            return jVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + wh.s.b(fVar.getClass()));
    }

    public static final ti.f f(vh.a<? extends ti.f> aVar) {
        return new a(aVar);
    }

    public static final void g(ui.e eVar) {
        d(eVar);
    }

    public static final void h(ui.f fVar) {
        e(fVar);
    }
}
