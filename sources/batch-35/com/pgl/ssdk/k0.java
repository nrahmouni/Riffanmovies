package com.pgl.ssdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class k0 {
    private static volatile k0 a;
    private Context b;
    private List<Integer> c = new ArrayList();

    public static k0 a(Context context) {
        if (a == null) {
            synchronized (k0.class) {
                if (a == null) {
                    a = new k0(context);
                }
            }
        }
        return a;
    }

    public synchronized String d() {
        if (this.c.size() <= 0) {
            return "-1";
        }
        List<Integer> list = this.c;
        return String.valueOf(list.get(list.size() - 1).intValue() % UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
    }

    public synchronized String e() {
        return new JSONArray((Collection) this.c).toString();
    }

    @SuppressLint({"DefaultLocale"})
    public int f() {
        int iB;
        Throwable th;
        try {
            synchronized (this) {
                try {
                    iB = b();
                    try {
                        return (iB * UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS) + c();
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Exception unused) {
                            return (iB * UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS) + 0;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    iB = 0;
                }
            }
        } catch (Exception unused2) {
            iB = 0;
        }
    }

    public int b() {
        Intent intentRegisterReceiver = this.b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return 0;
        }
        return intentRegisterReceiver.getIntExtra("plugged", 0);
    }

    public int c() {
        Intent intentRegisterReceiver = this.b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return 0;
        }
        return Math.round(((intentRegisterReceiver.getIntExtra("level", 0) / intentRegisterReceiver.getIntExtra("scale", 0)) * 100.0f) * 10.0f) / 10;
    }

    private k0(Context context) {
        this.b = null;
        this.b = context;
    }

    public void a() {
        int iF = f();
        if (iF == -1) {
            return;
        }
        this.c.add(Integer.valueOf(iF));
        try {
            int size = this.c.size();
            if (size > 20) {
                ArrayList arrayList = new ArrayList(this.c.subList(size - 10, size));
                this.c.clear();
                this.c = arrayList;
            }
        } catch (Throwable unused) {
        }
    }
}
