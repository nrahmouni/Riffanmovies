package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import q5.f;
import q5.g;
import q5.h;
import q5.m;
import q5.n;
import q5.o;
import q5.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class TreeTypeAdapter<T> extends o<T> {
    public final n<T> a;
    public final g<T> b;
    public final Gson c;
    public final v5.a<T> d;
    public final p e;
    public final TreeTypeAdapter<T>.b f = new b();
    public o<T> g;

    public static final class SingleTypeFactory implements p {
        public final v5.a<?> a;
        public final boolean b;
        public final Class<?> c;
        public final n<?> d;
        public final g<?> e;

        public <T> o<T> a(Gson gson, v5.a<T> aVar) {
            boolean zIsAssignableFrom;
            v5.a<?> aVar2 = this.a;
            if (aVar2 != null) {
                zIsAssignableFrom = aVar2.equals(aVar) || (this.b && this.a.getType() == aVar.c());
            } else {
                zIsAssignableFrom = this.c.isAssignableFrom(aVar.c());
            }
            if (zIsAssignableFrom) {
                return new TreeTypeAdapter(this.d, this.e, gson, aVar, this);
            }
            return null;
        }

        public SingleTypeFactory(Object obj, v5.a<?> aVar, boolean z, Class<?> cls) {
            n<?> nVar;
            boolean z2;
            if (obj instanceof n) {
                nVar = (n) obj;
            } else {
                nVar = null;
            }
            this.d = nVar;
            g<?> gVar = obj instanceof g ? (g) obj : null;
            this.e = gVar;
            if (nVar == null && gVar == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            s5.a.a(z2);
            this.a = aVar;
            this.b = z;
            this.c = cls;
        }
    }

    public final class b implements m, f {
        public b() {
        }
    }

    public static p g(Class<?> cls, Object obj) {
        return new SingleTypeFactory(obj, null, false, cls);
    }

    public T b(JsonReader jsonReader) throws IOException {
        if (this.b == null) {
            return (T) e().b(jsonReader);
        }
        h hVarA = s5.h.a(jsonReader);
        if (hVarA.h()) {
            return null;
        }
        return (T) this.b.a(hVarA, this.d.getType(), this.f);
    }

    public void d(JsonWriter jsonWriter, T t) throws IOException {
        n<T> nVar = this.a;
        if (nVar == null) {
            e().d(jsonWriter, t);
        } else if (t == null) {
            jsonWriter.nullValue();
        } else {
            s5.h.b(nVar.a(t, this.d.getType(), this.f), jsonWriter);
        }
    }

    public final o<T> e() {
        o<T> oVar = this.g;
        if (oVar != null) {
            return oVar;
        }
        o<T> delegateAdapter = this.c.getDelegateAdapter(this.e, this.d);
        this.g = delegateAdapter;
        return delegateAdapter;
    }

    public TreeTypeAdapter(n<T> nVar, g<T> gVar, Gson gson, v5.a<T> aVar, p pVar) {
        this.a = nVar;
        this.b = gVar;
        this.c = gson;
        this.d = aVar;
        this.e = pVar;
    }

    public static p f(v5.a<?> aVar, Object obj) {
        boolean z;
        if (aVar.getType() == aVar.c()) {
            z = true;
        } else {
            z = false;
        }
        return new SingleTypeFactory(obj, aVar, z, null);
    }
}
