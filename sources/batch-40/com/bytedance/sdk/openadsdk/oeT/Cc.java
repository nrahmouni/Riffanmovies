package com.bytedance.sdk.openadsdk.oeT;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class Cc implements tV {
    public Handler IlO = null;
    private tV MY;

    private Context lEW() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, new Object[0]);
            return (Application) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    public ExecutorService IlO() {
        tV tVVar = this.MY;
        return (tVVar == null || tVVar.IlO() == null) ? Executors.newCachedThreadPool() : this.MY.IlO();
    }

    public Map<String, String> Bc() {
        tV tVVar = this.MY;
        return (tVVar == null || tVVar.Bc() == null) ? new HashMap() : this.MY.Bc();
    }

    public String Cc() {
        tV tVVar = this.MY;
        if (tVVar != null) {
            return tVVar.Cc();
        }
        return null;
    }

    public String EO() {
        tV tVVar = this.MY;
        return (tVVar == null || TextUtils.isEmpty(tVVar.EO())) ? "null" : this.MY.EO();
    }

    public Context MY() {
        tV tVVar = this.MY;
        return (tVVar == null || tVVar.MY() == null) ? lEW() : this.MY.MY();
    }

    public Handler tV() {
        tV tVVar = this.MY;
        if (tVVar != null && tVVar.Bc() != null) {
            return this.MY.tV();
        }
        Handler handler = new Handler(IlO("pag_strategy", -1).getLooper());
        this.IlO = handler;
        return handler;
    }

    public JSONObject vCE() {
        tV tVVar = this.MY;
        if (tVVar != null) {
            return tVVar.vCE();
        }
        return null;
    }

    public Cc(tV tVVar) {
        this.MY = tVVar;
    }

    public JSONObject IlO(JSONObject jSONObject) {
        tV tVVar = this.MY;
        return tVVar != null ? tVVar.IlO(jSONObject) : jSONObject;
    }

    public HandlerThread IlO(String str, int i) {
        HandlerThread handlerThreadIlO;
        tV tVVar = this.MY;
        if (tVVar != null && (handlerThreadIlO = tVVar.IlO(str, i)) != null) {
            return handlerThreadIlO;
        }
        HandlerThread handlerThread = new HandlerThread("pag_strategy", -1);
        handlerThread.start();
        return handlerThread;
    }
}
