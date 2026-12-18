package lm;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: AbstractStreamClientConfiguration.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class b implements k {
    public ExecutorService a;
    public int b = 60;
    public int c = 5;

    @Override // lm.k
    public int a() {
        return this.b;
    }

    @Override // lm.k
    public int b() {
        return this.c;
    }

    @Override // lm.k
    public ExecutorService c() {
        return this.a;
    }

    public String d(int i, int i2) {
        return new il.i(i, i2).toString();
    }

    public b(ExecutorService executorService) {
        this.a = executorService;
    }
}
