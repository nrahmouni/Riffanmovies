package hj;

import ej.e;
import ej.k;
import ej.l;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;

/* JADX INFO: compiled from: BaseDanmakuParser.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class a {
    public b<?> a;
    public e b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f60e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f61f;
    public k g;
    public l h;
    public DanmakuContext i;
    public InterfaceC0008a j;

    /* JADX INFO: renamed from: hj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseDanmakuParser.java */
    public interface InterfaceC0008a {
    }

    public abstract k e();

    public k a() {
        k kVar = this.g;
        if (kVar != null) {
            return kVar;
        }
        this.i.y.g();
        this.g = e();
        g();
        this.i.y.i();
        return this.g;
    }

    public l b() {
        return this.h;
    }

    public e c() {
        return this.b;
    }

    public float d() {
        return 1.0f / (this.f60e - 0.6f);
    }

    public void g() {
        b<?> bVar = this.a;
        if (bVar != null) {
            bVar.release();
        }
        this.a = null;
    }

    public a h(DanmakuContext danmakuContext) {
        this.i = danmakuContext;
        return this;
    }

    public a i(l lVar) {
        this.h = lVar;
        this.c = lVar.getWidth();
        this.d = lVar.getHeight();
        this.f60e = lVar.h();
        this.f61f = lVar.g();
        this.i.y.l(this.c, this.d, d());
        this.i.y.i();
        return this;
    }

    public a j(InterfaceC0008a interfaceC0008a) {
        this.j = interfaceC0008a;
        return this;
    }

    public a k(e eVar) {
        this.b = eVar;
        return this;
    }

    public void f() {
        g();
    }
}
