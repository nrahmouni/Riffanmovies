package com.mbridge.msdk.tracker.network;

import com.opensource.svgaplayer.proto.ShapeEntity;

/* JADX INFO: compiled from: VolleyError.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class b0 extends Exception {
    public final q a;
    private long b;
    private int c;
    private String d;

    public b0() {
        this.c = 0;
        this.d = ShapeEntity.ShapeArgs.DEFAULT_D;
        this.a = null;
    }

    public abstract int a();

    public void a(long j) {
        this.b = j;
    }

    public void a(int i) {
        this.c = i;
    }

    public int b() {
        return this.c;
    }

    public b0(q qVar) {
        this.c = 0;
        this.d = ShapeEntity.ShapeArgs.DEFAULT_D;
        this.a = qVar;
    }

    public b0(String str) {
        super(str);
        this.c = 0;
        this.d = ShapeEntity.ShapeArgs.DEFAULT_D;
        this.a = null;
    }

    public b0(Throwable th) {
        super(th);
        this.c = 0;
        this.d = ShapeEntity.ShapeArgs.DEFAULT_D;
        this.a = null;
    }
}
