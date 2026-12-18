package com.ironsource;

import android.os.Handler;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class db implements sf {
    private static final int e = 5;
    private static db f;
    private cb a;
    private final JSONObject b;
    private Thread c;
    private final String d;

    private db(String str, lg lgVar, JSONObject jSONObject) {
        this.d = str;
        this.a = new cb(lgVar.a());
        this.b = jSONObject;
        IronSourceStorageUtils.deleteFolder(b());
        IronSourceStorageUtils.makeDir(b());
    }

    public static synchronized db a(String str, lg lgVar, JSONObject jSONObject) {
        if (f == null) {
            f = new db(str, lgVar, jSONObject);
        }
        return f;
    }

    private Thread a(ab abVar, Handler handler) {
        return new Thread(new ut(abVar, handler));
    }

    private String b() {
        return IronSourceStorageUtils.buildAbsolutePathToDirInCache(this.d, c9.D);
    }

    private Thread b(rh rhVar, String str, int i, int i2, Handler handler) {
        if (i <= 0) {
            i = this.b.optInt(c9.F, 5);
        }
        if (i2 <= 0) {
            i2 = this.b.optInt(c9.G, 5);
        }
        boolean zOptBoolean = this.b.optBoolean(c9.H, false);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return a(new ab(rhVar, str, (int) timeUnit.toMillis(i), (int) timeUnit.toMillis(i2), zOptBoolean, b()), handler);
    }

    public String a() {
        return this.d;
    }

    public void a(rh rhVar, String str) {
        int iOptInt = this.b.optInt(c9.F, 5);
        int iOptInt2 = this.b.optInt(c9.G, 5);
        boolean zOptBoolean = this.b.optBoolean(c9.H, false);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Thread threadA = a(new ab(rhVar, str, (int) timeUnit.toMillis(iOptInt), (int) timeUnit.toMillis(iOptInt2), zOptBoolean, b()), this.a);
        this.c = threadA;
        threadA.start();
    }

    public void a(rh rhVar, String str, int i, int i2) {
        b(rhVar, str, i, i2, this.a).start();
    }

    public void a(rh rhVar, String str, int i, int i2, Handler handler) {
        b(rhVar, str, i, i2, handler).start();
    }

    public void a(to toVar) {
        this.a.a(toVar);
    }

    public boolean c() {
        Thread thread = this.c;
        return thread != null && thread.isAlive();
    }

    public synchronized void d() {
        f = null;
        cb cbVar = this.a;
        if (cbVar != null) {
            cbVar.a();
            this.a = null;
        }
    }
}
