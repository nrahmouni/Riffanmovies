package sg.bigo.ads.core.e.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import sg.bigo.ads.api.core.r;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e extends sg.bigo.ads.common.g.b.c {
    public int i;
    public long j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f52l;
    public int m;
    public long n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f53p;

    @NonNull
    public final r q;
    public int r;
    public CopyOnWriteArrayList<d> s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public CopyOnWriteArrayList<d> f54t;
    public CopyOnWriteArrayList<d> u;
    public CopyOnWriteArrayList<d> v;

    public e(@NonNull r rVar, Cursor cursor) {
        super(cursor);
        this.i = 0;
        this.j = 0L;
        this.k = 0;
        this.f52l = 0L;
        this.m = 0;
        this.n = 0L;
        this.o = 0;
        this.f53p = 0L;
        this.q = rVar;
        ((sg.bigo.ads.common.g.b.c) this).c = 1;
    }

    public e(@NonNull r rVar, @NonNull Map<String, String> map) {
        super(map);
        this.i = 0;
        this.j = 0L;
        this.k = 0;
        this.f52l = 0L;
        this.m = 0;
        this.n = 0L;
        this.o = 0;
        this.f53p = 0L;
        this.q = rVar;
        ((sg.bigo.ads.common.g.b.c) this).c = 1;
    }

    private void a(Context context, final String str, final d dVar) {
        String str2 = dVar.b;
        if (dVar.b()) {
            if ("impl_track".equals(str)) {
                this.s.remove(dVar);
                return;
            }
            if ("click_track".equals(str)) {
                this.f54t.remove(dVar);
                return;
            } else if ("nurl_track".equals(str)) {
                this.u.remove(dVar);
                return;
            } else {
                if ("lurl_track".equals(str)) {
                    this.v.remove(dVar);
                    return;
                }
                return;
            }
        }
        int i = this.i;
        if ("click_track".equals(str)) {
            i = this.k;
        } else if ("nurl_track".equals(str)) {
            i = this.m;
        } else if ("lurl_track".equals(str)) {
            i = this.o;
        }
        int i2 = i;
        sg.bigo.ads.common.u.a aVarD = dVar.d();
        int i3 = dVar.c;
        dVar.a();
        sg.bigo.ads.core.e.b.a(context, i3, str, aVarD, str2, this.r, ((sg.bigo.ads.common.g.b.c) this).b, i2, ((sg.bigo.ads.common.g.b.c) this).h, new sg.bigo.ads.core.e.b.a() { // from class: sg.bigo.ads.core.e.a.e.1
            public final void a() {
                c.a().b(e.this);
            }

            public final boolean a(int i4) {
                return e.this.q.a(i4);
            }

            public final void b() {
                CopyOnWriteArrayList<d> copyOnWriteArrayList;
                if ("impl_track".equals(str)) {
                    copyOnWriteArrayList = e.this.s;
                } else if ("click_track".equals(str)) {
                    copyOnWriteArrayList = e.this.f54t;
                } else {
                    if (!"nurl_track".equals(str)) {
                        if ("lurl_track".equals(str)) {
                            copyOnWriteArrayList = e.this.v;
                        }
                        c.a().b(e.this);
                    }
                    copyOnWriteArrayList = e.this.u;
                }
                copyOnWriteArrayList.remove(dVar);
                c.a().b(e.this);
            }
        });
    }

    private static boolean a(List<d> list) {
        return list != null && list.size() == 0;
    }

    @SuppressLint({"ConcurrentModification"})
    public final void a(Context context) {
        Iterator<d> it = this.s.iterator();
        while (it.hasNext()) {
            a(context, "impl_track", it.next());
        }
    }

    public final void a(String str) {
        if (q.a(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            this.s = new CopyOnWriteArrayList<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.s.add(new d(jSONArray.getJSONObject(i)));
            }
        } catch (JSONException unused) {
        }
    }

    public final boolean a(int i) {
        return this.q.b(i);
    }

    public final boolean a(List<d> list, int i) {
        return list == null || list.size() == 0 || !a(i);
    }

    @SuppressLint({"ConcurrentModification"})
    public final int b(Context context) {
        Iterator<d> it = this.f54t.iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            a(context, "click_track", it.next());
        }
        return i;
    }

    @NonNull
    public final String b() {
        if (this.s == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<d> it = this.s.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().e);
        }
        return jSONArray.toString();
    }

    public final void b(String str) {
        if (q.a(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            this.f54t = new CopyOnWriteArrayList<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.f54t.add(new d(jSONArray.getJSONObject(i)));
            }
        } catch (JSONException unused) {
        }
    }

    @SuppressLint({"ConcurrentModification"})
    public final int c(Context context) {
        Iterator<d> it = this.u.iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            a(context, "nurl_track", it.next());
        }
        return i;
    }

    @NonNull
    public final String c() {
        if (this.f54t == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<d> it = this.f54t.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().e);
        }
        return jSONArray.toString();
    }

    public final void c(String str) {
        if (q.a(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            this.u = new CopyOnWriteArrayList<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.u.add(new d(jSONArray.getJSONObject(i)));
            }
        } catch (JSONException unused) {
        }
    }

    @SuppressLint({"ConcurrentModification"})
    public final int d(Context context) {
        Iterator<d> it = this.v.iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            a(context, "lurl_track", it.next());
        }
        return i;
    }

    @NonNull
    public final String d() {
        if (this.u == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<d> it = this.u.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().e);
        }
        return jSONArray.toString();
    }

    public final void d(String str) {
        if (q.a(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            this.v = new CopyOnWriteArrayList<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.v.add(new d(jSONArray.getJSONObject(i)));
            }
        } catch (JSONException unused) {
        }
    }

    @NonNull
    public final String e() {
        if (this.v == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<d> it = this.v.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().e);
        }
        return jSONArray.toString();
    }

    public final long f() {
        return Math.max(Math.max(this.j, this.f52l), ((sg.bigo.ads.common.g.b.c) this).d);
    }

    public final boolean g() {
        return a(this.s) && a(this.f54t) && a(this.u) && a(this.v);
    }
}
