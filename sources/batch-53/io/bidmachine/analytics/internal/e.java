package io.bidmachine.analytics.internal;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class e extends g implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f162e = new Object();
    private final Map<a, b> f = new LinkedHashMap();
    private b g;

    public enum a {
        UNSPECIFIED,
        BANNER,
        INTERSTITIAL,
        REWARDED,
        NATIVE
    }

    public static final class b {
        private final int a;
        private final float b;
        private final String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f165d;

        public b(int i, float f, String str) {
            this.a = i;
            this.b = f;
            this.c = str;
            this.f165d = f * 1000;
        }

        public final b a(int i, float f, String str) {
            return new b(i, f, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && Float.compare(this.b, bVar.b) == 0 && wh.p.b(this.c, bVar.c);
        }

        public /* synthetic */ b(int i, float f, String str, int i2, wh.i iVar) {
            this((i2 & 1) != 0 ? 0 : i, f, str);
        }

        public static /* synthetic */ b a(b bVar, int i, float f, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = bVar.a;
            }
            if ((i2 & 2) != 0) {
                f = bVar.b;
            }
            if ((i2 & 4) != 0) {
                str = bVar.c;
            }
            return bVar.a(i, f, str);
        }

        public final float b() {
            return this.f165d;
        }

        public final String c() {
            return this.c;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.a) * 31) + Float.hashCode(this.b)) * 31) + this.c.hashCode();
        }

        public final int a() {
            return this.a;
        }

        public String toString() {
            return super.toString();
        }
    }

    public final b a(a aVar) {
        b bVar;
        synchronized (this.f162e) {
            bVar = this.f.get(aVar);
        }
        return bVar;
    }

    public final b b() {
        b bVar;
        synchronized (this.f162e) {
            bVar = this.g;
        }
        return bVar;
    }

    public abstract b b(Map<String, ? extends Object> map);

    public abstract a c(Map<String, ? extends Object> map);

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public void b(g.a aVar) {
        this.f161d = aVar.a();
    }

    public void f(Context context) {
        synchronized (this.f162e) {
            this.f.clear();
            this.g = null;
            ih.s sVar = ih.s.a;
        }
    }

    public void a(Map<String, ? extends Object> map) {
        b bVarB;
        f fVar = this.f161d;
        if (fVar != null) {
            fVar.a(map);
        }
        a aVarC = c(map);
        if (aVarC == null || (bVarB = b(map)) == null) {
            return;
        }
        synchronized (this.f162e) {
            b bVar = this.g;
            this.g = b.a(bVarB, (bVar != null ? bVar.a() : 0) + 1, 0.0f, null, 6, null);
            b bVar2 = this.f.get(aVarC);
            this.f.put(aVarC, bVar2 == null ? b.a(bVarB, 1, 0.0f, null, 6, null) : b.a(bVarB, bVar2.a() + 1, 0.0f, null, 6, null));
            ih.s sVar = ih.s.a;
        }
    }

    public void a(q0 q0Var) {
        f fVar = this.f161d;
        if (fVar != null) {
            fVar.a(q0Var);
        }
    }
}
