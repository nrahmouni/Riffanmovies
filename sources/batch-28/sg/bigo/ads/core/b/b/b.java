package sg.bigo.ads.core.b.b;

import android.content.ContentValues;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import sg.bigo.ads.common.utils.p;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b {
    public final sg.bigo.ads.core.b.a.a a;
    public Set<sg.bigo.ads.common.g.b.a> b;
    public Set<sg.bigo.ads.common.g.b.a> c;
    public long d = 0L;
    public a e;

    public static class a {
        public int a;
        public int b;
        public int c;
        public int d;

        private a() {
        }

        public static a a() {
            a aVar = new a();
            for (boolean z = true; z; z = false) {
                String strK = sg.bigo.ads.common.x.a.k();
                if (q.a(strK)) {
                    break;
                }
                String[] strArrSplit = strK.split(",");
                if (strArrSplit.length != 4) {
                    break;
                }
                try {
                    aVar.a = Integer.parseInt(strArrSplit[0]);
                    aVar.b = Integer.parseInt(strArrSplit[1]);
                    aVar.c = Integer.parseInt(strArrSplit[2]);
                    aVar.d = Integer.parseInt(strArrSplit[3]);
                } catch (NumberFormatException unused) {
                }
            }
            return aVar;
        }

        public final boolean b() {
            return ((this.a + this.b) + this.c) + this.d == 0;
        }

        public final void c() {
            this.a = 0;
            this.b = 0;
            this.c = 0;
            this.d = 0;
            sg.bigo.ads.common.x.a.d(toString());
        }

        @NonNull
        public final String toString() {
            return this.a + "," + this.b + "," + this.c + "," + this.d;
        }
    }

    public b(@NonNull sg.bigo.ads.core.b.a.a aVar) {
        this.a = aVar;
        this.b = p.a(aVar.a);
        this.c = p.a(aVar.a);
        sg.bigo.ads.core.b.c.b.a(new Runnable() { // from class: sg.bigo.ads.core.b.b.b.1
            @Override // java.lang.Runnable
            public final void run() {
                b bVar = b.this;
                long jCurrentTimeMillis = System.currentTimeMillis() - ((long) bVar.a.c);
                sg.bigo.ads.common.t.a.a(0, 3, "EventDbHelper", "clearEventInfo");
                sg.bigo.ads.common.t.a.a(0, 3, "EventDbHelper", "clearEventInfo count = ".concat(String.valueOf(sg.bigo.ads.common.g.a.a.b("tb_event", "ctime < ".concat(String.valueOf(jCurrentTimeMillis)), null))));
                bVar.b.addAll(bVar.f());
                long j = sg.bigo.ads.common.x.a.j();
                bVar.d = j;
                if (j == 0) {
                    bVar.d = System.currentTimeMillis();
                }
                bVar.e = a.a();
                bVar.a();
            }
        });
    }

    public final void a() {
        a aVar = this.e;
        if (aVar == null || aVar.b()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.d;
        if (jCurrentTimeMillis - j >= 300000) {
            a aVar2 = this.e;
            sg.bigo.ads.core.d.b.a(j, aVar2.a, aVar2.b, aVar2.c, aVar2.d);
            this.d = jCurrentTimeMillis;
            sg.bigo.ads.common.x.a.d(jCurrentTimeMillis);
            this.e.c();
        }
    }

    public final synchronized void a(List<sg.bigo.ads.common.g.b.a> list, boolean z) {
        this.c.removeAll(list);
        if (!z) {
            this.b.addAll(list);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<sg.bigo.ads.common.g.b.a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().a));
        }
        sg.bigo.ads.common.g.c.a.a(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00ad */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final synchronized void a(sg.bigo.ads.common.g.b.a aVar) {
        this.b.add(aVar);
        byte b = 0;
        sg.bigo.ads.common.t.a.a(0, 3, "EventDbHelper", "insertEventInfo:" + aVar.toString());
        ContentValues contentValues = new ContentValues();
        contentValues.put("event_action", aVar.b);
        contentValues.put("event_info", aVar.c);
        contentValues.put("states", Integer.valueOf(aVar.d));
        contentValues.put("ext", aVar.e);
        long jCurrentTimeMillis = aVar.f;
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        contentValues.put("ctime", Long.valueOf(jCurrentTimeMillis));
        long jCurrentTimeMillis2 = aVar.g;
        if (jCurrentTimeMillis2 == 0) {
            jCurrentTimeMillis2 = System.currentTimeMillis();
        }
        contentValues.put("mtime", Long.valueOf(jCurrentTimeMillis2));
        aVar.a = sg.bigo.ads.common.g.a.a.a("tb_event", contentValues);
        a();
        a aVar2 = this.e;
        String str = aVar.b;
        switch (str.hashCode()) {
            case -1274499742:
                if (!str.equals("filled")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 3327206:
                if (!str.equals("load")) {
                    b = -1;
                }
                break;
            case 120623625:
                if (!str.equals("impression")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 860524583:
                if (!str.equals("clicked")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0) {
            aVar2.a++;
        } else if (b == 1) {
            aVar2.b++;
        } else if (b == 2) {
            aVar2.c++;
        } else if (b == 3) {
            aVar2.d++;
        }
        sg.bigo.ads.common.x.a.d(aVar2.toString());
    }

    public final synchronized List<sg.bigo.ads.common.g.b.a> b() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.b);
        Iterator<sg.bigo.ads.common.g.b.a> it = this.c.iterator();
        while (it.hasNext()) {
            arrayList.remove(it.next());
        }
        this.b.clear();
        this.c.addAll(arrayList);
        return arrayList;
    }

    public final synchronized int c() {
        return this.b.size();
    }

    public final synchronized boolean d() {
        return this.b.isEmpty();
    }

    public final synchronized void e() {
        if (this.b.isEmpty()) {
            List<sg.bigo.ads.common.g.b.a> listF = f();
            Iterator<sg.bigo.ads.common.g.b.a> it = this.c.iterator();
            while (it.hasNext()) {
                listF.remove(it.next());
            }
            this.b.addAll(listF);
        }
    }

    public final List<sg.bigo.ads.common.g.b.a> f() {
        return sg.bigo.ads.common.g.c.a.a(this.a.a());
    }

    public final synchronized void g() {
        this.c.clear();
        this.b.clear();
    }
}
