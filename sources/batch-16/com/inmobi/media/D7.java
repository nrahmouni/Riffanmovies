package com.inmobi.media;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class D7 {
    public final String a;
    public final String b;
    public final String c;
    public final E7 d;
    public Object e;
    public boolean f;
    public String g;
    public String h;
    public boolean i;
    public byte j;
    public byte k;
    public byte l;
    public byte m;
    public int n;
    public int o;
    public String p;
    public String q;
    public H7 r;
    public final ArrayList s;
    public final HashMap t;
    public Object u;
    public int v;
    public D7 w;

    public D7(String str, String str2, String str3, E7 e7, List list) {
        wh.p.g(str, "assetId");
        wh.p.g(str2, "assetName");
        wh.p.g(str3, "assetType");
        wh.p.g(e7, "assetStyle");
        wh.p.g(list, "trackers");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = e7;
        this.g = "NO_ACTION";
        this.h = "";
        this.m = (byte) 2;
        this.n = -1;
        this.p = "";
        this.q = "";
        ArrayList arrayList = new ArrayList();
        this.s = arrayList;
        this.t = new HashMap();
        arrayList.addAll(list);
    }

    public static void a(u8 u8Var, HashMap map, l7 l7Var, f5 f5Var) {
        wh.p.g(u8Var, "tracker");
        u2.a.a(p9.a(u8Var.d, map), u8Var.c, true, l7Var, V9.b, f5Var);
    }

    public static void d(String str) {
        wh.p.g(str, "<set-?>");
    }

    public final void b(byte b) {
        this.m = b;
    }

    public final void c(String str) {
        wh.p.g(str, "<set-?>");
    }

    public final void b(int i) {
        this.n = i;
    }

    public final void b(String str) {
        String string;
        if (str != null) {
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = wh.p.i(str.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            string = str.subSequence(i, length + 1).toString();
        } else {
            string = null;
        }
        this.p = string;
    }

    public final void a(byte b) {
        this.j = b;
    }

    public final void a(int i) {
        this.o = i;
    }

    public final void a(H7 h7) {
        this.r = h7;
    }

    public final HashMap a() {
        return this.t;
    }

    public final void a(String str, HashMap map, l7 l7Var, f5 f5Var) {
        wh.p.g(str, "eventType");
        for (u8 u8Var : this.s) {
            if (wh.p.b(str, u8Var.b)) {
                a(u8Var, map, l7Var, f5Var);
            }
        }
    }

    public /* synthetic */ D7(String str, String str2, String str3, E7 e7, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "root" : str2, (i & 4) != 0 ? "CONTAINER" : str3, (i & 8) != 0 ? new E7() : e7, new LinkedList());
    }

    public final void a(String str) {
        wh.p.g(str, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        this.q = str.subSequence(i, length + 1).toString();
    }
}
