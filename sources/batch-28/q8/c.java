package q8;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: ClingDeviceList.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class c {
    public static c b;
    public Collection<b> a = new ArrayList();

    public void b() {
        this.a = null;
        b = null;
    }

    public static c e() {
        if (t8.c.b(b)) {
            b = new c();
        }
        return b;
    }

    @Nullable
    public b c(ql.a aVar) {
        Collection<b> collection = this.a;
        if (collection == null) {
            return null;
        }
        for (b bVar : collection) {
            ql.a device = bVar.getDevice();
            if (device != null && device.equals(aVar)) {
                return bVar;
            }
        }
        return null;
    }

    @Nullable
    public Collection<b> d() {
        return this.a;
    }

    public void a(b bVar) {
        Collection<b> collection;
        if (t8.c.a(bVar) && (collection = this.a) != null) {
            collection.add(bVar);
        }
    }

    public void f(b bVar) {
        Collection<b> collection;
        if (t8.c.a(bVar) && (collection = this.a) != null) {
            collection.remove(bVar);
        }
    }
}
