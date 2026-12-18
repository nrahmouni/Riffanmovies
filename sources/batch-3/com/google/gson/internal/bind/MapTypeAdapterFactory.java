package com.google.gson.internal.bind;

import com.bytedance.sdk.component.lEW.EO.vCE;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.$Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import q5.h;
import q5.l;
import q5.o;
import q5.p;
import s5.d;
import s5.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MapTypeAdapterFactory implements p {
    public final s5.b a;
    public final boolean b;

    public final class a<K, V> extends o<Map<K, V>> {
        public final o<K> a;
        public final o<V> b;
        public final e<? extends Map<K, V>> c;

        public a(Gson gson, Type type, o<K> oVar, Type type2, o<V> oVar2, e<? extends Map<K, V>> eVar) {
            this.a = new c(gson, oVar, type);
            this.b = new c(gson, oVar2, type2);
            this.c = eVar;
        }

        /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
        public void d(JsonWriter jsonWriter, Map<K, V> map) throws IOException {
            if (map == null) {
                jsonWriter.nullValue();
                return;
            }
            if (!MapTypeAdapterFactory.this.b) {
                jsonWriter.beginObject();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    jsonWriter.name(String.valueOf(entry.getKey()));
                    this.b.d(jsonWriter, entry.getValue());
                }
                jsonWriter.endObject();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i = 0;
            boolean z = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                h hVarC = this.a.c(entry2.getKey());
                arrayList.add(hVarC);
                arrayList2.add(entry2.getValue());
                z |= hVarC.g() || hVarC.i();
            }
            if (!z) {
                jsonWriter.beginObject();
                int size = arrayList.size();
                while (i < size) {
                    jsonWriter.name(e((h) arrayList.get(i)));
                    this.b.d(jsonWriter, arrayList2.get(i));
                    i++;
                }
                jsonWriter.endObject();
                return;
            }
            jsonWriter.beginArray();
            int size2 = arrayList.size();
            while (i < size2) {
                jsonWriter.beginArray();
                s5.h.b((h) arrayList.get(i), jsonWriter);
                this.b.d(jsonWriter, arrayList2.get(i));
                jsonWriter.endArray();
                i++;
            }
            jsonWriter.endArray();
        }

        public final String e(h hVar) {
            if (hVar.j()) {
                l lVarF = hVar.f();
                if (lVarF.u()) {
                    return String.valueOf(lVarF.q());
                }
                if (lVarF.s()) {
                    return Boolean.toString(lVarF.l());
                }
                if (lVarF.w()) {
                    return lVarF.r();
                }
                throw new AssertionError();
            }
            if (hVar.h()) {
                return "null";
            }
            throw new AssertionError();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public Map<K, V> b(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            vCE.1 r1 = (Map<K, V>) ((Map) this.c.construct());
            if (jsonTokenPeek == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    jsonReader.beginArray();
                    Object objB = this.a.b(jsonReader);
                    if (r1.put(objB, this.b.b(jsonReader)) == null) {
                        jsonReader.endArray();
                    } else {
                        throw new JsonSyntaxException("duplicate key: " + objB);
                    }
                }
                jsonReader.endArray();
            } else {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    d.INSTANCE.promoteNameToValue(jsonReader);
                    Object objB2 = this.a.b(jsonReader);
                    if (r1.put(objB2, this.b.b(jsonReader)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + objB2);
                    }
                }
                jsonReader.endObject();
            }
            return r1;
        }
    }

    public final o<?> b(Gson gson, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? TypeAdapters.f : gson.getAdapter(v5.a.b(type));
    }

    public MapTypeAdapterFactory(s5.b bVar, boolean z) {
        this.a = bVar;
        this.b = z;
    }

    public <T> o<T> a(Gson gson, v5.a<T> aVar) {
        Type type = aVar.getType();
        if (!Map.class.isAssignableFrom(aVar.c())) {
            return null;
        }
        Type[] typeArrJ = $Gson.Types.j(type, $Gson.Types.k(type));
        return new a(gson, typeArrJ[0], b(gson, typeArrJ[0]), typeArrJ[1], gson.getAdapter(v5.a.b(typeArrJ[1])), this.a.a(aVar));
    }
}
