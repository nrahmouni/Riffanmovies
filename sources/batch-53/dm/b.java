package dm;

import java.util.Map;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.support.shared.AbstractMap;

/* JADX INFO: compiled from: EventedValue.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class b<V> {
    public final V a;

    public Map.Entry<String, String>[] a() {
        return new Map.Entry[]{new AbstractMap.SimpleEntry("val", toString())};
    }

    public abstract Datatype b();

    public V d() {
        return this.a;
    }

    public b(V v) {
        this.a = v;
    }

    public String c() {
        return getClass().getSimpleName();
    }

    public String toString() {
        return b().e(d());
    }
}
