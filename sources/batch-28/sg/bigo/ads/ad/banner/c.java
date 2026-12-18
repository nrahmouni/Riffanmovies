package sg.bigo.ads.ad.banner;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.URLUtil;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.R;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.AdSize;
import sg.bigo.ads.api.BannerAdRequest;
import sg.bigo.ads.api.core.i;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.t;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.core.mraid.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class c<T extends Ad> implements sg.bigo.ads.ad.banner.b.b {
    public WebView a;
    public b c;
    public Runnable g;
    public sg.bigo.ads.core.c.b h;
    public g i;
    public final T j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f35k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f36l;
    public WeakReference<Activity> n;
    public a o;

    @Nullable
    public AdOptionsView p;

    @Nullable
    public View q;
    public boolean r;
    private sg.bigo.ads.core.mraid.e s;
    private View t;

    @NonNull
    private final n u;
    private final Context w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private BannerAdRequest f38x;
    private AdSize y;
    public int b = 1;
    public boolean d = false;
    public boolean e = false;
    public boolean f = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f37v = false;
    private final View.OnAttachStateChangeListener z = new View.OnAttachStateChangeListener() { // from class: sg.bigo.ads.ad.banner.c.1
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            sg.bigo.ads.ad.banner.b.e(c.this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            sg.bigo.ads.ad.banner.b.f(c.this);
            view.removeOnAttachStateChangeListener(this);
        }
    };
    public final AtomicBoolean m = new AtomicBoolean(false);

    public interface a {
        void a(int i, int i2);
    }

    public static class b implements sg.bigo.ads.api.b.a.a {
        private sg.bigo.ads.api.b.a.a c;
        private boolean b = false;
        public Handler a = new Handler();

        public b(sg.bigo.ads.api.b.a.a aVar) {
            this.c = aVar;
        }

        private boolean c() {
            if (this.b) {
                return true;
            }
            this.a.removeCallbacks(null);
            this.b = true;
            return false;
        }

        public final void a() {
            a(new sg.bigo.ads.api.core.d(3001, 10102, "Adx media load error because of destroying before loaded"));
        }

        public final void a(sg.bigo.ads.api.core.d dVar) {
            sg.bigo.ads.api.b.a.a aVar;
            if (c() || (aVar = this.c) == null) {
                return;
            }
            aVar.a(dVar);
        }

        public final void b() {
            sg.bigo.ads.api.b.a.a aVar;
            if (c() || (aVar = this.c) == null) {
                return;
            }
            aVar.b();
        }
    }

    public c(Context context, sg.bigo.ads.api.core.g gVar, T t, i iVar, @NonNull n nVar, g gVar2, boolean z) {
        this.w = context;
        this.j = t;
        this.f35k = iVar;
        this.u = nVar;
        this.i = gVar2;
        this.f36l = z;
        if (gVar != null) {
            sg.bigo.ads.api.b bVar = gVar.c;
            if (bVar instanceof BannerAdRequest) {
                this.f38x = (BannerAdRequest) bVar;
            }
        }
    }

    public static /* synthetic */ View a(c cVar, View view) {
        LinearLayout linearLayout = new LinearLayout(cVar.w);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        if (view != null) {
            linearLayout.addView(view);
        }
        if (!q.a(cVar.f35k.l())) {
            if (cVar.p == null) {
                cVar.p = new AdOptionsView(cVar.w);
            }
            AdOptionsView adOptionsView = cVar.p;
            i iVar = cVar.f35k;
            adOptionsView.a(iVar, iVar.l());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(cVar.w, 16), sg.bigo.ads.common.utils.e.a(cVar.w, 16), 8388659);
            layoutParams.leftMargin = sg.bigo.ads.common.utils.e.a(cVar.w, 10);
            cVar.p.setLayoutParams(layoutParams);
            linearLayout.addView(cVar.p);
        }
        return linearLayout;
    }

    public static TextView a(Context context, boolean z) {
        if (!z) {
            return null;
        }
        TextView textView = new TextView(context);
        textView.setText(sg.bigo.ads.common.utils.a.a(context, R.string.bigo_ad_tag, new Object[0]));
        textView.setBackgroundResource(R.drawable.bigo_ad_bg_ad_tag_white_border);
        textView.setTextColor(q.b("#B2FFFFFF", -1));
        textView.setTextSize(9.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(sg.bigo.ads.common.utils.e.a(context, 3), sg.bigo.ads.common.utils.e.a(context, 1), sg.bigo.ads.common.utils.e.a(context, 3), sg.bigo.ads.common.utils.e.a(context, 1));
        return textView;
    }

    public static TextView a(Context context, boolean z, String str) {
        if (!z || q.a(str)) {
            return null;
        }
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setBackgroundResource(R.drawable.bigo_ad_banner_advertiser_background);
        textView.setTextColor(-1);
        textView.setTextSize(9.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxWidth(sg.bigo.ads.common.utils.e.a(context, 240));
        textView.setBackgroundColor(q.b("#FFD6D9DB", -7829368));
        textView.setPadding(sg.bigo.ads.common.utils.e.a(context, 4), sg.bigo.ads.common.utils.e.a(context, 1), sg.bigo.ads.common.utils.e.a(context, 4), sg.bigo.ads.common.utils.e.a(context, 1));
        return textView;
    }

    private void a(FrameLayout.LayoutParams layoutParams, int i, int i2) {
        layoutParams.width = i;
        layoutParams.height = i2;
        layoutParams.gravity = 17;
        this.t.setMinimumHeight(i2);
    }

    @UiThread
    private boolean c(@Nullable final sg.bigo.ads.api.b.a.a aVar) {
        WebView webView;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        i iVar = this.f35k;
        if (iVar == null) {
            return false;
        }
        if (iVar.av() == null || TextUtils.isEmpty(this.f35k.av().c())) {
            sg.bigo.ads.core.d.b.a(this.f35k, 3001, 10104, "Banner with no data");
            return false;
        }
        if (this.s == null) {
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "new controller");
            try {
                this.s = new sg.bigo.ads.core.mraid.e(this.w, this.u);
            } catch (NoClassDefFoundError unused) {
                sg.bigo.ads.common.t.a.a(0, "BannerAd", "Server Banner is not support");
            }
            if (this.s == null) {
                return false;
            }
            if (this.p == null) {
                this.p = new AdOptionsView(this.w);
            }
            this.s.g = new sg.bigo.ads.core.mraid.e.a() { // from class: sg.bigo.ads.ad.banner.c.5
                public final void a() {
                    c cVar = c.this;
                    cVar.e = true;
                    cVar.f = false;
                    Runnable runnable = cVar.g;
                    if (runnable != null) {
                        runnable.run();
                    }
                    sg.bigo.ads.api.b.a.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.b();
                    }
                    c cVar2 = c.this;
                    WebView webView2 = cVar2.a;
                    if (webView2 != null && cVar2.f36l) {
                        webView2.loadUrl("javascript:" + sg.bigo.ads.common.utils.i.a);
                    }
                    c cVar3 = c.this;
                    sg.bigo.ads.core.c.c cVarA = sg.bigo.ads.core.c.c.a.a();
                    c cVar4 = c.this;
                    cVar3.h = cVarA.a(cVar4.a, new View[]{cVar4.p, cVar4.q});
                    c cVar5 = c.this;
                    if (cVar5.d) {
                        cVar5.h();
                        c.this.g();
                        sg.bigo.ads.core.c.b bVar = c.this.h;
                        if (bVar != null) {
                            bVar.a();
                        }
                    }
                    sg.bigo.ads.ad.banner.b.b(c.this);
                }

                public final void a(String str, String str2) {
                    c cVar = c.this;
                    if (!TextUtils.equals(str, "om_adEvent")) {
                        if (TextUtils.equals(str, "om_errorEvent")) {
                            try {
                                if (TextUtils.equals(new JSONObject(str2).optString("type"), "om_adEvent")) {
                                    sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "notifyCustomJsExecuteError.");
                                    g gVar = cVar.i;
                                    if (gVar != null) {
                                        gVar.b();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } catch (JSONException unused2) {
                                return;
                            }
                        }
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        String strOptString = jSONObject.optString("adSessionId");
                        String strOptString2 = jSONObject.optString("type");
                        byte b2 = -1;
                        int iHashCode = strOptString2.hashCode();
                        if (iHashCode != -1097519099) {
                            if (iHashCode != 10775234) {
                                if (iHashCode == 120623625 && strOptString2.equals("impression")) {
                                    b2 = 2;
                                }
                            } else if (strOptString2.equals("geometryChange")) {
                                b2 = 1;
                            }
                        } else if (strOptString2.equals("loaded")) {
                            b2 = 0;
                        }
                        if (b2 == 0) {
                            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "notifyCustomJsOmLoadedEvent, adSessionId=".concat(String.valueOf(strOptString)));
                            return;
                        }
                        if (b2 != 1) {
                            return;
                        }
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        if (cVar.m.get()) {
                            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "notifyCustomJsOmGeometryChange return, already called.");
                            return;
                        }
                        if (cVar.i == null) {
                            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "notifyCustomJsOmGeometryChange return, mListener is null, adSessionId=" + strOptString + ", dataJson=" + jSONObjectOptJSONObject);
                            return;
                        }
                        if (jSONObjectOptJSONObject == null) {
                            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "notifyCustomJsOmGeometryChange return, dataJson is null, adSessionId=".concat(String.valueOf(strOptString)));
                            return;
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("adView");
                        if (jSONObjectOptJSONObject2 == null) {
                            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "notifyCustomJsOmGeometryChange return, adViewJson is null, adSessionId=" + strOptString + ", dataJson=" + jSONObjectOptJSONObject);
                            return;
                        }
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("onScreenGeometry");
                        if (jSONObjectOptJSONObject3 == null) {
                            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "notifyCustomJsOmGeometryChange return, onScreenGeometryJson is null, adSessionId=" + strOptString + ", dataJson=" + jSONObjectOptJSONObject);
                            return;
                        }
                        double dOptDouble = jSONObjectOptJSONObject3.optDouble("pixels", 0.0d);
                        sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "notifyCustomJsOmGeometryChange, adSessionId=" + strOptString + ", pixels=" + dOptDouble);
                        if (dOptDouble > 0.0d) {
                            cVar.m.set(true);
                            cVar.i.a(strOptString);
                        }
                    } catch (JSONException unused3) {
                    }
                }

                public final void a(@NonNull String str, @Nullable sg.bigo.ads.common.i iVar2) {
                    String str2;
                    String str3;
                    int i;
                    sg.bigo.ads.api.core.e eVar = new sg.bigo.ads.api.core.e();
                    if (c.this.f35k.f().c() != 0) {
                        Context contextE = c.this.e();
                        T t = c.this.j;
                        sg.bigo.ads.controller.landing.d.a(contextE, t instanceof sg.bigo.ads.ad.c ? (sg.bigo.ads.ad.c) t : null);
                        i = 1;
                    } else {
                        c cVar = c.this;
                        if (str.startsWith("http")) {
                            str3 = str;
                            str2 = "";
                        } else {
                            str2 = str;
                            str3 = "";
                        }
                        sg.bigo.ads.api.core.c.b bVarN = cVar.f35k.N();
                        T t2 = cVar.j;
                        eVar = sg.bigo.ads.controller.landing.d.a(cVar.e(), str2, str3, bVarN.g(), cVar.f35k.a(2), bVarN.c(), bVarN.d(), t2 instanceof sg.bigo.ads.ad.c ? (sg.bigo.ads.ad.c) t2 : null, cVar.f35k.ar());
                        i = 0;
                    }
                    eVar.g = i;
                    g gVar = c.this.i;
                    if (gVar != null) {
                        gVar.a(iVar2, eVar);
                    }
                }

                public final boolean a(Activity activity, int i) {
                    return false;
                }

                public final void b() {
                    c.this.f = false;
                    sg.bigo.ads.api.b.a.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.a(new sg.bigo.ads.api.core.d(3001, 10102, "Adx media load error"));
                    }
                    sg.bigo.ads.ad.banner.b.c(c.this);
                }

                public final boolean b(Activity activity, int i) {
                    return false;
                }

                public final void c() {
                }

                public final void d() {
                    sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "onExpand");
                }

                public final void e() {
                    sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "onResize");
                }

                public final void f() {
                }

                public final void g() {
                    g gVar = c.this.i;
                    if (gVar != null) {
                        gVar.a();
                    }
                }
            };
            this.s.i.d = !this.f35k.d().u();
            String strC = this.f35k.av().c();
            sg.bigo.ads.core.mraid.e.d dVar = new sg.bigo.ads.core.mraid.e.d() { // from class: sg.bigo.ads.ad.banner.c.6
                public final void a() {
                    sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "onReady");
                }
            };
            if (URLUtil.isNetworkUrl(strC)) {
                sg.bigo.ads.core.mraid.e eVar = this.s;
                eVar.a(dVar);
                eVar.i.b(strC);
            } else {
                String strC2 = sg.bigo.ads.core.c.c.a.a().c(strC);
                sg.bigo.ads.core.h.a aVarF = sg.bigo.ads.core.h.a.f();
                Context context = this.w;
                if (!aVarF.f.get()) {
                    boolean zA = sg.bigo.ads.api.a.i.a.n().a(0);
                    aVarF.e = sg.bigo.ads.api.a.i.a.o();
                    if (zA) {
                        sg.bigo.ads.common.n.d.a(1, new sg.bigo.ads.core.h.a.1(aVarF, context));
                    }
                }
                if (sg.bigo.ads.api.a.i.a.n().a(0)) {
                    String str = ((sg.bigo.ads.common.h.d) aVarF).a;
                    String[] strArr = TextUtils.isEmpty(str) ? new String[]{"insertFromHead\n<script>(function () {\n        //add listener error\n        window.addEventListener('error', function (e) {\n            if (e) {\n                var target = e.target || e.srcElement;\n                var isElementTarget = target instanceof HTMLElement;\n                if (isElementTarget) {\n                    var url = target.href || target.src;\n                    var width = parseInt(window.getComputedStyle(target).width);\n                    var height = parseInt(window.getComputedStyle(target).height);\n                    var errorInfo = { \"url\": url, \"w\": width, \"h\": height };\n                    //object格式 { \"act\": \"error\", \"type\": e.type, \"target\": e.target.nodeName, \"url\": \"http://testhehe.com/test\", \"w\": 20, \"h\": 20}\n                    var object = { \"act\": \"error\", \"type\": e.type, \"target\": e.target.nodeName, \"url\": url };\n                    if (width) object[\"w\"] = width;\n                    if (height) object[\"h\"] = height;\n                    window.bigossp.webCollect(JSON.stringify(object));\n                }\n            }\n        }, true);\n    }());\n</script>\n", "insertFromHead\n<script>\n    window.addEventListener('load', function (d) {\n        let backgroundDivs = Array.from(document.querySelectorAll('div'));\n        var backgroundImags = [];\n        backgroundDivs.forEach(div => {\n            let imgUrl = window.getComputedStyle(div).backgroundImage.match(/url\\([\"']?(.*)[\"']?\\)/)\n            if (!imgUrl) imgUrl = window.getComputedStyle(div, ':before').backgroundImage.match(/url\\([\"']?(.*)[\"']?\\)/);\n            if (!imgUrl) imgUrl = window.getComputedStyle(div, ':after').backgroundImage.match(/url\\([\"']?(.*)[\"']?\\)/);\n            if (imgUrl) {\n                var object = { \"act\": \"stash\", \"type\": \"mayError\", \"target\": \"background-image\", \"url\": imgUrl[1]};\n                backgroundImags.push(object);\n            }\n        });\n        // console.log('webCollect: ' + JSON.stringify(backgroundImags));\n        window.bigossp.webCollect(JSON.stringify(backgroundImags));\n    });\n</script>", "\n<script type=\"text/javascript\">\n    var object = { \"act\": \"notify\", \"type\": \"render_start\" };\n    window.bigossp.webCollect(JSON.stringify(object));\n    var imgs = document.images;\n    for (i = 0; i < imgs.length; i++) {\n        var img = imgs[i];\n        if (!checkImgForBigo(img)) {\n            img.addEventListener(\"load\", function () {\n                checkImgForBigo(img)\n            })\n        }\n    }\n    function checkImgForBigo(img) {\n        if (img.naturalWidth * img.naturalHeight >= 900 && img.offsetWidth * img.offsetHeight >= 900) {\n            var object = { \"act\": \"notify\", \"type\": \"render\", \"target\": \"IMG\", \"url\": img.src, \"w\": img.width, \"h\": img.height };\n            // console.log(\"notify render result: \" + JSON.stringify(object));\n            window.bigossp.webCollect(JSON.stringify(object));\n            return true;\n        }\n        return false;\n    }\n</script>"} : str.startsWith("keepOldJs") ? new String[]{"insertFromHead\n<script>(function () {\n        //add listener error\n        window.addEventListener('error', function (e) {\n            if (e) {\n                var target = e.target || e.srcElement;\n                var isElementTarget = target instanceof HTMLElement;\n                if (isElementTarget) {\n                    var url = target.href || target.src;\n                    var width = parseInt(window.getComputedStyle(target).width);\n                    var height = parseInt(window.getComputedStyle(target).height);\n                    var errorInfo = { \"url\": url, \"w\": width, \"h\": height };\n                    //object格式 { \"act\": \"error\", \"type\": e.type, \"target\": e.target.nodeName, \"url\": \"http://testhehe.com/test\", \"w\": 20, \"h\": 20}\n                    var object = { \"act\": \"error\", \"type\": e.type, \"target\": e.target.nodeName, \"url\": url };\n                    if (width) object[\"w\"] = width;\n                    if (height) object[\"h\"] = height;\n                    window.bigossp.webCollect(JSON.stringify(object));\n                }\n            }\n        }, true);\n    }());\n</script>\n", "insertFromHead\n<script>\n    window.addEventListener('load', function (d) {\n        let backgroundDivs = Array.from(document.querySelectorAll('div'));\n        var backgroundImags = [];\n        backgroundDivs.forEach(div => {\n            let imgUrl = window.getComputedStyle(div).backgroundImage.match(/url\\([\"']?(.*)[\"']?\\)/)\n            if (!imgUrl) imgUrl = window.getComputedStyle(div, ':before').backgroundImage.match(/url\\([\"']?(.*)[\"']?\\)/);\n            if (!imgUrl) imgUrl = window.getComputedStyle(div, ':after').backgroundImage.match(/url\\([\"']?(.*)[\"']?\\)/);\n            if (imgUrl) {\n                var object = { \"act\": \"stash\", \"type\": \"mayError\", \"target\": \"background-image\", \"url\": imgUrl[1]};\n                backgroundImags.push(object);\n            }\n        });\n        // console.log('webCollect: ' + JSON.stringify(backgroundImags));\n        window.bigossp.webCollect(JSON.stringify(backgroundImags));\n    });\n</script>", "\n<script type=\"text/javascript\">\n    var object = { \"act\": \"notify\", \"type\": \"render_start\" };\n    window.bigossp.webCollect(JSON.stringify(object));\n    var imgs = document.images;\n    for (i = 0; i < imgs.length; i++) {\n        var img = imgs[i];\n        if (!checkImgForBigo(img)) {\n            img.addEventListener(\"load\", function () {\n                checkImgForBigo(img)\n            })\n        }\n    }\n    function checkImgForBigo(img) {\n        if (img.naturalWidth * img.naturalHeight >= 900 && img.offsetWidth * img.offsetHeight >= 900) {\n            var object = { \"act\": \"notify\", \"type\": \"render\", \"target\": \"IMG\", \"url\": img.src, \"w\": img.width, \"h\": img.height };\n            // console.log(\"notify render result: \" + JSON.stringify(object));\n            window.bigossp.webCollect(JSON.stringify(object));\n            return true;\n        }\n        return false;\n    }\n</script>", str.substring(9)} : new String[]{str};
                    if (strArr.length != 0) {
                        StringBuilder sb = new StringBuilder(strC2);
                        for (String str2 : strArr) {
                            if (!TextUtils.isEmpty(str2)) {
                                if (str2.startsWith("insertFromHead")) {
                                    sb.insert(0, str2.substring(14) + "\n");
                                } else {
                                    sb.append("\n");
                                    sb.append(str2);
                                }
                            }
                        }
                        strC2 = sb.toString();
                    }
                }
                this.s.a(strC2, dVar);
            }
            this.f = true;
            t.a();
        }
        sg.bigo.ads.core.mraid.c.c cVarB = this.s.b();
        this.a = cVarB;
        if (cVarB == null) {
            return false;
        }
        cVarB.setOverScrollMode(2);
        this.a.setHorizontalScrollBarEnabled(false);
        this.a.setHorizontalScrollbarOverlay(false);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setVerticalScrollbarOverlay(false);
        this.a.getSettings().setSupportZoom(false);
        Object parent = this.a.getParent();
        if (parent instanceof ViewGroup) {
            View view = (View) parent;
            Context context2 = this.w;
            final FrameLayout frameLayout = null;
            View view2 = this.t;
            if ((view2 instanceof FrameLayout) && ((FrameLayout) view2).getChildCount() == 0) {
                frameLayout = (FrameLayout) this.t;
            } else if (this.t != null) {
                sg.bigo.ads.common.t.a.a(0, "BannerAd", "bind banner view in abnormal situation.");
            }
            i iVar2 = this.f35k;
            String strI = iVar2 == null ? "" : iVar2.i();
            i iVar3 = this.f35k;
            boolean z = iVar3 != null && iVar3.k();
            i iVar4 = this.f35k;
            boolean z2 = iVar4 != null && iVar4.j();
            if (z || z2) {
                if (frameLayout == null) {
                    frameLayout = new FrameLayout(context2);
                }
                TextView textViewA = a(context2, z2);
                TextView textViewA2 = a(context2, z, strI);
                LinearLayout linearLayout = new LinearLayout(context2);
                linearLayout.setOrientation(0);
                if (textViewA2 != null) {
                    linearLayout.addView(textViewA2);
                }
                if (textViewA != null) {
                    linearLayout.addView(textViewA);
                }
                this.q = linearLayout;
            }
            if (frameLayout != null) {
                frameLayout.addView(view);
            }
            n nVar = this.u;
            n nVar2 = n.c;
            if (nVar == nVar2) {
                webView = this.a;
                onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: sg.bigo.ads.ad.banner.c.9
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        c cVar = c.this;
                        WebView webView2 = cVar.a;
                        if (webView2 == null) {
                            return;
                        }
                        a aVar2 = cVar.o;
                        if (aVar2 != null) {
                            webView2.getLeft();
                            int top = c.this.a.getTop();
                            int right = c.this.a.getRight();
                            c.this.a.getBottom();
                            aVar2.a(top, right);
                        }
                        FrameLayout frameLayout2 = frameLayout;
                        if (frameLayout2 == null) {
                            return;
                        }
                        Context context3 = frameLayout2.getContext();
                        View viewA = c.a(c.this, c.a(context3, true));
                        viewA.measure(-2, -2);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.topMargin = Math.max(c.this.a.getTop() + sg.bigo.ads.common.utils.e.a(context3, 10), 0);
                        layoutParams.leftMargin = c.this.a.getLeft() + sg.bigo.ads.common.utils.e.a(context3, 10);
                        u.a(viewA, frameLayout, layoutParams, -1);
                        TextView textViewA3 = c.a(context3, true, c.this.f35k.i());
                        if (textViewA3 != null) {
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                            textViewA3.measure(-2, -2);
                            layoutParams2.topMargin = Math.max((c.this.a.getBottom() - textViewA3.getMeasuredHeight()) - 10, 0);
                            layoutParams2.leftMargin = c.this.a.getLeft() + sg.bigo.ads.common.utils.e.a(context3, 10);
                            layoutParams2.setMarginStart(c.this.a.getLeft() + sg.bigo.ads.common.utils.e.a(context3, 10));
                            u.a(textViewA3, frameLayout, layoutParams2, -1);
                        }
                    }
                };
                u.a(webView, onGlobalLayoutListener);
            } else {
                View view3 = this.q;
                if (view3 == null || nVar == n.b) {
                    if (nVar == n.b && frameLayout != null) {
                        webView = this.a;
                        onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: sg.bigo.ads.ad.banner.c.8
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                if (c.this.a == null) {
                                    return;
                                }
                                View viewA = c.a(c.this, c.a(frameLayout.getContext(), true));
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                                layoutParams.leftMargin = sg.bigo.ads.common.utils.e.a(frameLayout.getContext(), 16);
                                layoutParams.setMarginStart(sg.bigo.ads.common.utils.e.a(frameLayout.getContext(), 16));
                                layoutParams.topMargin = sg.bigo.ads.common.utils.e.a(frameLayout.getContext(), 28);
                                u.a(viewA, frameLayout, layoutParams, -1);
                                TextView textViewA3 = c.a(frameLayout.getContext(), true, c.this.f35k.i());
                                if (textViewA3 != null) {
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                                    textViewA3.measure(-2, -2);
                                    layoutParams2.topMargin = Math.max((c.this.a.getBottom() - textViewA3.getMeasuredHeight()) - 10, 0);
                                    layoutParams2.leftMargin = c.this.a.getLeft() + sg.bigo.ads.common.utils.e.a(c.this.a.getContext(), 10);
                                    layoutParams2.setMarginStart(c.this.a.getLeft() + sg.bigo.ads.common.utils.e.a(c.this.a.getContext(), 10));
                                    u.a(textViewA3, frameLayout, layoutParams2, -1);
                                }
                            }
                        };
                        u.a(webView, onGlobalLayoutListener);
                    }
                } else if (frameLayout != null && view3 != null) {
                    webView = this.a;
                    onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: sg.bigo.ads.ad.banner.c.7
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            c cVar = c.this;
                            if (cVar.a == null) {
                                return;
                            }
                            if (cVar.p != null && !q.a(cVar.f35k.l())) {
                                c cVar2 = c.this;
                                AdOptionsView adOptionsView = cVar2.p;
                                i iVar5 = cVar2.f35k;
                                adOptionsView.a(iVar5, iVar5.l());
                            }
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388661);
                            layoutParams.topMargin = Math.max(c.this.a.getTop(), 0);
                            layoutParams.rightMargin = Math.max(frameLayout.getRight() - c.this.a.getRight(), 0);
                            layoutParams.setMarginEnd(Math.max(frameLayout.getRight() - c.this.a.getRight(), 0));
                            u.a(c.this.q, frameLayout, layoutParams, -1);
                            c cVar3 = c.this;
                            u.a(cVar3.p, cVar3.a, null, -1);
                        }
                    };
                    u.a(webView, onGlobalLayoutListener);
                }
            }
            if (frameLayout != null) {
                view = frameLayout;
            }
            this.t = view;
            sg.bigo.ads.ad.banner.b.a(this);
            i.b bVarAv = this.f35k.av();
            if (parent instanceof FrameLayout) {
                int iA = bVarAv != null ? bVarAv.a() : 0;
                int iB = bVarAv != null ? bVarAv.b() : 0;
                Context context3 = this.w;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.a.getLayoutParams();
                n nVar3 = this.u;
                if (nVar3 == nVar2) {
                    int iA2 = this.w.getResources().getDisplayMetrics().widthPixels - (sg.bigo.ads.common.utils.e.a(this.w, 40) * 2);
                    int iC = sg.bigo.ads.common.utils.e.c(this.w) - (sg.bigo.ads.common.utils.e.a(this.w, 100) * 2);
                    int iA3 = sg.bigo.ads.common.utils.e.a(this.w, iA);
                    int iA4 = sg.bigo.ads.common.utils.e.a(this.w, iB);
                    int iA5 = sg.bigo.ads.common.utils.e.a(this.w, 320);
                    int iA6 = sg.bigo.ads.common.utils.e.a(this.w, 480);
                    boolean z3 = iA <= 0 || iA3 > iA2;
                    boolean z4 = iB <= 0 || iA4 > iC;
                    if (z3 || z4) {
                        a(layoutParams, Math.min(iA5, iA2), Math.min(iA6, iC));
                    } else {
                        a(layoutParams, iA3, iA4);
                    }
                } else if (iA > 0 && iB > 0) {
                    layoutParams.width = sg.bigo.ads.common.utils.e.a(context3, iA);
                    layoutParams.height = sg.bigo.ads.common.utils.e.a(context3, iB);
                    layoutParams.gravity = 17;
                    this.t.setMinimumHeight(sg.bigo.ads.common.utils.e.a(context3, iB));
                } else if (nVar3 == n.b) {
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                } else {
                    AdSize adSizeI = i();
                    this.y = adSizeI;
                    layoutParams.width = sg.bigo.ads.common.utils.e.a(context3, adSizeI.getWidth());
                    layoutParams.height = sg.bigo.ads.common.utils.e.a(context3, this.y.getHeight());
                    layoutParams.gravity = 17;
                }
            }
        }
        return true;
    }

    public final void a() {
        if (sg.bigo.ads.common.n.d.b()) {
            b();
        } else {
            sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.banner.c.4
                @Override // java.lang.Runnable
                public final void run() {
                    c.this.b();
                }
            });
        }
    }

    public final void a(final sg.bigo.ads.api.b.a.a aVar) {
        sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.banner.c.3
            @Override // java.lang.Runnable
            public final void run() {
                c cVar = c.this;
                if (cVar.b != 0) {
                    if (cVar.b(aVar)) {
                        return;
                    }
                    aVar.a(new sg.bigo.ads.api.core.d(3001, 10102, "Adx media load error when preload"));
                    return;
                }
                b bVar = cVar.c;
                if (bVar != null) {
                    bVar.a();
                }
                c.this.c = new b(aVar);
                final b bVar2 = c.this.c;
                bVar2.a.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.banner.c.b.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.b();
                    }
                }, 15000L);
                c cVar2 = c.this;
                if (cVar2.b(cVar2.c)) {
                    return;
                }
                c.this.c.a(new sg.bigo.ads.api.core.d(3001, 10102, "Adx media load error when preload"));
            }
        });
    }

    public final void b() {
        try {
            sg.bigo.ads.ad.banner.b.h(this);
            sg.bigo.ads.core.c.b bVar = this.h;
            if (bVar != null) {
                bVar.b();
            }
            b bVar2 = this.c;
            if (bVar2 != null) {
                bVar2.a();
            }
            if (this.g != null) {
                this.g = null;
            }
            sg.bigo.ads.core.mraid.e eVar = this.s;
            if (eVar != null) {
                eVar.e();
                this.s = null;
            }
            View view = this.t;
            if (view != null) {
                view.removeOnAttachStateChangeListener(this.z);
                this.t = null;
            }
            WebView webView = this.a;
            if (webView != null) {
                u.b(webView);
                this.a = null;
            }
        } catch (Throwable unused) {
        }
    }

    @UiThread
    public final boolean b(@Nullable sg.bigo.ads.api.b.a.a aVar) {
        if (this.r) {
            return true;
        }
        boolean zC = c(aVar);
        this.r = zC;
        return zC;
    }

    @NonNull
    public final View c() {
        if (this.t == null) {
            sg.bigo.ads.common.t.a.a(2, "BannerAd", "The banner ad is not ready, an empty view will be retrieved.");
            this.t = new FrameLayout(this.w);
        }
        sg.bigo.ads.ad.banner.b.d(this);
        this.t.addOnAttachStateChangeListener(this.z);
        return this.t;
    }

    public final String d() {
        i iVar = this.f35k;
        return iVar != null ? iVar.z() : "";
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053 */
    @NonNull
    public final Context e() {
        Activity activityB;
        T t;
        String str;
        WeakReference<Activity> weakReference = this.n;
        if (weakReference == null || (activityB = weakReference.get()) == null) {
            activityB = null;
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Interstitial/Reward Video banner ad get activity context from show(Activity activity).");
            T t2 = this.j;
            if (t2 instanceof sg.bigo.ads.ad.c) {
                ((sg.bigo.ads.ad.c) t2).b(1);
            }
        }
        if (activityB == null) {
            sg.bigo.ads.api.a.h hVar = sg.bigo.ads.api.a.i.a;
            if (this.u == n.b) {
                if (hVar != null && hVar.n().a(16)) {
                    activityB = sg.bigo.ads.common.f.b.b();
                    if (activityB == null) {
                        str = "Interstitial/Reward Video banner ad failed to get activity context.";
                        sg.bigo.ads.common.t.a.a(0, "BannerAd", str);
                    } else {
                        sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Interstitial/Reward Video banner ad get activity context from current activity.");
                        t = this.j;
                        if (t instanceof sg.bigo.ads.ad.c) {
                            ((sg.bigo.ads.ad.c) t).b(2);
                        }
                    }
                }
            } else if (hVar != null && hVar.n().a(17)) {
                try {
                    Activity activityA = sg.bigo.ads.common.utils.c.a(this.t);
                    if (activityA != null) {
                        try {
                            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Banner ad get activity context from view.");
                            T t4 = this.j;
                            if (t4 instanceof sg.bigo.ads.ad.c) {
                                ((sg.bigo.ads.ad.c) t4).b(3);
                            }
                        } catch (Exception unused) {
                        }
                        activityB = activityA;
                    }
                } catch (Exception unused2) {
                }
                if (activityB == null) {
                    activityB = sg.bigo.ads.common.f.b.b();
                    if (activityB == null) {
                        str = "Banner ad failed to get activity context.";
                        sg.bigo.ads.common.t.a.a(0, "BannerAd", str);
                    } else {
                        sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Banner ad get activity context from current activity.");
                        t = this.j;
                        if (t instanceof sg.bigo.ads.ad.c) {
                            ((sg.bigo.ads.ad.c) t).b(2);
                        }
                    }
                }
            }
        }
        return activityB == null ? this.w : activityB;
    }

    public final void f() {
        sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "performImpression");
        sg.bigo.ads.ad.banner.b.g(this);
        T t = this.j;
        if (t instanceof e) {
            ((e) t).a(sg.bigo.ads.ad.banner.b.i(this));
        }
        if (this.d) {
            return;
        }
        this.d = true;
        if (this.e) {
            h();
            g();
            sg.bigo.ads.core.c.b bVar = this.h;
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public final void g() {
        if (this.a != null) {
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "javascript:onViewImpression()");
            this.a.loadUrl("javascript:onViewImpression()");
        }
    }

    public final void h() {
        final WebView webView = this.a;
        if (this.f37v || !(webView instanceof sg.bigo.ads.core.h.b)) {
            return;
        }
        this.f37v = true;
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.banner.c.2
            @Override // java.lang.Runnable
            public final void run() {
                sg.bigo.ads.core.h.b.b bVar;
                long j;
                long jA;
                long j2;
                long jA2;
                long j3;
                sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Notify webView performance stat.");
                sg.bigo.ads.core.h.b bVar2 = (sg.bigo.ads.core.h.b) webView;
                if (sg.bigo.ads.api.a.i.a.n().a(0) || sg.bigo.ads.api.a.i.a.n().a(1)) {
                    sg.bigo.ads.core.h.b.b bVar3 = bVar2.h;
                    sg.bigo.ads.core.h.b.a(bVar3);
                    if (sg.bigo.ads.api.a.i.a.n().a(1)) {
                        if (bVar2.i == null) {
                            bVar2.i = new sg.bigo.ads.core.h.b.c(bVar2, (byte) 0);
                        }
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        bVar3.d = bVar2.i.a();
                        bVar3.g = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        bVar3.f = SystemClock.elapsedRealtime();
                    }
                    bVar = bVar3;
                } else {
                    bVar = null;
                }
                if (bVar != null) {
                    Boolean bool = bVar.c;
                    if (bool == null && bVar.d == null) {
                        return;
                    }
                    Boolean bool2 = bVar.d;
                    if (bool != null) {
                        long j4 = bool.booleanValue() ? 1L : 0L;
                        jA = sg.bigo.ads.ad.banner.b.a(c.this, bVar.e);
                        j = j4;
                    } else {
                        j = -1;
                        jA = -1;
                    }
                    if (bool2 != null) {
                        long j6 = bool2.booleanValue() ? 1L : 0L;
                        long j8 = bVar.g;
                        jA2 = sg.bigo.ads.ad.banner.b.a(c.this, bVar.f);
                        j2 = j6;
                        j3 = j8;
                    } else {
                        j2 = -1;
                        jA2 = -1;
                        j3 = -1;
                    }
                    sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Stat check blank resutl.");
                    sg.bigo.ads.core.d.b.a(c.this.f35k, j, jA, j2, jA2, j3);
                }
            }
        });
    }

    public final AdSize i() {
        List<AdSize> list;
        if (this.y == null) {
            BannerAdRequest bannerAdRequest = this.f38x;
            if (bannerAdRequest != null && (list = bannerAdRequest.h) != null) {
                for (AdSize adSize : list) {
                    if (!adSize.a.equals("adaptive")) {
                        this.y = adSize;
                        break;
                    }
                }
            }
            if (this.y == null) {
                Context context = this.w;
                this.y = sg.bigo.ads.common.utils.e.c(context, context.getResources().getDisplayMetrics().widthPixels) > 720 ? AdSize.LEADERBOARD : AdSize.BANNER;
            }
        }
        return this.y;
    }
}
