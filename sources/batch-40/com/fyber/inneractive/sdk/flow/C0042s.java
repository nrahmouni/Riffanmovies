package com.fyber.inneractive.sdk.flow;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.web.j0;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.flow.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class C0042s extends AbstractC0035k {
    public IAmraidWebViewController m;
    public final C0041q n = new C0041q(this);

    @Override // com.fyber.inneractive.sdk.flow.AbstractC0035k
    public final String d() {
        return "send_failed_display_creatives";
    }

    @Override // com.fyber.inneractive.sdk.flow.AbstractC0035k
    public final InneractiveInfrastructureError c() {
        com.fyber.inneractive.sdk.network.timeouts.content.a aVar = this.j;
        int i = 0;
        if (aVar != null) {
            int i2 = this.i;
            if (((com.fyber.inneractive.sdk.network.timeouts.a) aVar).g) {
                i2 = ((com.fyber.inneractive.sdk.network.timeouts.a) aVar).a - i2;
            }
            i = (i2 == ((com.fyber.inneractive.sdk.network.timeouts.a) aVar).a ? aVar.h : 0) + (((com.fyber.inneractive.sdk.network.timeouts.a) aVar).b * i2) + ((com.fyber.inneractive.sdk.network.timeouts.a) aVar).d;
        }
        return new InneractiveInfrastructureError(InneractiveErrorCode.LOAD_TIMEOUT, EnumC0033i.WEBVIEW_LOAD_TIMEOUT, new Exception("LoadTimeout after " + i + " ms"));
    }

    @Override // com.fyber.inneractive.sdk.flow.AbstractC0035k
    public final void g() {
        com.fyber.inneractive.sdk.web.z zVar;
        String str;
        String str2;
        O o = new O(e(), this.g);
        this.c = o;
        com.fyber.inneractive.sdk.response.e eVar = this.b;
        o.b = (com.fyber.inneractive.sdk.response.f) eVar;
        o.f = this.h;
        com.fyber.inneractive.sdk.measurement.e eVar2 = null;
        UnitDisplayType unitDisplayType = eVar != null ? ((com.fyber.inneractive.sdk.response.e) ((com.fyber.inneractive.sdk.response.f) eVar)).p : null;
        com.fyber.inneractive.sdk.web.C c = com.fyber.inneractive.sdk.web.C.INLINE;
        if (unitDisplayType == null) {
            this.n.a(new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, EnumC0033i.EMPTY_UNIT_DISPLAY_TYPE, new Exception("Unit display type was not found")));
            return;
        }
        int i = r.a[unitDisplayType.ordinal()];
        if (i == 1 || i == 2) {
            zVar = com.fyber.inneractive.sdk.web.z.ENABLED;
            InneractiveAdRequest inneractiveAdRequest = this.a;
            if (inneractiveAdRequest == null || inneractiveAdRequest.getAllowFullscreen()) {
                c = com.fyber.inneractive.sdk.web.C.INTERSTITIAL;
            }
        } else {
            zVar = com.fyber.inneractive.sdk.web.z.ENABLED;
        }
        com.fyber.inneractive.sdk.web.C c2 = c;
        com.fyber.inneractive.sdk.web.z zVar2 = zVar;
        com.fyber.inneractive.sdk.response.e eVar3 = this.b;
        boolean z = (eVar3 == null || (str2 = ((com.fyber.inneractive.sdk.response.f) eVar3).N) == null || str2.contains("iaNotifyLoadFinished")) ? false : true;
        IAConfigManager iAConfigManager = IAConfigManager.O;
        boolean z2 = !unitDisplayType.isFullscreenUnit() || iAConfigManager.u.b.a(true, "use_fraud_detection_fullscreen");
        try {
            com.fyber.inneractive.sdk.web.D d = com.fyber.inneractive.sdk.web.D.AD_CONTROLLED;
            com.fyber.inneractive.sdk.config.global.r rVar = this.g;
            if (rVar != null) {
                Boolean boolC = ((com.fyber.inneractive.sdk.config.global.features.m) rVar.a(com.fyber.inneractive.sdk.config.global.features.m.class)).c("enable");
                boolean zBooleanValue = boolC != null ? boolC.booleanValue() : false;
                IAlog.a("OMSDK AB %s", new Object[]{String.valueOf(zBooleanValue)});
                if (zBooleanValue) {
                    eVar2 = iAConfigManager.K;
                }
            }
            IAmraidWebViewController iAmraidWebViewController = new IAmraidWebViewController(z2, c2, zVar2, d, z, eVar2, this.g);
            this.m = iAmraidWebViewController;
            iAmraidWebViewController.setAdContent(this.c);
            this.m.setAdRequest(this.a);
            IAmraidWebViewController iAmraidWebViewController2 = this.m;
            O o2 = (O) this.c;
            o2.getClass();
            iAmraidWebViewController2.setMuteMraidVideo(iAConfigManager.k || o2.f);
            ((O) this.c).i = this.m;
            com.fyber.inneractive.sdk.response.e eVar4 = this.b;
            if (eVar4 != null) {
                UnitDisplayType unitDisplayType2 = ((com.fyber.inneractive.sdk.response.e) ((com.fyber.inneractive.sdk.response.f) eVar4)).p;
                InneractiveAdRequest inneractiveAdRequest2 = this.a;
                boolean z3 = inneractiveAdRequest2 == null || inneractiveAdRequest2.getAllowFullscreen();
                StringBuilder sb = new StringBuilder();
                if (unitDisplayType2 != null && unitDisplayType2.isFullscreenUnit() && !z3) {
                    sb.append("<script type=\"text/javascript\">  var IaCloseBtnHelper = (function initIaCloseBtnHelper(){    var styleContent = '.celtra-close-button {display:none !important;} .close-button {display:none !important;}';    function getStyle(doc){      var style = doc.createElement('style');      style.type = 'text/css';      if (style.styleSheet){        style.styleSheet.cssText = styleContent;      } else {        style.appendChild(doc.createTextNode(styleContent));      }      return style;    }    function onDomReady(){      var iframes = window.document.getElementsByTagName('iframe'),          i = 0,          len = iframes && iframes.length || 0;      for(; i < len; ++i){        if(!iframes[i].src){          try {            iframes[i].contentDocument.body.appendChild(getStyle(iframes[i].contentDocument));          }catch(e){          }}}}    function registerWindowEvents(){      window.addEventListener('load', function onWindowLoad(){        window.removeEventListener('load', onWindowLoad);        onDomReady();      });    }    return {      init: function init(){        if(window.document.readyState != 'complete'){          registerWindowEvents();        }else{          onDomReady();        }}}})();  IaCloseBtnHelper.init();</script>");
                }
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                if (unitDisplayType2 != null && !unitDisplayType2.isFullscreenUnit()) {
                    if (unitDisplayType2 == UnitDisplayType.BANNER) {
                        sb2.append(" body {display: flex;} #iawrapper { position:unset !important; display: unset !important; } ");
                    } else {
                        sb2.append(" #iawrapper { position:unset !important; display: unset !important; }");
                    }
                }
                String string2 = sb2.toString();
                this.m.setAutoplayMRAIDVideos(unitDisplayType.isFullscreenUnit());
                IAmraidWebViewController iAmraidWebViewController3 = this.m;
                int i2 = com.fyber.inneractive.sdk.config.k.a;
                String property = System.getProperty("ia.testEnvironmentConfiguration.name");
                if (TextUtils.isEmpty(property)) {
                    str = "wv.inner-active.mobi/simpleM2M/";
                } else {
                    str = property + ".inner-active.mobi/simpleM2M/";
                }
                String str3 = str;
                String str4 = "" + ((com.fyber.inneractive.sdk.response.f) this.b).N;
                ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController3).f = this.n;
                try {
                    iAmraidWebViewController3.h();
                    com.fyber.inneractive.sdk.web.e eVar5 = new com.fyber.inneractive.sdk.web.e(iAmraidWebViewController3, str4, true, string, string2, str3);
                    ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController3).o = eVar5;
                    eVar5.a().post(new com.fyber.inneractive.sdk.util.c(eVar5));
                } catch (Throwable th) {
                    InneractiveInfrastructureError inneractiveInfrastructureError = new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, EnumC0033i.COULD_NOT_CONFIGURE_WEBVIEW, th);
                    com.fyber.inneractive.sdk.web.g gVar = ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController3).f;
                    if (gVar != null) {
                        gVar.a(inneractiveInfrastructureError);
                    }
                    iAmraidWebViewController3.b(true);
                }
            }
        } catch (Throwable th2) {
            a(new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, EnumC0033i.COULD_NOT_CREATE_WEBVIEW_CONTROLLER, th2));
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.AbstractC0035k
    public final void a() {
        IAmraidWebViewController iAmraidWebViewController;
        IAlog.a("%s : IAMraidContentLoader : destroyController", new Object[]{IAlog.a(this)});
        if (this.c != null && (iAmraidWebViewController = this.m) != null) {
            com.fyber.inneractive.sdk.measurement.tracker.f fVar = ((j0) iAmraidWebViewController).I;
            if (fVar != null) {
                fVar.a(false);
            }
            this.m.e();
            this.m = null;
        }
        super.a();
    }

    @Override // com.fyber.inneractive.sdk.flow.AbstractC0035k
    public final void cancel() {
        IAmraidWebViewController iAmraidWebViewController;
        IAlog.a("%s : IAMraidContentLoader : destroyController", new Object[]{IAlog.a(this)});
        if (this.c != null && (iAmraidWebViewController = this.m) != null) {
            com.fyber.inneractive.sdk.measurement.tracker.f fVar = ((j0) iAmraidWebViewController).I;
            if (fVar != null) {
                fVar.a(false);
            }
            this.m.e();
            this.m = null;
        }
        this.k.a();
        IAlog.a("%s: IAAdContentLoaderImpl : cancel load ad content retry task", new Object[]{IAlog.a(this)});
        com.fyber.inneractive.sdk.util.r.b.removeCallbacks(this.l);
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
