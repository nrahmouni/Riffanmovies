package com.unity3d.ads.injection;

import ih.i;
import java.util.Map;
import jh.k0;
import ki.h;
import ki.r;
import kotlin.b;
import kotlin.collections.a;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: Registry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class Registry {
    private final h<Map<EntryKey, ih.h<?>>> _services = r.a(a.h());

    public static /* synthetic */ Object get$default(Registry registry, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        p.g(str, "named");
        p.m(4, "T");
        EntryKey entryKey = new EntryKey(str, s.b(Object.class));
        ih.h<?> hVar = registry.getServices().get(entryKey);
        if (hVar != null) {
            Object value = hVar.getValue();
            p.m(1, "T");
            return value;
        }
        throw new IllegalStateException("No entry found for " + entryKey);
    }

    public static /* synthetic */ Object getOrNull$default(Registry registry, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        p.g(str, "named");
        p.m(4, "T");
        ih.h<?> hVar = registry.getServices().get(new EntryKey(str, s.b(Object.class)));
        if (hVar == null) {
            return null;
        }
        Object value = hVar.getValue();
        p.m(1, "T");
        return value;
    }

    public static /* synthetic */ EntryKey factory$default(Registry registry, String str, vh.a aVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        p.g(str, "named");
        p.g(aVar, "instance");
        p.m(4, "T");
        EntryKey entryKey = new EntryKey(str, s.b(Object.class));
        registry.add(entryKey, new Factory(aVar));
        return entryKey;
    }

    public static /* synthetic */ EntryKey single$default(Registry registry, String str, vh.a aVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        p.g(str, "named");
        p.g(aVar, "instance");
        p.m(4, "T");
        EntryKey entryKey = new EntryKey(str, s.b(Object.class));
        registry.add(entryKey, b.b(aVar));
        return entryKey;
    }

    public final <T> void add(EntryKey entryKey, ih.h<? extends T> hVar) {
        Object value;
        p.g(entryKey, "key");
        p.g(hVar, "instance");
        if (!(!getServices().containsKey(entryKey))) {
            throw new IllegalStateException("Cannot have identical entries.".toString());
        }
        h<Map<EntryKey, ih.h<?>>> hVar2 = this._services;
        do {
            value = hVar2.getValue();
        } while (!hVar2.a(value, a.o((Map) value, k0.f(i.a(entryKey, hVar)))));
    }

    public final /* synthetic */ <T> EntryKey factory(String str, vh.a<? extends T> aVar) {
        p.g(str, "named");
        p.g(aVar, "instance");
        p.m(4, "T");
        EntryKey entryKey = new EntryKey(str, s.b(Object.class));
        add(entryKey, new Factory(aVar));
        return entryKey;
    }

    public final /* synthetic */ <T> T get(String str) {
        p.g(str, "named");
        p.m(4, "T");
        EntryKey entryKey = new EntryKey(str, s.b(Object.class));
        ih.h<?> hVar = getServices().get(entryKey);
        if (hVar != null) {
            T t = (T) hVar.getValue();
            p.m(1, "T");
            return t;
        }
        throw new IllegalStateException("No entry found for " + entryKey);
    }

    public final /* synthetic */ <T> T getOrNull(String str) {
        p.g(str, "named");
        p.m(4, "T");
        ih.h<?> hVar = getServices().get(new EntryKey(str, s.b(Object.class)));
        if (hVar == null) {
            return null;
        }
        T t = (T) hVar.getValue();
        p.m(1, "T");
        return t;
    }

    public final Map<EntryKey, ih.h<?>> getServices() {
        return (Map) this._services.getValue();
    }

    public final /* synthetic */ <T> EntryKey single(String str, vh.a<? extends T> aVar) {
        p.g(str, "named");
        p.g(aVar, "instance");
        p.m(4, "T");
        EntryKey entryKey = new EntryKey(str, s.b(Object.class));
        add(entryKey, b.b(aVar));
        return entryKey;
    }
}
