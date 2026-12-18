package com.inmobi.media;

import android.content.ComponentName;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import android.webkit.WebView;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.window.embedding.ActivityFilter;
import androidx.window.embedding.ActivityRule;
import androidx.window.embedding.RuleController;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.api.GoogleApiClient;
import com.iab.omid.library.inmobi.Omid;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Tc {
    public static boolean b;
    public static final Tc a = new Tc();
    public static final Sc c = new Sc();

    public static final /* synthetic */ void a(Tc tc) {
        tc.getClass();
        b();
    }

    public static final void b(Context context) {
        wh.p.g(context, "$context");
        wh.p.f("Tc", "TAG");
        try {
            wh.p.g(context, "context");
            WebView webView = new WebView(context);
            webView.setWebViewClient(new Id());
            webView.clearCache(true);
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    @UiThread
    public final boolean c() {
        try {
            wh.s.b(CustomTabsClient.class).f();
            wh.s.b(Omid.class).f();
            return false;
        } catch (NoClassDefFoundError unused) {
            return true;
        }
    }

    public static final void d(Context context) {
        e6 e6VarA;
        String string;
        Context contextD;
        JSONObject jSONObject;
        wh.p.g(context, "$context");
        Lb lb = Lb.a;
        if (lb.b(context) && s4.a(context).isEmpty()) {
            lb.a(context, false);
        }
        c3 c3Var = c3.a;
        wh.p.d("c3");
        LinkedList linkedList = new LinkedList(R1.a((Y2) Db.d.getValue(), null, null, null, null, null, null, 63));
        c3.b = linkedList;
        Object objClone = linkedList.clone();
        wh.p.e(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
        c3.c = (LinkedList) objClone;
        ScheduledExecutorService scheduledExecutorService = e0.a;
        wh.p.g("AdQualityComponent", "tag");
        wh.p.g("starting", "message");
        Log.i("AdQualityComponent", "starting");
        if (e0.d == null) {
            e0.d = new c0(e0.e);
        }
        c0 c0Var = e0.d;
        if (c0Var == null) {
            wh.p.y("executor");
            c0Var = null;
        }
        if (c0Var.b.get()) {
            wh.p.g("AdQualityComponent", "tag");
            wh.p.g("already started", "message");
            Log.i("AdQualityComponent", "already started");
        } else {
            c0 c0Var2 = e0.d;
            if (c0Var2 == null) {
                wh.p.y("executor");
                c0Var2 = null;
            }
            c0Var2.a();
        }
        u5.b();
        u5.a();
        O3 o3 = N3.a;
        LinkedHashMap linkedHashMap = K2.a;
        AdConfig adConfig = (AdConfig) V4.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null);
        p0 adReqDeprecateChecker = adConfig.getAdReqDeprecateChecker();
        N3.e = adReqDeprecateChecker != null ? adReqDeprecateChecker.a(true) : true;
        N3.e();
        if (adConfig.getRendering().getEnableImmersive()) {
            if (N3.i && (contextD = Kb.d()) != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6 e6VarA2 = d6.a(contextD, "display_info_store");
                wh.p.g("safe_area", com.ironsource.a9.h.W);
                String string2 = e6VarA2.a.getString("safe_area", null);
                if (string2 != null) {
                    try {
                        jSONObject = new JSONObject(string2);
                    } catch (JSONException unused) {
                        wh.p.f("N3", "TAG");
                        jSONObject = null;
                    }
                } else {
                    jSONObject = null;
                }
                N3.f = jSONObject;
                wh.p.f("N3", "TAG");
                Objects.toString(N3.f);
            }
            if (N3.i) {
                if (N3.f() != null) {
                    wh.p.f("N3", "TAG");
                } else {
                    Context contextD2 = Kb.d();
                    if (contextD2 != null) {
                        ConcurrentHashMap concurrentHashMap2 = e6.b;
                        e6 e6VarA3 = d6.a(contextD2, "display_info_store");
                        wh.p.g("nav_bar_type", com.ironsource.a9.h.W);
                        int i = e6VarA3.a.getInt("nav_bar_type", -1);
                        Integer numValueOf = Integer.valueOf(i);
                        N3.g = numValueOf;
                        if (i == -1) {
                            numValueOf = null;
                        }
                        N3.g = numValueOf;
                        wh.p.f("N3", "TAG");
                    }
                }
            }
        }
        String str = fa.a;
        try {
            Context contextD3 = Kb.d();
            if (contextD3 != null && fa.c.getPurchases().getInapp()) {
                Context contextD4 = Kb.d();
                if (contextD4 != null) {
                    ConcurrentHashMap concurrentHashMap3 = e6.b;
                    e6VarA = d6.a(contextD4, "purchase_store");
                } else {
                    e6VarA = null;
                }
                if (e6VarA != null) {
                    wh.p.g("purchase_pref", com.ironsource.a9.h.W);
                    string = e6VarA.a.getString("purchase_pref", null);
                } else {
                    string = null;
                }
                if (string != null) {
                    fa.a = string;
                }
                if (fa.a(contextD3)) {
                    fa.d = 1;
                    wa waVar = new wa();
                    fa.b = waVar;
                    waVar.a(contextD3, new da());
                }
            }
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
        b();
        wh.p.g(context, "context");
        try {
            wh.s.b(ActivityFilter.class).f();
            wh.s.b(ActivityRule.class).f();
            wh.s.b(RuleController.class).f();
            RuleController.Companion.getInstance(context).addRule(new ActivityRule.Builder(jh.o0.a(new ActivityFilter(new ComponentName(context, (Class<?>) InMobiAdActivity.class), null))).setAlwaysExpand(true).build());
        } catch (NoClassDefFoundError unused2) {
        }
        try {
            r1.a.c();
            r1.a();
        } catch (Exception unused3) {
            wh.p.f("Tc", "TAG");
        }
        Lb.a.a(context, "10.8.3");
        b = true;
    }

    @WorkerThread
    public final void a(Context context) {
        wh.p.g(context, "context");
        try {
            Lb lb = Lb.a;
            if (lb.a(context) == null || !wh.p.b(lb.a(context), "10.8.3")) {
                P6 p6 = (P6) m4.d.getValue();
                z6.b3 b3Var = new z6.b3(context);
                p6.getClass();
                wh.p.g(b3Var, "runnable");
                p6.a.post(b3Var);
                lb.a(context, s4.b(context));
                Kb kb = Kb.a;
                Context applicationContext = context.getApplicationContext();
                wh.p.f(applicationContext, "getApplicationContext(...)");
                kb.a(applicationContext);
            }
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    @UiThread
    public final void e(Context context) {
        wh.p.g(context, "context");
        i1.a.a(context, c);
    }

    @WorkerThread
    public final void c(Context context) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        int i;
        wh.p.g(context, "context");
        if (b) {
            return;
        }
        LinkedHashMap linkedHashMap = K2.a;
        I2.a();
        ic.c();
        Jc.a.a();
        AppSetIdInfo appSetIdInfo = e1.a;
        ih.h hVar = n5.a;
        E3.a.v();
        int i2 = ca.a;
        Context contextD = Kb.d();
        int i3 = Integer.MIN_VALUE;
        if (i2 != Integer.MIN_VALUE) {
            ca.a = i2;
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6.a(d6.a(contextD, "user_info_store"), "user_age", i2, false, 4, null);
            }
        }
        String str = ca.c;
        Context contextD2 = Kb.d();
        if (str != null) {
            ca.c = str;
            if (contextD2 != null) {
                ConcurrentHashMap concurrentHashMap2 = e6.b;
                e6.a(d6.a(contextD2, "user_info_store"), "user_age_group", str, false, 4, null);
            }
        }
        String str2 = ca.d;
        Context contextD3 = Kb.d();
        ca.d = str2;
        if (contextD3 != null && str2 != null) {
            ConcurrentHashMap concurrentHashMap3 = e6.b;
            e6.a(d6.a(contextD3, "user_info_store"), "user_area_code", str2, false, 4, null);
        }
        String str3 = ca.e;
        Context contextD4 = Kb.d();
        if (str3 != null) {
            ca.e = str3;
            if (contextD4 != null) {
                ConcurrentHashMap concurrentHashMap4 = e6.b;
                e6.a(d6.a(contextD4, "user_info_store"), "user_post_code", str3, false, 4, null);
            }
        }
        String str4 = ca.f;
        Context contextD5 = Kb.d();
        if (str4 != null) {
            ca.f = str4;
            if (contextD5 != null) {
                ConcurrentHashMap concurrentHashMap5 = e6.b;
                e6.a(d6.a(contextD5, "user_info_store"), "user_city_code", str4, false, 4, null);
            }
        }
        String str5 = ca.g;
        Context contextD6 = Kb.d();
        if (str5 != null) {
            ca.g = str5;
            if (contextD6 != null) {
                ConcurrentHashMap concurrentHashMap6 = e6.b;
                e6.a(d6.a(contextD6, "user_info_store"), "user_state_code", str5, false, 4, null);
            }
        }
        String str6 = ca.h;
        Context contextD7 = Kb.d();
        if (str6 != null) {
            ca.h = str6;
            if (contextD7 != null) {
                ConcurrentHashMap concurrentHashMap7 = e6.b;
                e6.a(d6.a(contextD7, "user_info_store"), "user_country_code", str6, false, 4, null);
            }
        }
        int i4 = ca.i;
        Context contextD8 = Kb.d();
        if (i4 != Integer.MIN_VALUE) {
            ca.i = i4;
            if (contextD8 != null) {
                ConcurrentHashMap concurrentHashMap8 = e6.b;
                e6.a(d6.a(contextD8, "user_info_store"), "user_yob", i4, false, 4, null);
            }
        }
        String str7 = ca.j;
        Context contextD9 = Kb.d();
        if (str7 != null) {
            ca.j = str7;
            if (contextD9 != null) {
                ConcurrentHashMap concurrentHashMap9 = e6.b;
                e6.a(d6.a(contextD9, "user_info_store"), "user_gender", str7, false, 4, null);
            }
        }
        String str8 = ca.k;
        Context contextD10 = Kb.d();
        if (str8 != null) {
            ca.k = str8;
            if (contextD10 != null) {
                ConcurrentHashMap concurrentHashMap10 = e6.b;
                e6.a(d6.a(contextD10, "user_info_store"), "user_education", str8, false, 4, null);
            }
        }
        String str9 = ca.l;
        Context contextD11 = Kb.d();
        if (str9 != null) {
            ca.l = str9;
            if (contextD11 != null) {
                ConcurrentHashMap concurrentHashMap11 = e6.b;
                e6.a(d6.a(contextD11, "user_info_store"), "user_language", str9, false, 4, null);
            }
        }
        String str10 = ca.m;
        Context contextD12 = Kb.d();
        if (str10 != null) {
            ca.m = str10;
            if (contextD12 != null) {
                ConcurrentHashMap concurrentHashMap12 = e6.b;
                e6.a(d6.a(contextD12, "user_info_store"), "user_interest", str10, false, 4, null);
            }
        }
        Location location = ca.n;
        Context contextD13 = Kb.d();
        if (location != null) {
            ca.n = location;
            if (contextD13 != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(location.getLatitude());
                sb.append(',');
                sb.append(location.getLongitude());
                sb.append(',');
                sb.append((int) location.getAccuracy());
                sb.append(',');
                sb.append(location.getTime());
                String string10 = sb.toString();
                ConcurrentHashMap concurrentHashMap13 = e6.b;
                e6.a(d6.a(contextD13, "user_info_store"), "user_location", string10, false, 4, null);
            }
        }
        if (ca.a == Integer.MIN_VALUE) {
            Context contextD14 = Kb.d();
            if (contextD14 == null) {
                i = Integer.MIN_VALUE;
            } else {
                ConcurrentHashMap concurrentHashMap14 = e6.b;
                e6 e6VarA = d6.a(contextD14, "user_info_store");
                wh.p.g("user_age", com.ironsource.a9.h.W);
                i = e6VarA.a.getInt("user_age", Integer.MIN_VALUE);
            }
            ca.a = i;
        }
        String string11 = null;
        if (ca.c == null) {
            Context contextD15 = Kb.d();
            if (contextD15 == null) {
                string9 = null;
            } else {
                ConcurrentHashMap concurrentHashMap15 = e6.b;
                e6 e6VarA2 = d6.a(contextD15, "user_info_store");
                wh.p.g("user_age_group", com.ironsource.a9.h.W);
                string9 = e6VarA2.a.getString("user_age_group", null);
            }
            ca.c = string9;
        }
        if (ca.d == null) {
            Context contextD16 = Kb.d();
            if (contextD16 == null) {
                string8 = null;
            } else {
                ConcurrentHashMap concurrentHashMap16 = e6.b;
                e6 e6VarA3 = d6.a(contextD16, "user_info_store");
                wh.p.g("user_area_code", com.ironsource.a9.h.W);
                string8 = e6VarA3.a.getString("user_area_code", null);
            }
            ca.d = string8;
        }
        if (ca.e == null) {
            Context contextD17 = Kb.d();
            if (contextD17 == null) {
                string7 = null;
            } else {
                ConcurrentHashMap concurrentHashMap17 = e6.b;
                e6 e6VarA4 = d6.a(contextD17, "user_info_store");
                wh.p.g("user_post_code", com.ironsource.a9.h.W);
                string7 = e6VarA4.a.getString("user_post_code", null);
            }
            ca.e = string7;
        }
        if (ca.f == null) {
            Context contextD18 = Kb.d();
            if (contextD18 == null) {
                string6 = null;
            } else {
                ConcurrentHashMap concurrentHashMap18 = e6.b;
                e6 e6VarA5 = d6.a(contextD18, "user_info_store");
                wh.p.g("user_city_code", com.ironsource.a9.h.W);
                string6 = e6VarA5.a.getString("user_city_code", null);
            }
            ca.f = string6;
        }
        if (ca.g == null) {
            Context contextD19 = Kb.d();
            if (contextD19 == null) {
                string5 = null;
            } else {
                ConcurrentHashMap concurrentHashMap19 = e6.b;
                e6 e6VarA6 = d6.a(contextD19, "user_info_store");
                wh.p.g("user_state_code", com.ironsource.a9.h.W);
                string5 = e6VarA6.a.getString("user_state_code", null);
            }
            ca.g = string5;
        }
        if (ca.h == null) {
            Context contextD20 = Kb.d();
            if (contextD20 == null) {
                string4 = null;
            } else {
                ConcurrentHashMap concurrentHashMap20 = e6.b;
                e6 e6VarA7 = d6.a(contextD20, "user_info_store");
                wh.p.g("user_country_code", com.ironsource.a9.h.W);
                string4 = e6VarA7.a.getString("user_country_code", null);
            }
            ca.h = string4;
        }
        if (ca.i == Integer.MIN_VALUE) {
            Context contextD21 = Kb.d();
            if (contextD21 != null) {
                ConcurrentHashMap concurrentHashMap21 = e6.b;
                e6 e6VarA8 = d6.a(contextD21, "user_info_store");
                wh.p.g("user_yob", com.ironsource.a9.h.W);
                i3 = e6VarA8.a.getInt("user_yob", Integer.MIN_VALUE);
            }
            ca.i = i3;
        }
        if (ca.j == null) {
            Context contextD22 = Kb.d();
            if (contextD22 == null) {
                string3 = null;
            } else {
                ConcurrentHashMap concurrentHashMap22 = e6.b;
                e6 e6VarA9 = d6.a(contextD22, "user_info_store");
                wh.p.g("user_gender", com.ironsource.a9.h.W);
                string3 = e6VarA9.a.getString("user_gender", null);
            }
            ca.j = string3;
        }
        if (ca.k == null) {
            Context contextD23 = Kb.d();
            if (contextD23 == null) {
                string2 = null;
            } else {
                ConcurrentHashMap concurrentHashMap23 = e6.b;
                e6 e6VarA10 = d6.a(contextD23, "user_info_store");
                wh.p.g("user_education", com.ironsource.a9.h.W);
                string2 = e6VarA10.a.getString("user_education", null);
            }
            ca.k = string2;
        }
        if (ca.l == null) {
            Context contextD24 = Kb.d();
            if (contextD24 == null) {
                string = null;
            } else {
                ConcurrentHashMap concurrentHashMap24 = e6.b;
                e6 e6VarA11 = d6.a(contextD24, "user_info_store");
                wh.p.g("user_language", com.ironsource.a9.h.W);
                string = e6VarA11.a.getString("user_language", null);
            }
            ca.l = string;
        }
        if (ca.m == null) {
            Context contextD25 = Kb.d();
            if (contextD25 != null) {
                ConcurrentHashMap concurrentHashMap25 = e6.b;
                e6 e6VarA12 = d6.a(contextD25, "user_info_store");
                wh.p.g("user_interest", com.ironsource.a9.h.W);
                string11 = e6VarA12.a.getString("user_interest", null);
            }
            ca.m = string11;
        }
        ca.b();
        ca.c();
        Kb.a(new z6.a3(context));
    }

    public static void b() {
        try {
            Jc.a.a();
            AppSetIdInfo appSetIdInfo = e1.a;
            LinkedHashMap linkedHashMap = K2.a;
            I2.a();
            u2.a.h();
            ic.c();
            Qb.a.a();
            Fd fd = Fd.a;
            r1.a.c();
            Ea.c.set(true);
            Ea.b();
            Kb.f().a(new int[]{2, 1, 100, 151, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 152}, Ea.g);
            w5.a.a();
            ic.b("SessionStarted", new HashMap(), mc.a);
            cc.b();
        } catch (Exception unused) {
            wh.p.f("Tc", "TAG");
            wh.p.f("Tc", "TAG");
            I6.a((byte) 2, "Tc", "SDK encountered unexpected error while starting internal components");
        }
    }

    @WorkerThread
    public static final void a() {
        try {
            if (K2.c.getAndSet(false)) {
                wh.p.f(K2.f(), "access$getTAG$cp(...)");
                ((E2) K2.d().getValue()).sendEmptyMessage(5);
            }
            ic.d.set(false);
            g4 g4Var = ic.f;
            if (g4Var != null) {
                ScheduledExecutorService scheduledExecutorService = g4Var.h;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                }
                g4Var.h = null;
                g4Var.e.set(false);
                g4Var.f.set(true);
                g4Var.g.clear();
                g4Var.i = null;
            }
            ic.f = null;
            ic.i = null;
            Kb.f().a(ic.h);
            synchronized (Qb.a) {
                wh.p.f("Qb", "TAG");
                y6 y6Var = y6.a;
                if (y6.c()) {
                    LocationManager locationManager = y6.b;
                    if (locationManager != null) {
                        locationManager.removeUpdates(y6Var);
                    }
                    GoogleApiClient googleApiClient = y6.d;
                    if (googleApiClient != null) {
                        googleApiClient.disconnect();
                    }
                }
                y6.d = null;
            }
            r1.j.set(true);
            r1.d();
            Ea.c.set(false);
            Kb.f().a(Ea.g);
            Ea.b = null;
            A3 a3 = w5.c;
            if (a3 != null) {
                Iterator it = a3.c.iterator();
                while (it.hasNext()) {
                    ((z3) it.next()).b();
                }
            }
            g6 g6Var = w5.d;
            g4 g4Var2 = g6Var.b;
            if (g4Var2 != null) {
                ScheduledExecutorService scheduledExecutorService2 = g4Var2.h;
                if (scheduledExecutorService2 != null) {
                    scheduledExecutorService2.shutdownNow();
                }
                g4Var2.h = null;
                g4Var2.e.set(false);
                g4Var2.f.set(true);
                g4Var2.g.clear();
                g4Var2.i = null;
            }
            g6Var.b = null;
            Kb.f().a(g6Var.d);
            cc.a();
        } catch (Exception unused) {
            wh.p.f("Tc", "TAG");
            wh.p.f("Tc", "TAG");
            I6.a((byte) 1, "Tc", "SDK encountered unexpected error while stopping internal components");
        }
    }
}
