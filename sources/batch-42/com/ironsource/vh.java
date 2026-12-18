package com.ironsource;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.webkit.WebView;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import kotlin.Result;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class vh {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final Drawable e;
    private final WebView f;
    private final View g;

    public static final class a {
        private final mi a;
        private final z2 b;

        public a(mi miVar, z2 z2Var) {
            wh.p.g(miVar, "imageLoader");
            wh.p.g(z2Var, "adViewManagement");
            this.a = miVar;
            this.b = z2Var;
        }

        private final Result<WebView> a(String str) {
            Object obj;
            if (str == null) {
                return null;
            }
            zh zhVarA = this.b.a(str);
            WebView presentingView = zhVarA != null ? zhVarA.getPresentingView() : null;
            if (presentingView == null) {
                Result.a aVar = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(new Exception("missing adview for id: '" + str + '\'')));
            } else {
                obj = Result.constructor-impl(presentingView);
            }
            return Result.box-impl(obj);
        }

        private final Result<Drawable> b(String str) {
            if (str == null) {
                return null;
            }
            return Result.box-impl(this.a.a(str));
        }

        public final b a(Context context, JSONObject jSONObject) {
            wh.p.g(context, "activityContext");
            wh.p.g(jSONObject, "json");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("title");
            String strB = jSONObjectOptJSONObject != null ? wh.b(jSONObjectOptJSONObject, "text") : null;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("advertiser");
            String strB2 = jSONObjectOptJSONObject2 != null ? wh.b(jSONObjectOptJSONObject2, "text") : null;
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("body");
            String strB3 = jSONObjectOptJSONObject3 != null ? wh.b(jSONObjectOptJSONObject3, "text") : null;
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("cta");
            String strB4 = jSONObjectOptJSONObject4 != null ? wh.b(jSONObjectOptJSONObject4, "text") : null;
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("icon");
            String strB5 = jSONObjectOptJSONObject5 != null ? wh.b(jSONObjectOptJSONObject5, "url") : null;
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("media");
            String strB6 = jSONObjectOptJSONObject6 != null ? wh.b(jSONObjectOptJSONObject6, "adViewId") : null;
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("privacyIcon");
            return new b(new b.a(strB, strB2, strB3, strB4, b(strB5), a(strB6), yp.a.a(context, jSONObjectOptJSONObject7 != null ? wh.b(jSONObjectOptJSONObject7, "url") : null, this.a)));
        }
    }

    public static final class b {
        private final a a;

        public static final class a {
            private final String a;
            private final String b;
            private final String c;
            private final String d;
            private final Result<Drawable> e;
            private final Result<WebView> f;
            private final View g;

            /* JADX WARN: Multi-variable type inference failed */
            public a(String str, String str2, String str3, String str4, Result<? extends Drawable> result, Result<? extends WebView> result2, View view) {
                wh.p.g(view, "privacyIcon");
                this.a = str;
                this.b = str2;
                this.c = str3;
                this.d = str4;
                this.e = result;
                this.f = result2;
                this.g = view;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ a a(a aVar, String str, String str2, String str3, String str4, Result result, Result result2, View view, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = aVar.a;
                }
                if ((i & 2) != 0) {
                    str2 = aVar.b;
                }
                String str5 = str2;
                if ((i & 4) != 0) {
                    str3 = aVar.c;
                }
                String str6 = str3;
                if ((i & 8) != 0) {
                    str4 = aVar.d;
                }
                String str7 = str4;
                if ((i & 16) != 0) {
                    result = aVar.e;
                }
                Result result3 = result;
                if ((i & 32) != 0) {
                    result2 = aVar.f;
                }
                Result result4 = result2;
                if ((i & 64) != 0) {
                    view = aVar.g;
                }
                return aVar.a(str, str5, str6, str7, result3, result4, view);
            }

            public final a a(String str, String str2, String str3, String str4, Result<? extends Drawable> result, Result<? extends WebView> result2, View view) {
                wh.p.g(view, "privacyIcon");
                return new a(str, str2, str3, str4, result, result2, view);
            }

            public final String a() {
                return this.a;
            }

            public final String b() {
                return this.b;
            }

            public final String c() {
                return this.c;
            }

            public final String d() {
                return this.d;
            }

            public final Result<Drawable> e() {
                return this.e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return wh.p.b(this.a, aVar.a) && wh.p.b(this.b, aVar.b) && wh.p.b(this.c, aVar.c) && wh.p.b(this.d, aVar.d) && wh.p.b(this.e, aVar.e) && wh.p.b(this.f, aVar.f) && wh.p.b(this.g, aVar.g);
            }

            public final Result<WebView> f() {
                return this.f;
            }

            public final View g() {
                return this.g;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v0, types: [android.webkit.WebView] */
            public final vh h() {
                Drawable drawable;
                String str = this.a;
                String str2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                Result<Drawable> result = this.e;
                Object obj = null;
                if (result != null) {
                    Object obj2 = result.unbox-impl();
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    drawable = (Drawable) obj2;
                } else {
                    drawable = null;
                }
                Result<WebView> result2 = this.f;
                if (result2 != null) {
                    Object obj3 = result2.unbox-impl();
                    obj = (WebView) (Result.isFailure-impl(obj3) ? null : obj3);
                }
                return new vh(str, str2, str3, str4, drawable, obj, this.g);
            }

            public int hashCode() {
                String str = this.a;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.b;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.c;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.d;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                Result<Drawable> result = this.e;
                int i = (iHashCode4 + (result == null ? 0 : Result.hashCode-impl(result.unbox-impl()))) * 31;
                Result<WebView> result2 = this.f;
                return ((i + (result2 != null ? Result.hashCode-impl(result2.unbox-impl()) : 0)) * 31) + this.g.hashCode();
            }

            public final String i() {
                return this.b;
            }

            public final String j() {
                return this.c;
            }

            public final String k() {
                return this.d;
            }

            public final Result<Drawable> l() {
                return this.e;
            }

            public final Result<WebView> m() {
                return this.f;
            }

            public final View n() {
                return this.g;
            }

            public final String o() {
                return this.a;
            }

            public String toString() {
                return "Data(title=" + this.a + ", advertiser=" + this.b + ", body=" + this.c + ", cta=" + this.d + ", icon=" + this.e + ", media=" + this.f + ", privacyIcon=" + this.g + ')';
            }
        }

        public b(a aVar) {
            wh.p.g(aVar, vi.a);
            this.a = aVar;
        }

        private static final void a(JSONObject jSONObject, String str) throws JSONException {
            jSONObject.put(str, IronSourceVideoBridge.jsonObjectInit().put(com.ironsource.sdk.controller.f.b.e, true));
        }

        private static final <T> void a(JSONObject jSONObject, String str, Object obj) throws JSONException {
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
            jSONObjectJsonObjectInit.put(com.ironsource.sdk.controller.f.b.e, Result.isSuccess-impl(obj));
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                String message = th.getMessage();
                if (message == null) {
                    message = "unknown reason";
                }
                jSONObjectJsonObjectInit.put(com.ironsource.sdk.controller.f.b.f, message);
            }
            ih.s sVar = ih.s.a;
            jSONObject.put(str, jSONObjectJsonObjectInit);
        }

        public final a a() {
            return this.a;
        }

        public final JSONObject b() throws JSONException {
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
            if (this.a.o() != null) {
                a(jSONObjectJsonObjectInit, "title");
            }
            if (this.a.i() != null) {
                a(jSONObjectJsonObjectInit, "advertiser");
            }
            if (this.a.j() != null) {
                a(jSONObjectJsonObjectInit, "body");
            }
            if (this.a.k() != null) {
                a(jSONObjectJsonObjectInit, "cta");
            }
            Result<Drawable> resultL = this.a.l();
            if (resultL != null) {
                a(jSONObjectJsonObjectInit, "icon", resultL.unbox-impl());
            }
            Result<WebView> resultM = this.a.m();
            if (resultM != null) {
                a(jSONObjectJsonObjectInit, "media", resultM.unbox-impl());
            }
            return jSONObjectJsonObjectInit;
        }
    }

    public vh(String str, String str2, String str3, String str4, Drawable drawable, WebView webView, View view) {
        wh.p.g(view, "privacyIcon");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = drawable;
        this.f = webView;
        this.g = view;
    }

    public static /* synthetic */ vh a(vh vhVar, String str, String str2, String str3, String str4, Drawable drawable, WebView webView, View view, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vhVar.a;
        }
        if ((i & 2) != 0) {
            str2 = vhVar.b;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = vhVar.c;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = vhVar.d;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            drawable = vhVar.e;
        }
        Drawable drawable2 = drawable;
        if ((i & 32) != 0) {
            webView = vhVar.f;
        }
        WebView webView2 = webView;
        if ((i & 64) != 0) {
            view = vhVar.g;
        }
        return vhVar.a(str, str5, str6, str7, drawable2, webView2, view);
    }

    public final vh a(String str, String str2, String str3, String str4, Drawable drawable, WebView webView, View view) {
        wh.p.g(view, "privacyIcon");
        return new vh(str, str2, str3, str4, drawable, webView, view);
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }

    public final Drawable e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vh)) {
            return false;
        }
        vh vhVar = (vh) obj;
        return wh.p.b(this.a, vhVar.a) && wh.p.b(this.b, vhVar.b) && wh.p.b(this.c, vhVar.c) && wh.p.b(this.d, vhVar.d) && wh.p.b(this.e, vhVar.e) && wh.p.b(this.f, vhVar.f) && wh.p.b(this.g, vhVar.g);
    }

    public final WebView f() {
        return this.f;
    }

    public final View g() {
        return this.g;
    }

    public final String h() {
        return this.b;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Drawable drawable = this.e;
        int iHashCode5 = (iHashCode4 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        WebView webView = this.f;
        return ((iHashCode5 + (webView != null ? webView.hashCode() : 0)) * 31) + this.g.hashCode();
    }

    public final String i() {
        return this.c;
    }

    public final String j() {
        return this.d;
    }

    public final Drawable k() {
        return this.e;
    }

    public final WebView l() {
        return this.f;
    }

    public final View m() {
        return this.g;
    }

    public final String n() {
        return this.a;
    }

    public String toString() {
        return "ISNNativeAdData(title=" + this.a + ", advertiser=" + this.b + ", body=" + this.c + ", cta=" + this.d + ", icon=" + this.e + ", mediaView=" + this.f + ", privacyIcon=" + this.g + ')';
    }
}
