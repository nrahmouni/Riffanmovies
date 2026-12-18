package org.eclipse.jetty.io;

/* JADX INFO: compiled from: ThreadLocalBuffers.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class d extends org.eclipse.jetty.io.a {
    public final ThreadLocal<b> f;

    /* JADX INFO: compiled from: ThreadLocalBuffers.java */
    public class a extends ThreadLocal<b> {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public b initialValue() {
            return new b();
        }
    }

    /* JADX INFO: compiled from: ThreadLocalBuffers.java */
    public static class b {
        public ik.d a;
        public ik.d b;
        public ik.d c;
    }

    public ik.d b() {
        b bVar = this.f.get();
        ik.d dVar = bVar.b;
        if (dVar != null) {
            bVar.b = null;
            return dVar;
        }
        ik.d dVar2 = bVar.c;
        if (dVar2 == null || !g(dVar2)) {
            return j();
        }
        ik.d dVar3 = bVar.c;
        bVar.c = null;
        return dVar3;
    }

    public ik.d c(int i) {
        b bVar = this.f.get();
        ik.d dVar = bVar.c;
        if (dVar == null || dVar.b0() != i) {
            return i(i);
        }
        ik.d dVar2 = bVar.c;
        bVar.c = null;
        return dVar2;
    }

    public ik.d getBuffer() {
        b bVar = this.f.get();
        ik.d dVar = bVar.a;
        if (dVar != null) {
            bVar.a = null;
            return dVar;
        }
        ik.d dVar2 = bVar.c;
        if (dVar2 == null || !f(dVar2)) {
            return h();
        }
        ik.d dVar3 = bVar.c;
        bVar.c = null;
        return dVar3;
    }

    public String toString() {
        return "{{" + e() + "," + d() + "}}";
    }

    public d(Buffers.Type type, int i, Buffers.Type type2, int i2, Buffers.Type type3) {
        super(type, i, type2, i2, type3);
        this.f = new a();
    }

    public void a(ik.d dVar) {
        dVar.clear();
        if (!dVar.d0() && !dVar.V()) {
            b bVar = this.f.get();
            if (bVar.b == null && g(dVar)) {
                bVar.b = dVar;
            } else if (bVar.a == null && f(dVar)) {
                bVar.a = dVar;
            } else {
                bVar.c = dVar;
            }
        }
    }
}
