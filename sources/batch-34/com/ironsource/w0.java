package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.InitListener;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class w0 implements v0 {
    private final un a;

    public static final class a implements ro {
        public final /* synthetic */ pi a;
        public final /* synthetic */ InitListener b;

        public a(pi piVar, InitListener initListener) {
            this.a = piVar;
            this.b = initListener;
        }

        public void onFail(jh jhVar) {
            wh.p.g(jhVar, "error");
            IronLog.ADAPTER_API.verbose("initSDKWithNetworkConfigurations error: " + jhVar);
            this.b.onInitFailed(tb.a.a(new IronSourceError(jhVar.a(), jhVar.b())));
        }

        public void onSuccess() {
            IronLog ironLog = IronLog.ADAPTER_API;
            ironLog.verbose("initSDKWithNetworkConfigurations success");
            StringBuilder sb = new StringBuilder();
            sb.append("controllerURL = ");
            u0 u0VarE = this.a.e();
            sb.append(u0VarE != null ? u0VarE.c() : null);
            ironLog.verbose(sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("controllerConfig = ");
            u0 u0VarE2 = this.a.e();
            sb2.append(u0VarE2 != null ? u0VarE2.a() : null);
            ironLog.verbose(sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append("debugMode = ");
            u0 u0VarE3 = this.a.e();
            sb3.append(u0VarE3 != null ? Integer.valueOf(u0VarE3.b()) : null);
            ironLog.verbose(sb3.toString());
            ironLog.verbose("applicationKey = " + this.a.d());
            ironLog.verbose("userId = " + this.a.h());
            this.b.onInitSuccess();
        }
    }

    public w0(un unVar) {
        wh.p.g(unVar, "networkInitApi");
        this.a = unVar;
    }

    public void a(Context context, pi piVar, InitListener initListener) {
        JSONObject jSONObjectA;
        String strC;
        wh.p.g(context, "context");
        wh.p.g(piVar, "initConfig");
        wh.p.g(initListener, "initListener");
        un unVar = this.a;
        u0 u0VarE = piVar.e();
        unVar.a(u0VarE != null ? u0VarE.b() : 0);
        u0 u0VarE2 = piVar.e();
        if (u0VarE2 != null && (strC = u0VarE2.c()) != null) {
            this.a.b(strC);
        }
        u0 u0VarE3 = piVar.e();
        if (u0VarE3 != null && (jSONObjectA = u0VarE3.a()) != null) {
            un unVar2 = this.a;
            String string = jSONObjectA.toString();
            wh.p.f(string, "applicationConfig.toString()");
            unVar2.a(string);
        }
        Map mapA = new sn().a();
        this.a.a(new a(piVar, initListener));
        this.a.a(context, piVar.d(), piVar.h(), mapA);
    }
}
