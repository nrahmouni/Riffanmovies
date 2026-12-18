package com.inmobi.media;

import android.util.Log;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;
import com.ironsource.qs;
import java.lang.reflect.Method;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class Xc {
    public static final ScheduledExecutorService a = Executors.newSingleThreadScheduledExecutor();

    public static final String a(Thread thread, Throwable th) {
        wh.p.g(th, qs.o);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(qs.g2, th.getClass().getSimpleName());
            jSONObject.put("message", th.getMessage());
            jSONObject.put("stack", Log.getStackTraceString(th));
            if (thread != null) {
                jSONObject.put("thread", thread.getName());
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            StackTraceElement[] stackTrace = th.getStackTrace();
            wh.p.f(stackTrace, "getStackTrace(...)");
            boolean zB = b(stackTrace);
            w5.a(jSONObject, zB, jCurrentTimeMillis);
            CrashConfig crashConfig = y9.a;
            y9.a(jSONObject, th instanceof OutOfMemoryError, zB, jCurrentTimeMillis);
            String string = jSONObject.toString();
            wh.p.f(string, "toString(...)");
            return string;
        } catch (JSONException e) {
            e.toString();
            return "";
        }
    }

    public static final boolean b(StackTraceElement[] stackTraceElementArr) {
        wh.p.g(stackTraceElementArr, "<this>");
        Regex regex = new Regex("com\\.inmobi\\.(media|ads|commons|unification|sdk|unifiedId|adquality|compliance)");
        int length = stackTraceElementArr.length;
        for (int i = 0; i < length && !a(stackTraceElementArr[i], InMobiInterstitial.a.class.getSuperclass()) && !a(stackTraceElementArr[i], InMobiInterstitial.a.class) && !a(stackTraceElementArr[i], InMobiNative.NativeCallbacks.class) && !a(stackTraceElementArr[i], InMobiBanner.a.class) && !a(stackTraceElementArr[i], InMobiBanner.a.class.getSuperclass()) && (!wh.p.b(stackTraceElementArr[i].getClassName(), InMobiSdk.class.getName()) || !wh.p.b(stackTraceElementArr[i].getMethodName(), InMobiSdk.class.getDeclaredMethod("a", SdkInitializationListener.class, String.class).getName())); i++) {
            String className = stackTraceElementArr[i].getClassName();
            wh.p.f(className, "getClassName(...)");
            String name = g3.class.getName();
            wh.p.f(name, "getName(...)");
            if (fi.b0.U(className, name, false, 2, null)) {
                break;
            }
            String className2 = stackTraceElementArr[i].getClassName();
            wh.p.f(className2, "getClassName(...)");
            if (regex.containsMatchIn(className2)) {
                return true;
            }
        }
        return false;
    }

    public static final String a(StackTraceElement[] stackTraceElementArr) {
        wh.p.g(stackTraceElementArr, "<this>");
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb.append(stackTraceElement.toString());
            wh.p.f(sb, "append(value)");
            sb.append('\n');
            wh.p.f(sb, "append('\\n')");
        }
        String string = sb.toString();
        wh.p.f(string, "toString(...)");
        return string;
    }

    public static final boolean a(x5 x5Var) {
        wh.p.g(x5Var, "<this>");
        if (x5Var instanceof h3) {
            StackTraceElement[] stackTraceElementArr = ((h3) x5Var).g;
            if (stackTraceElementArr == null) {
                wh.p.y("stackTrace");
                stackTraceElementArr = null;
            }
            return b(stackTraceElementArr);
        }
        if (x5Var instanceof b1) {
            b1 b1Var = (b1) x5Var;
            if (b1Var.g == 6) {
                return new Regex("com\\.inmobi\\.(media|ads|commons|unification|sdk|unifiedId|adquality|compliance)").containsMatchIn(b1Var.h);
            }
        } else if (x5Var instanceof zd) {
            return b(((zd) x5Var).g);
        }
        return false;
    }

    public static final boolean a(StackTraceElement stackTraceElement, Class cls) {
        wh.p.g(stackTraceElement, "<this>");
        if (cls != null && wh.p.b(stackTraceElement.getClassName(), cls.getName())) {
            Method[] declaredMethods = PublisherCallbacks.class.getDeclaredMethods();
            wh.p.f(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (wh.p.b(stackTraceElement.getMethodName(), method.getName())) {
                    return true;
                }
            }
        }
        return false;
    }
}
