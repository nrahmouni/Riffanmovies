package h8;

/* JADX INFO: compiled from: ObjectPools.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b<T> extends a<T> {
    public final Object b = new Object();

    @Override // h8.a
    public T a() {
        T t;
        synchronized (this.b) {
            t = (T) super.a();
        }
        return t;
    }

    @Override // h8.a
    public void b() {
        synchronized (this.b) {
            super.b();
        }
    }

    @Override // h8.a
    public boolean d(T t) {
        boolean zD;
        synchronized (this.b) {
            zD = super.d(t);
        }
        return zD;
    }
}
