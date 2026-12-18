package sg.bigo.ads.core.e.a;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import sg.bigo.ads.api.core.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class b {
    public r e;
    public e f;
    public CopyOnWriteArrayList<d> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CopyOnWriteArrayList<d> f49l;
    public CopyOnWriteArrayList<d> m;
    public CopyOnWriteArrayList<d> n;

    @NonNull
    private final Map<String, String> o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f50p;
    public long g = 0L;
    public long h = 0L;
    public long i = 0L;
    public long j = 0L;
    public CopyOnWriteArrayList<d> a = new CopyOnWriteArrayList<>();
    public CopyOnWriteArrayList<d> b = new CopyOnWriteArrayList<>();
    public CopyOnWriteArrayList<d> c = new CopyOnWriteArrayList<>();
    public CopyOnWriteArrayList<d> d = new CopyOnWriteArrayList<>();

    public b(r rVar) {
        this.e = rVar;
        HashMap map = new HashMap();
        this.o = map;
        this.f = new e(this.e, map);
    }

    private void a(Context context, final String str, final d dVar, final boolean z) {
        String str2 = dVar.b;
        sg.bigo.ads.common.u.a aVarD = dVar.d();
        int i = dVar.c;
        dVar.a();
        sg.bigo.ads.core.e.b.a(context, i, str, aVarD, str2, this.f50p, this.o, new sg.bigo.ads.core.e.b.a() { // from class: sg.bigo.ads.core.e.a.b.5
            public final void a() {
                d dVar2 = dVar;
                if (dVar2.d == 1) {
                    b.a(b.this, str, dVar2, true);
                }
                c.a().b(b.this.f);
            }

            public final boolean a(int i2) {
                return b.this.e.a(i2);
            }

            public final void b() {
                b.a(b.this, str, dVar, z);
                c.a().b(b.this.f);
            }
        });
    }

    public static /* synthetic */ void a(b bVar, Context context, final String str, d dVar) {
        String strA = dVar.d().a();
        final String str2 = dVar.b;
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        if ("sizmek".equals(str2)) {
            strA = strA.replaceAll("\\?", "%3f");
        }
        bVar.a(str, "start", new sg.bigo.ads.common.u.b.d(strA), str2);
        final sg.bigo.ads.core.h.e eVarA = sg.bigo.ads.core.h.e.a(context);
        if (eVarA != null) {
            eVarA.setWebViewClient(new sg.bigo.ads.core.h.d() { // from class: sg.bigo.ads.core.e.a.b.6
                public final void a(RenderProcessGoneDetail renderProcessGoneDetail) {
                    eVarA.destroy();
                }

                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str3) {
                    super.onPageFinished(webView, str3);
                    b.this.a(str, "success", new sg.bigo.ads.common.u.b.d(str3), str2);
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView, String str3) {
                    return false;
                }
            });
            try {
                int i = dVar.a;
                if (i == 1) {
                    eVarA.loadUrl(strA);
                    return;
                }
                if (i == 2) {
                    eVarA.loadData(strA, "text/html", "UTF-8");
                }
            } catch (Exception e) {
                sg.bigo.ads.core.d.b.a(3002, 10106, e.getMessage());
            }
        }
    }

    public static /* synthetic */ void a(b bVar, String str, d dVar, boolean z) {
        CopyOnWriteArrayList<d> copyOnWriteArrayList;
        CopyOnWriteArrayList<d> copyOnWriteArrayList2;
        CopyOnWriteArrayList<d> copyOnWriteArrayList3;
        CopyOnWriteArrayList<d> copyOnWriteArrayList4;
        if ("impl_track".equals(str)) {
            if (!z || (copyOnWriteArrayList4 = bVar.k) == null) {
                return;
            }
            copyOnWriteArrayList4.remove(dVar);
            return;
        }
        if ("click_track".equals(str)) {
            if (!z || (copyOnWriteArrayList3 = bVar.f49l) == null) {
                return;
            }
            copyOnWriteArrayList3.remove(dVar);
            return;
        }
        if ("nurl_track".equals(str)) {
            if (!z || (copyOnWriteArrayList2 = bVar.m) == null) {
                return;
            }
            copyOnWriteArrayList2.remove(dVar);
            return;
        }
        if ("lurl_track".equals(str) && z && (copyOnWriteArrayList = bVar.n) != null) {
            copyOnWriteArrayList.remove(dVar);
        }
    }

    public final void a(int i) {
        this.f50p = i;
        e eVar = this.f;
        if (eVar != null) {
            eVar.r = i;
        }
    }

    public final void a(Context context, String str, String str2, String str3) {
        g gVarA = g.a(this.o, this.e, this.f50p, str, str2, str3);
        gVarA.a(context, gVarA.a);
    }

    public final void a(final Context context, boolean z) {
        if (sg.bigo.ads.common.x.a.q()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z3 = this.e.a;
        Iterator<d> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        if (z3) {
            this.g = jCurrentTimeMillis;
            this.k = new CopyOnWriteArrayList<>();
            for (d dVar : this.a) {
                if (!z || dVar.a()) {
                    if (dVar.c()) {
                        this.k.add(dVar);
                    }
                }
            }
            if (this.k.size() > 0) {
                e eVar = this.f;
                eVar.s = this.k;
                eVar.j = jCurrentTimeMillis;
                eVar.i = 0;
                c.a().a(this.f);
            }
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "AdTracker", "trackThirdImpression not need retry");
        }
        for (final d dVar2 : this.a) {
            if (!z || dVar2.a()) {
                if (dVar2.c()) {
                    a(context, "impl_track", dVar2, z3);
                } else {
                    sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.b.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.a(b.this, context, "impl_track", dVar2);
                        }
                    });
                }
            }
        }
    }

    public final void a(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.o.put(str, str2);
    }

    public final void a(String str, String str2, sg.bigo.ads.common.u.a aVar, String str3) {
        HashMap map = new HashMap(this.o);
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        map.put("action", str);
        map.put("track_url", aVar.a());
        map.put("domain_front", aVar.e() ? aVar.d() : "");
        map.put("track_name", str3);
        map.put("states", str2);
        map.put("retry", "0");
        map.put("out_ad", String.valueOf(this.f50p));
        if ("impl_track".equals(str)) {
            sg.bigo.ads.core.d.b.a(map);
        } else if ("click_track".equals(str)) {
            sg.bigo.ads.core.d.b.b(map);
        }
    }

    public final void b(final Context context, boolean z) {
        if (sg.bigo.ads.common.x.a.q()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z3 = this.e.a;
        Iterator<d> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        if (z3) {
            this.h = jCurrentTimeMillis;
            this.f49l = new CopyOnWriteArrayList<>();
            for (d dVar : this.b) {
                if (!z || dVar.a()) {
                    if (dVar.c()) {
                        this.f49l.add(dVar);
                    }
                }
            }
            if (this.f49l.size() > 0) {
                e eVar = this.f;
                eVar.f54t = this.f49l;
                eVar.f52l = jCurrentTimeMillis;
                eVar.k = 0;
                c.a().a(this.f);
            }
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "AdTracker", "trackThirdClick not need retry");
        }
        for (final d dVar2 : this.b) {
            if (!z || dVar2.a()) {
                if (dVar2.c()) {
                    a(context, "click_track", dVar2, z3);
                } else {
                    sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.b.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.a(b.this, context, "click_track", dVar2);
                        }
                    });
                }
            }
        }
    }

    public final void b(@NonNull String str, @NonNull String str2) {
        for (d dVar : this.a) {
            if (dVar.c()) {
                dVar.a(str, str2);
            }
        }
        for (d dVar2 : this.b) {
            if (dVar2.c()) {
                dVar2.a(str, str2);
            }
        }
        for (d dVar3 : this.c) {
            if (dVar3.c()) {
                dVar3.a(str, str2);
            }
        }
        for (d dVar4 : this.d) {
            if (dVar4.c()) {
                dVar4.a(str, str2);
            }
        }
    }

    public final void c(final Context context, boolean z) {
        if (sg.bigo.ads.common.x.a.q()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z3 = this.e.a;
        Iterator<d> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        if (z3) {
            this.i = jCurrentTimeMillis;
            this.m = new CopyOnWriteArrayList<>();
            for (d dVar : this.c) {
                if (!z || dVar.a()) {
                    if (dVar.c()) {
                        this.m.add(dVar);
                    }
                }
            }
            if (this.m.size() > 0) {
                e eVar = this.f;
                eVar.u = this.m;
                eVar.n = jCurrentTimeMillis;
                eVar.m = 0;
                c.a().a(this.f);
            }
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "AdTracker", "trackThirdNUrl not need retry");
        }
        for (final d dVar2 : this.c) {
            if (!z || dVar2.a()) {
                if (dVar2.c()) {
                    a(context, "nurl_track", dVar2, z3);
                } else {
                    sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.b.3
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.a(b.this, context, "nurl_track", dVar2);
                        }
                    });
                }
            }
        }
    }

    public final void d(final Context context, boolean z) {
        if (sg.bigo.ads.common.x.a.q()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z3 = this.e.a;
        Iterator<d> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        if (z3) {
            this.j = jCurrentTimeMillis;
            this.n = new CopyOnWriteArrayList<>();
            for (d dVar : this.d) {
                if (!z || dVar.a()) {
                    if (dVar.c()) {
                        this.n.add(dVar);
                    }
                }
            }
            if (this.n.size() > 0) {
                e eVar = this.f;
                eVar.v = this.n;
                eVar.f53p = jCurrentTimeMillis;
                eVar.o = 0;
                c.a().a(this.f);
            }
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "AdTracker", "trackThirdLUrl not need retry");
        }
        for (final d dVar2 : this.d) {
            if (!z || dVar2.a()) {
                if (dVar2.c()) {
                    a(context, "lurl_track", dVar2, z3);
                } else {
                    sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.b.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.a(b.this, context, "lurl_track", dVar2);
                        }
                    });
                }
            }
        }
    }
}
