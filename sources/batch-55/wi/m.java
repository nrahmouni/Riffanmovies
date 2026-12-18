package wi;

import xi.o0;

/* JADX INFO: compiled from: JsonElement.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class m extends kotlinx.serialization.json.c {
    public final boolean c;
    public final String d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !wh.p.b(wh.s.b(m.class), wh.s.b(obj.getClass()))) {
            return false;
        }
        m mVar = (m) obj;
        return f() == mVar.f() && wh.p.b(e(), mVar.e());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Object obj, boolean z2) {
        super(null);
        wh.p.g(obj, "body");
        this.c = z2;
        this.d = obj.toString();
    }

    public String e() {
        return this.d;
    }

    public boolean f() {
        return this.c;
    }

    public int hashCode() {
        return (Boolean.hashCode(f()) * 31) + e().hashCode();
    }

    public String toString() {
        if (f()) {
            StringBuilder sb = new StringBuilder();
            o0.c(sb, e());
            String string = sb.toString();
            wh.p.f(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }
        return e();
    }
}
