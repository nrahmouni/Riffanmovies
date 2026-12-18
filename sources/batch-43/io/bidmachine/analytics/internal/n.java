package io.bidmachine.analytics.internal;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class n {
    private final a a;
    private final a b;
    private final ih.h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ih.h f198d;

    public static final class a {
        private final List<String> a;
        private final List<String> b;
        private final List<String> c;

        public a() {
            this(null, null, null, 7, null);
        }

        public final a a(List<String> list, List<String> list2, List<String> list3) {
            return new a(list, list2, list3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return wh.p.b(this.a, aVar.a) && wh.p.b(this.b, aVar.b) && wh.p.b(this.c, aVar.c);
        }

        public a(List<String> list, List<String> list2, List<String> list3) {
            this.a = list;
            this.b = list2;
            this.c = list3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a a(a aVar, List list, List list2, List list3, int i, Object obj) {
            if ((i & 1) != 0) {
                list = aVar.a;
            }
            if ((i & 2) != 0) {
                list2 = aVar.b;
            }
            if ((i & 4) != 0) {
                list3 = aVar.c;
            }
            return aVar.a(list, list2, list3);
        }

        public final List<String> b() {
            return this.c;
        }

        public final List<String> c() {
            return this.b;
        }

        public final boolean d() {
            return this.a.isEmpty() && this.b.isEmpty() && this.c.isEmpty();
        }

        public int hashCode() {
            return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        }

        public /* synthetic */ a(List list, List list2, List list3, int i, wh.i iVar) {
            this((i & 1) != 0 ? jh.s.h() : list, (i & 2) != 0 ? jh.s.h() : list2, (i & 4) != 0 ? jh.s.h() : list3);
        }

        public final List<String> a() {
            return this.a;
        }

        public String toString() {
            return super.toString();
        }
    }

    public static final class b extends Lambda implements vh.a<String> {
        public b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final String invoke() {
            return n.this.c().hashCode() + '_' + jh.b0.f0(jh.s.k(new Integer[]{Integer.valueOf(n.this.b().a().size()), Integer.valueOf(n.this.b().c().size()), Integer.valueOf(n.this.b().b().size()), Integer.valueOf(n.this.d().a().size()), Integer.valueOf(n.this.d().c().size()), Integer.valueOf(n.this.d().b().size())}), "_", null, null, 0, null, null, 62, null);
        }
    }

    public static final class c extends Lambda implements vh.a<String> {
        public c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final String invoke() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            n nVar = n.this;
            jSONObject.put("iaa", new JSONArray((Collection) nVar.b().a()));
            jSONObject.put("iah", new JSONArray((Collection) nVar.b().c()));
            jSONObject.put("iad", new JSONArray((Collection) nVar.b().b()));
            jSONObject.put("sua", new JSONArray((Collection) nVar.d().a()));
            jSONObject.put("suh", new JSONArray((Collection) nVar.d().c()));
            jSONObject.put("sud", new JSONArray((Collection) nVar.d().b()));
            return jSONObject.toString();
        }
    }

    public n() {
        this(null, null, 3, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return wh.p.b(this.a, nVar.a) && wh.p.b(this.b, nVar.b);
    }

    public n(a aVar, a aVar2) {
        this.a = aVar;
        this.b = aVar2;
        this.c = kotlin.b.b(new c());
        this.f198d = kotlin.b.b(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String c() {
        return (String) this.c.getValue();
    }

    public final String a() {
        return (String) this.f198d.getValue();
    }

    public final a b() {
        return this.a;
    }

    public final a d() {
        return this.b;
    }

    public final boolean e() {
        return this.a.d() && this.b.d();
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public /* synthetic */ n(a aVar, a aVar2, int i, wh.i iVar) {
        this((i & 1) != 0 ? new a(null, null, null, 7, null) : aVar, (i & 2) != 0 ? new a(null, null, null, 7, null) : aVar2);
    }

    public String toString() {
        return c();
    }
}
