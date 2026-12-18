package mj;

import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Messenger.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class d {
    public static d c;
    public HashMap<Type, List<a>> a;
    public HashMap<Type, List<a>> b;

    /* JADX INFO: compiled from: Messenger.java */
    public class a {
        public f a() {
            return null;
        }
    }

    public static void b(HashMap<Type, List<a>> map) {
        if (map == null) {
            return;
        }
        for (Map.Entry<Type, List<a>> entry : map.entrySet()) {
            List<a> list = map.get(entry);
            if (list != null) {
                for (a aVar : list) {
                    aVar.a();
                    list.remove(aVar);
                }
                if (list.size() == 0) {
                    map.remove(entry);
                }
            }
        }
    }

    public static d c() {
        if (c == null) {
            c = new d();
        }
        return c;
    }

    public static void e(Object obj, HashMap<Type, List<a>> map) {
        if (obj == null || map == null || map.size() == 0) {
            return;
        }
        synchronized (map) {
            Iterator<Type> it = map.keySet().iterator();
            while (it.hasNext()) {
                Iterator<a> it2 = map.get(it.next()).iterator();
                while (it2.hasNext()) {
                    it2.next().a();
                }
            }
        }
        b(map);
    }

    public final void a() {
        b(this.a);
        b(this.b);
    }

    public void d(Object obj) {
        e(obj, this.a);
        e(obj, this.b);
        a();
    }
}
