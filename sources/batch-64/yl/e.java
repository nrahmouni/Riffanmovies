package yl;

/* JADX INFO: compiled from: RegistryItem.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class e<K, I> {
    public K a;
    public I b;
    public il.d c;

    public e(K k) {
        this.c = new il.d();
        this.a = k;
    }

    public il.d a() {
        return this.c;
    }

    public I b() {
        return this.b;
    }

    public K c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((e) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ") " + a() + " KEY: " + c() + " ITEM: " + b();
    }

    public e(K k, I i, int i2) {
        this.c = new il.d();
        this.a = k;
        this.b = i;
        this.c = new il.d(i2);
    }
}
