package zh;

import di.k;
import wh.p;

/* JADX INFO: compiled from: ObservableProperty.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class b<V> implements d<Object, V> {
    private V value;

    public void afterChange(k<?> kVar, V v, V v2) {
        p.g(kVar, "property");
    }

    public boolean beforeChange(k<?> kVar, V v, V v2) {
        p.g(kVar, "property");
        return true;
    }

    public V getValue(Object obj, k<?> kVar) {
        p.g(kVar, "property");
        return this.value;
    }

    public void setValue(Object obj, k<?> kVar, V v) {
        p.g(kVar, "property");
        V v2 = this.value;
        if (beforeChange(kVar, v2, v)) {
            this.value = v;
            afterChange(kVar, v2, v);
        }
    }

    public String toString() {
        return "ObservableProperty(value=" + this.value + ')';
    }

    public b(V v) {
        this.value = v;
    }
}
