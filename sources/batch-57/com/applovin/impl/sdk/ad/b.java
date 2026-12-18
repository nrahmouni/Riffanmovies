package com.applovin.impl.sdk.ad;

import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.arch.core.util.Function;
import androidx.core.util.Consumer;
import com.applovin.impl.a7;
import com.applovin.impl.a8;
import com.applovin.impl.b1;
import com.applovin.impl.b4;
import com.applovin.impl.d4;
import com.applovin.impl.k0;
import com.applovin.impl.l4;
import com.applovin.impl.q7;
import com.applovin.impl.s3;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.v4;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class b extends AppLovinAdImpl implements d4 {
    private final List d;
    private final AtomicBoolean e;
    private final AtomicBoolean f;
    private final AtomicReference g;
    private final Bundle h;
    private String i;
    private int j;
    private String k;
    private d l;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.ad.b$b, reason: collision with other inner class name */
    public enum EnumC0001b {
        UNSPECIFIED,
        DISMISS,
        DO_NOT_DISMISS
    }

    public enum c {
        DEFAULT,
        ACTIVITY_PORTRAIT,
        ACTIVITY_LANDSCAPE
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f181a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        private d() {
            this.f181a = AppLovinSdkUtils.dpToPx(com.applovin.impl.sdk.k.o(), b.this.p());
            this.b = AppLovinSdkUtils.dpToPx(com.applovin.impl.sdk.k.o(), b.this.r());
            this.c = AppLovinSdkUtils.dpToPx(com.applovin.impl.sdk.k.o(), b.this.n());
            this.d = AppLovinSdkUtils.dpToPx(com.applovin.impl.sdk.k.o(), ((Integer) ((AppLovinAdBase) b.this).sdk.a(l4.h1)).intValue());
            this.e = AppLovinSdkUtils.dpToPx(com.applovin.impl.sdk.k.o(), ((Integer) ((AppLovinAdBase) b.this).sdk.a(l4.g1)).intValue());
        }
    }

    public enum e {
        RESIZE_ASPECT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT
    }

    private List O() {
        return getIntegerListFromAdObject("multi_close_style", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List i(v4 v4Var) {
        return a7.a(v4Var.a("custom_tabs_tab_hidden_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Bundle k(v4 v4Var) {
        return JsonUtils.toBundle(v4Var.a("ah_parameters", null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String o(v4 v4Var) {
        return JsonUtils.getString(v4Var.a("video_button_properties", null), "video_button_html", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ q7 p(v4 v4Var) {
        return new q7(v4Var.a("video_button_properties", null), ((AppLovinAdBase) this).sdk);
    }

    public b1 A() {
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            return (b1) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.q
                public final Object apply(Object obj) {
                    return b.h((v4) obj);
                }
            });
        }
        JSONObject jsonObjectFromAdObject = getJsonObjectFromAdObject("custom_tabs_settings", null);
        if (jsonObjectFromAdObject != null) {
            return new b1(jsonObjectFromAdObject);
        }
        return null;
    }

    public List B() {
        List listA;
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.i
                public final Object apply(Object obj) {
                    return this.f186a.i((v4) obj);
                }
            });
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            listA = a7.a(getJsonObjectFromAdObject("custom_tabs_tab_hidden_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
        }
        return listA;
    }

    public List C() {
        List listA;
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.s
                public final Object apply(Object obj) {
                    return this.f193a.j((v4) obj);
                }
            });
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            listA = a7.a(getJsonObjectFromAdObject("custom_tabs_tab_shown_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
        }
        return listA;
    }

    public List D() {
        return getStringListFromAdObject("custom_tabs_warmup_urls", Collections.emptyList());
    }

    public boolean E() {
        return getBooleanFromAdObject("dismiss_on_skip", Boolean.FALSE);
    }

    public String F() {
        return this.i;
    }

    public int G() {
        return getIntFromAdObject("poststitial_dismiss_forward_delay_millis", -1);
    }

    public int H() {
        return getIntFromAdObject("poststitial_shown_forward_delay_millis", -1);
    }

    public int I() {
        return a7.a(getIntFromAdObject("graphic_completion_percent", -1), 90);
    }

    public List J() {
        List listA;
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.j
                public final Object apply(Object obj) {
                    return this.f187a.l((v4) obj);
                }
            });
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            listA = a7.a(getJsonObjectFromAdObject("imp_urls", new JSONObject()), getClCode(), null, null, T(), Z0(), ((AppLovinAdBase) this).sdk);
        }
        return listA;
    }

    public int K() {
        return getIntFromAdObject("mdafra", ((Integer) ((AppLovinAdBase) this).sdk.a(l4.P0)).intValue());
    }

    public boolean L() {
        return getBooleanFromAdObject("playback_requires_user_action", Boolean.TRUE);
    }

    public String M() {
        return getStringFromFullResponse("event_id", null);
    }

    public abstract boolean M0();

    public List N() {
        List listO = O();
        if (listO == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listO.size());
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            arrayList.add(a(((Integer) it.next()).intValue()));
        }
        return arrayList;
    }

    public abstract boolean Q0();

    public abstract String S();

    public abstract void S0();

    public void c(final String str) {
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            v4Var.a(new Consumer() { // from class: com.applovin.impl.sdk.ad.p
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    b.a(str, (v4) obj);
                }
            });
            return;
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            JsonUtils.putString(getJsonObjectFromAdObject("video_button_properties", null), "video_button_html", str);
        }
    }

    public List d(MotionEvent motionEvent, boolean z, boolean z2) {
        List stringListFromAdObject = getStringListFromAdObject("privacy_sandbox_click_attribution_urls", Collections.emptyList());
        if (stringListFromAdObject.isEmpty()) {
            return stringListFromAdObject;
        }
        Map mapA = a(motionEvent, z, z2);
        ArrayList arrayList = new ArrayList(stringListFromAdObject.size());
        Iterator it = stringListFromAdObject.iterator();
        while (it.hasNext()) {
            arrayList.add(StringUtils.replace((String) it.next(), mapA));
        }
        return arrayList;
    }

    public List e() {
        List listA;
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.f
                public final Object apply(Object obj) {
                    return this.f184a.a((v4) obj);
                }
            });
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            listA = a7.a(getJsonObjectFromAdObject("ad_closed_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
        }
        return listA;
    }

    public long f() {
        return getLongFromAdObject("ad_dismiss_delay_on_app_launch_ms", TimeUnit.SECONDS.toMillis(3L));
    }

    public long g() {
        return getLongFromAdObject("ad_reshow_delay_on_app_launch_ms", -1L);
    }

    public abstract s3 getAdEventTracker();

    public Bundle h() {
        return this.h;
    }

    public abstract boolean isOpenMeasurementEnabled();

    public List j() {
        List listA;
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a(new b0(this));
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            listA = a7.a(getJsonObjectFromAdObject("app_killed_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
        }
        return listA;
    }

    public List l() {
        return this.d;
    }

    public abstract Uri m();

    public int n() {
        return getIntFromAdObject("close_button_horizontal_margin", ((Integer) ((AppLovinAdBase) this).sdk.a(l4.K1)).intValue());
    }

    public abstract Uri n0();

    public com.applovin.impl.adview.e.a q() {
        List listO = O();
        int intFromAdObject = getIntFromAdObject("close_style", (listO == null || listO.size() <= 0) ? -1 : ((Integer) listO.get(0)).intValue());
        return intFromAdObject == -1 ? a(hasVideoUrl()) : a(intFromAdObject);
    }

    public int r() {
        return getIntFromAdObject("close_button_top_margin", ((Integer) ((AppLovinAdBase) this).sdk.a(l4.M1)).intValue());
    }

    public long s() {
        List listP = P();
        long longFromAdObject = getLongFromAdObject("close_delay_graphic", (listP == null || listP.size() <= 0) ? 0L : ((Integer) listP.get(0)).intValue());
        if (longFromAdObject == -1 || longFromAdObject == -2) {
            return 0L;
        }
        return longFromAdObject;
    }

    public int u() {
        return getIntFromAdObject("countdown_length", 0);
    }

    public Bundle v() {
        Map map;
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            map = (Map) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.t
                public final Object apply(Object obj) {
                    return this.f194a.c((v4) obj);
                }
            });
        } else {
            try {
                map = JsonUtils.toStringMap(getJsonObjectFromAdObject("custom_tabs_http_headers", new JSONObject()));
            } catch (JSONException e2) {
                ((AppLovinAdBase) this).sdk.O();
                if (com.applovin.impl.sdk.o.a()) {
                    ((AppLovinAdBase) this).sdk.O().a("DirectAd", "Failed to retrieve http headers for Custom Tabs", e2);
                }
                map = new HashMap();
            }
        }
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        if (getBooleanFromAdObject("custom_tabs_should_use_webview_ua", Boolean.FALSE)) {
            bundle.putString("User-Agent", a8.a());
        }
        return bundle;
    }

    public List w() {
        List listA;
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.g
                public final Object apply(Object obj) {
                    return this.f185a.d((v4) obj);
                }
            });
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            listA = a7.a(getJsonObjectFromAdObject("custom_tabs_navigation_aborted_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
        }
        return listA;
    }

    public abstract Uri w0();

    public List x() {
        List listA;
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a(new a0(this));
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            listA = a7.a(getJsonObjectFromAdObject("custom_tabs_navigation_failed_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
        }
        return listA;
    }

    public List y() {
        List listA;
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.n
                public final Object apply(Object obj) {
                    return this.f190a.f((v4) obj);
                }
            });
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            listA = a7.a(getJsonObjectFromAdObject("custom_tabs_navigation_finished_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
        }
        return listA;
    }

    public List z() {
        List listA;
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.r
                public final Object apply(Object obj) {
                    return this.f192a.g((v4) obj);
                }
            });
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            listA = a7.a(getJsonObjectFromAdObject("custom_tabs_navigation_started_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
        }
        return listA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List f(v4 v4Var) {
        return a7.a(v4Var.a("custom_tabs_navigation_finished_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List g(v4 v4Var) {
        return a7.a(v4Var.a("custom_tabs_navigation_started_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ b1 h(v4 v4Var) {
        JSONObject jSONObjectA = v4Var.a("custom_tabs_settings", null);
        if (jSONObjectA != null) {
            return new b1(jSONObjectA);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List l(v4 v4Var) {
        return a7.a(v4Var.a("imp_urls", new JSONObject()), getClCode(), null, null, T(), Z0(), ((AppLovinAdBase) this).sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map m(v4 v4Var) {
        try {
            return JsonUtils.toStringMap(v4Var.a("http_headers_for_postbacks", new JSONObject()));
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String n(v4 v4Var) {
        return JsonUtils.getString(v4Var.a("video_button_properties", null), "video_button_base_url", "/");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.applovin.impl.adview.m r(v4 v4Var) {
        JSONObject jSONObjectA = v4Var.a("web_view_settings", null);
        if (jSONObjectA != null) {
            return new com.applovin.impl.adview.m(jSONObjectA);
        }
        return null;
    }

    public void B0() {
        this.j++;
    }

    public boolean C0() {
        return getBooleanFromAdObject("aocve", (Boolean) ((AppLovinAdBase) this).sdk.a(l4.Q5));
    }

    public boolean D0() {
        return getBooleanFromAdObject("is_adaptive_ad", Boolean.FALSE);
    }

    public boolean E0() {
        return this.j > 0;
    }

    public boolean F0() {
        return getBooleanFromAdObject("bvde", (Boolean) ((AppLovinAdBase) this).sdk.a(l4.F5));
    }

    public boolean G0() {
        return getBooleanFromAdObject("lhs_close_button", (Boolean) ((AppLovinAdBase) this).sdk.a(l4.J1));
    }

    public boolean H0() {
        return getBooleanFromAdObject("custom_tabs_client_warmup_enabled", Boolean.FALSE);
    }

    public boolean I0() {
        return getBooleanFromAdObject("custom_tabs_enabled", Boolean.FALSE);
    }

    public boolean J0() {
        return getBooleanFromAdObject("forward_lifecycle_events_to_webview", Boolean.FALSE);
    }

    public boolean K0() {
        return getBooleanFromAdObject("gase", Boolean.FALSE);
    }

    public boolean L0() {
        return getBooleanFromAdObject("lock_current_orientation", Boolean.FALSE);
    }

    public AtomicBoolean N0() {
        return this.e;
    }

    public boolean O0() {
        return getBooleanFromAdObject("lhs_skip_button", (Boolean) ((AppLovinAdBase) this).sdk.a(l4.W1));
    }

    public List P() {
        return getIntegerListFromAdObject("multi_close_delay_graphic", null);
    }

    public boolean P0() {
        return getBooleanFromAdObject("video_clickable", Boolean.FALSE);
    }

    public Uri Q() {
        String stringFromAdObject = getStringFromAdObject("mute_image", "https://assets.applovin.com/sound_off.png");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    public List R() {
        String stringFromAdObject = getStringFromAdObject("optional_html_resources", null);
        return stringFromAdObject != null ? CollectionUtils.explode(stringFromAdObject) : Collections.emptyList();
    }

    public Map T() {
        HashMap map = new HashMap();
        try {
            v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
            map.putAll(v4Var != null ? (Map) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.o
                public final Object apply(Object obj) {
                    return b.m((v4) obj);
                }
            }) : JsonUtils.toStringMap(getJsonObjectFromAdObject("http_headers_for_postbacks", new JSONObject())));
        } catch (JSONException e2) {
            ((AppLovinAdBase) this).sdk.O();
            if (com.applovin.impl.sdk.o.a()) {
                ((AppLovinAdBase) this).sdk.O().a("DirectAd", "Failed to retrieve http headers for postbacks", e2);
            }
        }
        if (getBooleanFromAdObject("use_webview_ua_for_postbacks", Boolean.FALSE)) {
            map.put("User-Agent", a8.a());
        }
        return map;
    }

    public boolean T0() {
        return getBooleanFromAdObject("should_apply_mute_setting_to_poststitial", Boolean.FALSE);
    }

    public EnumC0001b U() {
        String stringFromAdObject = getStringFromAdObject("poststitial_dismiss_type", null);
        if (StringUtils.isValidString(stringFromAdObject)) {
            if ("dismiss".equalsIgnoreCase(stringFromAdObject)) {
                return EnumC0001b.DISMISS;
            }
            if ("no_dismiss".equalsIgnoreCase(stringFromAdObject)) {
                return EnumC0001b.DO_NOT_DISMISS;
            }
        }
        return EnumC0001b.UNSPECIFIED;
    }

    public boolean U0() {
        return getBooleanFromAdObject("should_apply_web_view_settings_to_web_view_button", (Boolean) ((AppLovinAdBase) this).sdk.a(l4.Z5));
    }

    public int V() {
        return getColorFromAdObject("postitial_progress_bar_color", -922746881);
    }

    public boolean V0() {
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        return v4Var != null ? ((Boolean) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.h
            public final Object apply(Object obj) {
                return b.s((v4) obj);
            }
        })).booleanValue() : JsonUtils.getBoolean(getJsonObjectFromAdObject("video_button_properties", null), "should_cache_video_button_html_assets", Boolean.FALSE).booleanValue();
    }

    public long W() {
        return getLongFromAdObject("postitial_progress_bar_total_ms", -1L);
    }

    public boolean W0() {
        return this.f.get();
    }

    public List X() {
        return getStringListFromAdObject("pbpn", ((AppLovinAdBase) this).sdk.c(l4.k6));
    }

    public boolean X0() {
        return getBooleanFromAdObject("custom_tabs_should_track_events", Boolean.FALSE);
    }

    public long Y() {
        long longFromAdObject = getLongFromAdObject("report_reward_duration", -1L);
        if (longFromAdObject >= 0) {
            return TimeUnit.SECONDS.toMillis(longFromAdObject);
        }
        return -1L;
    }

    public boolean Y0() {
        return getBooleanFromAdObject("serfaad", (Boolean) ((AppLovinAdBase) this).sdk.a(l4.O0));
    }

    public int Z() {
        return getIntFromAdObject("report_reward_percent", -1);
    }

    public boolean Z0() {
        return getBooleanFromAdObject("fire_postbacks_from_webview", Boolean.FALSE);
    }

    public void a(String str) {
        this.i = str;
    }

    public List a0() {
        String stringFromAdObject = getStringFromAdObject("required_html_resources", null);
        return stringFromAdObject != null ? CollectionUtils.explode(stringFromAdObject) : Collections.emptyList();
    }

    public boolean a1() {
        return getBooleanFromAdObject("should_forward_close_button_tapped_to_poststitial", Boolean.FALSE);
    }

    public void b(String str) {
        this.k = str;
    }

    public int b0() {
        return this.j;
    }

    public boolean b1() {
        return getBooleanFromAdObject("fmsstwvoar", Boolean.FALSE);
    }

    public List c0() {
        String stringFromAdObject = getStringFromAdObject("resource_cache_prefix", null);
        ArrayList arrayList = stringFromAdObject != null ? new ArrayList(CollectionUtils.explode(stringFromAdObject)) : new ArrayList(((AppLovinAdBase) this).sdk.c(l4.G0));
        if (a7.h(com.applovin.impl.sdk.k.o())) {
            arrayList.add("https://p.applov.in/");
        }
        return arrayList;
    }

    public boolean c1() {
        return getBooleanFromAdObject("sftbpn", Boolean.FALSE);
    }

    public boolean d1() {
        return getBooleanFromAdObject("fvcetwv", Boolean.FALSE);
    }

    public com.applovin.impl.adview.e.a e0() {
        int intFromAdObject = getIntFromAdObject("skip_style", -1);
        return intFromAdObject == -1 ? q() : a(intFromAdObject);
    }

    public boolean e1() {
        return getBooleanFromAdObject("avoms", Boolean.FALSE);
    }

    public boolean f1() {
        return getBooleanFromAdObject("report_reward_percent_include_close_delay", Boolean.TRUE);
    }

    public c g0() {
        c cVar = c.DEFAULT;
        String upperCase = getStringFromAdObject("ad_target", cVar.toString()).toUpperCase(Locale.ENGLISH);
        if ("ACTIVITY_PORTRAIT".equalsIgnoreCase(upperCase)) {
            return c.ACTIVITY_PORTRAIT;
        }
        return "ACTIVITY_LANDSCAPE".equalsIgnoreCase(upperCase) ? c.ACTIVITY_LANDSCAPE : cVar;
    }

    public boolean g1() {
        return getBooleanFromAdObject("require_interaction_for_click", Boolean.FALSE);
    }

    public String getCachePrefix() {
        return getStringFromAdObject("cache_prefix", null);
    }

    public Bundle getDirectDownloadParameters() {
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        return v4Var != null ? (Bundle) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.z
            public final Object apply(Object obj) {
                return b.k((v4) obj);
            }
        }) : JsonUtils.toBundle(getJsonObjectFromAdObject("ah_parameters", null));
    }

    public String getDirectDownloadToken() {
        return getStringFromAdObject("ah_dd_token", null);
    }

    public String getOpenMeasurementContentUrl() {
        return getStringFromAdObject("omid_content_url", null);
    }

    public String getOpenMeasurementCustomReferenceData() {
        return getStringFromAdObject("omid_custom_ref_data", "");
    }

    public List getOpenMeasurementVerificationScriptResources() {
        List list;
        final Function function = new Function() { // from class: com.applovin.impl.sdk.ad.u
            public final Object apply(Object obj) {
                return this.f195a.a((JSONArray) obj);
            }
        };
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.v
                public final Object apply(Object obj) {
                    return b.a(function, (v4) obj);
                }
            });
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            list = (List) function.apply(getJsonArrayFromAdObject("omid_verification_script_resources", null));
        }
        return list;
    }

    public String h0() {
        return this.k;
    }

    public boolean h1() {
        return getBooleanFromAdObject("sruifwvc", Boolean.FALSE);
    }

    public String i0() {
        return getStringFromAdObject("tmas", (String) ((AppLovinAdBase) this).sdk.a(l4.k4));
    }

    public Uri j0() {
        String stringFromAdObject = getStringFromAdObject("unmute_image", "https://assets.applovin.com/sound_on.png");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    public boolean j1() {
        return getBooleanFromAdObject("respect_adview_fully_watched", Boolean.FALSE);
    }

    public String k0() {
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        return v4Var != null ? (String) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.l
            public final Object apply(Object obj) {
                return b.n((v4) obj);
            }
        }) : JsonUtils.getString(getJsonObjectFromAdObject("video_button_properties", null), "video_button_base_url", "/");
    }

    public boolean k1() {
        return getBooleanFromAdObject("sscomt", Boolean.FALSE);
    }

    public String l0() {
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        return v4Var != null ? (String) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.w
            public final Object apply(Object obj) {
                return b.o((v4) obj);
            }
        }) : JsonUtils.getString(getJsonObjectFromAdObject("video_button_properties", null), "video_button_html", "");
    }

    public boolean l1() {
        return getBooleanFromAdObject("sudbia", (Boolean) ((AppLovinAdBase) this).sdk.a(l4.j6));
    }

    public q7 m0() {
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        return v4Var != null ? (q7) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.x
            public final Object apply(Object obj) {
                return this.f197a.p((v4) obj);
            }
        }) : new q7(getJsonObjectFromAdObject("video_button_properties", null), ((AppLovinAdBase) this).sdk);
    }

    public boolean m1() {
        return getBooleanFromAdObject("upiosp", Boolean.FALSE);
    }

    public long o0() {
        return getLongFromAdObject("close_delay", 0L);
    }

    public long p0() {
        return TimeUnit.SECONDS.toMillis(getLongFromAdObject("close_delay_max_buffering_time_seconds", 5L));
    }

    public List r0() {
        List listA;
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.m
                public final Object apply(Object obj) {
                    return this.f189a.q((v4) obj);
                }
            });
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            listA = a7.a(getJsonObjectFromAdObject("video_end_urls", new JSONObject()), getClCode(), s0(), ((AppLovinAdBase) this).sdk);
        }
        return listA;
    }

    public int t() {
        return getColorFromAdObject("countdown_color", -922746881);
    }

    public int u0() {
        return getColorFromAdObject("progress_bar_color", -922746881);
    }

    public boolean v0() {
        return getBooleanFromAdObject("progress_bar_enabled", Boolean.FALSE);
    }

    public com.applovin.impl.adview.m y0() {
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            return (com.applovin.impl.adview.m) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.e
                public final Object apply(Object obj) {
                    return b.r((v4) obj);
                }
            });
        }
        JSONObject jsonObjectFromAdObject = getJsonObjectFromAdObject("web_view_settings", null);
        if (jsonObjectFromAdObject != null) {
            return new com.applovin.impl.adview.m(jsonObjectFromAdObject);
        }
        return null;
    }

    public b(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
        super(jSONObject, jSONObject2, kVar);
        this.d = CollectionUtils.synchronizedList();
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        this.g = new AtomicReference();
        this.h = new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i, null);
            try {
                URL url = new URL(JsonUtils.getString(jSONObject, "url", null));
                String string = JsonUtils.getString(jSONObject, "vendor_key", null);
                String string2 = JsonUtils.getString(jSONObject, "parameters", null);
                if (StringUtils.isValidString(string) && StringUtils.isValidString(string2)) {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(string, url, string2));
                } else {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url));
                }
            } catch (Throwable th) {
                ((AppLovinAdBase) this).sdk.O();
                if (com.applovin.impl.sdk.o.a()) {
                    ((AppLovinAdBase) this).sdk.O().a("DirectAd", "Failed to parse OMID verification script resource", th);
                }
            }
        }
        return arrayList;
    }

    private String s0() {
        String stringFromAdObject = getStringFromAdObject("video_end_url", null);
        if (stringFromAdObject == null) {
            return null;
        }
        return stringFromAdObject.replace("{CLCODE}", getClCode());
    }

    public List A0() {
        return CollectionUtils.explode(getStringFromAdObject("wls", ""));
    }

    public boolean R0() {
        boolean z;
        if (!a7.h(com.applovin.impl.sdk.k.o()) && !a7.f(com.applovin.impl.sdk.k.o()) && !((Boolean) ((AppLovinAdBase) this).sdk.a(l4.V5)).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        return getBooleanFromAdObject("web_contents_debugging_enabled", Boolean.valueOf(z));
    }

    public void b(boolean z) {
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            v4Var.a("html_resources_cached", z);
            return;
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            JsonUtils.putBoolean(((AppLovinAdBase) this).adObject, "html_resources_cached", z);
        }
    }

    public List d0() {
        return getStringListFromAdObject("rea", a0());
    }

    public List f0() {
        return getStringListFromAdObject("substrings_for_disabled_click_logic", Collections.emptyList());
    }

    public List getPrivacySandboxImpressionAttributionUrls() {
        List stringListFromAdObject = getStringListFromAdObject("privacy_sandbox_impression_attribution_urls", Collections.emptyList());
        if (stringListFromAdObject.isEmpty()) {
            return stringListFromAdObject;
        }
        ArrayList arrayList = new ArrayList(stringListFromAdObject.size());
        String clCode = getClCode();
        Iterator it = stringListFromAdObject.iterator();
        while (it.hasNext()) {
            arrayList.add(((String) it.next()).replace("{CLCODE}", clCode));
        }
        return arrayList;
    }

    public b4 i() {
        return (b4) this.g.getAndSet(null);
    }

    public boolean i1() {
        if (g() >= 0) {
            return true;
        }
        return false;
    }

    public boolean isDirectDownloadEnabled() {
        return StringUtils.isValidString(getDirectDownloadToken());
    }

    public String k() {
        String stringFromAdObject = getStringFromAdObject("base_url", "/");
        if ("null".equalsIgnoreCase(stringFromAdObject)) {
            return null;
        }
        return stringFromAdObject;
    }

    public d o() {
        if (this.l == null) {
            this.l = new d();
        }
        return this.l;
    }

    public int p() {
        return getIntFromAdObject("close_button_size", ((Integer) ((AppLovinAdBase) this).sdk.a(l4.L1)).intValue());
    }

    public int q0() {
        return a7.a(getIntFromAdObject("video_completion_percent", -1));
    }

    public e t0() {
        String stringFromAdObject = getStringFromAdObject("video_gravity", null);
        if ("top".equals(stringFromAdObject)) {
            return e.TOP;
        }
        if ("bottom".equals(stringFromAdObject)) {
            return e.BOTTOM;
        }
        if ("left".equals(stringFromAdObject)) {
            return e.LEFT;
        }
        if ("right".equals(stringFromAdObject)) {
            return e.RIGHT;
        }
        return e.RESIZE_ASPECT;
    }

    public int x0() {
        int i;
        if (a7.a(getSize())) {
            i = 1;
        } else if (((Boolean) ((AppLovinAdBase) this).sdk.a(l4.y5)).booleanValue()) {
            i = 0;
        } else {
            i = -1;
        }
        return getIntFromAdObject("whalt", i);
    }

    public List z0() {
        return CollectionUtils.explode(getStringFromAdObject("wlh", null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean s(v4 v4Var) {
        return JsonUtils.getBoolean(v4Var.a("video_button_properties", null), "should_cache_video_button_html_assets", Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List q(v4 v4Var) {
        return a7.a(v4Var.a("video_end_urls", new JSONObject()), getClCode(), s0(), ((AppLovinAdBase) this).sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List d(v4 v4Var) {
        return a7.a(v4Var.a("custom_tabs_navigation_aborted_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List e(v4 v4Var) {
        return a7.a(v4Var.a("custom_tabs_navigation_failed_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List j(v4 v4Var) {
        return a7.a(v4Var.a("custom_tabs_tab_shown_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
    }

    public long c() {
        return getLongFromAdObject("batfort", TimeUnit.SECONDS.toMillis(1L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List b(v4 v4Var) {
        return a7.a(v4Var.a("app_killed_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
    }

    private String c(MotionEvent motionEvent, boolean z, boolean z2) {
        String stringFromAdObject = getStringFromAdObject("click_tracking_url", null);
        Map mapA = a(motionEvent, z, z2);
        if (stringFromAdObject != null) {
            return StringUtils.replace(stringFromAdObject, mapA);
        }
        return null;
    }

    public void d() {
        this.f.set(true);
    }

    private List b(final MotionEvent motionEvent, final boolean z, final boolean z2) {
        List listA;
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.y
                public final Object apply(Object obj) {
                    return this.f198a.a(motionEvent, z, z2, (v4) obj);
                }
            });
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            listA = a7.a(getJsonObjectFromAdObject("click_tracking_urls", new JSONObject()), a(motionEvent, z, z2), c(motionEvent, z, z2), T(), Z0(), ((AppLovinAdBase) this).sdk);
        }
        return listA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Map c(v4 v4Var) {
        try {
            return JsonUtils.toStringMap(v4Var.a("custom_tabs_http_headers", new JSONObject()));
        } catch (JSONException e2) {
            ((AppLovinAdBase) this).sdk.O();
            if (com.applovin.impl.sdk.o.a()) {
                ((AppLovinAdBase) this).sdk.O().a("DirectAd", "Failed to retrieve http headers for Custom Tabs", e2);
            }
            return new HashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List a(Function function, v4 v4Var) {
        return (List) function.apply(v4Var.a("omid_verification_script_resources", null));
    }

    public void c(Uri uri) {
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            v4Var.b("unmute_image", uri.toString());
            return;
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            JsonUtils.putString(((AppLovinAdBase) this).adObject, "unmute_image", uri.toString());
        }
    }

    public void a(Uri uri) {
        this.d.add(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, v4 v4Var) {
        JsonUtils.putString(v4Var.a("video_button_properties", null), "video_button_html", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List a(v4 v4Var) {
        return a7.a(v4Var.a("ad_closed_urls", new JSONObject()), getClCode(), null, ((AppLovinAdBase) this).sdk);
    }

    public List b(final MotionEvent motionEvent, final boolean z) {
        List listA;
        List list;
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            list = (List) v4Var.a(new Function() { // from class: com.applovin.impl.sdk.ad.k
                public final Object apply(Object obj) {
                    return this.f188a.a(motionEvent, z, (v4) obj);
                }
            });
        } else {
            synchronized (((AppLovinAdBase) this).adObjectLock) {
                listA = a7.a(getJsonObjectFromAdObject("video_click_tracking_urls", new JSONObject()), a(motionEvent, true, z), null, T(), Z0(), ((AppLovinAdBase) this).sdk);
            }
            list = listA;
        }
        return list.isEmpty() ? b(motionEvent, true, z) : list;
    }

    public List a(MotionEvent motionEvent, boolean z) {
        return b(motionEvent, false, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List a(MotionEvent motionEvent, boolean z, boolean z2, v4 v4Var) {
        return a7.a(v4Var.a("click_tracking_urls", new JSONObject()), a(motionEvent, z, z2), c(motionEvent, z, z2), T(), Z0(), ((AppLovinAdBase) this).sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List a(MotionEvent motionEvent, boolean z, v4 v4Var) {
        return a7.a(v4Var.a("video_click_tracking_urls", new JSONObject()), a(motionEvent, true, z), null, T(), Z0(), ((AppLovinAdBase) this).sdk);
    }

    public void b(Uri uri) {
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            v4Var.b("mute_image", uri.toString());
            return;
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            JsonUtils.putString(((AppLovinAdBase) this).adObject, "mute_image", uri.toString());
        }
    }

    private Map a(MotionEvent motionEvent, boolean z, boolean z2) {
        Point pointB = k0.b(com.applovin.impl.sdk.k.o());
        HashMap map = new HashMap(7);
        map.put("{CLCODE}", getClCode());
        map.put("{CLICK_X}", String.valueOf(motionEvent != null ? motionEvent.getRawX() : -1.0f));
        map.put("{CLICK_Y}", String.valueOf(motionEvent != null ? motionEvent.getRawY() : -1.0f));
        map.put("{SCREEN_WIDTH}", String.valueOf(pointB.x));
        map.put("{SCREEN_HEIGHT}", String.valueOf(pointB.y));
        map.put("{IS_VIDEO_CLICK}", String.valueOf(z));
        map.put("{IS_INSTALL}", String.valueOf(z2));
        return map;
    }

    public void a(b4 b4Var) {
        this.g.set(b4Var);
    }

    private com.applovin.impl.adview.e.a a(boolean z) {
        return z ? com.applovin.impl.adview.e.a.c : com.applovin.impl.adview.e.a.b;
    }

    public com.applovin.impl.adview.e.a a(int i) {
        if (i == 1) {
            return com.applovin.impl.adview.e.a.c;
        }
        if (i == 2) {
            return com.applovin.impl.adview.e.a.d;
        }
        if (i == 3) {
            return com.applovin.impl.adview.e.a.e;
        }
        return com.applovin.impl.adview.e.a.b;
    }
}
