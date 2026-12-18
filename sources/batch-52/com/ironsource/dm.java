package com.ironsource;

import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class dm {
    private final c2 a;

    public dm(c2 c2Var) {
        this.a = c2Var;
    }

    public void a() {
        this.a.a(z1.f, new HashMap());
    }

    public void a(int i) {
        HashMap map = new HashMap();
        map.put("sessionDepth", Integer.valueOf(i));
        this.a.a(z1.X, map);
    }

    public void a(long j) {
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(j));
        this.a.a(z1.h, map);
    }

    public void a(long j, int i) {
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(j));
        map.put("errorCode", Integer.valueOf(i));
        this.a.a(z1.l, map);
    }

    public void a(long j, int i, String str) {
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(j));
        map.put("errorCode", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            map.put("reason", str);
        }
        this.a.a(z1.k, map);
    }

    public void a(long j, int i, String str, boolean z) {
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(j));
        map.put("errorCode", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            map.put("reason", str);
        }
        if (z) {
            map.put("publisherLoad", Boolean.TRUE);
        }
        this.a.a(z1.j, map);
    }

    public void a(long j, int i, boolean z) {
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(j));
        map.put("errorCode", Integer.valueOf(i));
        if (z) {
            map.put("publisherLoad", Boolean.TRUE);
        }
        this.a.a(z1.i, map);
    }

    public void a(long j, boolean z) {
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(j));
        if (z) {
            map.put("publisherLoad", Boolean.TRUE);
        }
        this.a.a(z1.g, map);
    }

    public void a(Boolean bool, String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("reason", str);
        }
        this.a.a(bool.booleanValue() ? z1.Z : z1.a0, map);
    }

    public void a(boolean z) {
        HashMap map = new HashMap();
        if (z) {
            map.put("publisherLoad", Boolean.TRUE);
        }
        this.a.a(z1.e, map);
    }

    public void a(boolean z, long j, boolean z2) {
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(j));
        if (z2) {
            map.put("errorCode", 1057);
            map.put("reason", "loaded ads are expired");
        }
        this.a.a(z ? z1.D : z1.E, map);
    }

    public void b(int i) {
        HashMap map = new HashMap();
        map.put("errorCode", Integer.valueOf(i));
        this.a.a(z1.Y, map);
    }

    public void b(long j, int i) {
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(j));
        map.put("errorCode", Integer.valueOf(i));
        this.a.a(z1.m, map);
    }
}
