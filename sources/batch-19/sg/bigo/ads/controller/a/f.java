package sg.bigo.ads.controller.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface f extends c {

    public static class a implements f {
        private final sg.bigo.ads.controller.a.a a;
        private final sg.bigo.ads.controller.a.a.b b;
        private final sg.bigo.ads.common.g c;
        private final sg.bigo.ads.api.a.h d;
        private final String e;
        private String f;
        private j g;
        private j h;
        private final boolean i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f85j;
        private boolean k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f86l;
        private g m;
        private String n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final AtomicBoolean f87o = new AtomicBoolean(false);
        private final AtomicBoolean p = new AtomicBoolean(false);
        private final Runnable q = new Runnable() { // from class: sg.bigo.ads.controller.a.f.a.1
            @Override // java.lang.Runnable
            public final void run() {
                sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[bigo url] run timeout task");
                a.this.b();
            }
        };

        public a(@NonNull sg.bigo.ads.controller.a.a aVar, @NonNull sg.bigo.ads.common.g gVar, @NonNull sg.bigo.ads.api.a.h hVar, @NonNull String str, String str2) {
            sg.bigo.ads.controller.a.a.b bVar;
            this.n = null;
            boolean z = false;
            this.a = aVar;
            this.c = gVar;
            this.d = hVar;
            this.e = str;
            this.n = str2;
            str.hashCode();
            if (str.equals("/Ad/GetSDKConfig")) {
                z = true;
                bVar = aVar.g;
            } else {
                bVar = !str.equals("/Ad/ReportUniBaina") ? aVar.i : aVar.h;
            }
            this.b = bVar;
            this.i = z;
        }

        public final String a() {
            g gVar;
            g gVar2;
            String str = this.n;
            if (str != null) {
                return sg.bigo.ads.b.a(str, this.e);
            }
            if (q.a(this.f)) {
                String strV = this.c.v();
                e eVarA = this.b.a(strV, this.d.s());
                sg.bigo.ads.controller.a.a aVar = this.a;
                this.f85j = aVar.a;
                this.k = aVar.e;
                this.f86l = aVar.f;
                this.g = eVarA.a;
                this.h = this.b.a;
                sg.bigo.ads.controller.a.b.d.a.a().a(this.e, this.g, this.h);
                this.f = sg.bigo.ads.b.a(this.g.c() ? this.g.b() : this.g.a(), this.e);
                if (eVarA.c && (gVar2 = this.m) != null) {
                    gVar2.a(this.e);
                }
                if (eVarA.b && (gVar = this.m) != null) {
                    gVar.a(strV, this.i);
                }
            }
            return this.f;
        }

        public final void a(long j2) {
            if (this.p.compareAndSet(false, true)) {
                sg.bigo.ads.common.n.d.a(3, this.q, j2);
            }
        }

        public final void a(g gVar) {
            this.m = gVar;
        }

        public final void b() {
            g gVar;
            boolean zEquals = false;
            if (!this.f87o.compareAndSet(false, true)) {
                sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[bigo url] mark fail do nth, it has marked.");
                return;
            }
            sg.bigo.ads.common.n.d.a(this.q);
            String strD = d();
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[bigo url] mark fail, url is " + this.f);
            sg.bigo.ads.controller.a.a.b bVar = this.b;
            sg.bigo.ads.controller.a.a.b.b bVar2 = bVar.b;
            if (bVar2 != null && (zEquals = TextUtils.equals(strD, bVar2.a()))) {
                bVar.c++;
            }
            if (zEquals && (gVar = this.m) != null) {
                gVar.a(this.e);
            }
        }

        public final void c() {
            g gVar;
            boolean z = false;
            if (!this.f87o.compareAndSet(false, true)) {
                sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[bigo url] mark success do nth, it has marked.");
                return;
            }
            sg.bigo.ads.common.n.d.a(this.q);
            String strD = d();
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[bigo url] mark success, url is " + this.f);
            sg.bigo.ads.controller.a.a.b bVar = this.b;
            sg.bigo.ads.controller.a.a.b.b bVar2 = bVar.b;
            if (bVar2 != null) {
                boolean z2 = TextUtils.equals(strD, bVar2.a()) && bVar.c > 0;
                if (z2) {
                    bVar.c = 0;
                }
                z = z2;
            }
            if (z && (gVar = this.m) != null) {
                gVar.a(this.e);
            }
        }

        public final String d() {
            j jVar = this.g;
            return jVar != null ? jVar.a() : "";
        }

        public final boolean e() {
            j jVar = this.g;
            return jVar != null && jVar.c();
        }

        public final String f() {
            j jVar = this.h;
            return jVar != null ? jVar.a() : "";
        }

        @Nullable
        public final j g() {
            return this.g;
        }

        public final boolean h() {
            return this.k;
        }

        public final String i() {
            return this.f86l;
        }
    }
}
