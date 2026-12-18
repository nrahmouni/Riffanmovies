package k7;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import t7.f;

/* JADX INFO: compiled from: RedirectHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class d {
    public static boolean b(int i) {
        return i == 301 || i == 302 || i == 303 || i == 300 || i == 307 || i == 308;
    }

    public static b a(Map<String, List<String>> map, String str) throws IOException {
        b bVarA = m7.a.j().a(str);
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (value != null) {
                Iterator<String> it = value.iterator();
                while (it.hasNext()) {
                    bVarA.c(key, it.next());
                }
            }
        }
        return bVarA;
    }

    public static b c(Map<String, List<String>> map, b bVar, List<String> list) throws IllegalAccessException, IOException {
        int responseCode = bVar.getResponseCode();
        String strG = bVar.g("Location");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (b(responseCode)) {
            if (strG != null) {
                if (t7.d.a) {
                    t7.d.a(d.class, "redirect to %s with %d, %s", new Object[]{strG, Integer.valueOf(responseCode), arrayList});
                }
                bVar.a();
                bVar = a(map, strG);
                arrayList.add(strG);
                bVar.execute();
                responseCode = bVar.getResponseCode();
                strG = bVar.g("Location");
                i++;
                if (i >= 10) {
                    throw new IllegalAccessException(f.o("redirect too many times! %s", new Object[]{arrayList}));
                }
            } else {
                throw new IllegalAccessException(f.o("receive %d (redirect) but the location is null with response [%s]", new Object[]{Integer.valueOf(responseCode), bVar.e()}));
            }
        }
        if (list != null) {
            list.addAll(arrayList);
        }
        return bVar;
    }
}
