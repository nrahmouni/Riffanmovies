package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.p;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.s;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: compiled from: MapTypeAdapterFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class f implements s {
    private final com.bykv.vk.openvk.preload.a.b.b a;

    /* JADX INFO: compiled from: MapTypeAdapterFactory.java */
    public final class a<K, V> extends r<Map<K, V>> {
        private final r<K> a;
        private final r<V> b;
        private final com.bykv.vk.openvk.preload.a.b.h<? extends Map<K, V>> c;

        public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
            Map map = (Map) obj;
            if (map == null) {
                cVar.h();
                return;
            }
            cVar.f();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                cVar.a(String.valueOf(entry.getKey()));
                this.b.a(cVar, entry.getValue());
            }
            cVar.g();
        }

        public a(f fVar, com.bykv.vk.openvk.preload.a.d dVar, Type type, r<K> rVar, Type type2, r<V> rVar2, com.bykv.vk.openvk.preload.a.b.h<? extends Map<K, V>> hVar) {
            this.a = new l(dVar, rVar, type);
            this.b = new l(dVar, rVar2, type2);
            this.c = hVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            com.bykv.vk.openvk.preload.a.d.b bVarF = aVar.f();
            if (bVarF == com.bykv.vk.openvk.preload.a.d.b.i) {
                aVar.j();
                return null;
            }
            Map map = (Map) this.c.a();
            if (bVarF == com.bykv.vk.openvk.preload.a.d.b.a) {
                aVar.a();
                while (aVar.e()) {
                    aVar.a();
                    Object objA = this.a.a(aVar);
                    if (map.put(objA, this.b.a(aVar)) == null) {
                        aVar.b();
                    } else {
                        throw new p("duplicate key: ".concat(String.valueOf(objA)));
                    }
                }
                aVar.b();
            } else {
                aVar.c();
                while (aVar.e()) {
                    com.bykv.vk.openvk.preload.a.b.e.a.a(aVar);
                    Object objA2 = this.a.a(aVar);
                    if (map.put(objA2, this.b.a(aVar)) != null) {
                        throw new p("duplicate key: ".concat(String.valueOf(objA2)));
                    }
                }
                aVar.d();
            }
            return map;
        }
    }

    public f(com.bykv.vk.openvk.preload.a.b.b bVar) {
        this.a = bVar;
    }

    public final <T> r<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        r rVarA;
        Type typeB = aVar.b();
        if (!Map.class.isAssignableFrom(aVar.a())) {
            return null;
        }
        Type[] typeArrB = com.bykv.vk.openvk.preload.a.b.a.b(typeB, com.bykv.vk.openvk.preload.a.b.a.b(typeB));
        Type type = typeArrB[0];
        if (type != Boolean.TYPE && type != Boolean.class) {
            rVarA = dVar.a(com.bykv.vk.openvk.preload.a.c.a.a(type));
        } else {
            rVarA = m.c;
        }
        r rVarA2 = dVar.a(com.bykv.vk.openvk.preload.a.c.a.a(typeArrB[1]));
        com.bykv.vk.openvk.preload.a.b.h hVarA = this.a.a(aVar);
        return new a(this, dVar, typeArrB[0], rVarA, typeArrB[1], rVarA2, hVarA);
    }
}
