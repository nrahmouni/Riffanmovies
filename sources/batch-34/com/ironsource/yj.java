package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ironsourceads.InitListener;
import com.unity3d.ironsourceads.InitRequest;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class yj {
    public static final yj a = new yj();
    private static final xi b = new xi();

    public static final class a implements InitListener {
        public void onInitFailed(IronSourceError ironSourceError) {
            wh.p.g(ironSourceError, "error");
        }

        public void onInitSuccess() {
        }
    }

    public static final class b implements ur {
        public final /* synthetic */ Context a;
        public final /* synthetic */ fb b;
        public final /* synthetic */ InitListener c;

        public b(Context context, fb fbVar, InitListener initListener) {
            this.a = context;
            this.b = fbVar;
            this.c = initListener;
        }

        public void a(or orVar) {
            wh.p.g(orVar, "sdkConfig");
            yj.a.a(this.a, orVar.d(), this.b, this.c);
        }

        public void a(qr qrVar) {
            wh.p.g(qrVar, "error");
            yj.a.a(this.c, this.b, qrVar);
        }
    }

    private yj() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Context context, qs qsVar, fb fbVar, InitListener initListener) {
        String strR = com.ironsource.mediationsdk.p.j().r();
        pi piVarF = qsVar.f();
        wh.p.f(piVarF, "serverResponse.initialConfiguration");
        NetworkSettings networkSettingsB = qsVar.k().b(IronSourceConstants.IRONSOURCE_CONFIG_NAME);
        wh.p.f(networkSettingsB, "serverResponse.providerS…s.IRONSOURCE_CONFIG_NAME)");
        JSONObject interstitialSettings = networkSettingsB.getInterstitialSettings();
        wh.p.f(interstitialSettings, "networkSettings.interstitialSettings");
        piVarF.a(new u0.a(interstitialSettings));
        piVarF.a(ConfigFile.getConfigFile().getPluginType());
        piVarF.b(strR);
        new w0(new vn()).a(context, piVarF, new a());
        a(qsVar, fbVar, initListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(qr qrVar, InitListener initListener) {
        wh.p.g(qrVar, "$error");
        IronLog.CALLBACK.info("InitListener.onInitFailed() error " + qrVar);
        if (initListener != null) {
            initListener.onInitFailed(b.a(qrVar));
        }
    }

    private final void a(qs qsVar, fb fbVar, InitListener initListener) {
        h4 h4VarD;
        y3 y3VarB = qsVar.c().b();
        new rm().a((y3VarB == null || (h4VarD = y3VarB.d()) == null) ? null : h4VarD.b(), true);
        String strR = com.ironsource.mediationsdk.p.j().r();
        on onVarA = on.e.a();
        onVarA.a(qsVar.k());
        onVarA.a(qsVar.c());
        wh.p.f(strR, "sessionId");
        onVarA.a(strR);
        onVarA.g();
        long jA = fb.a(fbVar);
        xi xiVar = b;
        qs.a aVarH = qsVar.h();
        wh.p.f(aVarH, "serverResponse.origin");
        xiVar.a(jA, aVarH);
        xiVar.b(new n20(initListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(InitListener initListener) {
        IronLog.CALLBACK.info("InitListener.onInitSuccess()");
        if (initListener != null) {
            initListener.onInitSuccess();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(InitListener initListener, fb fbVar, qr qrVar) {
        long jA = fb.a(fbVar);
        xi xiVar = b;
        xiVar.a(qrVar, jA);
        xiVar.b(new p20(qrVar, initListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(InitRequest initRequest, Context context, InitListener initListener) {
        wh.p.g(initRequest, "$initRequest");
        wh.p.g(context, "$context");
        wh.p.g(initListener, "$initializationListener");
        fb fbVar = new fb();
        ds.a.c(context, new wr(initRequest.getAppKey(), null, jh.n.Z(b.a(initRequest.getLegacyAdFormats())), 2, null), new b(context, fbVar, initListener));
    }

    public final void a(Context context, InitRequest initRequest, InitListener initListener) {
        wh.p.g(context, "context");
        wh.p.g(initRequest, "initRequest");
        wh.p.g(initListener, "initializationListener");
        IronLog.API.info("IronSourceAds.init() appkey: " + initRequest.getAppKey() + ", legacyAdFormats: " + initRequest.getLegacyAdFormats() + ", context: " + context.getClass().getSimpleName());
        b.a(new o20(initRequest, context, initListener));
    }

    public final void a(String str, String str2) {
        wh.p.g(str, a9.h.W);
        wh.p.g(str2, a9.h.X);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        com.ironsource.mediationsdk.p.j().a(str, arrayList);
    }
}
