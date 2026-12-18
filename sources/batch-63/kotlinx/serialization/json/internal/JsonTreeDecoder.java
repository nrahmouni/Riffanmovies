package kotlinx.serialization.json.internal;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jh.p0;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.b;
import ti.d;
import ti.f;
import ti.h;
import vi.q0;
import wh.i;
import wh.p;
import wi.a;
import wi.t;
import xi.c;
import xi.w;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class JsonTreeDecoder extends c {
    public final JsonObject f;
    public final String g;
    public final f h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10j;

    public /* synthetic */ JsonTreeDecoder(a aVar, JsonObject jsonObject, String str, f fVar, int i, i iVar) {
        this(aVar, jsonObject, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : fVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonTreeDecoder(a aVar, JsonObject jsonObject, String str, f fVar) {
        super(aVar, jsonObject, null);
        p.g(aVar, "json");
        p.g(jsonObject, "value");
        this.f = jsonObject;
        this.g = str;
        this.h = fVar;
    }

    public boolean G() {
        return !this.f10j && super.G();
    }

    public String a0(f fVar, int i) {
        Object next;
        Integer num;
        p.g(fVar, "desc");
        String strF = fVar.f(i);
        if (!((c) this).e.j() || s0().keySet().contains(strF)) {
            return strF;
        }
        Map map = (Map) t.a(d()).b(fVar, JsonNamesMapKt.c(), new JsonTreeDecoder$elementName$alternativeNamesMap$1(fVar));
        Iterator it = s0().keySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            num = (Integer) map.get((String) next);
        } while (!(num != null && num.intValue() == i));
        String str = (String) next;
        return str == null ? strF : str;
    }

    public ui.c b(f fVar) {
        p.g(fVar, "descriptor");
        return fVar == this.h ? this : super.b(fVar);
    }

    public void c(f fVar) {
        Set setH;
        p.g(fVar, "descriptor");
        if (((c) this).e.g() || (fVar.getKind() instanceof d)) {
            return;
        }
        if (((c) this).e.j()) {
            Set setA = q0.a(fVar);
            Map map = (Map) t.a(d()).a(fVar, JsonNamesMapKt.c());
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = p0.b();
            }
            setH = jh.q0.h(setA, setKeySet);
        } else {
            setH = q0.a(fVar);
        }
        for (String str : s0().keySet()) {
            if (!setH.contains(str) && !p.b(str, this.g)) {
                throw w.g(str, s0().toString());
            }
        }
    }

    public b e0(String str) {
        p.g(str, "tag");
        return (b) kotlin.collections.a.i(s0(), str);
    }

    public int p(f fVar) {
        p.g(fVar, "descriptor");
        while (this.i < fVar.e()) {
            int i = this.i;
            this.i = i + 1;
            String strB0 = b0(fVar, i);
            int i2 = this.i - 1;
            this.f10j = false;
            if (s0().containsKey(strB0) || u0(fVar, i2)) {
                if (!((c) this).e.d() || !v0(fVar, i2, strB0)) {
                    return i2;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: w0, reason: from bridge method before code generation */
    public JsonObject s0() {
        return this.f;
    }

    public final boolean u0(f fVar, int i) {
        boolean z;
        if (!d().e().f() && !fVar.i(i) && fVar.d(i).b()) {
            z = true;
        } else {
            z = false;
        }
        this.f10j = z;
        return z;
    }

    public final boolean v0(f fVar, int i, String str) {
        kotlinx.serialization.json.c cVar;
        a aVarD = d();
        f fVarD = fVar.d(i);
        if (!fVarD.b() && (e0(str) instanceof JsonNull)) {
            return true;
        }
        if (p.b(fVarD.getKind(), h.b.a)) {
            b bVarE0 = e0(str);
            String strF = null;
            if (bVarE0 instanceof kotlinx.serialization.json.c) {
                cVar = (kotlinx.serialization.json.c) bVarE0;
            } else {
                cVar = null;
            }
            if (cVar != null) {
                strF = wi.h.f(cVar);
            }
            if (strF != null && JsonNamesMapKt.d(fVarD, aVarD, strF) == -3) {
                return true;
            }
        }
        return false;
    }
}
