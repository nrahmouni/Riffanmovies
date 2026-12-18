package sg.bigo.ads.controller.e;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.BigoAdSdk;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e extends sg.bigo.ads.controller.b {
    public final sg.bigo.ads.common.g a;
    public final sg.bigo.ads.controller.b.d b;
    public final sg.bigo.ads.controller.b.h c;
    public int g;
    public final Context h;
    private final sg.bigo.ads.controller.a.b i;
    private int l;
    public long d = -1L;
    public boolean e = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<b> f79j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicReference<sg.bigo.ads.controller.g.h> f80k = new AtomicReference<>();
    public final AtomicInteger f = new AtomicInteger(0);

    public interface a {
        void a(int i);

        void a(int i, int i2, String str);
    }

    public static class b implements a {
        private final String a;
        private final a b;
        private final sg.bigo.ads.common.g c;
        private final sg.bigo.ads.controller.b.d d;
        private final sg.bigo.ads.controller.b.h e;
        private final sg.bigo.ads.controller.a.b f;
        private final e g;

        public b(String str, a aVar, @NonNull sg.bigo.ads.controller.b.d dVar, @NonNull sg.bigo.ads.controller.b.h hVar, @NonNull sg.bigo.ads.common.g gVar, @NonNull sg.bigo.ads.controller.a.b bVar, @NonNull e eVar) {
            this.a = str;
            this.b = aVar;
            this.c = gVar;
            this.d = dVar;
            this.e = hVar;
            this.f = bVar;
            this.g = eVar;
            if (c.a().b.compareAndSet(-1, 0)) {
                sg.bigo.ads.common.t.a.a(0, 3, "ConfigInitProcessor", "reinit config and set status.");
            }
        }

        @Override // sg.bigo.ads.controller.e.e.a
        public final void a(int i) {
            c.a().b();
            a aVar = this.b;
            if (aVar != null) {
                aVar.a(i);
            }
            if (sg.bigo.ads.api.a.i.a.x()) {
                sg.bigo.ads.controller.a.b.d.a.a().a(this.f, this.c, this.d, this.e, this.g);
            }
        }

        @Override // sg.bigo.ads.controller.e.e.a
        public final void a(int i, int i2, String str) {
            c cVarA = c.a();
            String str2 = this.a;
            if (1101 == i2 || 1105 == i2) {
                Map concurrentHashMap = cVarA.a;
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap();
                    cVarA.a = concurrentHashMap;
                }
                if (str2 != null && c.a(concurrentHashMap, str2)) {
                    concurrentHashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime()));
                }
                if (cVarA.b.compareAndSet(0, -1)) {
                    sg.bigo.ads.common.t.a.a(0, "ConfigInitProcessor", "Failed to init config and set status.");
                }
            }
            a aVar = this.b;
            if (aVar != null) {
                aVar.a(i, i2, str);
            }
        }
    }

    public e(@NonNull Context context, @NonNull sg.bigo.ads.controller.b.d dVar, @NonNull sg.bigo.ads.controller.b.h hVar, @NonNull sg.bigo.ads.common.g gVar, @NonNull sg.bigo.ads.controller.a.b bVar) {
        this.h = context;
        this.a = gVar;
        this.b = dVar;
        this.c = hVar;
        this.i = bVar;
    }

    private void a(int i, int i2) {
        if (this.f80k.get() != null) {
            return;
        }
        this.f80k.set(new sg.bigo.ads.controller.g.h(this.a, this.i, sg.bigo.ads.controller.b.e.E(), this));
        this.g = i;
        this.d = SystemClock.elapsedRealtime();
        this.e = sg.bigo.ads.common.f.b.d();
        this.f.incrementAndGet();
        this.l = i2;
        String strA = this.a.a();
        if (q.a(strA)) {
            b(1100, "App id cannot be empty, please pass the id when initializing bigo sdk");
        } else if (c.a().a(strA)) {
            this.f80k.get().b();
        } else {
            b(1101, "The slot id is invalid, please make sure the id is aligned with app id.");
        }
    }

    public static /* synthetic */ void a(e eVar) {
        eVar.f80k.set(null);
        Iterator<b> it = eVar.f79j.iterator();
        while (it.hasNext()) {
            it.next().a(eVar.l);
        }
        eVar.f79j.clear();
    }

    public final void a(final int i, final int i2, final int i3, @NonNull final String str, @Nullable Object obj) {
        sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.e.e.2
            @Override // java.lang.Runnable
            public final void run() {
                e eVar;
                int i4;
                sg.bigo.ads.common.t.a.a(0, "GlobalConfig", "request error, seq=" + i + ", error=" + i2 + ", message=" + str);
                StringBuilder sb = new StringBuilder("Error from server: ");
                sb.append(str);
                String string = sb.toString();
                if (i3 == -9) {
                    eVar = e.this;
                    i4 = 1105;
                } else {
                    eVar = e.this;
                    i4 = 1104;
                }
                eVar.b(i4, string);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                e eVar2 = e.this;
                long j2 = jElapsedRealtime - eVar2.d;
                int i5 = i2;
                int i6 = i3;
                String str2 = str;
                int i7 = eVar2.g;
                boolean z = eVar2.e;
                int i8 = eVar2.f.get();
                sg.bigo.ads.common.g gVar = e.this.a;
                sg.bigo.ads.core.d.b.a(j2, i5, i6, str2, i7, z, i8, gVar == null ? null : gVar.X());
            }
        });
    }

    public final void a(int i, @NonNull String str) {
        a(i, str, false);
    }

    public final void a(final int i, @NonNull final String str, final boolean z) {
        sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.e.e.1
            @Override // java.lang.Runnable
            public final void run() {
                int andSet = 0;
                sg.bigo.ads.common.t.a.a(0, 3, "GlobalConfig", "request success, seq=" + i + ", result=" + str);
                e eVar = e.this;
                int i2 = eVar.g;
                if (z) {
                    i2 = 2;
                }
                try {
                    boolean zN = eVar.b.N();
                    JSONObject jSONObject = new JSONObject(str);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("global");
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("slots");
                    if (jSONObjectOptJSONObject != null && jSONArrayOptJSONArray != null) {
                        e.this.b.e(jSONObjectOptJSONObject);
                        e eVar2 = e.this;
                        eVar2.b.c(eVar2.h);
                        e.this.c.a(jSONArrayOptJSONArray);
                        e eVar3 = e.this;
                        eVar3.c.c(eVar3.h);
                        sg.bigo.ads.a aVarA = BigoAdSdk.a(e.this.h);
                        aVarA.a = e.this.a.a();
                        aVarA.c(e.this.h);
                        if (!z) {
                            e.a(e.this);
                            andSet = e.this.f.getAndSet(0);
                        }
                        int i3 = andSet;
                        long jI = e.this.b.i();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        e eVar4 = e.this;
                        long j2 = jElapsedRealtime - eVar4.d;
                        boolean z2 = eVar4.e;
                        sg.bigo.ads.common.g gVar = eVar4.a;
                        sg.bigo.ads.core.d.b.a(jI, j2, zN, i2, z2, i3, gVar == null ? null : gVar.X());
                        h.a().a(e.this.b.J());
                        return;
                    }
                    if (!z) {
                        e.this.b(1102, "Missing `global` or `slots` params.");
                    }
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    e eVar5 = e.this;
                    long j4 = jElapsedRealtime2 - eVar5.d;
                    boolean z3 = eVar5.e;
                    int i4 = eVar5.f.get();
                    sg.bigo.ads.common.g gVar2 = e.this.a;
                    sg.bigo.ads.core.d.b.a(j4, 1102, 10002, "Missing `global` or `slots` params.", i2, z3, i4, gVar2 == null ? null : gVar2.X());
                } catch (JSONException unused) {
                    if (!z) {
                        e.this.b(1103, "Failed to parse global config.");
                    }
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                    e eVar6 = e.this;
                    long j5 = jElapsedRealtime3 - eVar6.d;
                    boolean z4 = eVar6.e;
                    int i5 = eVar6.f.get();
                    sg.bigo.ads.common.g gVar3 = e.this.a;
                    sg.bigo.ads.core.d.b.a(j5, 1103, 10002, "Failed to parse global config.", i2, z4, i5, gVar3 == null ? null : gVar3.X());
                }
            }
        });
    }

    @WorkerThread
    public final void a(@Nullable a aVar, int i) {
        b bVar = new b(this.a.a(), aVar, this.b, this.c, this.a, this.i, this);
        int iC = this.b.C();
        if (iC != 2) {
            if (iC == 3) {
                this.f79j.add(bVar);
                a(i, iC);
                return;
            } else if (iC == 4) {
                bVar.a(iC);
                a(i, iC);
                return;
            } else if (iC != 5) {
                return;
            }
        }
        bVar.a(iC);
    }

    public final void b(int i, String str) {
        this.f80k.set(null);
        if (this.f79j.isEmpty()) {
            return;
        }
        this.f79j.remove(0).a(this.l, i, str);
        if (this.f79j.isEmpty()) {
            return;
        }
        a(this.g, this.l);
    }
}
