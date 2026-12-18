package oj;

/* JADX INFO: compiled from: BindingCommand.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class b<T> {
    public a a;
    public c<T> b;
    public d<Boolean> c;

    public b(a aVar) {
        this.a = aVar;
    }

    public final boolean a() {
        d<Boolean> dVar = this.c;
        if (dVar == null) {
            return true;
        }
        return dVar.call().booleanValue();
    }

    public void b() {
        if (this.a == null || !a()) {
            return;
        }
        this.a.call();
    }

    public void c(T t) {
        if (this.a != null && a()) {
            this.a.call();
        } else {
            if (this.b == null || !a()) {
                return;
            }
            this.b.call(t);
        }
    }

    public b(c<T> cVar) {
        this.b = cVar;
    }
}
