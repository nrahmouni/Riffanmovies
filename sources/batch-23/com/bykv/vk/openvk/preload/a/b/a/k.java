package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.o;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.s;
import java.io.IOException;

/* JADX INFO: compiled from: TreeTypeAdapter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class k<T> extends r<T> {
    private final o<T> a;
    private final com.bykv.vk.openvk.preload.a.h<T> b;
    private com.bykv.vk.openvk.preload.a.d c;
    private final com.bykv.vk.openvk.preload.a.c.a<T> d;
    private final s e;
    private r<T> f;

    /* JADX INFO: compiled from: TreeTypeAdapter.java */
    public final class a {
        public /* synthetic */ a() {
            this((byte) 0);
        }

        private a(byte b) {
        }
    }

    public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
        if (this.b == null) {
            return (T) b().a(aVar);
        }
        if (com.bykv.vk.openvk.preload.geckox.h.a.a(aVar) instanceof com.bykv.vk.openvk.preload.a.k) {
            return null;
        }
        com.bykv.vk.openvk.preload.a.h<T> hVar = this.b;
        this.d.b();
        return (T) hVar.a();
    }

    private r<T> b() {
        r<T> rVar = this.f;
        if (rVar != null) {
            return rVar;
        }
        r<T> rVarA = this.c.a(this.e, this.d);
        this.f = rVarA;
        return rVarA;
    }

    public k(o<T> oVar, com.bykv.vk.openvk.preload.a.h<T> hVar, com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar, s sVar) {
        new a();
        this.a = oVar;
        this.b = hVar;
        this.c = dVar;
        this.d = aVar;
        this.e = sVar;
    }

    public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t) throws IOException {
        o<T> oVar = this.a;
        if (oVar == null) {
            b().a(cVar, t);
        } else if (t == null) {
            cVar.h();
        } else {
            this.d.b();
            com.bykv.vk.openvk.preload.geckox.h.a.a(oVar.a(), cVar);
        }
    }
}
