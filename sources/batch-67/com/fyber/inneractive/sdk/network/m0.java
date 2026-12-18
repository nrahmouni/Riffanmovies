package com.fyber.inneractive.sdk.network;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.util.AbstractC0026t;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f127a;

    public m0(n0 n0Var) {
        this.f127a = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        n0 n0Var = this.f127a;
        U u = (U) AbstractC0026t.a(n0Var.b);
        Thread thread = (Thread) AbstractC0026t.a(this.f127a.f128a);
        if (u == null || u.f == i0.DONE || u.f == i0.RESOLVED) {
            return;
        }
        boolean zT = u.t();
        IAlog.a("%s : NetworkWatchdogHolder : should report: %s", new Object[]{IAlog.a(n0.class), Boolean.valueOf(zT)});
        if (zT) {
            if (thread != null) {
                StackTraceElement[] stackTrace = thread.getStackTrace();
                Exception exc = new Exception();
                exc.setStackTrace(stackTrace);
                StringWriter stringWriter = new StringWriter();
                exc.printStackTrace(new PrintWriter(stringWriter));
                string = stringWriter.getBuffer().toString();
            } else {
                string = "";
            }
            String strP = u.p();
            InneractiveAdRequest inneractiveAdRequest = u instanceof Q ? ((Q) u).p : null;
            com.fyber.inneractive.sdk.response.e eVar = u instanceof f0 ? ((f0) u).s : null;
            u uVar = u.NETWORK_REQUEST_PASSED_ALLOWED_TIME;
            JSONArray jSONArrayB = u.i() != null ? u.i().b() : null;
            w wVar = new w(eVar);
            wVar.c = uVar;
            wVar.a = inneractiveAdRequest;
            wVar.d = jSONArrayB;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(ImagesContract.URL, strP);
            } catch (Exception unused) {
                IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{ImagesContract.URL, strP});
            }
            try {
                jSONObject.put("stack_trace", string);
            } catch (Exception unused2) {
                IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"stack_trace", string});
            }
            Integer numValueOf = Integer.valueOf(n0Var.c);
            try {
                jSONObject.put("total_time", numValueOf);
            } catch (Exception unused3) {
                IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"total_time", numValueOf});
            }
            wVar.f.put(jSONObject);
            wVar.a(null);
        }
        IAlog.a("%s : NetworkWatchdogHolder should cancel by timeout: %d", new Object[]{IAlog.a(n0Var), Integer.valueOf(n0Var.c)});
        u.c();
    }
}
