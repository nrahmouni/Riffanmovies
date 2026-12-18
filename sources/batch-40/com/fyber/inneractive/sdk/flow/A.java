package com.fyber.inneractive.sdk.flow;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.Y;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.ImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveAdRenderer;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerWithImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerWithImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.OnGlobalImpressionDataListener;
import com.fyber.inneractive.sdk.external.WebViewRendererProcessHasGoneError;
import com.fyber.inneractive.sdk.network.Z;
import com.fyber.inneractive.sdk.network.h0;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.web.W;
import com.safedk.android.internal.special.SpecialsBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class A implements InneractiveAdRenderer, InneractiveInternalBrowserActivity.InternalBrowserListener, com.fyber.inneractive.sdk.click.f, com.fyber.inneractive.sdk.web.U {
    public InneractiveAdSpot a;
    public x b;
    public InneractiveUnitController.EventsListener c;
    public boolean d = false;
    public boolean e = false;
    public boolean f = true;
    public Runnable g;
    public com.fyber.inneractive.sdk.click.r h;
    public y i;
    public View j;

    public boolean B() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:50:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:55:0x00ee */
    /* JADX WARN: Code duplicated, block: B:59:0x00fd */
    /* JADX WARN: Code duplicated, block: B:62:0x0104 */
    /* JADX WARN: Code duplicated, block: B:65:0x0112 */
    /* JADX WARN: Code duplicated, block: B:68:0x0125 */
    /* JADX WARN: Code duplicated, block: B:72:0x0169 */
    /* JADX WARN: Code duplicated, block: B:73:0x016f */
    /* JADX WARN: Code duplicated, block: B:75:0x0172 */
    /* JADX WARN: Code duplicated, block: B:81:0x0182 */
    /* JADX WARN: Code duplicated, block: B:89:0x0196 */
    /* JADX WARN: Code duplicated, block: B:94:0x01ab */
    /* JADX WARN: Code duplicated, block: B:97:0x01b2 */
    /* JADX WARN: Code duplicated, block: B:98:0x01b8 */
    public final com.fyber.inneractive.sdk.util.C a(Context context, String str, g0 g0Var, com.fyber.inneractive.sdk.util.g gVar) {
        String queryParameter;
        String strReplace;
        boolean z;
        com.fyber.inneractive.sdk.click.r rVar;
        x xVar;
        W wB;
        x xVar2;
        boolean z2;
        x xVar3;
        com.fyber.inneractive.sdk.click.r rVar2;
        x xVar4;
        com.fyber.inneractive.sdk.ignite.m mVar;
        InneractiveAdSpot inneractiveAdSpot;
        String localUniqueId;
        Iterator it;
        h0 h0Var;
        boolean z3;
        if (!this.f || this.d) {
            String str2 = this.d ? "external/browser is already open" : "click is in grace period";
            IAlog.a("InneractiveAdRendererImpl: openClickThroughUrl - %s", new Object[]{str2});
            return new com.fyber.inneractive.sdk.util.C(com.fyber.inneractive.sdk.util.F.FAILED, new Exception(str2));
        }
        if (context != null) {
            IAlog.a("%sBlocking clicks until grace has ended", new Object[]{IAlog.a(this)});
            this.f = false;
            Runnable runnable = this.g;
            if (runnable != null) {
                com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnable);
            }
            z zVar = new z(this);
            this.g = zVar;
            com.fyber.inneractive.sdk.util.r.b.postDelayed(zVar, 1000L);
        }
        a(context, g0Var.a, g0Var.b);
        if (TextUtils.isEmpty(str)) {
            IAlog.a("InneractiveAdRendererImpl: openClickThroughUrl - is empty", new Object[0]);
            return new com.fyber.inneractive.sdk.util.C(com.fyber.inneractive.sdk.util.F.FAILED, new Exception("empty url"));
        }
        x xVar5 = this.b;
        if (xVar5 != null && xVar5.c() != null && this.b.c().a()) {
            com.fyber.inneractive.sdk.ignite.h hVar = IAConfigManager.O.E;
            if (hVar.f) {
                hVar.a(null);
            }
        }
        this.i = new y(this, g0Var, gVar);
        if (TextUtils.isEmpty(str)) {
            queryParameter = null;
        } else {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            if (scheme == null || !scheme.equals("fybernativebrowser") || host == null || !host.equals("navigate")) {
                queryParameter = null;
            } else {
                queryParameter = uri.getQueryParameter("url");
            }
        }
        String scheme2 = !TextUtils.isEmpty(str) ? Uri.parse(str).getScheme() : null;
        if (TextUtils.isEmpty(queryParameter)) {
            strReplace = str;
            if (!strReplace.contains("FYBER_OPEN_BROWSER")) {
                z = true;
            }
            if (strReplace.contains("[IS_CTA_CLICK]")) {
                if (B() || gVar != com.fyber.inneractive.sdk.util.g.VIDEO_CTA) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                strReplace = strReplace.replace("[IS_CTA_CLICK]", String.valueOf(z3));
            }
            if (x() != null) {
                v();
            }
            rVar = this.h;
            if (rVar != null) {
                rVar.e = true;
                it = rVar.i.iterator();
                while (it.hasNext()) {
                    ((com.fyber.inneractive.sdk.click.a) it.next()).cancel();
                }
                rVar.i.clear();
                h0Var = rVar.h;
                if (h0Var != null) {
                    ((com.fyber.inneractive.sdk.network.U) h0Var).a = true;
                }
                rVar.d = null;
                this.h = null;
            }
            com.fyber.inneractive.sdk.click.r rVar3 = new com.fyber.inneractive.sdk.click.r(z);
            rVar3.i.addAll(Arrays.asList(new com.fyber.inneractive.sdk.click.i(!z, scheme2), new com.fyber.inneractive.sdk.click.g(this, g0Var, gVar), new com.fyber.inneractive.sdk.click.d(), new com.fyber.inneractive.sdk.click.h(), new com.fyber.inneractive.sdk.click.l()));
            this.h = rVar3;
            xVar = this.b;
            if (xVar != null) {
                wB = xVar.b();
            } else {
                wB = null;
            }
            if (wB != null) {
                wB.i = this;
            }
            xVar2 = this.b;
            if (xVar2 == null && xVar2.a(g0Var.c, gVar)) {
                z2 = true;
            } else {
                z2 = false;
            }
            xVar3 = this.b;
            if (xVar3 != null && xVar3.c() != null) {
                this.b.g();
            }
            rVar2 = this.h;
            if (rVar2 != null) {
                y yVar = this.i;
                xVar4 = this.b;
                if (xVar4 != null || xVar4.c() == null) {
                    mVar = com.fyber.inneractive.sdk.ignite.m.NONE;
                } else {
                    mVar = this.b.c().H;
                }
                com.fyber.inneractive.sdk.ignite.m mVar2 = mVar;
                inneractiveAdSpot = this.a;
                if (inneractiveAdSpot != null) {
                    localUniqueId = inneractiveAdSpot.getLocalUniqueId();
                } else {
                    localUniqueId = null;
                }
                rVar2.a(context, strReplace, yVar, wB, z2, mVar2, localUniqueId);
            }
            com.fyber.inneractive.sdk.util.F f = com.fyber.inneractive.sdk.util.F.OPEN_IN_EXTERNAL_APPLICATION;
            context.getClass();
            return new com.fyber.inneractive.sdk.util.C(f, null);
        }
        strReplace = queryParameter;
        z = false;
        if (strReplace.contains("[IS_CTA_CLICK]")) {
            if (B()) {
                z3 = false;
            } else {
                z3 = false;
            }
            strReplace = strReplace.replace("[IS_CTA_CLICK]", String.valueOf(z3));
        }
        if (x() != null) {
            v();
        }
        rVar = this.h;
        if (rVar != null) {
            rVar.e = true;
            it = rVar.i.iterator();
            while (it.hasNext()) {
                ((com.fyber.inneractive.sdk.click.a) it.next()).cancel();
            }
            rVar.i.clear();
            h0Var = rVar.h;
            if (h0Var != null) {
                ((com.fyber.inneractive.sdk.network.U) h0Var).a = true;
            }
            rVar.d = null;
            this.h = null;
        }
        com.fyber.inneractive.sdk.click.r rVar4 = new com.fyber.inneractive.sdk.click.r(z);
        rVar4.i.addAll(Arrays.asList(new com.fyber.inneractive.sdk.click.i(!z, scheme2), new com.fyber.inneractive.sdk.click.g(this, g0Var, gVar), new com.fyber.inneractive.sdk.click.d(), new com.fyber.inneractive.sdk.click.h(), new com.fyber.inneractive.sdk.click.l()));
        this.h = rVar4;
        xVar = this.b;
        if (xVar != null) {
            wB = xVar.b();
        } else {
            wB = null;
        }
        if (wB != null) {
            wB.i = this;
        }
        xVar2 = this.b;
        if (xVar2 == null) {
            z2 = false;
        } else {
            z2 = false;
        }
        xVar3 = this.b;
        if (xVar3 != null) {
            this.b.g();
        }
        rVar2 = this.h;
        if (rVar2 != null) {
            y yVar2 = this.i;
            xVar4 = this.b;
            if (xVar4 != null) {
                mVar = com.fyber.inneractive.sdk.ignite.m.NONE;
            } else {
                mVar = com.fyber.inneractive.sdk.ignite.m.NONE;
            }
            com.fyber.inneractive.sdk.ignite.m mVar3 = mVar;
            inneractiveAdSpot = this.a;
            if (inneractiveAdSpot != null) {
                localUniqueId = inneractiveAdSpot.getLocalUniqueId();
            } else {
                localUniqueId = null;
            }
            rVar2.a(context, strReplace, yVar2, wB, z2, mVar3, localUniqueId);
        }
        com.fyber.inneractive.sdk.util.F f2 = com.fyber.inneractive.sdk.util.F.OPEN_IN_EXTERNAL_APPLICATION;
        context.getClass();
        return new com.fyber.inneractive.sdk.util.C(f2, null);
    }

    public final void b(com.fyber.inneractive.sdk.response.e eVar) {
        String str = eVar.k;
        if (str == null || str.trim().length() <= 0) {
            return;
        }
        IAlog.e("%sfiring impression!", new Object[]{IAlog.a(this)});
        IAlog.d("AD_IMPRESSION", new Object[0]);
        Z.b(str);
    }

    public boolean canRefreshAd() {
        return true;
    }

    public void d(View view) {
    }

    public void e(View view) {
    }

    public final void onInternalBrowserDismissed() {
        IAlog.a("onInternalBrowserDismissed callback called", new Object[0]);
        if (this.d) {
            this.d = false;
            InneractiveInternalBrowserActivity.setInternalBrowserListener(null);
        }
        if (this.c != null) {
            IAlog.a("%sCalling external interface onAdWillCloseInternalBrowser", new Object[]{IAlog.a(this)});
            this.c.onAdWillCloseInternalBrowser(this.a);
        }
    }

    public abstract View x();

    public int y() {
        return -1;
    }

    public int z() {
        return -1;
    }

    public final boolean A() {
        com.fyber.inneractive.sdk.config.global.r rVar;
        x xVar = this.b;
        if (xVar != null && (rVar = xVar.c) != null && rVar.a(com.fyber.inneractive.sdk.config.global.features.c.class) != null) {
            com.fyber.inneractive.sdk.config.global.features.c cVar = (com.fyber.inneractive.sdk.config.global.features.c) this.b.c.a(com.fyber.inneractive.sdk.config.global.features.c.class);
            cVar.getClass();
            if (new ArrayList(((com.fyber.inneractive.sdk.config.global.features.h) cVar).c.values()).size() > 0) {
                return true;
            }
        }
        return false;
    }

    public final void D() {
        if (this.c != null) {
            IAlog.a("%sCalling external interface onAdWillOpenExternalApp", new Object[]{IAlog.a(this)});
            this.c.onAdWillOpenExternalApp(this.a);
        }
    }

    public final void F() {
        x xVar = this.b;
        if (xVar == null || xVar.c() == null) {
            return;
        }
        String str = this.b.c().q;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        IAlog.e("%sfiring rewarded completion!", new Object[]{IAlog.a(this)});
        IAlog.d("AD_REWARDED_COMPLETION", new Object[0]);
        Z.b(str);
    }

    public void destroy() {
        if (this.d) {
            InneractiveInternalBrowserActivity.setInternalBrowserListener(null);
            this.d = false;
        }
        Runnable runnable = this.g;
        if (runnable != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnable);
            this.g = null;
        }
        this.b = null;
        this.c = null;
        this.a = null;
        if (this.h != null) {
            E();
            com.fyber.inneractive.sdk.click.r rVar = this.h;
            rVar.e = true;
            Iterator it = rVar.i.iterator();
            while (it.hasNext()) {
                ((com.fyber.inneractive.sdk.click.a) it.next()).cancel();
            }
            rVar.i.clear();
            h0 h0Var = rVar.h;
            if (h0Var != null) {
                ((com.fyber.inneractive.sdk.network.U) h0Var).a = true;
            }
            rVar.d = null;
            this.h = null;
            this.i = null;
        }
    }

    public void initialize(InneractiveAdSpot inneractiveAdSpot) {
        this.a = inneractiveAdSpot;
        this.b = inneractiveAdSpot.getAdContent();
        this.c = inneractiveAdSpot.getSelectedUnitController().getEventsListener();
    }

    public final com.fyber.inneractive.sdk.ignite.m o() {
        x xVar = this.b;
        return (xVar == null || !xVar.e() || this.b.c() == null) ? com.fyber.inneractive.sdk.ignite.m.NONE : this.b.c().H;
    }

    public final void C() {
        com.fyber.inneractive.sdk.response.e eVarC;
        String advertiserDomain;
        Context contextW = w();
        if (!this.e && this.c != null) {
            IAlog.a("%sCalling external interface onAdImpression", new Object[]{IAlog.a(this)});
            this.c.onAdImpression(this.a);
            x xVar = this.b;
            if (xVar != null && (eVarC = xVar.c()) != null) {
                IAConfigManager iAConfigManager = IAConfigManager.O;
                Y y = iAConfigManager.x;
                if (y != null) {
                    UnitDisplayType unitDisplayType = eVarC.p;
                    ImpressionData impressionData = eVarC.t;
                    if (impressionData != null) {
                        advertiserDomain = impressionData.getAdvertiserDomain();
                    } else {
                        advertiserDomain = null;
                    }
                    y.a(unitDisplayType, "LAST_DOMAIN_SHOWED", advertiserDomain);
                    y.a(unitDisplayType, "LAST_APP_BUNDLE_ID", eVarC.A);
                    if (this.b.isVideoAd()) {
                        y.a(unitDisplayType, new String[]{"LAST_VAST_SKIPED"}[0], "0");
                        y.a(unitDisplayType, new String[]{"LAST_VAST_CLICKED_TYPE"}[0], "0");
                    }
                    y.a(unitDisplayType, new String[]{"LAST_CLICKED"}[0], "0");
                }
                com.fyber.inneractive.sdk.util.Y y2 = iAConfigManager.A;
                com.fyber.inneractive.sdk.config.T t = this.b.d;
                ImpressionData impressionData2 = eVarC.t;
                if (t != null) {
                    OnGlobalImpressionDataListener onGlobalImpressionDataListener = y2.a;
                    if (onGlobalImpressionDataListener != null) {
                        com.fyber.inneractive.sdk.config.S s = (com.fyber.inneractive.sdk.config.S) t;
                        SpecialsBridge.fyberOnImpression(onGlobalImpressionDataListener, s.b, s.a, impressionData2);
                    }
                } else {
                    y2.getClass();
                }
                InneractiveUnitController.EventsListener eventsListener = this.c;
                if (eventsListener instanceof InneractiveFullscreenAdEventsListenerWithImpressionData) {
                    ((InneractiveFullscreenAdEventsListenerWithImpressionData) eventsListener).onAdImpression(this.a, eVarC.t);
                } else if (eventsListener instanceof InneractiveAdViewEventsListenerWithImpressionData) {
                    ((InneractiveAdViewEventsListenerWithImpressionData) eventsListener).onAdImpression(this.a, eVarC.t);
                }
                com.fyber.inneractive.sdk.privacysandbox.b bVarA = com.fyber.inneractive.sdk.privacysandbox.b.a(contextW);
                if (bVarA == null) {
                    bVarA = null;
                }
                String str = eVarC.m;
                if (!TextUtils.isEmpty(str) && bVarA != null) {
                    bVarA.a(str, null);
                }
            }
            this.e = true;
        }
    }

    public void E() {
        View viewX = x();
        if (viewX != null && this.j != null && viewX.getParent() != null && (viewX.getParent() instanceof ViewGroup)) {
            viewX.getLayoutParams();
            ((ViewGroup) viewX.getParent()).removeView(this.j);
            e(this.j);
            this.j = null;
        }
    }

    public final Context c(View view) {
        View view2;
        View[] viewArr = {view, x()};
        for (int i = 0; i < 2; i++) {
            view2 = viewArr[i];
            if (view2 != null) {
                return com.fyber.inneractive.sdk.util.o.a(view2);
            }
        }
        view2 = null;
        return com.fyber.inneractive.sdk.util.o.a(view2);
    }

    public final void onApplicationInBackground() {
        D();
    }

    public void v() {
        View viewX = x();
        if (viewX != null && viewX.getParent() != null && (viewX.getParent() instanceof ViewGroup) && this.j == null) {
            View viewInflate = View.inflate(viewX.getContext(), R.layout.ia_layout_click_overlay, null);
            this.j = viewInflate;
            if (viewInflate != null) {
                ((ViewGroup) viewX.getParent()).addView(this.j, viewX.getLayoutParams());
                d(this.j);
            }
        }
    }

    public Context w() {
        return com.fyber.inneractive.sdk.util.o.a(x());
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01ce */
    /* JADX WARN: Code duplicated, block: B:113:0x01d1 */
    /* JADX WARN: Code duplicated, block: B:90:0x018d */
    public final void b(com.fyber.inneractive.sdk.click.b bVar, g0 g0Var, com.fyber.inneractive.sdk.util.g gVar) {
        boolean z;
        boolean z2;
        com.fyber.inneractive.sdk.config.global.r rVar;
        com.fyber.inneractive.sdk.config.global.r rVar2;
        com.fyber.inneractive.sdk.config.global.r rVar3;
        x xVar = this.b;
        InneractiveAdRequest inneractiveAdRequest = xVar != null ? xVar.a : null;
        com.fyber.inneractive.sdk.response.e eVarC = xVar != null ? xVar.c() : null;
        x xVar2 = this.b;
        JSONArray jSONArrayB = (xVar2 == null || (rVar3 = xVar2.c) == null) ? null : rVar3.b();
        com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.FYBER_SUCCESS_CLICK;
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVarC);
        wVar.c = uVar;
        wVar.a = inneractiveAdRequest;
        wVar.d = jSONArrayB;
        com.fyber.inneractive.sdk.network.x xVar3 = new com.fyber.inneractive.sdk.network.x();
        long j = bVar.e;
        if (j != 0) {
            xVar3.a(Long.valueOf(j), "time_passed");
        }
        JSONArray jSONArray = new JSONArray();
        for (com.fyber.inneractive.sdk.click.j jVar : bVar.f) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", jVar.a);
                jSONObject.put("success", jVar.b);
                jSONObject.put("opened_by", jVar.c);
                jSONObject.put("reason", jVar.d);
            } catch (Exception unused) {
            }
            jSONArray.put(jSONObject);
        }
        xVar3.a(jSONArray, "urls");
        xVar3.a(gVar, "origin");
        if (gVar == com.fyber.inneractive.sdk.util.g.FMP_ENDCARD) {
            xVar3.a(gVar.a(), "version");
        }
        if (g0Var != null && g0Var.c) {
            xVar3.a(Boolean.TRUE, "is_auto_click");
        }
        boolean z3 = false;
        if (g0Var != null) {
            if (g0Var.a > 0.0f && g0Var.b > 0.0f) {
                x xVar4 = this.b;
                boolean zD = xVar4 != null ? xVar4.d() : true;
                int iZ = z();
                if (!zD) {
                    iZ = com.fyber.inneractive.sdk.util.o.a(iZ);
                }
                float f = iZ == 0 ? 0.0f : g0Var.a / iZ;
                x xVar5 = this.b;
                boolean zD2 = xVar5 != null ? xVar5.d() : true;
                int iY = y();
                if (!zD2) {
                    iY = com.fyber.inneractive.sdk.util.o.a(iY);
                }
                float f2 = iY != 0 ? g0Var.b / iY : 0.0f;
                IAlog.a("Point location -  x - %.2f , y- %.2f", new Object[]{Float.valueOf(f), Float.valueOf(f2)});
                x xVar6 = this.b;
                if (xVar6 != null) {
                    xVar6.d();
                }
                Locale locale = Locale.ENGLISH;
                com.fyber.inneractive.sdk.network.x xVarA = xVar3.a(String.format(locale, "%.2f", Float.valueOf(f)), "td_x");
                x xVar7 = this.b;
                if (xVar7 != null) {
                    xVar7.d();
                }
                xVarA.a(String.format(locale, "%.2f", Float.valueOf(f2)), "td_y");
            }
        }
        x xVar8 = this.b;
        if (xVar8 != null ? xVar8.d() : true) {
            xVar3.a(com.fyber.inneractive.sdk.util.o.d() == 1 ? "p" : "l", "o");
        } else {
            xVar3.a(Integer.valueOf(z()), "b_w");
            xVar3.a(Integer.valueOf(y()), "b_h");
        }
        x xVar9 = this.b;
        com.fyber.inneractive.sdk.config.global.features.d dVar = (xVar9 == null || (rVar2 = xVar9.c) == null) ? null : (com.fyber.inneractive.sdk.config.global.features.d) rVar2.a(com.fyber.inneractive.sdk.config.global.features.d.class);
        if (dVar == null) {
            z = false;
        } else {
            com.fyber.inneractive.sdk.model.vast.a aVar = dVar.e;
            if (aVar != null ? aVar.d : false) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            if (com.fyber.inneractive.sdk.util.g.DEFAULT_ENDCARD.equals(gVar) || com.fyber.inneractive.sdk.util.g.VIDEO_CTA.equals(gVar)) {
                z3 = true;
            } else if (com.fyber.inneractive.sdk.util.g.VIDEO_CLICK.equals(gVar)) {
                x xVar10 = this.b;
                com.fyber.inneractive.sdk.config.global.features.w wVar2 = (xVar10 == null || (rVar = xVar10.c) == null) ? null : (com.fyber.inneractive.sdk.config.global.features.w) rVar.a(com.fyber.inneractive.sdk.config.global.features.w.class);
                if (wVar2 == null) {
                    z2 = false;
                } else {
                    Boolean boolC = wVar2.c("show_cta");
                    if (boolC != null ? boolC.booleanValue() : true) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    z3 = true;
                }
            }
        }
        if (z3) {
            xVar3.a(IAConfigManager.O.o, "cta_lng");
        }
        wVar.f.put(xVar3.a);
        wVar.a(null);
    }

    public static void a(com.fyber.inneractive.sdk.response.e eVar) {
        String str = eVar.l;
        if (str == null || str.trim().length() <= 0) {
            return;
        }
        IAlog.d("AD_CLICKED", new Object[0]);
        Z.b(str);
    }

    public final void a(com.fyber.inneractive.sdk.click.b bVar, g0 g0Var, com.fyber.inneractive.sdk.util.g gVar) {
        b(bVar, g0Var, gVar);
    }

    public final void a(String str, com.fyber.inneractive.sdk.click.q qVar) {
        com.fyber.inneractive.sdk.response.e eVarC;
        JSONArray jSONArrayB;
        InneractiveAdRequest inneractiveAdRequest;
        x xVar = this.b;
        if (xVar != null) {
            eVarC = xVar.c();
            x xVar2 = this.b;
            inneractiveAdRequest = xVar2.a;
            com.fyber.inneractive.sdk.config.global.r rVar = xVar2.c;
            jSONArrayB = rVar != null ? rVar.b() : null;
        } else {
            eVarC = null;
            jSONArrayB = null;
            inneractiveAdRequest = null;
        }
        com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.EXTERNAL_BROWSER_OPENED;
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVarC);
        wVar.c = uVar;
        wVar.a = inneractiveAdRequest;
        wVar.d = jSONArrayB;
        wVar.a(new Object[]{"url", str}).a(new Object[]{"fallback", (qVar == com.fyber.inneractive.sdk.click.q.OPENED_USING_CHROME_NAVIGATE || qVar == com.fyber.inneractive.sdk.click.q.OPENED_IN_EXTERNAL_BROWSER) ? "chrome" : "na"}).a(null);
    }

    public final void a(Context context, float f, float f2) {
        com.fyber.inneractive.sdk.response.e eVarC;
        if (this.c != null) {
            IAlog.a("%sCalling external interface onAdClicked", new Object[]{IAlog.a(this)});
            this.c.onAdClicked(this.a);
        }
        x xVar = this.b;
        if (xVar == null || (eVarC = xVar.c()) == null) {
            return;
        }
        IAConfigManager.O.x.a(eVarC.p, "LAST_CLICKED", "1");
        com.fyber.inneractive.sdk.privacysandbox.b bVarA = com.fyber.inneractive.sdk.privacysandbox.b.a(context);
        if (bVarA == null) {
            bVarA = null;
        }
        String str = eVarC.n;
        Float fValueOf = Float.valueOf(f);
        Float fValueOf2 = Float.valueOf(f2);
        if (!fValueOf.isNaN() && !fValueOf2.isNaN() && f >= 0.0f && f2 >= 0.0f) {
            MotionEvent motionEventObtain = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, f, f2, 0);
            if (TextUtils.isEmpty(str) || bVarA == null) {
                return;
            }
            bVarA.a(str, motionEventObtain);
            return;
        }
        if (TextUtils.isEmpty(str) || bVarA == null) {
            return;
        }
        bVarA.a(str, null);
    }

    public final void a(WebViewRendererProcessHasGoneError webViewRendererProcessHasGoneError) {
        String simpleName = webViewRendererProcessHasGoneError.getClass().getSimpleName();
        String message = webViewRendererProcessHasGoneError.getMessage();
        x xVar = this.b;
        com.fyber.inneractive.sdk.network.z.a(simpleName, message, xVar != null ? xVar.a : null, xVar != null ? xVar.c() : null);
        if (this.c != null) {
            IAlog.a("%sCalling external interface onAdEnteredErrorState: %s", new Object[]{IAlog.a(this), webViewRendererProcessHasGoneError.getMessage()});
            this.c.onAdEnteredErrorState(this.a, webViewRendererProcessHasGoneError);
        }
    }

    public static void a(com.fyber.inneractive.sdk.cache.session.enums.a aVar, com.fyber.inneractive.sdk.cache.session.enums.c cVar) {
        com.fyber.inneractive.sdk.cache.session.e eVar = IAConfigManager.O.x.a;
        if (eVar != null) {
            com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.cache.session.d(eVar, aVar, cVar));
        }
    }
}
