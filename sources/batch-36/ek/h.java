package ek;

import java.io.IOException;

/* JADX INFO: compiled from: HttpEventListenerWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class h implements g {
    public g a;
    public boolean b;
    public boolean c;
    public boolean d = true;
    public ik.d e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ik.d f5g;

    @Override // ek.g
    public void a(ik.d dVar, int i, ik.d dVar2) throws IOException {
        if (this.c) {
            this.a.a(dVar, i, dVar2);
            return;
        }
        this.e = dVar;
        this.f = i;
        this.f5g = dVar2;
    }

    @Override // ek.g
    public void b(Throwable th) {
        if (this.b) {
            this.a.b(th);
        }
    }

    @Override // ek.g
    public void c() {
        if (this.b) {
            this.a.c();
        }
    }

    @Override // ek.g
    public void d() throws IOException {
        if (this.c) {
            this.a.d();
        }
    }

    @Override // ek.g
    public void e(Throwable th) {
        if (this.b || this.c) {
            this.a.e(th);
        }
    }

    @Override // ek.g
    public void f() throws IOException {
        if (this.b) {
            this.a.f();
        }
    }

    @Override // ek.g
    public void g(ik.d dVar) throws IOException {
        if (this.c) {
            this.a.g(dVar);
        }
    }

    @Override // ek.g
    public void h() {
        if (this.b || this.c) {
            this.a.h();
        }
    }

    @Override // ek.g
    public void i() throws IOException {
        if (this.b) {
            this.a.i();
        }
    }

    @Override // ek.g
    public void j(ik.d dVar, ik.d dVar2) throws IOException {
        if (this.c) {
            this.a.j(dVar, dVar2);
        }
    }

    @Override // ek.g
    public void k() throws IOException {
        if (this.c) {
            if (!this.d) {
                this.a.a(this.e, this.f, this.f5g);
            }
            this.a.k();
        }
    }

    public boolean l() {
        return this.c;
    }

    public void m(boolean z) {
        this.b = z;
    }

    public void n(boolean z) {
        this.c = z;
    }

    public h(g gVar, boolean z) {
        this.a = gVar;
        this.b = z;
        this.c = z;
    }
}
