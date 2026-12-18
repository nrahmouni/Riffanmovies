package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class cc {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static bc b;
    public static boolean c;

    public static void a() {
        wh.p.f("cc", "TAG");
        b("android.intent.action.ACTION_SHUTDOWN");
        b("android.intent.action.REBOOT");
        E3 e3 = E3.a;
        if (e3.H()) {
            b("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        }
        b("android.intent.action.USER_PRESENT");
        if (e3.x()) {
            b("SYSTEM_CONNECTIVITY_CHANGE");
        } else {
            b("android.net.conn.CONNECTIVITY_CHANGE");
        }
        a.clear();
    }

    public static void b() {
        wh.p.f("cc", "TAG");
        a("android.intent.action.ACTION_SHUTDOWN");
        a("android.intent.action.REBOOT");
        E3 e3 = E3.a;
        if (e3.H()) {
            a("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        }
        a("android.intent.action.USER_PRESENT");
        if (e3.x()) {
            a("SYSTEM_CONNECTIVITY_CHANGE");
        } else {
            a("android.net.conn.CONNECTIVITY_CHANGE");
        }
    }

    public static void b(String str) {
        Context contextD = Kb.d();
        if (contextD != null) {
            if (E3.a.x() && wh.p.b("SYSTEM_CONNECTIVITY_CHANGE", str) && b != null) {
                Object systemService = contextD.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null) {
                    bc bcVar = b;
                    wh.p.d(bcVar);
                    connectivityManager.unregisterNetworkCallback(bcVar);
                    b = null;
                    return;
                }
                return;
            }
            ConcurrentHashMap concurrentHashMap = a;
            if (concurrentHashMap.get(str) != null) {
                contextD.unregisterReceiver((BroadcastReceiver) concurrentHashMap.get(str));
                concurrentHashMap.remove(str);
            }
        }
    }

    public static void a(String str) {
        Context contextD = Kb.d();
        if (contextD != null) {
            if (E3.a.x() && wh.p.b("SYSTEM_CONNECTIVITY_CHANGE", str)) {
                Object systemService = contextD.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null) {
                    bc bcVar = new bc();
                    b = bcVar;
                    connectivityManager.registerDefaultNetworkCallback(bcVar);
                    return;
                }
                return;
            }
            ConcurrentHashMap concurrentHashMap = a;
            if (concurrentHashMap.get(str) == null) {
                ac acVar = new ac();
                concurrentHashMap.put(str, acVar);
                y2.a(contextD, acVar, new IntentFilter(str));
            }
        }
    }

    public static final void a(Context context, Intent intent) {
        wh.p.f("cc", "TAG");
        if (intent.getAction() == null) {
            return;
        }
        try {
            wh.p.f("cc", "TAG");
            intent.getAction();
            boolean zIsDeviceIdleMode = false;
            if (wh.p.b("android.net.conn.CONNECTIVITY_CHANGE", intent.getAction())) {
                Object systemService = context.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo == null || activeNetworkInfo.isConnected() != c) {
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            zIsDeviceIdleMode = true;
                        }
                        c = zIsDeviceIdleMode;
                        wh.p.f("cc", "TAG");
                        Kb.f().b(new b2(10, 4, c ? "available" : "lost"));
                        return;
                    }
                    return;
                }
                return;
            }
            if (fi.y.B("android.os.action.DEVICE_IDLE_MODE_CHANGED", intent.getAction(), true)) {
                Object systemService2 = context.getSystemService("power");
                PowerManager powerManager = systemService2 instanceof PowerManager ? (PowerManager) systemService2 : null;
                if (powerManager != null && E3.a.H()) {
                    zIsDeviceIdleMode = powerManager.isDeviceIdleMode();
                }
                if (zIsDeviceIdleMode == c || !E3.a.H()) {
                    return;
                }
                wh.p.f("cc", "TAG");
                Kb.f().b(new b2(11, 4, String.valueOf(zIsDeviceIdleMode)));
                return;
            }
            if (wh.p.b("android.intent.action.USER_PRESENT", intent.getAction())) {
                wh.p.f("cc", "TAG");
                Kb.f().b(new b2(100, 6, null));
                return;
            }
            if (wh.p.b("android.intent.action.ACTION_SHUTDOWN", intent.getAction())) {
                wh.p.f("cc", "TAG");
                Kb.f().b(new b2(1, 6, null));
                Iterator it = a.entrySet().iterator();
                while (it.hasNext()) {
                    b((String) ((Map.Entry) it.next()).getKey());
                }
                a.clear();
                b = null;
                return;
            }
            if (wh.p.b("android.intent.action.REBOOT", intent.getAction())) {
                wh.p.f("cc", "TAG");
                Kb.f().b(new b2(2, 6, null));
                Iterator it2 = a.entrySet().iterator();
                while (it2.hasNext()) {
                    b((String) ((Map.Entry) it2.next()).getKey());
                }
                a.clear();
                b = null;
                return;
            }
            wh.p.f("cc", "TAG");
            Kb.f().b(new b2(99, 4, intent.getAction()));
        } catch (Exception unused) {
        }
    }
}
