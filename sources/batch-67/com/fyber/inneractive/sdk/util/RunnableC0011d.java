package com.fyber.inneractive.sdk.util;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.web.AbstractC0041i;
import com.fyber.inneractive.sdk.web.C0037e;
import com.iab.omid.library.fyber.ScriptInjector;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.util.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class RunnableC0011d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object[] f230a = null;
    public final /* synthetic */ C0037e b;

    public RunnableC0011d(C0037e c0037e) {
        this.b = c0037e;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0077 */
    /* JADX WARN: Code duplicated, block: B:21:0x0082 */
    /* JADX WARN: Code duplicated, block: B:24:0x0090 */
    /* JADX WARN: Code duplicated, block: B:33:0x00bc */
    /* JADX WARN: Code duplicated, block: B:38:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:41:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:43:0x00f9 */
    /* JADX WARN: Code duplicated, block: B:46:0x010a */
    /* JADX WARN: Code duplicated, block: B:49:0x0110 */
    /* JADX WARN: Code duplicated, block: B:54:0x011c */
    /* JADX WARN: Code duplicated, block: B:57:0x0125 */
    /* JADX WARN: Code duplicated, block: B:59:0x0132 */
    /* JADX WARN: Code duplicated, block: B:62:0x013f */
    /* JADX WARN: Code duplicated, block: B:66:0x0154 */
    /* JADX WARN: Code duplicated, block: B:67:0x015b */
    /* JADX WARN: Code duplicated, block: B:68:0x015d */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zA;
        String strB;
        com.fyber.inneractive.sdk.flow.x xVar;
        com.fyber.inneractive.sdk.response.e eVarC;
        boolean z;
        com.fyber.inneractive.sdk.measurement.e eVar;
        String string;
        StringBuilder sb;
        C0037e c0037e = this.b;
        Object[] objArr = this.f230a;
        c0037e.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string2 = c0037e.g;
        if (c0037e.h) {
            AbstractC0041i abstractC0041i = c0037e.l;
            String str = c0037e.i;
            String str2 = c0037e.j;
            com.fyber.inneractive.sdk.web.j0 j0Var = (com.fyber.inneractive.sdk.web.j0) abstractC0041i;
            j0Var.getClass();
            StringBuilder sb2 = new StringBuilder("<html><title>DigitalTurbine Ad</title><head><link rel=\"icon\" href=\"data:,\">");
            if (TextUtils.isEmpty(string2)) {
                IAlog.a("loadHtml called with an empty HTML!", new Object[0]);
            } else if (j0Var.F) {
                String strB2 = AbstractC0022o.b("ia_js_load_monitor.txt");
                if (!TextUtils.isEmpty(strB2)) {
                    sb2.append(strB2);
                    sb2.append("<script> window.iaPreCachedAd = true; </script>");
                    IAConfigManager iAConfigManager = IAConfigManager.O;
                    zA = iAConfigManager.u.b.a(false, "use_js_inline");
                    if (zA || iAConfigManager.H.b == null) {
                        sb2.append("<script src=\"https://cdn2.inner-active.mobi/client/ia-js-tags/dt-mraid-video-controller.js\"></script>");
                    } else {
                        sb2.append("<script type=\"text/javascript\">");
                        sb2.append(iAConfigManager.H.b);
                        sb2.append("</script>");
                    }
                    if (!TextUtils.isEmpty(str)) {
                        sb2.append(str);
                    }
                    sb2.append("<script>var prevWindowOnError = window.onerror; window.onerror = function(err) {if (typeof prevWindowOnError === 'function') {prevWindowOnError.apply();} console.log('WINDOW.ONERROR Javascript Error: ' + err);};</script></head><style>body{text-align:center !important;margin:0;padding:0;}");
                    if (!TextUtils.isEmpty(str2)) {
                        sb2.append(str2);
                    }
                    sb2.append("</style><body id=\"iaBody\">");
                    if (j0Var.B && j0Var.m()) {
                        if (zA || iAConfigManager.H.c == null) {
                            sb2.append("<link rel=\"stylesheet\" href=\"https://cdn2.inner-active.mobi/IA-JSTag/Production/centering_v1.css\">");
                        } else {
                            sb2.append("<style type=\"text/css\">");
                            sb2.append(iAConfigManager.H.c);
                            sb2.append("</style>");
                        }
                        if (zA || iAConfigManager.H.d == null) {
                            sb2.append("<script src=\"https://cdn2.inner-active.mobi/IA-JSTag/Production/centering_v1.js\"></script>");
                        } else {
                            sb2.append("<script type=\"text/javascript\">");
                            sb2.append(iAConfigManager.H.d);
                            sb2.append("</script>");
                        }
                    }
                    strB = AbstractC0022o.b("ia_mraid_bridge.txt");
                    if (!TextUtils.isEmpty(strB)) {
                        sb2.append("<div id='iaScriptBr' style='display:none;'>");
                        sb2.append(strB);
                        sb2.append("</div>");
                        if (IAlog.a >= 2) {
                            sb2.append("<script type=\"text/javascript\">window.mraidbridge.loggingEnabled = true;</script>");
                        }
                    }
                    sb2.append(string2);
                    sb2.append("</body></html>");
                    if (j0Var.H != null) {
                        xVar = j0Var.s;
                        if (xVar == null) {
                            eVarC = xVar.c();
                            if (eVarC == null && eVarC.J) {
                                z = true;
                            } else {
                                z = false;
                            }
                            eVar = j0Var.H;
                            string = sb2.toString();
                            if (z) {
                                sb = new StringBuilder();
                                if (!TextUtils.isEmpty(eVar.c)) {
                                    sb.append(eVar.c);
                                }
                                if (!TextUtils.isEmpty(eVar.d)) {
                                    sb.append(eVar.d);
                                }
                                string = ScriptInjector.injectScriptContentIntoHtml(sb.toString(), string);
                            }
                            if (TextUtils.isEmpty(eVar.b)) {
                                string2 = string;
                            } else {
                                string2 = ScriptInjector.injectScriptContentIntoHtml(eVar.b, string);
                            }
                        }
                    } else {
                        string2 = sb2.toString();
                    }
                }
            } else {
                sb2.append("<script> window.iaPreCachedAd = true; </script>");
                IAConfigManager iAConfigManager2 = IAConfigManager.O;
                zA = iAConfigManager2.u.b.a(false, "use_js_inline");
                if (zA) {
                    sb2.append("<script src=\"https://cdn2.inner-active.mobi/client/ia-js-tags/dt-mraid-video-controller.js\"></script>");
                } else {
                    sb2.append("<script src=\"https://cdn2.inner-active.mobi/client/ia-js-tags/dt-mraid-video-controller.js\"></script>");
                }
                if (!TextUtils.isEmpty(str)) {
                    sb2.append(str);
                }
                sb2.append("<script>var prevWindowOnError = window.onerror; window.onerror = function(err) {if (typeof prevWindowOnError === 'function') {prevWindowOnError.apply();} console.log('WINDOW.ONERROR Javascript Error: ' + err);};</script></head><style>body{text-align:center !important;margin:0;padding:0;}");
                if (!TextUtils.isEmpty(str2)) {
                    sb2.append(str2);
                }
                sb2.append("</style><body id=\"iaBody\">");
                if (j0Var.B) {
                    if (zA) {
                        sb2.append("<link rel=\"stylesheet\" href=\"https://cdn2.inner-active.mobi/IA-JSTag/Production/centering_v1.css\">");
                    } else {
                        sb2.append("<link rel=\"stylesheet\" href=\"https://cdn2.inner-active.mobi/IA-JSTag/Production/centering_v1.css\">");
                    }
                    if (zA) {
                        sb2.append("<script src=\"https://cdn2.inner-active.mobi/IA-JSTag/Production/centering_v1.js\"></script>");
                    } else {
                        sb2.append("<script src=\"https://cdn2.inner-active.mobi/IA-JSTag/Production/centering_v1.js\"></script>");
                    }
                }
                strB = AbstractC0022o.b("ia_mraid_bridge.txt");
                if (!TextUtils.isEmpty(strB)) {
                    sb2.append("<div id='iaScriptBr' style='display:none;'>");
                    sb2.append(strB);
                    sb2.append("</div>");
                    if (IAlog.a >= 2) {
                        sb2.append("<script type=\"text/javascript\">window.mraidbridge.loggingEnabled = true;</script>");
                    }
                }
                sb2.append(string2);
                sb2.append("</body></html>");
                if (j0Var.H != null) {
                    xVar = j0Var.s;
                    if (xVar == null) {
                        eVarC = xVar.c();
                        if (eVarC == null) {
                            z = false;
                        } else {
                            z = false;
                        }
                        eVar = j0Var.H;
                        string = sb2.toString();
                        if (z) {
                            sb = new StringBuilder();
                            if (!TextUtils.isEmpty(eVar.c)) {
                                sb.append(eVar.c);
                            }
                            if (!TextUtils.isEmpty(eVar.d)) {
                                sb.append(eVar.d);
                            }
                            string = ScriptInjector.injectScriptContentIntoHtml(sb.toString(), string);
                        }
                        if (TextUtils.isEmpty(eVar.b)) {
                            string2 = ScriptInjector.injectScriptContentIntoHtml(eVar.b, string);
                        } else {
                            string2 = string;
                        }
                    }
                } else {
                    string2 = sb2.toString();
                }
            }
            string2 = null;
        }
        AbstractC0041i abstractC0041i2 = c0037e.l;
        abstractC0041i2.getClass();
        IAlog.a("%sbuild html string took %d msec", new Object[]{IAlog.a(abstractC0041i2), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)});
        C0037e c0037e2 = this.b;
        if (c0037e2.f) {
            return;
        }
        c0037e2.c = new RunnableC0012e(c0037e2, string2);
        c0037e2.a().post(this.b.c);
    }
}
