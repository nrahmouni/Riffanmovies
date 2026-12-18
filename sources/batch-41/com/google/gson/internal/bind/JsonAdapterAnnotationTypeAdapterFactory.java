package com.google.gson.internal.bind;

import com.google.gson.Gson;
import q5.g;
import q5.n;
import q5.o;
import q5.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements p {
    public final s5.b a;

    public JsonAdapterAnnotationTypeAdapterFactory(s5.b bVar) {
        this.a = bVar;
    }

    public <T> o<T> a(Gson gson, v5.a<T> aVar) {
        r5.b bVar = (r5.b) aVar.c().getAnnotation(r5.b.class);
        if (bVar == null) {
            return null;
        }
        return (o<T>) b(this.a, gson, aVar, bVar);
    }

    public o<?> b(s5.b bVar, Gson gson, v5.a<?> aVar, r5.b bVar2) {
        n nVar;
        o<?> treeTypeAdapter;
        Object objConstruct = bVar.a(v5.a.a(bVar2.value())).construct();
        if (objConstruct instanceof o) {
            treeTypeAdapter = (o) objConstruct;
        } else if (objConstruct instanceof p) {
            treeTypeAdapter = ((p) objConstruct).a(gson, aVar);
        } else {
            boolean z = objConstruct instanceof n;
            if (!z && !(objConstruct instanceof g)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objConstruct.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            g gVar = null;
            if (z) {
                nVar = (n) objConstruct;
            } else {
                nVar = null;
            }
            if (objConstruct instanceof g) {
                gVar = (g) objConstruct;
            }
            treeTypeAdapter = new TreeTypeAdapter<>(nVar, gVar, gson, aVar, null);
        }
        if (treeTypeAdapter != null && bVar2.nullSafe()) {
            return treeTypeAdapter.a();
        }
        return treeTypeAdapter;
    }
}
