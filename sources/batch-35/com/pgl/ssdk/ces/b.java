package com.pgl.ssdk.ces;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.pgl.ssdk.a0;
import com.pgl.ssdk.b0;
import com.pgl.ssdk.c0;
import com.pgl.ssdk.d0;
import com.pgl.ssdk.e0;
import com.pgl.ssdk.e1;
import com.pgl.ssdk.f;
import com.pgl.ssdk.f0;
import com.pgl.ssdk.g0;
import com.pgl.ssdk.h0;
import com.pgl.ssdk.i0;
import com.pgl.ssdk.j0;
import com.pgl.ssdk.k0;
import com.pgl.ssdk.l0;
import com.pgl.ssdk.m0;
import com.pgl.ssdk.n0;
import com.pgl.ssdk.q0;
import com.pgl.ssdk.u;
import com.pgl.ssdk.v;
import com.pgl.ssdk.v0;
import com.pgl.ssdk.w;
import com.pgl.ssdk.w0;
import com.pgl.ssdk.x;
import com.pgl.ssdk.x0;
import com.pgl.ssdk.y;
import com.pgl.ssdk.z;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b {
    private static volatile b a = null;
    private static boolean b = false;
    private static Map<String, Object> c = null;
    private static int d = 1;
    private static v0.a e;
    public Context g;
    private String h;
    private int i;
    private String j;
    private String n;
    public boolean f = false;
    private String k = null;
    private String l = null;
    private boolean m = false;
    private boolean o = false;
    public int p = 2;
    public boolean q = true;

    /* JADX INFO: renamed from: com.pgl.ssdk.ces.b$b, reason: collision with other inner class name */
    public class RunnableC0012b implements Runnable {
        public RunnableC0012b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f.c();
            } catch (Throwable unused) {
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k0.a(b.this.g).a();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b0.b(b.this.g);
        }
    }

    public static b a(Context context, String str, int i, int i2, String str2) {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    if (context == null) {
                        context = b0.a().getApplicationContext();
                    }
                    if (context == null) {
                        d = 4;
                        return null;
                    }
                    a(i);
                    v0.a aVarB = v0.b(context, "nms");
                    if (aVarB != null) {
                        d = aVarB.a;
                        e = aVarB;
                        return null;
                    }
                    b bVar = new b(context, str);
                    a = bVar;
                    bVar.i = i2;
                    a.j = str2;
                    a.b(context);
                    a.d(a(context));
                    z.c(context);
                    d = 0;
                    q0.b(new a());
                }
            }
        }
        return a;
    }

    private void b(Context context) {
        if (context == null || b) {
            return;
        }
        try {
            com.pgl.ssdk.ces.a.meta(101, null, UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            com.pgl.ssdk.ces.a.meta(102, null, this.h);
            com.pgl.ssdk.ces.a.meta(114, null, Integer.valueOf(this.i));
            StringBuilder sb = new StringBuilder();
            sb.append(b0.h(context));
            com.pgl.ssdk.ces.a.meta(105, null, sb.toString());
            com.pgl.ssdk.ces.a.meta(152, null, b0.i(context));
            com.pgl.ssdk.ces.a.meta(153, null, b0.d(context));
            com.pgl.ssdk.ces.a.meta(106, null, b0.f(context));
            com.pgl.ssdk.ces.a.meta(107, null, b0.e(context));
            com.pgl.ssdk.ces.a.meta(108, null, b0.c(context));
            com.pgl.ssdk.ces.a.meta(109, null, b0.d());
            com.pgl.ssdk.ces.a.meta(110, null, b0.c());
            com.pgl.ssdk.ces.a.meta(115, null, this.j);
            b = true;
        } catch (Throwable unused) {
        }
    }

    public static String c() {
        if (h() != null) {
            return h().h;
        }
        return null;
    }

    public static String d() {
        if (h() != null) {
            return h().k;
        }
        return null;
    }

    public void l() {
        this.o = true;
        e1.a(this.g, this.h);
        a("Start", (Map<String, Object>) null);
    }

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            z.b(z.b());
        }
    }

    private void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.n = str;
        com.pgl.ssdk.ces.a.meta(104, null, str);
    }

    public static int g() {
        return d;
    }

    public static b h() {
        return a;
    }

    public static v0.a i() {
        return e;
    }

    public synchronized void c(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.l)) {
            com.pgl.ssdk.ces.a.meta(111, null, str);
            this.l = str;
            e1.b();
        }
    }

    public long e() {
        return z.a(this.g);
    }

    private b(Context context, String str) {
        this.g = context;
        this.h = str;
    }

    public static String f() {
        b bVarH = h();
        if (bVarH != null && bVarH.m && !TextUtils.isEmpty(bVarH.l)) {
            return bVarH.l;
        }
        return null;
    }

    public String j() {
        return z.c();
    }

    public String k() {
        return e1.a();
    }

    public synchronized void b(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.k)) {
            this.k = str;
            com.pgl.ssdk.ces.a.meta(103, null, str);
            e1.b();
        }
    }

    public void b() {
        q0.b(new d());
    }

    private static String a(Context context) {
        String strA = w0.a(context, "iid");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String string = UUID.randomUUID().toString();
        w0.b(context, "iid", string);
        return string;
    }

    public static void a(int i) {
        m0.a(i);
    }

    public void a(String str, String str2, String str3, String str4) {
        b(str2);
        c(str4);
        try {
            l();
        } catch (Throwable unused) {
        }
    }

    public Map<String, String> a(String str, byte[] bArr) {
        HashMap map = new HashMap();
        Object[] objArr = new Object[2];
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        if (bArr == null) {
            bArr = new byte[0];
        }
        objArr[1] = bArr;
        String str2 = (String) com.pgl.ssdk.ces.a.meta(224, this.g, objArr);
        if (!TextUtils.isEmpty(str2)) {
            map.put("X-Armors", str2);
        }
        return map;
    }

    public void a(String str, Map<String, Object> map) {
        try {
            long j = "Start".equals(str) ? 10000L : 0L;
            Handler handlerB = q0.b();
            if (handlerB != null) {
                handlerB.postDelayed(new n0(this.g, 222, new Object[]{str, map}), j);
                if (this.q && "Start".equals(str)) {
                    handlerB.postDelayed(new RunnableC0012b(), j * 2);
                }
            }
            a();
            z.a();
        } catch (Throwable unused) {
        }
    }

    public Object a(int i, Object obj) {
        Object objB;
        if (i == 123) {
            objB = f0.a(this.g);
        } else if (i == 121) {
            objB = d0.a();
        } else if (i == 122) {
            objB = d0.b();
        } else if (i == 126) {
            objB = d0.b(this.g);
        } else if (i == 128) {
            objB = d0.c(this.g);
        } else if (i == 120) {
            objB = c0.c();
        } else if (i == 124) {
            objB = g0.c(this.g);
        } else if (i == 130) {
            objB = g0.a(this.g);
        } else if (i == 145) {
            objB = h0.b(this.g);
        } else if (i == 125) {
            objB = g0.b(this.g);
        } else if (i == 129) {
            objB = e0.e(this.g);
        } else if (i == 141) {
            objB = e0.d(this.g);
        } else if (i == 134) {
            objB = j0.a(this.g).b();
        } else if (i == 140) {
            objB = k0.a(this.g).e();
        } else if (i == 144) {
            objB = k0.a(this.g).d();
        } else if (i == 133) {
            objB = a(obj);
        } else {
            if (i == 135) {
                return v.f();
            }
            if (i == 201) {
                objB = d0.a(this.g);
            } else if (i == 202) {
                objB = d0.c();
            } else {
                if (i == 236) {
                    return x0.a((String) obj);
                }
                if (i == 142) {
                    objB = b0.g(this.g);
                } else if (i == 143) {
                    objB = h0.a(this.g);
                } else {
                    if (i == 146) {
                        try {
                            return v.b();
                        } catch (Throwable unused) {
                            return null;
                        }
                    }
                    if (i == 147) {
                        objB = Boolean.valueOf(b0.j(this.g));
                    } else if (i == 148) {
                        objB = u.b(this.g);
                    } else if (i == 149) {
                        objB = w.a(this.g);
                    } else if (i == 150) {
                        objB = Integer.valueOf(x.a());
                    } else if (i == 151) {
                        objB = w.c();
                    } else if (i == 161) {
                        objB = Boolean.valueOf(v.g());
                    } else if (i == 169) {
                        objB = Boolean.valueOf(a0.b(this.g));
                    } else if (i == 170) {
                        objB = Integer.valueOf(y.b((String) obj));
                    } else {
                        if (i != 203) {
                            return null;
                        }
                        objB = b0.b();
                    }
                }
            }
        }
        return objB;
    }

    public void a(MotionEvent motionEvent) {
        y.a(motionEvent, this.g);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public synchronized void a(Map<String, Object> map) {
        if (map != null) {
            if (!map.isEmpty()) {
                try {
                    for (String str : map.keySet()) {
                        Object obj = map.get(str);
                        if (obj != null) {
                            byte b2 = -1;
                            switch (str.hashCode()) {
                                case -2021683300:
                                    if (str.equals("key_transfer_host")) {
                                        b2 = 2;
                                    }
                                    break;
                                case -1195280656:
                                    if (str.equals("sec_config")) {
                                        b2 = 5;
                                    }
                                    break;
                                case 156851746:
                                    if (str.equals("fields_allowed")) {
                                        b2 = 3;
                                    }
                                    break;
                                case 398905722:
                                    if (str.equals("check_clz")) {
                                        b2 = 0;
                                    }
                                    break;
                                case 485444716:
                                    if (str.equals("target-idc")) {
                                        b2 = 4;
                                    }
                                    break;
                                case 500804551:
                                    if (str.equals("key_ipv6")) {
                                        b2 = 1;
                                    }
                                    break;
                            }
                            if (b2 != 0) {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 != 3) {
                                            if (b2 != 4) {
                                                if (b2 == 5 && (obj instanceof String)) {
                                                    a((String) obj);
                                                }
                                            } else if (obj instanceof String) {
                                                m0.b((String) obj);
                                            }
                                        } else if (obj instanceof Set) {
                                            Set set = (Set) obj;
                                            com.pgl.ssdk.ces.a.meta(165, null, Boolean.valueOf(set.contains("boot")));
                                            com.pgl.ssdk.ces.a.meta(166, null, Boolean.valueOf(set.contains("mnc")));
                                            com.pgl.ssdk.ces.a.meta(167, null, Boolean.valueOf(set.contains("mcc")));
                                            com.pgl.ssdk.ces.a.meta(168, null, Boolean.valueOf(set.contains("gaid")));
                                            this.m = set.contains("gaid");
                                        }
                                    } else if (obj instanceof String) {
                                        m0.a((String) obj);
                                    }
                                } else if (obj instanceof String) {
                                    String str2 = (String) obj;
                                    if (!TextUtils.isEmpty(str2)) {
                                        l0.a(str2);
                                    }
                                }
                            } else if (obj instanceof String) {
                                String strA = i0.a((String) obj);
                                if (!TextUtils.isEmpty(strA)) {
                                    com.pgl.ssdk.ces.a.meta(159, null, strA);
                                }
                            }
                        }
                    }
                    if (c == null) {
                        c = new HashMap();
                    }
                    c.putAll(map);
                } catch (Throwable unused) {
                }
            }
        }
    }

    private void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                byte b2 = -1;
                int iHashCode = next.hashCode();
                if (iHashCode != -93508180) {
                    if (iHashCode != 449342513) {
                        if (iHashCode != 944591168) {
                            if (iHashCode == 1286849298 && next.equals("app_switch")) {
                                b2 = 2;
                            }
                        } else if (next.equals("report_ratio")) {
                            b2 = 1;
                        }
                    } else if (next.equals("craw_ratio")) {
                        b2 = 3;
                    }
                } else if (next.equals("autoctl_detect_enable")) {
                    b2 = 0;
                }
                if (b2 != 0) {
                    if (b2 != 1) {
                        if (b2 != 2) {
                            if (b2 == 3 && (obj instanceof Integer) && ((Integer) obj).intValue() > 0) {
                                f.b = ((Integer) obj).intValue();
                            }
                        } else if (obj instanceof Boolean) {
                            this.q = ((Boolean) obj).booleanValue();
                        }
                    } else if ((obj instanceof Integer) && ((Integer) obj).intValue() > 0) {
                        this.p = ((Integer) obj).intValue();
                    }
                } else if (obj instanceof Boolean) {
                    j0.b = ((Boolean) obj).booleanValue();
                }
            }
        } catch (JSONException unused) {
        }
    }

    private String a(Object obj) {
        Map<String, Object> map;
        if (!(obj instanceof String) || !"Start".equals((String) obj) || (map = c) == null || map.isEmpty()) {
            return "{}";
        }
        try {
            return new JSONObject(c).toString();
        } catch (Exception unused) {
            return "{}";
        }
    }

    public void a() {
        q0.b(new c());
    }
}
