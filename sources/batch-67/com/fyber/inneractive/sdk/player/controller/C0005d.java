package com.fyber.inneractive.sdk.player.controller;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.K;
import com.fyber.inneractive.sdk.util.RunnableC0010c;
import com.fyber.inneractive.sdk.util.h0;
import com.fyber.inneractive.sdk.web.C0034b;
import com.fyber.inneractive.sdk.web.C0037e;
import com.fyber.inneractive.sdk.web.C0045m;
import com.fyber.inneractive.sdk.web.EnumC0057z;
import com.fyber.inneractive.sdk.web.InterfaceC0039g;
import com.fyber.inneractive.sdk.web.j0;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.player.controller.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class C0005d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j0 f134a;
    public final com.fyber.inneractive.sdk.web.C b;
    public final UnitDisplayType c;
    public final EnumC0057z d;
    public final boolean e;

    public C0005d(Context context, com.fyber.inneractive.sdk.flow.vast.a aVar, com.fyber.inneractive.sdk.model.vast.i iVar, com.fyber.inneractive.sdk.flow.endcard.q qVar) {
        this.b = com.fyber.inneractive.sdk.web.C.INLINE;
        EnumC0057z enumC0057z = EnumC0057z.ENABLED;
        this.d = enumC0057z;
        UnitDisplayType unitDisplayType = aVar.a;
        boolean z = aVar.b;
        this.c = unitDisplayType;
        this.e = z;
        int i = AbstractC0004c.f133a[unitDisplayType.ordinal()];
        if (i == 1 || i == 2) {
            this.d = enumC0057z;
            if (z) {
                this.b = com.fyber.inneractive.sdk.web.C.INTERSTITIAL;
            }
        } else {
            this.d = enumC0057z;
        }
        try {
            UnitDisplayType unitDisplayType2 = aVar.a;
            boolean z2 = !(unitDisplayType2 == null || unitDisplayType2.isFullscreenUnit()) || IAConfigManager.O.u.b.a(true, "use_fraud_detection_fullscreen");
            j0 c0034b = iVar == com.fyber.inneractive.sdk.model.vast.i.FMP_End_Card ? new C0034b(qVar, z2) : new IAmraidWebViewController(z2, this.b, this.d, com.fyber.inneractive.sdk.web.D.AD_CONTROLLED, true, null, null);
            this.f134a = c0034b;
            C0045m c0045m = c0034b.b;
            if (c0045m != null) {
                int i2 = AbstractC0004c.b[iVar.ordinal()];
                if (i2 == 1) {
                    c0045m.setId(R.id.ia_inneractive_vast_endcard_static);
                } else if (i2 == 2 || i2 == 3) {
                    c0045m.setId(R.id.ia_inneractive_vast_endcard_html);
                } else if (i2 == 4) {
                    c0045m.setId(R.id.ia_inneractive_vast_endcard_iframe);
                }
            }
            j0 j0Var = this.f134a;
            C0045m c0045m2 = j0Var.b;
            if (c0045m2 != null) {
                K.f219a.a(context, c0045m2, j0Var);
            }
            j0 j0Var2 = this.f134a;
            j0Var2.b.setTapListener(j0Var2);
            h0 h0VarA = com.fyber.inneractive.sdk.renderers.k.a(aVar.c, aVar.d, aVar.e);
            this.f134a.setAdDefaultSize(h0VarA.a, h0VarA.b);
        } catch (Throwable unused) {
            this.f134a = null;
        }
    }

    public final void a(String str, InterfaceC0039g interfaceC0039g, boolean z) {
        String str2;
        if (this.f134a == null || TextUtils.isEmpty(str)) {
            interfaceC0039g.a(new InneractiveInfrastructureError(InneractiveErrorCode.UNSPECIFIED, com.fyber.inneractive.sdk.flow.i.NO_WEBVIEW_CONTROLLER_AVAILABLE));
            return;
        }
        j0 j0Var = this.f134a;
        UnitDisplayType unitDisplayType = this.c;
        j0Var.setAutoplayMRAIDVideos(unitDisplayType != null && unitDisplayType.isFullscreenUnit());
        this.f134a.setCenteringTagsRequired(false);
        j0 j0Var2 = this.f134a;
        int i = com.fyber.inneractive.sdk.config.k.a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.name");
        if (TextUtils.isEmpty(property)) {
            str2 = "wv.inner-active.mobi/simpleM2M/";
        } else {
            str2 = property + ".inner-active.mobi/simpleM2M/";
        }
        String str3 = str2;
        UnitDisplayType unitDisplayType2 = this.c;
        boolean z2 = this.e;
        StringBuilder sb = new StringBuilder();
        if (unitDisplayType2 != null && unitDisplayType2.isFullscreenUnit() && !z2) {
            sb.append("<script type=\"text/javascript\">  var IaCloseBtnHelper = (function initIaCloseBtnHelper(){    var styleContent = '.celtra-close-button {display:none !important;} .close-button {display:none !important;}';    function getStyle(doc){      var style = doc.createElement('style');      style.type = 'text/css';      if (style.styleSheet){        style.styleSheet.cssText = styleContent;      } else {        style.appendChild(doc.createTextNode(styleContent));      }      return style;    }    function onDomReady(){      var iframes = window.document.getElementsByTagName('iframe'),          i = 0,          len = iframes && iframes.length || 0;      for(; i < len; ++i){        if(!iframes[i].src){          try {            iframes[i].contentDocument.body.appendChild(getStyle(iframes[i].contentDocument));          }catch(e){          }}}}    function registerWindowEvents(){      window.addEventListener('load', function onWindowLoad(){        window.removeEventListener('load', onWindowLoad);        onDomReady();      });    }    return {      init: function init(){        if(window.document.readyState != 'complete'){          registerWindowEvents();        }else{          onDomReady();        }}}})();  IaCloseBtnHelper.init();</script>");
        }
        String string = sb.toString();
        UnitDisplayType unitDisplayType3 = this.c;
        StringBuilder sb2 = new StringBuilder();
        if (unitDisplayType3 != null && !unitDisplayType3.isFullscreenUnit()) {
            if (unitDisplayType3 == UnitDisplayType.BANNER) {
                sb2.append(" body {display: flex;} #iawrapper { position:unset !important; display: unset !important; } ");
            } else {
                sb2.append(" #iawrapper { position:unset !important; display: unset !important; }");
            }
        }
        String string2 = sb2.toString();
        j0Var2.f = interfaceC0039g;
        try {
            j0Var2.h();
            C0037e c0037e = new C0037e(j0Var2, str, z, string, string2, str3);
            j0Var2.o = c0037e;
            c0037e.a().post(new RunnableC0010c(c0037e));
        } catch (Throwable th) {
            InneractiveInfrastructureError inneractiveInfrastructureError = new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.i.COULD_NOT_CONFIGURE_WEBVIEW, th);
            InterfaceC0039g interfaceC0039g2 = j0Var2.f;
            if (interfaceC0039g2 != null) {
                interfaceC0039g2.a(inneractiveInfrastructureError);
            }
            j0Var2.b(true);
        }
    }

    public final void a() {
        C0045m c0045m;
        j0 j0Var = this.f134a;
        if (j0Var == null || (c0045m = j0Var.b) == null) {
            return;
        }
        WebSettings settings = c0045m.getSettings();
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
    }
}
