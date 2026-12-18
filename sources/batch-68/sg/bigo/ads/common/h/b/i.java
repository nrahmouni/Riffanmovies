package sg.bigo.ads.common.h.b;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class i {
    private static Map<String, a> a = new HashMap();

    public static void a() {
        a.clear();
    }

    public static void a(String str) {
        a aVarC = c(str);
        if (aVarC == null) {
            sg.bigo.ads.common.t.a.a(0, "TaskManager", "you add " + str + " to TaskQueue ?");
            return;
        }
        int i = aVarC.e;
        if (i == h.d || i == h.f) {
            sg.bigo.ads.common.t.a.a(0, 3, "TaskManager", "start downloadBean = ".concat(String.valueOf(aVarC)));
            return;
        }
        aVarC.e = h.b;
        f.a().a(aVarC.a);
        g.a.execute(aVarC.c);
    }

    public static void a(a aVar) {
        aVar.f = "It's remove !!!";
        if (aVar.e != h.f) {
            aVar.e = h.g;
            f.a().a(aVar.a);
        }
        f.a().b(aVar.a);
        g.a(aVar.c);
    }

    public static Collection<a> b() {
        return a.values();
    }

    public static void b(String str) {
        a aVarC = c(str);
        if (aVarC != null) {
            a(aVarC);
        } else {
            sg.bigo.ads.common.t.a.a(0, "TaskManager", "you add " + str + " to TaskQueue ?");
        }
        if (a.containsKey(str)) {
            a.remove(str);
        }
    }

    public static void b(a aVar) {
        if (a.containsKey(aVar.a)) {
            return;
        }
        sg.bigo.ads.common.t.a.a(0, 3, "TaskManager", " " + a.keySet().size());
        a.put(aVar.a, aVar);
    }

    public static a c(String str) {
        if (a.containsKey(str)) {
            return a.get(str);
        }
        return null;
    }
}
