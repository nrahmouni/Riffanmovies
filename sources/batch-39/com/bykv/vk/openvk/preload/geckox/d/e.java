package com.bykv.vk.openvk.preload.geckox.d;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LoadLocalChannelVersionInterceptorMulti.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e extends com.bykv.vk.openvk.preload.b.d<String, Map<String, List<Pair<String, Long>>>> {
    private File d;
    private List<String> e;

    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.b.b bVar, Object obj) throws Throwable {
        Long lA;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"get local channel version:", (String) obj});
        HashMap map = new HashMap();
        for (String str : this.e) {
            File file = new File(this.d, str);
            String[] list = file.list();
            ArrayList arrayList = new ArrayList();
            if (list != null && list.length > 0) {
                for (String str2 : list) {
                    File file2 = new File(file, str2);
                    if (file2.isDirectory() && (lA = com.bykv.vk.openvk.preload.geckox.utils.g.a(file2)) != null) {
                        arrayList.add(new Pair(str2, lA));
                    }
                }
            }
            map.put(str, arrayList);
        }
        return bVar.a(map);
    }

    public final void a(Object... objArr) {
        super.a(objArr);
        this.d = (File) objArr[0];
        this.e = (List) objArr[1];
    }
}
