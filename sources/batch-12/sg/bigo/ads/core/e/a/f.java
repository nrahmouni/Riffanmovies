package sg.bigo.ads.core.e.a;

import android.database.Cursor;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.api.core.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f {

    public static class a {
        public static f a = new f((byte) 0);
    }

    private f() {
    }

    public /* synthetic */ f(byte b) {
        this();
    }

    public static List<e> a(long j2, @NonNull r rVar) {
        sg.bigo.ads.common.g.c.c.b(System.currentTimeMillis() - 86400000);
        Cursor cursorA = sg.bigo.ads.common.g.c.c.a(j2);
        ArrayList arrayList = new ArrayList();
        if (cursorA == null) {
            return arrayList;
        }
        while (cursorA.moveToNext()) {
            e eVar = new e(rVar, cursorA);
            arrayList.add(eVar);
            sg.bigo.ads.common.t.a.a(0, 3, "TrackerManager", "getList:" + eVar.toString());
        }
        cursorA.close();
        return arrayList;
    }

    public static void a(e eVar) {
        if (sg.bigo.ads.common.g.c.c.c(eVar)) {
            sg.bigo.ads.common.g.c.c.b(eVar);
        } else {
            ((sg.bigo.ads.common.g.b.c) eVar).a = sg.bigo.ads.common.g.c.c.a(eVar);
        }
    }

    public static void b(e eVar) {
        if (eVar.g()) {
            c(eVar);
        } else {
            sg.bigo.ads.common.g.c.c.b(eVar);
        }
    }

    private static void c(e eVar) {
        sg.bigo.ads.common.g.c.c.a(String.valueOf(((sg.bigo.ads.common.g.b.c) eVar).a));
    }
}
