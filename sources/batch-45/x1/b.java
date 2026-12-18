package x1;

import androidx.annotation.RestrictTo;
import com.facebook.appevents.ml.ModelManager;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import jh.p0;
import kotlin.Pair;
import wh.p;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class b {
    public static final a m = new a(null);
    public static final Map<String, String> n = kotlin.collections.a.j(new Pair[]{ih.i.a("embedding.weight", "embed.weight"), ih.i.a("dense1.weight", "fc1.weight"), ih.i.a("dense2.weight", "fc2.weight"), ih.i.a("dense3.weight", "fc3.weight"), ih.i.a("dense1.bias", "fc1.bias"), ih.i.a("dense2.bias", "fc2.bias"), ih.i.a("dense3.bias", "fc3.bias")});
    public final x1.a a;
    public final x1.a b;
    public final x1.a c;
    public final x1.a d;
    public final x1.a e;
    public final x1.a f;
    public final x1.a g;
    public final x1.a h;
    public final x1.a i;
    public final x1.a j;
    public final x1.a k;
    public final Map<String, x1.a> l;

    /* JADX INFO: compiled from: Model.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final b a(File file) {
            p.g(file, "file");
            Map<String, x1.a> mapB = b(file);
            wh.i iVar = null;
            if (mapB == null) {
                return null;
            }
            try {
                return new b(mapB, iVar);
            } catch (Exception unused) {
                return null;
            }
        }

        public final Map<String, x1.a> b(File file) {
            Map<String, x1.a> mapC = i.c(file);
            if (mapC == null) {
                return null;
            }
            HashMap map = new HashMap();
            Map mapA = b.a();
            for (Map.Entry<String, x1.a> entry : mapC.entrySet()) {
                String key = entry.getKey();
                if (mapA.containsKey(entry.getKey()) && (key = (String) mapA.get(entry.getKey())) == null) {
                    return null;
                }
                map.put(key, entry.getValue());
            }
            return map;
        }
    }

    public b(Map<String, x1.a> map) {
        x1.a aVar = map.get("embed.weight");
        if (aVar == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.a = aVar;
        h hVar = h.a;
        x1.a aVar2 = map.get("convs.0.weight");
        if (aVar2 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.b = h.l(aVar2);
        x1.a aVar3 = map.get("convs.1.weight");
        if (aVar3 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.c = h.l(aVar3);
        x1.a aVar4 = map.get("convs.2.weight");
        if (aVar4 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.d = h.l(aVar4);
        x1.a aVar5 = map.get("convs.0.bias");
        if (aVar5 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.e = aVar5;
        x1.a aVar6 = map.get("convs.1.bias");
        if (aVar6 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.f = aVar6;
        x1.a aVar7 = map.get("convs.2.bias");
        if (aVar7 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.g = aVar7;
        x1.a aVar8 = map.get("fc1.weight");
        if (aVar8 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.h = h.k(aVar8);
        x1.a aVar9 = map.get("fc2.weight");
        if (aVar9 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.i = h.k(aVar9);
        x1.a aVar10 = map.get("fc1.bias");
        if (aVar10 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.j = aVar10;
        x1.a aVar11 = map.get("fc2.bias");
        if (aVar11 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.k = aVar11;
        this.l = new HashMap();
        for (String str : p0.f(new String[]{ModelManager.Task.MTML_INTEGRITY_DETECT.toKey(), ModelManager.Task.MTML_APP_EVENT_PREDICTION.toKey()})) {
            String strP = p.p(str, ".weight");
            String strP2 = p.p(str, ".bias");
            x1.a aVar12 = map.get(strP);
            x1.a aVar13 = map.get(strP2);
            if (aVar12 != null) {
                this.l.put(strP, h.k(aVar12));
            }
            if (aVar13 != null) {
                this.l.put(strP2, aVar13);
            }
        }
    }

    public /* synthetic */ b(Map map, wh.i iVar) {
        this(map);
    }

    public static final /* synthetic */ Map a() {
        if (g2.a.d(b.class)) {
            return null;
        }
        try {
            return n;
        } catch (Throwable th) {
            g2.a.b(th, b.class);
            return null;
        }
    }

    public final x1.a b(x1.a aVar, String[] strArr, String str) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            p.g(aVar, "dense");
            p.g(strArr, "texts");
            p.g(str, "task");
            h hVar = h.a;
            x1.a aVarC = h.c(h.e(strArr, 128, this.a), this.b);
            h.a(aVarC, this.e);
            h.i(aVarC);
            x1.a aVarC2 = h.c(aVarC, this.c);
            h.a(aVarC2, this.f);
            h.i(aVarC2);
            x1.a aVarG = h.g(aVarC2, 2);
            x1.a aVarC3 = h.c(aVarG, this.d);
            h.a(aVarC3, this.g);
            h.i(aVarC3);
            x1.a aVarG2 = h.g(aVarC, aVarC.b(1));
            x1.a aVarG3 = h.g(aVarG, aVarG.b(1));
            x1.a aVarG4 = h.g(aVarC3, aVarC3.b(1));
            h.f(aVarG2, 1);
            h.f(aVarG3, 1);
            h.f(aVarG4, 1);
            x1.a aVarD = h.d(h.b(new x1.a[]{aVarG2, aVarG3, aVarG4, aVar}), this.h, this.j);
            h.i(aVarD);
            x1.a aVarD2 = h.d(aVarD, this.i, this.k);
            h.i(aVarD2);
            x1.a aVar2 = this.l.get(p.p(str, ".weight"));
            x1.a aVar3 = this.l.get(p.p(str, ".bias"));
            if (aVar2 != null && aVar3 != null) {
                x1.a aVarD3 = h.d(aVarD2, aVar2, aVar3);
                h.j(aVarD3);
                return aVarD3;
            }
            return null;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }
}
