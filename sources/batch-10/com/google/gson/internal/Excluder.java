package com.google.gson.internal;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import q5.b;
import q5.c;
import q5.o;
import q5.p;
import r5.d;
import r5.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Excluder implements p, Cloneable {
    public static final Excluder g = new Excluder();
    public boolean d;
    public double a = -1.0d;
    public int b = 136;
    public boolean c = true;
    public List<b> e = Collections.emptyList();
    public List<b> f = Collections.emptyList();

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> extends o<T> {
        public o<T> a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ Gson d;
        public final /* synthetic */ v5.a e;

        public a(boolean z, boolean z2, Gson gson, v5.a aVar) {
            this.b = z;
            this.c = z2;
            this.d = gson;
            this.e = aVar;
        }

        public T b(JsonReader jsonReader) throws IOException {
            if (!this.b) {
                return (T) e().b(jsonReader);
            }
            jsonReader.skipValue();
            return null;
        }

        public void d(JsonWriter jsonWriter, T t) throws IOException {
            if (this.c) {
                jsonWriter.nullValue();
            } else {
                e().d(jsonWriter, t);
            }
        }

        public final o<T> e() {
            o<T> oVar = this.a;
            if (oVar != null) {
                return oVar;
            }
            o<T> delegateAdapter = this.d.getDelegateAdapter(Excluder.this, this.e);
            this.a = delegateAdapter;
            return delegateAdapter;
        }
    }

    public final boolean e(Class<?> cls) {
        if (this.a == -1.0d || o((d) cls.getAnnotation(d.class), (e) cls.getAnnotation(e.class))) {
            return (!this.c && k(cls)) || j(cls);
        }
        return true;
    }

    public final boolean f(Class<?> cls, boolean z) {
        Iterator<b> it = (z ? this.e : this.f).iterator();
        while (it.hasNext()) {
            if (it.next().a(cls)) {
                return true;
            }
        }
        return false;
    }

    public boolean g(Field field, boolean z) {
        r5.a aVar;
        if ((this.b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.a != -1.0d && !o((d) field.getAnnotation(d.class), (e) field.getAnnotation(e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.d && ((aVar = (r5.a) field.getAnnotation(r5.a.class)) == null || (!z ? aVar.deserialize() : aVar.serialize()))) {
            return true;
        }
        if ((!this.c && k(field.getType())) || j(field.getType())) {
            return true;
        }
        List<b> list = z ? this.e : this.f;
        if (list.isEmpty()) {
            return false;
        }
        c cVar = new c(field);
        Iterator<b> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().b(cVar)) {
                return true;
            }
        }
        return false;
    }

    public final boolean j(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    public final boolean m(d dVar) {
        return dVar == null || dVar.value() <= this.a;
    }

    public final boolean n(e eVar) {
        return eVar == null || eVar.value() > this.a;
    }

    public <T> o<T> a(Gson gson, v5.a<T> aVar) {
        boolean z;
        boolean z2;
        Class clsC = aVar.c();
        boolean zE = e(clsC);
        if (!zE && !f(clsC, true)) {
            z = false;
        } else {
            z = true;
        }
        if (!zE && !f(clsC, false)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z && !z2) {
            return null;
        }
        return new a(z2, z, gson, aVar);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public Excluder c() {
        Excluder excluderClone = clone();
        excluderClone.c = false;
        return excluderClone;
    }

    public boolean d(Class<?> cls, boolean z) {
        if (!e(cls) && !f(cls, z)) {
            return false;
        }
        return true;
    }

    public Excluder i() {
        Excluder excluderClone = clone();
        excluderClone.d = true;
        return excluderClone;
    }

    public final boolean k(Class<?> cls) {
        if (cls.isMemberClass() && !l(cls)) {
            return true;
        }
        return false;
    }

    public final boolean l(Class<?> cls) {
        if ((cls.getModifiers() & 8) != 0) {
            return true;
        }
        return false;
    }

    public final boolean o(d dVar, e eVar) {
        if (m(dVar) && n(eVar)) {
            return true;
        }
        return false;
    }

    public Excluder p(b bVar, boolean z, boolean z2) {
        Excluder excluderClone = clone();
        if (z) {
            ArrayList arrayList = new ArrayList(this.e);
            excluderClone.e = arrayList;
            arrayList.add(bVar);
        }
        if (z2) {
            ArrayList arrayList2 = new ArrayList(this.f);
            excluderClone.f = arrayList2;
            arrayList2.add(bVar);
        }
        return excluderClone;
    }

    public Excluder q(int... iArr) {
        Excluder excluderClone = clone();
        excluderClone.b = 0;
        for (int i : iArr) {
            excluderClone.b = i | excluderClone.b;
        }
        return excluderClone;
    }

    public Excluder r(double d) {
        Excluder excluderClone = clone();
        excluderClone.a = d;
        return excluderClone;
    }
}
