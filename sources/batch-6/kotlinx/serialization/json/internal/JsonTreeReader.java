package kotlinx.serialization.json.internal;

import ih.s;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import wh.p;
import wi.e;
import wi.m;
import xi.a;

/* JADX INFO: compiled from: JsonTreeReader.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class JsonTreeReader {
    public final a a;
    public final boolean b;
    public int c;

    public JsonTreeReader(e eVar, a aVar) {
        p.g(eVar, "configuration");
        p.g(aVar, "lexer");
        this.a = aVar;
        this.b = eVar.l();
    }

    public final b e() {
        byte bE = this.a.E();
        if (bE == 1) {
            return j(true);
        }
        if (bE == 0) {
            return j(false);
        }
        if (bE == 6) {
            int i = this.c + 1;
            this.c = i;
            b bVarG = i == 200 ? g() : i();
            this.c--;
            return bVarG;
        }
        if (bE == 8) {
            return f();
        }
        a.y(this.a, "Cannot begin reading element, unexpected token: " + ((int) bE), 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final b f() {
        byte bM = this.a.m();
        if (this.a.E() == 4) {
            a.y(this.a, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        ArrayList arrayList = new ArrayList();
        while (this.a.f()) {
            arrayList.add(e());
            bM = this.a.m();
            if (bM != 4) {
                a aVar = this.a;
                boolean z = bM == 9;
                int iA = a.a(aVar);
                if (!z) {
                    a.y(aVar, "Expected end of the array or comma", iA, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bM == 8) {
            this.a.n((byte) 9);
        } else if (bM == 4) {
            a.y(this.a, "Unexpected trailing comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        return new kotlinx.serialization.json.a(arrayList);
    }

    public final b g() {
        return (b) kotlin.a.b(new ih.a(new JsonTreeReader$readDeepRecursive$1(this, null)), s.a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0072 */
    /* JADX WARN: Code duplicated, block: B:21:0x0076 */
    /* JADX WARN: Code duplicated, block: B:22:0x007d */
    /* JADX WARN: Code duplicated, block: B:25:0x009b */
    /* JADX WARN: Code duplicated, block: B:26:0x009c */
    /* JADX WARN: Code duplicated, block: B:29:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:30:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:31:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:33:0x00ca */
    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009c -> B:27:0x00a6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
        ny4cht.kjvsq2: Regions stack size limit reached
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        */
    public final java.lang.Object h(ih.b<ih.s, kotlinx.serialization.json.b> r21, mh.c<? super kotlinx.serialization.json.b> r22) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.JsonTreeReader.h(ih.b, mh.c):java.lang.Object");
    }

    public final b i() {
        byte bN = this.a.n((byte) 6);
        if (this.a.E() == 4) {
            a.y(this.a, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (this.a.f()) {
            String strS = this.b ? this.a.s() : this.a.q();
            this.a.n((byte) 5);
            linkedHashMap.put(strS, e());
            bN = this.a.m();
            if (bN != 4) {
                if (bN == 7) {
                    break;
                }
                a.y(this.a, "Expected end of the object or comma", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        }
        if (bN == 6) {
            this.a.n((byte) 7);
        } else if (bN == 4) {
            a.y(this.a, "Unexpected trailing comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        return new JsonObject(linkedHashMap);
    }

    public final c j(boolean z) {
        String strS = (this.b || !z) ? this.a.s() : this.a.q();
        return (z || !p.b(strS, "null")) ? new m(strS, z) : JsonNull.c;
    }
}
