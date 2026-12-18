package hk;

import org.eclipse.jetty.io.Buffers;

/* JADX INFO: compiled from: HttpBuffersImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class e extends uk.a implements d {
    public int j = 16384;
    public int k = 6144;
    public int l = 32768;
    public int m = 6144;
    public int n = 1024;
    public Buffers.Type o;
    public Buffers.Type p;
    public Buffers.Type q;
    public Buffers.Type r;
    public Buffers s;
    public Buffers t;

    public void e0() throws Exception {
        this.s = null;
        this.t = null;
    }

    @Override // hk.d
    public Buffers N() {
        return this.s;
    }

    @Override // hk.d
    public Buffers X() {
        return this.t;
    }

    public void d0() throws Exception {
        Buffers.Type type = this.p;
        int i2 = this.k;
        Buffers.Type type2 = this.o;
        this.s = org.eclipse.jetty.io.b.a(type, i2, type2, this.j, type2, m0());
        Buffers.Type type3 = this.r;
        int i4 = this.m;
        Buffers.Type type4 = this.q;
        this.t = org.eclipse.jetty.io.b.a(type3, i4, type4, this.l, type4, m0());
        super.d0();
    }

    public int m0() {
        return this.n;
    }

    public void n0(Buffers.Type type) {
        this.o = type;
    }

    public void o0(Buffers.Type type) {
        this.p = type;
    }

    public void p0(Buffers.Type type) {
        this.q = type;
    }

    public void q0(Buffers.Type type) {
        this.r = type;
    }

    public String toString() {
        return this.s + "/" + this.t;
    }

    public e() {
        Buffers.Type type = Buffers.Type.BYTE_ARRAY;
        this.o = type;
        this.p = type;
        this.q = type;
        this.r = type;
    }
}
