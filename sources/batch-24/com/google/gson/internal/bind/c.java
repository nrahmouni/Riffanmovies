package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import q5.o;

/* JADX INFO: compiled from: TypeAdapterRuntimeTypeWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class c<T> extends o<T> {
    public final Gson a;
    public final o<T> b;
    public final Type c;

    public T b(JsonReader jsonReader) throws IOException {
        return (T) this.b.b(jsonReader);
    }

    public void d(JsonWriter jsonWriter, T t) throws IOException {
        o adapter = this.b;
        Type typeE = e(this.c, t);
        if (typeE != this.c) {
            adapter = this.a.getAdapter(v5.a.b(typeE));
            if (adapter instanceof ReflectiveTypeAdapterFactory.b) {
                o oVar = this.b;
                if (!(oVar instanceof ReflectiveTypeAdapterFactory.b)) {
                    adapter = oVar;
                }
            }
        }
        adapter.d(jsonWriter, t);
    }

    public final Type e(Type type, Object obj) {
        if (obj != null) {
            return (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type;
        }
        return type;
    }

    public c(Gson gson, o<T> oVar, Type type) {
        this.a = gson;
        this.b = oVar;
        this.c = type;
    }
}
