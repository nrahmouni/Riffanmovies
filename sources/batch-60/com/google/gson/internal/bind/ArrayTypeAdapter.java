package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.internal.$Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import q5.o;
import q5.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class ArrayTypeAdapter<E> extends o<Object> {
    public static final p c = new p() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        public <T> o<T> a(Gson gson, v5.a<T> aVar) {
            Type type = aVar.getType();
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type typeG = $Gson.Types.g(type);
            return new ArrayTypeAdapter(gson, gson.getAdapter(v5.a.b(typeG)), $Gson.Types.k(typeG));
        }
    };
    public final Class<E> a;
    public final o<E> b;

    public void d(JsonWriter jsonWriter, Object obj) throws IOException {
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginArray();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.b.d(jsonWriter, Array.get(obj, i));
        }
        jsonWriter.endArray();
    }

    public ArrayTypeAdapter(Gson gson, o<E> oVar, Class<E> cls) {
        this.b = new c(gson, oVar, cls);
        this.a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object b(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(this.b.b(jsonReader));
        }
        jsonReader.endArray();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.a, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }
}
