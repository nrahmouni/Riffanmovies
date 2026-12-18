package com.google.gson.internal.bind;

import com.bykv.vk.openvk.preload.a.b.g;
import com.google.gson.Gson;
import com.google.gson.internal.$Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import q5.o;
import q5.p;
import s5.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class CollectionTypeAdapterFactory implements p {
    public final s5.b a;

    public static final class a<E> extends o<Collection<E>> {
        public final o<E> a;
        public final e<? extends Collection<E>> b;

        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Collection<E> collection) throws IOException {
            if (collection == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginArray();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.a.d(jsonWriter, it.next());
            }
            jsonWriter.endArray();
        }

        public a(Gson gson, Type type, o<E> oVar, e<? extends Collection<E>> eVar) {
            this.a = new c(gson, oVar, type);
            this.b = eVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public Collection<E> b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            g.a aVar = (Collection<E>) ((Collection) this.b.construct());
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                aVar.add(this.a.b(jsonReader));
            }
            jsonReader.endArray();
            return aVar;
        }
    }

    public CollectionTypeAdapterFactory(s5.b bVar) {
        this.a = bVar;
    }

    public <T> o<T> a(Gson gson, v5.a<T> aVar) {
        Type type = aVar.getType();
        Class clsC = aVar.c();
        if (!Collection.class.isAssignableFrom(clsC)) {
            return null;
        }
        Type typeH = $Gson.Types.h(type, clsC);
        return new a(gson, typeH, gson.getAdapter(v5.a.b(typeH)), this.a.a(aVar));
    }
}
