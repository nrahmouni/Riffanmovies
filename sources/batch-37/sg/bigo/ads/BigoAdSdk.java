package sg.bigo.ads;

import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.AdConfig;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.core.d;
import sg.bigo.ads.common.e;
import sg.bigo.ads.common.m;
import sg.bigo.ads.common.o;
import sg.bigo.ads.common.p.h;
import sg.bigo.ads.common.utils.f;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.t;
import sg.bigo.ads.controller.e.a.AnonymousClass4;
import sg.bigo.ads.controller.e.a.AnonymousClass5;
import sg.bigo.ads.controller.e.a.AnonymousClass6;
import sg.bigo.ads.controller.e.a.AnonymousClass9;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class BigoAdSdk {
    private static sg.bigo.ads.controller.e.a d;
    private static volatile a e;
    private static final AtomicBoolean a = new AtomicBoolean(false);
    private static final AtomicBoolean b = new AtomicBoolean(false);
    private static final AtomicBoolean c = new AtomicBoolean(false);
    private static final CopyOnWriteArrayList<InitListener> f = new CopyOnWriteArrayList<>();
    private static final List<Pair<String, String>> g = new ArrayList();

    /* JADX INFO: renamed from: sg.bigo.ads.BigoAdSdk$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ConsentOptions.values().length];
            a = iArr;
            try {
                iArr[ConsentOptions.LGPD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ConsentOptions.GDPR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ConsentOptions.CCPA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ConsentOptions.COPPA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface InitListener {
        void onInitialized();
    }

    @NonNull
    public static a a(@NonNull Context context) {
        if (e == null) {
            e = new a(context);
        }
        if (!((e) e).c) {
            e.b(context);
        }
        return e;
    }

    public static sg.bigo.ads.controller.e.a.C0028a<sg.bigo.ads.api.b> a(sg.bigo.ads.api.b bVar, sg.bigo.ads.controller.c cVar) {
        String str;
        bVar.g.f = System.currentTimeMillis();
        sg.bigo.ads.controller.a aVar = new sg.bigo.ads.controller.a(cVar);
        if (!a.get()) {
            aVar.a(0, AdError.ERROR_CODE_UNINITIALIZED, 0, "Please initialize SDK before request ads.", new Pair(bVar, null));
            return null;
        }
        b(d.a);
        sg.bigo.ads.controller.e.a aVar2 = d;
        if (q.a(aVar2.e.a.getAppKey())) {
            aVar.a(0, 1013, 10000, "App id cannot be empty, please pass the id when initializing bigo sdk.", new Pair(bVar, null));
            return null;
        }
        d dVarB = bVar.b();
        if (dVarB != null) {
            aVar.a(0, dVarB.a, dVarB.b, dVarB.c, new Pair(bVar, null));
            return null;
        }
        int i = 0;
        if (!sg.bigo.ads.common.x.a.q()) {
            sg.bigo.ads.controller.e.a.C0028a<sg.bigo.ads.api.b> c0028a = new sg.bigo.ads.controller.e.a.C0028a<>(bVar, aVar, (byte) 0);
            sg.bigo.ads.common.n.d.a(3, aVar2.new AnonymousClass9(bVar, c0028a));
            return c0028a;
        }
        String str2 = "Missing CCPA consent";
        if (sg.bigo.ads.common.x.a.m() == 2) {
            str = "Missing GDPR consent";
            i = 1;
        } else {
            str = "Missing CCPA consent";
        }
        if (sg.bigo.ads.common.x.a.o() == 2) {
            i++;
            str = "Missing LGPD consent";
        }
        if (sg.bigo.ads.common.x.a.n() == 2) {
            i++;
        } else {
            str2 = str;
        }
        if (sg.bigo.ads.common.x.a.p() == 2) {
            i++;
            str2 = "Missing COPPA consent";
        }
        aVar.a(0, AdError.ERROR_CODE_INVALID_REQUEST, 800, i > 1 ? "Missing user consent" : str2, new Pair(bVar, null));
        return null;
    }

    private static void a(final Context context, @NonNull final ConsentOptions consentOptions, boolean z) {
        boolean zA = a(consentOptions, z);
        if (z || !zA) {
            return;
        }
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.BigoAdSdk.2
            @Override // java.lang.Runnable
            public final void run() {
                HashMap map = new HashMap();
                map.put(ConsentOptions.GDPR, Integer.valueOf(sg.bigo.ads.common.x.a.m()));
                map.put(ConsentOptions.LGPD, Integer.valueOf(sg.bigo.ads.common.x.a.o()));
                map.put(ConsentOptions.CCPA, Integer.valueOf(sg.bigo.ads.common.x.a.n()));
                map.put(ConsentOptions.COPPA, Integer.valueOf(sg.bigo.ads.common.x.a.p()));
                map.remove(consentOptions);
                int iL = sg.bigo.ads.common.x.a.l();
                sg.bigo.ads.common.t.a.a(2, 5, "", "Revoking user consent...The cached data of user will be deleted now.");
                sg.bigo.ads.core.d.b.b bVar = sg.bigo.ads.core.d.c.a().b;
                if (bVar != null) {
                    bVar.c.f();
                }
                sg.bigo.ads.core.b.b.a aVar = sg.bigo.ads.core.b.b.a().a;
                if (aVar != null) {
                    aVar.b.g();
                }
                sg.bigo.ads.core.e.a.c cVarA = sg.bigo.ads.core.e.a.c.a();
                cVarA.e = context.getApplicationContext();
                cVarA.b();
                cVarA.a.clear();
                sg.bigo.ads.core.player.b bVarA = sg.bigo.ads.core.player.b.a();
                Context context2 = context;
                sg.bigo.ads.common.h.b bVar2 = bVarA.g;
                if (bVar2 != null) {
                    sg.bigo.ads.common.h.b.b.a();
                    bVar2.a.clear();
                    bVar2.c.clear();
                    bVar2.b.clear();
                    bVar2.d.clear();
                }
                List list = bVarA.d;
                if (list != null) {
                    list.clear();
                }
                List list2 = bVarA.e;
                if (list2 != null) {
                    list2.clear();
                }
                Map map2 = bVarA.f;
                if (map2 != null) {
                    map2.clear();
                }
                h.a.a.e(context2);
                f.b(new File(o.a(context)));
                sg.bigo.ads.common.g.a.a.a();
                sg.bigo.ads.common.x.a.s();
                BigoAdSdk.a(consentOptions);
                for (Map.Entry entry : map.entrySet()) {
                    int i = AnonymousClass5.a[((ConsentOptions) entry.getKey()).ordinal()];
                    if (i == 1) {
                        sg.bigo.ads.common.x.a.e(((Integer) entry.getValue()).intValue());
                    } else if (i == 2) {
                        sg.bigo.ads.common.x.a.c(((Integer) entry.getValue()).intValue());
                    } else if (i == 3) {
                        sg.bigo.ads.common.x.a.d(((Integer) entry.getValue()).intValue());
                    } else if (i == 4) {
                        sg.bigo.ads.common.x.a.f(((Integer) entry.getValue()).intValue());
                    }
                }
                sg.bigo.ads.common.x.a.b(iL);
            }
        });
    }

    public static /* synthetic */ void a(final String str) {
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.BigoAdSdk.4
            @Override // java.lang.Runnable
            public final void run() {
                if (BigoAdSdk.d != null) {
                    for (Pair pair : BigoAdSdk.g) {
                        BigoAdSdk.d.a((String) pair.first, (String) pair.second);
                    }
                    Map mapB = sg.bigo.ads.controller.a.d.b(str);
                    if (!k.a(mapB)) {
                        for (Map.Entry entry : mapB.entrySet()) {
                            BigoAdSdk.d.a((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                }
                BigoAdSdk.g.clear();
            }
        });
    }

    public static /* synthetic */ boolean a(ConsentOptions consentOptions) {
        return a(consentOptions, false);
    }

    private static boolean a(@NonNull ConsentOptions consentOptions, boolean z) {
        int i = z ? 1 : 2;
        boolean z3 = false;
        int i2 = AnonymousClass5.a[consentOptions.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4 && i != sg.bigo.ads.common.x.a.p()) {
                        sg.bigo.ads.common.x.a.f(i);
                        z3 = true;
                    }
                } else if (i != sg.bigo.ads.common.x.a.n()) {
                    sg.bigo.ads.common.x.a.d(i);
                    z3 = true;
                }
            } else if (i != sg.bigo.ads.common.x.a.m()) {
                sg.bigo.ads.common.x.a.c(i);
                z3 = true;
            }
        } else if (i != sg.bigo.ads.common.x.a.o()) {
            sg.bigo.ads.common.x.a.e(i);
            z3 = true;
        }
        if (z3) {
            c.set(true);
        }
        return z3;
    }

    public static void addExtraHost(@Nullable final String str, @Nullable final String str2) {
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.BigoAdSdk.3
            @Override // java.lang.Runnable
            public final void run() {
                if (BigoAdSdk.d == null || !BigoAdSdk.a.get()) {
                    BigoAdSdk.g.add(Pair.create(str, str2));
                } else {
                    BigoAdSdk.d.a(str, str2);
                }
            }
        });
    }

    private static void b(@NonNull Context context) {
        if (!sg.bigo.ads.common.m.b.f()) {
            sg.bigo.ads.common.t.a.a(0, 3, "GDPR", "GDPRContent is not changed, so return");
            return;
        }
        sg.bigo.ads.common.m.b.g();
        c.set(true);
        if (!sg.bigo.ads.common.x.b.a()) {
            sg.bigo.ads.common.x.b.a = context.getApplicationContext();
        }
        if (!sg.bigo.ads.common.m.b.a()) {
            sg.bigo.ads.common.m.b.a(context.getApplicationContext());
        }
        if (!sg.bigo.ads.common.m.b.e(context)) {
            a(context, ConsentOptions.GDPR, sg.bigo.ads.common.x.a.l() != 2);
            sg.bigo.ads.common.t.a.a(0, 3, "GDPR", "GDPR applies is null, so return");
        } else if (sg.bigo.ads.common.m.a.b()) {
            a(context, ConsentOptions.GDPR, sg.bigo.ads.common.m.a.a());
        } else {
            a(context, ConsentOptions.GDPR, true);
        }
    }

    @Nullable
    public static String getBidderToken() {
        String str;
        String str2;
        if (!a.get()) {
            str = "BigoAdSdk";
            str2 = "Please initialize SDK before get bidder token.";
        } else {
            if (d != null) {
                if (c.compareAndSet(true, false)) {
                    sg.bigo.ads.controller.e.a aVar = d;
                    sg.bigo.ads.controller.e.f fVar = aVar.g;
                    if (fVar == null) {
                        fVar = new sg.bigo.ads.controller.e.f();
                        aVar.g = fVar;
                    }
                    if (fVar.a != null) {
                        synchronized (sg.bigo.ads.controller.e.f.class) {
                            fVar.a = null;
                        }
                    }
                }
                sg.bigo.ads.controller.e.a aVar2 = d;
                if (aVar2.e == null) {
                    return null;
                }
                sg.bigo.ads.controller.e.f fVar2 = aVar2.g;
                if (fVar2 == null) {
                    fVar2 = new sg.bigo.ads.controller.e.f();
                    aVar2.g = fVar2;
                }
                sg.bigo.ads.controller.e.d dVar = aVar2.e;
                sg.bigo.ads.controller.e.f.b = true;
                sg.bigo.ads.api.a.h hVar = i.a;
                int iW = hVar != null ? hVar.w() : 0;
                if (iW == 1) {
                    return fVar2.b(dVar);
                }
                if (iW != 2) {
                    return fVar2.a(dVar);
                }
                return (fVar2.a == null || fVar2.c == 0 || System.currentTimeMillis() - fVar2.c > 300000) ? fVar2.b(dVar) : fVar2.a(dVar);
            }
            str = "BigoAdSdk";
            str2 = "Error to get bidder token with empty controller.";
        }
        sg.bigo.ads.common.t.a.a(0, str, str2);
        return null;
    }

    @NonNull
    public static String getHashId() {
        return "2118b87";
    }

    @NonNull
    public static String getSDKVersion() {
        return "50400";
    }

    @NonNull
    public static String getSDKVersionName() {
        return "5.4.0";
    }

    public static void initialize(@NonNull Context context, @NonNull AdConfig adConfig, @Nullable InitListener initListener) {
        boolean z = !a.get();
        if (!z) {
            sg.bigo.ads.common.t.a.a(2, 5, "", "Bigo Ads SDK init had been invoked.");
        }
        if (sg.bigo.ads.controller.e.c.a().b.get() == -1) {
            sg.bigo.ads.common.t.a.a(2, 5, "", "Bigo Ads SDK wait to initing due to empty config.");
            z = true;
        }
        if (!z) {
            sg.bigo.ads.common.t.a.a(2, 5, "", "Avoid initializing Bigo Ads SDK repeatedly.");
            if (initListener != null) {
                initListener.onInitialized();
                return;
            }
            return;
        }
        if (initListener != null) {
            f.add(initListener);
        }
        m.a(context);
        m.a(adConfig);
        Context applicationContext = context.getApplicationContext();
        m.a(applicationContext);
        if (b.getAndSet(true)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zIsDebug = adConfig.isDebug();
        sg.bigo.ads.common.y.a.a((int) (System.currentTimeMillis() / 1000));
        sg.bigo.ads.common.x.b.a = applicationContext;
        sg.bigo.ads.common.m.b.a(applicationContext);
        sg.bigo.ads.common.d.a.a().a(applicationContext);
        b(context);
        t.a(zIsDebug);
        final String extra = adConfig.getExtra("host_rules");
        sg.bigo.ads.controller.e.a aVar = new sg.bigo.ads.controller.e.a(applicationContext, adConfig);
        d = aVar;
        Runnable runnable = new Runnable() { // from class: sg.bigo.ads.BigoAdSdk.1
            @Override // java.lang.Runnable
            public final void run() {
                BigoAdSdk.a.set(true);
                BigoAdSdk.b.set(false);
                BigoAdSdk.a(extra);
                sg.bigo.ads.common.t.a.a(2, 4, "", "Initialized Bigo Ads SDK successfully.");
                for (InitListener initListener2 : BigoAdSdk.f) {
                    if (initListener2 != null) {
                        initListener2.onInitialized();
                    }
                }
                BigoAdSdk.f.clear();
                if (c.a.a().isEmpty()) {
                    return;
                }
                sg.bigo.ads.common.n.d.a(3, new c.2());
            }
        };
        aVar.j = jElapsedRealtime;
        aVar.e.a = adConfig;
        aVar.g = new sg.bigo.ads.controller.e.f();
        sg.bigo.ads.common.n.d.a(aVar.new AnonymousClass4());
        sg.bigo.ads.common.n.d.a(3, aVar.new AnonymousClass5(runnable));
        sg.bigo.ads.common.n.e.a(aVar.new AnonymousClass6());
    }

    public static boolean isInitialized() {
        return a.get();
    }

    public static boolean isOffice() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041 */
    public static void setUserConsent(@NonNull Context context, @NonNull ConsentOptions consentOptions, boolean z) {
        String strValueOf;
        String str;
        if (!sg.bigo.ads.common.x.b.a()) {
            sg.bigo.ads.common.x.b.a = context.getApplicationContext();
        }
        if (!sg.bigo.ads.common.m.b.a()) {
            sg.bigo.ads.common.m.b.a(context.getApplicationContext());
        }
        sg.bigo.ads.common.n.d.a(3, new c.1(context, consentOptions, z));
        if (consentOptions == ConsentOptions.GDPR) {
            sg.bigo.ads.common.x.a.a(z);
            if (sg.bigo.ads.common.m.b.e(context)) {
                strValueOf = String.valueOf(z);
                str = "Filter the consent status from user: ";
            } else {
                a(context, consentOptions, z);
                strValueOf = String.valueOf(z);
                str = "Update the consent status from user: ";
            }
        } else {
            a(context, consentOptions, z);
            strValueOf = String.valueOf(z);
            str = "Update the consent status from user: ";
        }
        sg.bigo.ads.common.t.a.a(2, 4, "", str.concat(strValueOf));
    }
}
