package sg.bigo.ads.core.d.b;

import android.content.ContentValues;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import sg.bigo.ads.common.utils.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c {
    public Set<sg.bigo.ads.common.g.b.b> a;
    public Set<sg.bigo.ads.common.g.b.b> b;
    private final sg.bigo.ads.core.d.a.a c;

    public c(@NonNull sg.bigo.ads.core.d.a.a aVar) {
        this.c = aVar;
        this.a = p.a(aVar.a);
        this.b = p.a(aVar.a);
        sg.bigo.ads.core.d.c.a.a(new Runnable() { // from class: sg.bigo.ads.core.d.b.c.1
            @Override // java.lang.Runnable
            public final void run() {
                c cVar = c.this;
                long jCurrentTimeMillis = System.currentTimeMillis();
                sg.bigo.ads.common.t.a.a(0, 3, "StatsDbHelper", "clearStatInfo");
                sg.bigo.ads.common.t.a.a(0, 3, "StatsDbHelper", "clearStatInfo count = ".concat(String.valueOf(sg.bigo.ads.common.g.a.a.b("tb_stat", "expired_ts < ".concat(String.valueOf(jCurrentTimeMillis)), null))));
                cVar.a.addAll(cVar.e());
            }
        });
    }

    public final synchronized List<sg.bigo.ads.common.g.b.b> a() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.a);
        Iterator<sg.bigo.ads.common.g.b.b> it = this.b.iterator();
        while (it.hasNext()) {
            arrayList.remove(it.next());
        }
        this.a.clear();
        this.b.addAll(arrayList);
        return arrayList;
    }

    public final synchronized void a(List<sg.bigo.ads.common.g.b.b> list, boolean z) {
        this.b.removeAll(list);
        if (!z) {
            this.a.addAll(list);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<sg.bigo.ads.common.g.b.b> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().a));
        }
        sg.bigo.ads.common.g.c.b.a(arrayList);
    }

    public final synchronized void a(sg.bigo.ads.common.g.b.b bVar) {
        this.a.add(bVar);
        sg.bigo.ads.common.t.a.a(0, 3, "StatsDbHelper", "insertStatInfo:" + bVar.toString());
        ContentValues contentValues = new ContentValues();
        contentValues.put("event_id", bVar.b);
        contentValues.put("event_info", bVar.c);
        contentValues.put("expired_ts", Long.valueOf(bVar.d));
        contentValues.put("ext", bVar.e);
        long jCurrentTimeMillis = bVar.f;
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        contentValues.put("ctime", Long.valueOf(jCurrentTimeMillis));
        long jCurrentTimeMillis2 = bVar.g;
        if (jCurrentTimeMillis2 == 0) {
            jCurrentTimeMillis2 = System.currentTimeMillis();
        }
        contentValues.put("mtime", Long.valueOf(jCurrentTimeMillis2));
        bVar.a = sg.bigo.ads.common.g.a.a.a("tb_stat", contentValues);
    }

    public final synchronized int b() {
        return this.a.size();
    }

    public final synchronized boolean c() {
        return this.a.isEmpty();
    }

    public final synchronized void d() {
        if (this.a.isEmpty()) {
            List<sg.bigo.ads.common.g.b.b> listE = e();
            Iterator<sg.bigo.ads.common.g.b.b> it = this.b.iterator();
            while (it.hasNext()) {
                listE.remove(it.next());
            }
            this.a.addAll(listE);
        }
    }

    public final List<sg.bigo.ads.common.g.b.b> e() {
        return sg.bigo.ads.common.g.c.b.a(this.c.a());
    }

    public final synchronized void f() {
        this.b.clear();
        this.a.clear();
    }
}
