package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.s;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: CollectionTypeAdapterFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b implements s {
    private final com.bykv.vk.openvk.preload.a.b.b a;

    /* JADX INFO: compiled from: CollectionTypeAdapterFactory.java */
    public static final class a<E> extends r<Collection<E>> {
        private final r<E> a;
        private final com.bykv.vk.openvk.preload.a.b.h<? extends Collection<E>> b;

        public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
            Collection collection = (Collection) obj;
            if (collection == null) {
                cVar.h();
                return;
            }
            cVar.d();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.a.a(cVar, it.next());
            }
            cVar.e();
        }

        public a(com.bykv.vk.openvk.preload.a.d dVar, Type type, r<E> rVar, com.bykv.vk.openvk.preload.a.b.h<? extends Collection<E>> hVar) {
            this.a = new l(dVar, rVar, type);
            this.b = hVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.i) {
                aVar.j();
                return null;
            }
            Collection<E> collectionA = this.b.a();
            aVar.a();
            while (aVar.e()) {
                collectionA.add(this.a.a(aVar));
            }
            aVar.b();
            return collectionA;
        }
    }

    public b(com.bykv.vk.openvk.preload.a.b.b bVar) {
        this.a = bVar;
    }

    public final <T> r<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        Type typeB = aVar.b();
        Class clsA = aVar.a();
        if (!Collection.class.isAssignableFrom(clsA)) {
            return null;
        }
        Type typeA = com.bykv.vk.openvk.preload.a.b.a.a(typeB, (Class<?>) clsA);
        return new a(dVar, typeA, dVar.a(com.bykv.vk.openvk.preload.a.c.a.a(typeA)), this.a.a(aVar));
    }
}
