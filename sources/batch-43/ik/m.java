package ik;

/* JADX INFO: compiled from: View.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class m extends ik.a {
    public d m;

    /* JADX INFO: compiled from: View.java */
    public static class a extends m implements d.a {
        @Override // ik.m
        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof d) && ((d) obj).I(this)) || super.equals(obj);
        }
    }

    public m(d dVar, int i, int i2, int i3, int i5) {
        super(2, !dVar.V());
        this.m = dVar.buffer();
        T(i3);
        e0(i2);
        Q(i);
        ((ik.a) this).a = i5;
    }

    @Override // ik.d
    public void Y() {
    }

    @Override // ik.d
    public void clear() {
        Q(-1);
        e0(0);
        T(this.m.getIndex());
        e0(this.m.getIndex());
    }

    @Override // ik.d
    public boolean d0() {
        return true;
    }

    public void update(d dVar) {
        ((ik.a) this).a = 2;
        this.m = dVar.buffer();
        e0(0);
        T(dVar.P());
        e0(dVar.getIndex());
        Q(dVar.c0());
        ((ik.a) this).a = dVar.isReadOnly() ? 1 : 2;
    }

    @Override // ik.d
    public void E(int i, byte b) {
        this.m.E(i, b);
    }

    @Override // ik.d
    public int F(int i, byte[] bArr, int i2, int i3) {
        return this.m.F(i, bArr, i2, i3);
    }

    @Override // ik.d
    public int J(int i, byte[] bArr, int i2, int i3) {
        return this.m.J(i, bArr, i2, i3);
    }

    @Override // ik.d
    public d K(int i, int i2) {
        return this.m.K(i, i2);
    }

    @Override // ik.d
    public byte N(int i) {
        return this.m.N(i);
    }

    @Override // ik.d
    public byte[] S() {
        return this.m.S();
    }

    @Override // ik.d
    public int a0(int i, d dVar) {
        return this.m.a0(i, dVar);
    }

    @Override // ik.d
    public int b0() {
        return this.m.b0();
    }

    @Override // ik.d
    public d buffer() {
        return this.m.buffer();
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof d) && obj.equals(this)) || super.equals(obj);
    }

    @Override // ik.d
    public boolean isReadOnly() {
        return this.m.isReadOnly();
    }

    public String toString() {
        return this.m == null ? "INVALID" : super.toString();
    }

    public m(d dVar) {
        super(2, !dVar.V());
        this.m = dVar.buffer();
        T(dVar.P());
        e0(dVar.getIndex());
        Q(dVar.c0());
        ((ik.a) this).a = dVar.isReadOnly() ? 1 : 2;
    }

    public void update(int i, int i2) {
        int i3 = ((ik.a) this).a;
        ((ik.a) this).a = 2;
        e0(0);
        T(i2);
        e0(i);
        Q(-1);
        ((ik.a) this).a = i3;
    }

    public m() {
        super(2, true);
    }
}
