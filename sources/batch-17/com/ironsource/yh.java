package com.ironsource;

import android.view.View;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class yh {
    private uh a;
    private View b;
    private View c;
    private View d;
    private View e;
    private View f;
    private View g;
    private View h;
    private a i;

    public interface a {
        void a(b bVar);

        void a(yv yvVar);
    }

    public enum b {
        Title("title"),
        Advertiser("advertiser"),
        Body("body"),
        Cta("cta"),
        Icon("icon"),
        Container("container"),
        PrivacyIcon("privacyIcon");

        private final String a;

        b(String str) {
            this.a = str;
        }

        public final String b() {
            return this.a;
        }
    }

    public static final class c implements uh.a {
        public c() {
        }

        public void a(yv yvVar) {
            wh.p.g(yvVar, "viewVisibilityParams");
            a aVarN = yh.this.n();
            if (aVarN != null) {
                aVarN.a(yvVar);
            }
        }
    }

    public yh(uh uhVar, View view, View view2, View view3, View view4, View view5, View view6, View view7) {
        wh.p.g(uhVar, "containerView");
        wh.p.g(view7, "privacyIconView");
        this.a = uhVar;
        this.b = view;
        this.c = view2;
        this.d = view3;
        this.e = view4;
        this.f = view5;
        this.g = view6;
        this.h = view7;
        r();
        s();
    }

    public /* synthetic */ yh(uh uhVar, View view, View view2, View view3, View view4, View view5, View view6, View view7, int i, wh.i iVar) {
        this(uhVar, (i & 2) != 0 ? null : view, (i & 4) != 0 ? null : view2, (i & 8) != 0 ? null : view3, (i & 16) != 0 ? null : view4, (i & 32) != 0 ? null : view5, (i & 64) != 0 ? null : view6, view7);
    }

    private static final void a(yh yhVar, View view, b bVar) {
        if (view != null) {
            view.setOnClickListener(new m20(yhVar, bVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(yh yhVar, b bVar, View view) {
        wh.p.g(yhVar, "this$0");
        wh.p.g(bVar, "$viewName");
        a aVar = yhVar.i;
        if (aVar != null) {
            aVar.a(bVar);
        }
    }

    private final void r() {
        a(this, this.b, b.Title);
        a(this, this.c, b.Advertiser);
        a(this, this.e, b.Body);
        a(this, this.g, b.Cta);
        a(this, this.d, b.Icon);
        a(this, this.a, b.Container);
        a(this, this.h, b.PrivacyIcon);
    }

    private final void s() {
        this.a.setListener$mediationsdk_release(new c());
    }

    public final uh a() {
        return this.a;
    }

    public final yh a(uh uhVar, View view, View view2, View view3, View view4, View view5, View view6, View view7) {
        wh.p.g(uhVar, "containerView");
        wh.p.g(view7, "privacyIconView");
        return new yh(uhVar, view, view2, view3, view4, view5, view6, view7);
    }

    public final void a(View view) {
        this.c = view;
    }

    public final void a(uh uhVar) {
        wh.p.g(uhVar, "<set-?>");
        this.a = uhVar;
    }

    public final void a(a aVar) {
        this.i = aVar;
    }

    public final View b() {
        return this.b;
    }

    public final void b(View view) {
        this.e = view;
    }

    public final View c() {
        return this.c;
    }

    public final void c(View view) {
        this.g = view;
    }

    public final View d() {
        return this.d;
    }

    public final void d(View view) {
        this.d = view;
    }

    public final View e() {
        return this.e;
    }

    public final void e(View view) {
        this.f = view;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh)) {
            return false;
        }
        yh yhVar = (yh) obj;
        return wh.p.b(this.a, yhVar.a) && wh.p.b(this.b, yhVar.b) && wh.p.b(this.c, yhVar.c) && wh.p.b(this.d, yhVar.d) && wh.p.b(this.e, yhVar.e) && wh.p.b(this.f, yhVar.f) && wh.p.b(this.g, yhVar.g) && wh.p.b(this.h, yhVar.h);
    }

    public final View f() {
        return this.f;
    }

    public final void f(View view) {
        wh.p.g(view, "<set-?>");
        this.h = view;
    }

    public final View g() {
        return this.g;
    }

    public final void g(View view) {
        this.b = view;
    }

    public final View h() {
        return this.h;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        View view = this.b;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        View view2 = this.c;
        int iHashCode3 = (iHashCode2 + (view2 == null ? 0 : view2.hashCode())) * 31;
        View view3 = this.d;
        int iHashCode4 = (iHashCode3 + (view3 == null ? 0 : view3.hashCode())) * 31;
        View view4 = this.e;
        int iHashCode5 = (iHashCode4 + (view4 == null ? 0 : view4.hashCode())) * 31;
        View view5 = this.f;
        int iHashCode6 = (iHashCode5 + (view5 == null ? 0 : view5.hashCode())) * 31;
        View view6 = this.g;
        return ((iHashCode6 + (view6 != null ? view6.hashCode() : 0)) * 31) + this.h.hashCode();
    }

    public final View i() {
        return this.c;
    }

    public final View j() {
        return this.e;
    }

    public final uh k() {
        return this.a;
    }

    public final View l() {
        return this.g;
    }

    public final View m() {
        return this.d;
    }

    public final a n() {
        return this.i;
    }

    public final View o() {
        return this.f;
    }

    public final View p() {
        return this.h;
    }

    public final View q() {
        return this.b;
    }

    public final JSONObject t() throws JSONException {
        JSONObject jSONObjectPut = IronSourceVideoBridge.jsonObjectInit().put("title", this.b != null).put("advertiser", this.c != null).put("body", this.e != null).put("cta", this.g != null).put("media", this.f != null).put("icon", this.d != null);
        wh.p.f(jSONObjectPut, "JSONObject()\n        .pu…\"icon\", iconView != null)");
        return jSONObjectPut;
    }

    public String toString() {
        return "ISNNativeAdViewHolder(containerView=" + this.a + ", titleView=" + this.b + ", advertiserView=" + this.c + ", iconView=" + this.d + ", bodyView=" + this.e + ", mediaView=" + this.f + ", ctaView=" + this.g + ", privacyIconView=" + this.h + ')';
    }
}
