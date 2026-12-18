package sg.bigo.ads.controller.a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.utils.l;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b {
    public final sg.bigo.ads.controller.a.a a;
    public final sg.bigo.ads.common.g b;

    @Nullable
    public sg.bigo.ads.controller.b g;
    private final sg.bigo.ads.api.a.h h;
    private final Context i;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean(false);
    private final g k = new g() { // from class: sg.bigo.ads.controller.a.b.1
        public final void a(String str) {
            b.this.a.a(0L);
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[saveAsync], reSave config, fromUrlPath=".concat(String.valueOf(str)));
        }

        public final void a(String str, boolean z) {
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "fetchConfig, country=" + str + ", fromSDKConfigUrl=" + z);
            if (!z) {
                b.a(b.this, (sg.bigo.ads.controller.g.k.a) null);
            }
            b.a(b.this, str, true);
        }
    };

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Runnable f68l = new Runnable() { // from class: sg.bigo.ads.controller.a.b.2
        @Override // java.lang.Runnable
        public final void run() {
            if (b.a(b.this, new sg.bigo.ads.controller.g.k.a() { // from class: sg.bigo.ads.controller.a.b.2.1
                @Override // sg.bigo.ads.controller.g.k.a
                public final void a(String str, int i, int i2, int i3, @NonNull String str2, @Nullable Map<String, Object> map) {
                    b bVar = b.this;
                    b.a(bVar, bVar.b.v(), false);
                }

                @Override // sg.bigo.ads.controller.g.k.a
                public final void a(String str, int i, String str2, @Nullable Map<String, Object> map) {
                }
            })) {
                return;
            }
            b bVar = b.this;
            b.a(bVar, bVar.b.v(), false);
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map<String, String> f67j = new ConcurrentHashMap();

    /* JADX INFO: renamed from: sg.bigo.ads.controller.a.b$3, reason: invalid class name */
    public class AnonymousClass3 implements sg.bigo.ads.controller.g.k.a {
        public final /* synthetic */ sg.bigo.ads.controller.a.a.c a;
        public final /* synthetic */ sg.bigo.ads.controller.g.k.a b;

        public AnonymousClass3(sg.bigo.ads.controller.a.a.c cVar, sg.bigo.ads.controller.g.k.a aVar) {
            this.a = cVar;
            this.b = aVar;
        }

        @Override // sg.bigo.ads.controller.g.k.a
        public final void a(String str, int i, int i2, int i3, @NonNull String str2, @Nullable Map<String, Object> map) {
            sg.bigo.ads.controller.g.k.a aVar = this.b;
            if (aVar != null) {
                aVar.a(str, i, i2, i3, str2, map);
            }
        }

        @Override // sg.bigo.ads.controller.g.k.a
        public final void a(String str, int i, String str2, @Nullable Map<String, Object> map) {
            this.a.h = System.currentTimeMillis();
            b.this.a.a(0L);
            sg.bigo.ads.controller.g.k.a aVar = this.b;
            if (aVar != null) {
                aVar.a(str, i, str2, map);
            }
        }
    }

    public static class a {
        public final k a;
        public final String b;
        public final long c;

        private a(k kVar, String str, long j4) {
            this.a = kVar;
            this.b = str;
            this.c = j4;
        }

        public /* synthetic */ a(k kVar, String str, long j4, byte b) {
            this(kVar, str, j4);
        }
    }

    public b(@NonNull Context context, @NonNull sg.bigo.ads.common.g gVar, @NonNull sg.bigo.ads.api.a.h hVar) {
        this.i = context;
        this.a = new sg.bigo.ads.controller.a.a(context, hVar);
        this.b = gVar;
        this.h = hVar;
    }

    public static /* synthetic */ boolean a(b bVar, final String str, boolean z) {
        bVar.e.compareAndSet(false, z);
        if (!bVar.d.compareAndSet(false, true)) {
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] fetch pay svr config return because is fetching, fetch free svr config after fail -> ".concat(String.valueOf(z)));
            return false;
        }
        sg.bigo.ads.controller.a.a.f fVar = bVar.a.j;
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] fetch pay svr config, canFetch=" + fVar.a() + ", fetch free svr config after fail -> " + z);
        final ValueCallback<a> valueCallback = new ValueCallback<a>() { // from class: sg.bigo.ads.controller.a.b.5
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(a aVar) {
                k kVar;
                a aVar2 = aVar;
                b.this.d.set(false);
                b.this.e.set(false);
                b.this.f.set(false);
                if (aVar2 == null || (kVar = aVar2.a) == null) {
                    return;
                }
                b.this.a(aVar2.b, kVar.a, aVar2.c, true);
            }
        };
        final ValueCallback<String> valueCallback2 = new ValueCallback<String>() { // from class: sg.bigo.ads.controller.a.b.6
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(String str2) {
                sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] all svr urls are fail");
                b.this.e.set(false);
                b.this.f.set(false);
            }
        };
        if (fVar.a()) {
            fVar.b();
            bVar.a(str, fVar, valueCallback, new ValueCallback<String>() { // from class: sg.bigo.ads.controller.a.b.7
                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(String str2) {
                    b.this.d.set(false);
                    if (b.this.e.compareAndSet(true, false) && b.this.f.compareAndSet(false, true)) {
                        b.this.a(str, valueCallback, valueCallback2);
                    } else {
                        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] all pay svr urls are fail");
                    }
                }
            });
            return true;
        }
        if (bVar.e.compareAndSet(true, false) && bVar.f.compareAndSet(false, true)) {
            bVar.a(str, valueCallback, valueCallback2);
        }
        bVar.d.set(false);
        return false;
    }

    public static /* synthetic */ boolean a(b bVar, final sg.bigo.ads.controller.g.k.a aVar) {
        final sg.bigo.ads.controller.a.a.c cVar = bVar.a.g;
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[sdk config] fetch sdk config, canFetch=" + cVar.a() + ", ignoreFetchInterval=false");
        if (!bVar.c.compareAndSet(false, true)) {
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[sdk config] fetch sdk config return because it is fetching.");
            return false;
        }
        if (!cVar.a()) {
            bVar.c.set(false);
            return false;
        }
        cVar.g = System.currentTimeMillis();
        bVar.a.a(0L);
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[saveAsync], fetch sdk config");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        new sg.bigo.ads.controller.g.k(bVar.b, bVar, new sg.bigo.ads.controller.g.k.a() { // from class: sg.bigo.ads.controller.a.b.4
            @Override // sg.bigo.ads.controller.g.k.a
            public final void a(String str, int i, int i2, int i3, @NonNull String str2, @Nullable Map<String, Object> map) {
                b.this.c.set(false);
                if (TextUtils.isEmpty(l.a(map, "host_cfg"))) {
                    sg.bigo.ads.core.d.b.a(jElapsedRealtime > 0 ? SystemClock.elapsedRealtime() - jElapsedRealtime : 0L, false, str, 4001, "code=" + i2 + ",subCode=" + i3 + ",message=" + str2);
                }
                sg.bigo.ads.controller.g.k.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(str, i, i2, i3, str2, map);
                }
                sg.bigo.ads.controller.b bVar2 = b.this.g;
                if (bVar2 != null) {
                    bVar2.a(i, i2, i3, str2, map);
                }
            }

            @Override // sg.bigo.ads.controller.g.k.a
            public final void a(String str, int i, String str2, @Nullable Map<String, Object> map) {
                b.this.c.set(false);
                cVar.h = System.currentTimeMillis();
                b.this.a.a(0L);
                sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[saveAsync], fetch sdk config, on sdk config fetch success");
                if (TextUtils.isEmpty(l.a(map, "host_cfg"))) {
                    sg.bigo.ads.core.d.b.a(jElapsedRealtime > 0 ? SystemClock.elapsedRealtime() - jElapsedRealtime : 0L, false, str, 4002, "host_cfg is empty.");
                }
                sg.bigo.ads.controller.g.k.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(str, i, str2, map);
                }
                sg.bigo.ads.controller.b bVar2 = b.this.g;
                if (bVar2 != null) {
                    bVar2.a(i, str2);
                }
            }
        }).b();
        return true;
    }

    @NonNull
    public final h a(String str, String str2, long j4, boolean z) {
        h hVarA = this.a.a(str, str2, this.f67j, this.b.v(), this.h.s());
        long jElapsedRealtime = j4 <= 0 ? 0L : SystemClock.elapsedRealtime() - j4;
        if (hVarA.b) {
            this.a.a(0L);
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[saveAsync], update host config, configSource=" + str2 + ", result=" + hVarA);
            if (z) {
                sg.bigo.ads.core.d.b.a(jElapsedRealtime, hVarA.c, str2, true);
            }
        } else {
            int i = hVarA.d;
            if (i == 0) {
                if (z) {
                    sg.bigo.ads.core.d.b.a(jElapsedRealtime, hVarA.c, str2, false);
                }
            } else if (z) {
                sg.bigo.ads.core.d.b.a(jElapsedRealtime, hVarA.c, str2, i, hVarA.e);
            }
        }
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "updateHostConfig, configSource=" + str2 + ", update result=" + hVarA);
        return hVarA;
    }

    public final void a(long j4, String str) {
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "fetchAntiBanConfig, delayMillis=" + j4 + ", from=" + str);
        sg.bigo.ads.common.n.d.a(this.f68l);
        sg.bigo.ads.common.n.d.a(1, this.f68l, Math.max(j4, 0L));
    }

    public final void a(String str, String str2) {
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "addExtraHost, country=" + str + ", host=" + str2);
        if (d.a(str2)) {
            if (q.a((CharSequence) str)) {
                str = "all";
            }
            this.f67j.put(str, str2);
            if (this.a.a(str, str2)) {
                this.a.a(10L);
                sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "saveAsync, addExtraHost, delayMillis=10");
            }
        }
    }

    public final void a(@NonNull final String str, @NonNull final sg.bigo.ads.controller.a.a.g gVar, @Nullable final ValueCallback<a> valueCallback, @Nullable final ValueCallback<String> valueCallback2) {
        final k kVarA = gVar.a(str);
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] [saveAsync] fetch svr config, country=" + str + ", url=" + kVarA);
        this.a.a(0L);
        if (kVarA == null) {
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue("not available url.");
            }
        } else {
            sg.bigo.ads.common.u.b.a aVar = new sg.bigo.ads.common.u.b.a(new sg.bigo.ads.common.u.b.d(kVarA.a), this.i);
            ((sg.bigo.ads.common.u.b.c) aVar).k = sg.bigo.ads.common.u.a.e.b();
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            sg.bigo.ads.common.u.g.a(aVar, new sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.a, sg.bigo.ads.common.u.c.d>() { // from class: sg.bigo.ads.controller.a.b.9
                @Override // sg.bigo.ads.common.u.b
                public final /* synthetic */ sg.bigo.ads.common.u.c.c a(@NonNull sg.bigo.ads.common.u.c.a aVar2) {
                    return new sg.bigo.ads.common.u.c.d(aVar2);
                }

                @Override // sg.bigo.ads.common.u.b
                public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.c.c cVar2) {
                    sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] succeed to fetch net disk url: " + kVarA.a);
                    String strA = ((sg.bigo.ads.common.u.c.d) cVar2).a();
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(new a(kVarA, strA, jElapsedRealtime, (byte) 0));
                    }
                }

                @Override // sg.bigo.ads.common.u.b
                public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.h hVar) {
                    sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] try another net disk url due to failed to fetch net disk url: " + kVarA.a);
                    sg.bigo.ads.core.d.b.a(jElapsedRealtime > 0 ? SystemClock.elapsedRealtime() - jElapsedRealtime : 0L, false, kVarA.a, 4000, "NetError:" + hVar.a + ", " + hVar.getMessage());
                    b.this.a(str, gVar, valueCallback, valueCallback2);
                }
            });
        }
    }

    public final boolean a(String str, final ValueCallback<a> valueCallback, ValueCallback<String> valueCallback2) {
        final sg.bigo.ads.controller.a.a.e eVar = this.a.k;
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] fetch free svr config, canFetch=" + eVar.a());
        if (!eVar.a()) {
            this.f.set(false);
            return false;
        }
        eVar.b();
        a(str, eVar, new ValueCallback<a>() { // from class: sg.bigo.ads.controller.a.b.8
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(a aVar) {
                eVar.a(true);
                b.this.a.a(0L);
                sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] [saveAsync], fetch third free svr config, onSuccess");
                valueCallback.onReceiveValue(aVar);
            }
        }, valueCallback2);
        return true;
    }

    public final f b(@NonNull String str, String str2) {
        f.a aVar = new f.a(this.a, this.b, this.h, str, str2);
        aVar.a(this.k);
        return aVar;
    }
}
