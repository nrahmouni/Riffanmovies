package sg.bigo.ads.controller.landing;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.b.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements sg.bigo.ads.a.a.c, f {
    public String a;
    public String b;
    public String c;
    private final String f;
    private final sg.bigo.ads.api.core.c g;
    private final sg.bigo.ads.ad.c<?, ?> h;
    private final sg.bigo.ads.controller.landing.a i;
    private final int l;
    private final long m;
    private final String e = "ChromeTabStatSession";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f26j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f27k = false;
    public long d = -1L;
    private final List<f.a> n = new ArrayList();
    private final AtomicBoolean o = new AtomicBoolean(true);
    private final AtomicBoolean p = new AtomicBoolean(true);
    private boolean q = false;

    public static class a implements f.a {
        private final int a;
        private final long b;

        private a(int i, long j2) {
            this.a = i;
            this.b = System.currentTimeMillis() - j2;
        }

        public /* synthetic */ a(int i, long j2, byte b) {
            this(i, j2);
        }

        public final int a() {
            return this.a;
        }

        public final long b() {
            return this.b;
        }
    }

    public b(String str, @Nullable sg.bigo.ads.api.core.c cVar, @Nullable sg.bigo.ads.ad.c<?, ?> cVar2, @Nullable sg.bigo.ads.controller.landing.a aVar) {
        long jCurrentTimeMillis;
        this.f = str;
        this.g = cVar;
        this.h = cVar2;
        this.i = aVar;
        if (cVar2 != null) {
            this.l = cVar2.q();
            jCurrentTimeMillis = cVar2.r();
        } else {
            this.l = 0;
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this.m = jCurrentTimeMillis;
    }

    private void a(int i) {
        a aVar = new a(i, this.m, (byte) 0);
        this.n.add(0, aVar);
        sg.bigo.ads.core.d.b.a(this, aVar, this.g, this.h, null);
    }

    public final void a() {
        sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabStatSession", "Chrome tabs shown: " + this.f);
        a(1);
    }

    public final void b() {
        sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabStatSession", "Chrome tabs page started: " + this.f);
        this.d = SystemClock.elapsedRealtime();
        this.f26j = this.f26j + 1;
        if (this.o.compareAndSet(true, false)) {
            a(4);
        }
    }

    public final void c() {
        this.f27k = true;
        sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabStatSession", "Chrome tabs page aborted: " + this.f);
    }

    public final void d() {
        sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabStatSession", "Chrome tabs page failed: " + this.f);
        if (this.q) {
            return;
        }
        a(6);
    }

    public final void e() {
        sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabStatSession", "Chrome tabs page finished: " + this.f);
        this.q = true;
        if (this.p.compareAndSet(true, false)) {
            a(5);
        }
    }

    public final void f() {
        sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabStatSession", "Chrome tabs hidden: " + this.f);
        sg.bigo.ads.core.d.b.a(this, this.n.isEmpty() ? null : this.n.get(0), System.currentTimeMillis() - this.m, this.f26j, this.g, this.h, null);
    }

    public final int h() {
        return 0;
    }

    public final String i() {
        return this.f;
    }

    public final int j() {
        return 0;
    }

    public final int k() {
        return 0;
    }

    public final int l() {
        return this.q ? 100 : 0;
    }

    public final boolean m() {
        sg.bigo.ads.controller.landing.a aVar = this.i;
        return aVar != null && aVar.d;
    }

    public final int n() {
        return this.l;
    }

    public final int o() {
        return 2;
    }

    @Nullable
    public final Map<String, String> p() {
        if (!this.f27k && TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.c) && TextUtils.isEmpty(this.b)) {
            return null;
        }
        HashMap map = new HashMap();
        if (this.f27k) {
            map.put("tab_aborted", "1");
        }
        if (!TextUtils.isEmpty(this.a)) {
            map.put("chrome_pkg", this.a);
        }
        if (!TextUtils.isEmpty(this.c)) {
            map.put("is_chrome_def", TextUtils.equals(this.a, this.c) ? "1" : "0");
        }
        if (!TextUtils.isEmpty(this.b)) {
            map.put("chrome_ver", this.b);
        }
        return map;
    }
}
