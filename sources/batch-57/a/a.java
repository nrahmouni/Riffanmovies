package a;

import android.app.Activity;
import com.yk.e.util.AdLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: BaseAdCache.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ConcurrentHashMap<String, List<i.b>> f0a = new ConcurrentHashMap<>();

    public synchronized i.b a(String str) {
        i.b bVarB;
        try {
            List<i.b> list = this.f0a.get(str);
            if (list == null || list.size() <= 0) {
                bVarB = null;
            } else {
                bVarB = b(str);
            }
        } catch (Exception e) {
            AdLog.i("BaseAdCache", e.getMessage());
        }
        return bVarB;
    }

    public synchronized void c(Activity activity, String str, i.b bVar) {
        Object obj;
        try {
            List<i.b> list = this.f0a.get(str);
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(bVar);
                obj = arrayList;
            } else {
                list.add(bVar);
                Collections.sort(list);
                obj = list;
            }
            this.f0a.put(str, (List<i.b>) obj);
            f(this.f0a);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public synchronized void d(i.b bVar, String str) {
        try {
            List<i.b> list = this.f0a.get(str);
            if (list != null && list.size() > 0) {
                list.remove(bVar);
                j.a aVarB = bVar.b();
                AdLog.i("BaseAdCache", "移除胜出的广告缓存，platform = " + aVarB.platform + ", type = " + aVarB.curAdType + ", revenue = " + aVarB.getRevenue());
                f(this.f0a);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public synchronized int g(String str) {
        List<i.b> list;
        list = this.f0a.get(str);
        return list != null ? list.size() : 0;
    }

    public synchronized void h(String str) {
        try {
            List<i.b> list = this.f0a.get(str);
            if (list != null && list.size() > 0) {
                list.remove(0);
                AdLog.i("BaseAdCache", "移除广告缓存，index = 0");
                f(this.f0a);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public static void e(String str, String str2, int i, i.b bVar) {
        AdLog.i("BaseAdCache", str + ", adType=" + bVar.b.curAdType + ", adPlcID=" + str2 + ", index=" + i + ", revenue=" + bVar.a + ", platform=" + bVar.b.platform + " " + bVar.b.hashCode());
    }

    public static void f(ConcurrentHashMap concurrentHashMap) {
        AdLog.i("BaseAdCache", "========================");
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            String str = (String) entry.getKey();
            int i = 0;
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                e("缓存排序", str, i, (i.b) it.next());
                i++;
            }
        }
        AdLog.i("BaseAdCache", "========================");
    }

    public final i.b b(String str) {
        List<i.b> list = this.f0a.get(str);
        if (list != null) {
            boolean z = true;
            if (list.size() >= 1) {
                i.b bVar = list.get(0);
                if (bVar.b.isExpired()) {
                    e("缓存过期", str, 0, bVar);
                    h(str);
                    return b(str);
                }
                try {
                    Activity activityM = bVar.d().m();
                    if (!"admob".equals(bVar.b().platform) || (!activityM.isFinishing() && !activityM.isDestroyed())) {
                        z = false;
                    }
                } catch (Exception e) {
                    AdLog.e(e.getMessage(), e);
                }
                if (!z) {
                    e("有效缓存", str, 0, bVar);
                    return bVar;
                }
                e("Act失效", str, 0, bVar);
                h(str);
                return b(str);
            }
        }
        throw new IllegalArgumentException("缓存列表为空或者下标越界");
    }
}
