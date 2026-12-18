package com.fyber.inneractive.sdk.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.mraid.E;
import com.fyber.inneractive.sdk.mraid.k;
import com.fyber.inneractive.sdk.mraid.l;
import com.fyber.inneractive.sdk.mraid.n;
import com.fyber.inneractive.sdk.mraid.o;
import com.fyber.inneractive.sdk.mraid.p;
import com.fyber.inneractive.sdk.mraid.q;
import com.fyber.inneractive.sdk.mraid.s;
import com.fyber.inneractive.sdk.mraid.t;
import com.fyber.inneractive.sdk.mraid.u;
import com.fyber.inneractive.sdk.mraid.v;
import com.fyber.inneractive.sdk.mraid.w;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.web.B;
import com.fyber.inneractive.sdk.web.C;
import com.fyber.inneractive.sdk.web.D;
import com.fyber.inneractive.sdk.web.F;
import com.fyber.inneractive.sdk.web.G;
import com.fyber.inneractive.sdk.web.I;
import com.fyber.inneractive.sdk.web.j0;
import com.fyber.inneractive.sdk.web.k0;
import com.fyber.inneractive.sdk.web.m;
import com.fyber.inneractive.sdk.web.z;
import java.net.URI;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class IAmraidWebViewController extends I {
    public final f p0;

    public static class MraidVideoFailedToDisplayError extends InneractiveUnitController.AdDisplayError {
        public MraidVideoFailedToDisplayError() {
            super("an MRAID video has not started playing in a timely fashion");
        }
    }

    public IAmraidWebViewController(boolean z, C c, z zVar, D d, boolean z2, com.fyber.inneractive.sdk.measurement.e eVar, r rVar) {
        super(z, c, zVar, d, eVar, rVar);
        this.p0 = new f(this);
        ((j0) this).F = z2;
        ((com.fyber.inneractive.sdk.web.i) this).b.setId(R.id.ia_inneractive_webview_mraid);
    }

    public final boolean a(String str, g0 g0Var) {
        com.fyber.inneractive.sdk.mraid.f gVar;
        m mVar;
        Uri uri = Uri.parse(str);
        String string = uri.toString();
        uri.getScheme();
        if (string.startsWith("iaadfinishedloading")) {
            if (string.endsWith("success")) {
                IAlog.e("received iaadfinishedloading success", new Object[0]);
                if (!((com.fyber.inneractive.sdk.web.i) this).a && ((com.fyber.inneractive.sdk.web.i) this).f != null && (mVar = ((com.fyber.inneractive.sdk.web.i) this).b) != null) {
                    mVar.a();
                    ((com.fyber.inneractive.sdk.web.i) this).a = true;
                    q();
                }
            }
            return true;
        }
        String scheme = Uri.parse(str).getScheme();
        m mVar2 = ((com.fyber.inneractive.sdk.web.i) this).b;
        if (mVar2 != null && mVar2.isShown()) {
            if (!"mraid".equals(scheme)) {
                return false;
            }
            URI uriCreate = URI.create(str);
            String host = uriCreate.getHost();
            try {
                LinkedHashMap linkedHashMapA = I.a(uriCreate);
                switch (com.fyber.inneractive.sdk.mraid.j.a[k.a(host).ordinal()]) {
                    case 1:
                        gVar = new com.fyber.inneractive.sdk.mraid.g(linkedHashMapA, this, g0Var);
                        break;
                    case 2:
                        gVar = new com.fyber.inneractive.sdk.mraid.i(linkedHashMapA, this, g0Var);
                        break;
                    case 3:
                        gVar = new w(linkedHashMapA, this, g0Var);
                        break;
                    case 4:
                        gVar = new q(linkedHashMapA, this, g0Var);
                        break;
                    case 5:
                        gVar = new s(linkedHashMapA, this, g0Var);
                        break;
                    case 6:
                        gVar = new o(linkedHashMapA, this, g0Var);
                        break;
                    case 7:
                        gVar = new u(linkedHashMapA, this, g0Var);
                        break;
                    case 8:
                        gVar = new t(linkedHashMapA, this, g0Var);
                        break;
                    case NATIVE_DATA_ASSET_TYPE_ADDRESS_VALUE:
                        gVar = new com.fyber.inneractive.sdk.mraid.r(linkedHashMapA, this, g0Var);
                        break;
                    case 10:
                        gVar = new v(linkedHashMapA, this, g0Var);
                        break;
                    case NATIVE_DATA_ASSET_TYPE_DISPLAY_URL_VALUE:
                        gVar = new l(linkedHashMapA, this, g0Var);
                        break;
                    case NATIVE_DATA_ASSET_TYPE_CTA_TEXT_VALUE:
                        gVar = new com.fyber.inneractive.sdk.mraid.m(linkedHashMapA, this, g0Var);
                        break;
                    case NATIVE_DATA_ASSET_TYPE_PRIVACY_SHEET_VALUE:
                        gVar = new n(linkedHashMapA, this, g0Var);
                        break;
                    case 14:
                        gVar = new p(linkedHashMapA, this, g0Var);
                        break;
                    case 15:
                        gVar = new com.fyber.inneractive.sdk.mraid.h(linkedHashMapA, this, g0Var);
                        break;
                    default:
                        gVar = null;
                        break;
                }
                if (gVar == null || ((gVar instanceof com.fyber.inneractive.sdk.mraid.i) && ((I) this).Q == C.INTERSTITIAL)) {
                    m mVar3 = ((com.fyber.inneractive.sdk.web.i) this).b;
                    if (mVar3 != null) {
                        mVar3.a("window.mraidbridge.nativeCallComplete('" + host + "');");
                    }
                } else {
                    gVar.a = host;
                    IAlog.e("Processing MRaid command: %s", new Object[]{host});
                    if (gVar instanceof com.fyber.inneractive.sdk.mraid.e) {
                        a(new F(this, (com.fyber.inneractive.sdk.mraid.e) gVar));
                    } else {
                        if (gVar.b()) {
                            i();
                        }
                        gVar.a();
                    }
                    m mVar4 = ((com.fyber.inneractive.sdk.web.i) this).b;
                    if (mVar4 != null) {
                        mVar4.a("window.mraidbridge.nativeCallComplete('" + host + "');");
                    }
                }
            } catch (Exception unused) {
            }
        }
        return true;
    }

    public final void e() {
        b(false);
        Handler handler = com.fyber.inneractive.sdk.util.r.b;
        handler.removeCallbacks(this.p0);
        handler.removeCallbacks(((j0) this).J);
    }

    public final com.fyber.inneractive.sdk.measurement.tracker.f f() {
        return ((j0) this).I;
    }

    public final void n() {
        m mVar;
        if (((j0) this).C && ((j0) this).D && ((j0) this).A && (mVar = ((com.fyber.inneractive.sdk.web.i) this).b) != null) {
            mVar.a("FyberMraidVideoController.play()");
            f fVar = this.p0;
            if (fVar != null) {
                com.fyber.inneractive.sdk.util.r.b.postDelayed(fVar, 5000L);
            }
            if (((j0) this).E) {
                ((com.fyber.inneractive.sdk.web.i) this).b.a("FyberMraidVideoController.mute(true)");
            }
        }
    }

    public void setMuteMraidVideo(boolean z) {
        ((j0) this).E = z;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030 */
    public final void k() {
        boolean z;
        String externalStorageState;
        int size;
        super.k();
        m mVar = ((com.fyber.inneractive.sdk.web.i) this).b;
        boolean z2 = true;
        if (mVar != null && mVar.getContext() != null) {
            try {
                size = com.fyber.inneractive.sdk.util.o.a.getPackageManager().queryIntentActivities(new Intent(((com.fyber.inneractive.sdk.web.i) this).b.getContext(), (Class<?>) InneractiveRichMediaVideoPlayerActivityCore.class), 0).size();
            } catch (Throwable unused) {
                size = 0;
            }
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        E e = new E();
        e.b = com.fyber.inneractive.sdk.util.k.o();
        e.a = com.fyber.inneractive.sdk.util.k.o();
        e.c = true;
        e.e = z;
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (Throwable unused2) {
            externalStorageState = "";
        }
        if (!"mounted".equals(externalStorageState) || com.fyber.inneractive.sdk.util.o.a.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            z2 = false;
        }
        e.d = z2;
        a(e);
    }

    public final boolean a(WebView webView, String str) {
        r rVar;
        IAlog.a("IAmraidWebViewController: handleUrl = %s", new Object[]{str});
        if (((com.fyber.inneractive.sdk.web.i) this).b == null) {
            IAlog.a("handleUrl: web view already destroyed. Cannot handle url", new Object[0]);
            return false;
        }
        String lowerCase = str != null ? str.toLowerCase(Locale.US) : null;
        if (lowerCase != null) {
            Locale locale = Locale.US;
            if (lowerCase.startsWith("FyMraidVideo".toLowerCase(locale))) {
                if (lowerCase.endsWith("fyMraidVideoAd".toLowerCase(locale))) {
                    IAlog.e("Dispatching MRAID Video detection event", new Object[0]);
                    com.fyber.inneractive.sdk.response.e eVarC = ((com.fyber.inneractive.sdk.web.i) this).t;
                    if (eVarC == null) {
                        x xVar = ((com.fyber.inneractive.sdk.web.i) this).s;
                        eVarC = xVar == null ? null : xVar.c();
                    }
                    com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.MRAID_VIDEO_DETECTED;
                    InneractiveAdRequest inneractiveAdRequest = ((com.fyber.inneractive.sdk.web.i) this).r;
                    x xVar2 = ((com.fyber.inneractive.sdk.web.i) this).s;
                    JSONArray jSONArrayB = (xVar2 == null || (rVar = xVar2.c) == null) ? null : rVar.b();
                    com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVarC);
                    wVar.c = uVar;
                    wVar.a = inneractiveAdRequest;
                    wVar.d = jSONArrayB;
                    wVar.a(null);
                    ((j0) this).D = true;
                    n();
                } else if (lowerCase.endsWith("fyMraidVideoAdPlaybackFailure".toLowerCase(locale))) {
                    IAlog.b("MRAID Video has not started in a timely fashion, showing close button", new Object[0]);
                    k0 k0Var = ((com.fyber.inneractive.sdk.web.i) this).g;
                    if (k0Var != null) {
                        ((I) this).X = false;
                        ((B) k0Var).b(false);
                        com.fyber.inneractive.sdk.network.t tVar = com.fyber.inneractive.sdk.network.t.MRAID_VIDEO_HAS_NOT_STARTED_PLAYING_IN_A_TIMELY_FASHION;
                        InneractiveAdRequest inneractiveAdRequest2 = ((com.fyber.inneractive.sdk.web.i) this).r;
                        x xVar3 = ((com.fyber.inneractive.sdk.web.i) this).s;
                        com.fyber.inneractive.sdk.response.e eVarC2 = xVar3 == null ? null : xVar3.c();
                        x xVar4 = ((com.fyber.inneractive.sdk.web.i) this).s;
                        JSONArray jSONArrayB2 = xVar4 == null ? null : xVar4.c.b();
                        com.fyber.inneractive.sdk.network.w wVar2 = new com.fyber.inneractive.sdk.network.w(eVarC2);
                        wVar2.b = tVar;
                        wVar2.a = inneractiveAdRequest2;
                        wVar2.d = jSONArrayB2;
                        wVar2.a(new Object[]{"video_timeout_in_msecs", String.valueOf(5000)}).a(null);
                    }
                    k0 k0Var2 = ((com.fyber.inneractive.sdk.web.i) this).g;
                    if (k0Var2 != null) {
                        ((B) k0Var2).a(new MraidVideoFailedToDisplayError());
                    }
                } else if (str.toLowerCase(locale).endsWith("fyMraidVideoAdCompleted".toLowerCase(locale))) {
                    k0 k0Var3 = ((com.fyber.inneractive.sdk.web.i) this).g;
                    if (k0Var3 instanceof G) {
                        ((com.fyber.inneractive.sdk.renderers.r) ((G) k0Var3)).a.F();
                    }
                }
                return true;
            }
        }
        return super.a(webView, str);
    }

    public final void a(boolean z) {
        m mVar;
        super.a(z);
        if (((j0) this).D && ((j0) this).C && ((j0) this).A && (mVar = ((com.fyber.inneractive.sdk.web.i) this).b) != null) {
            StringBuilder sb = new StringBuilder("FyberMraidVideoController.");
            sb.append(z ? "play" : "pause");
            sb.append("();");
            mVar.a(sb.toString());
        }
        if (((com.fyber.inneractive.sdk.web.i) this).b == null || !z) {
            return;
        }
        Handler handler = com.fyber.inneractive.sdk.util.r.b;
        handler.postDelayed(new g(this), 1L);
        handler.postDelayed(new g(this), 100L);
        handler.postDelayed(new g(this), 250L);
        handler.postDelayed(new g(this), 1000L);
    }
}
