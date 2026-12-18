package com.ironsource;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class v7 implements Callable<z7> {
    private final int a;
    private final String b;
    private final AdData c;
    private final x7 d;
    private final w7 e;
    private final NetworkSettings f;

    public class a implements BiddingDataCallback {
        public final /* synthetic */ fb a;
        public final /* synthetic */ BlockingQueue b;

        public a(fb fbVar, BlockingQueue blockingQueue) {
            this.a = fbVar;
            this.b = blockingQueue;
        }

        public void onFailure(String str) {
            this.b.add(new z7(v7.this.d(), v7.this.c(), null, fb.a(this.a), str));
        }

        public void onSuccess(Map<String, Object> map) {
            this.b.add(new z7(v7.this.d(), v7.this.c(), map, fb.a(this.a), null));
        }
    }

    public v7(int i, String str, AdData adData, x7 x7Var, w7 w7Var, NetworkSettings networkSettings) {
        this.a = i;
        this.b = str;
        this.c = adData;
        this.d = x7Var;
        this.e = w7Var;
        this.f = networkSettings;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0081 */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public z7 call() throws Exception {
        String str;
        w7 w7Var;
        fb fbVar = new fb();
        IronLog.INTERNAL.verbose(c() + " fetching bidding data");
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
        try {
            b().collectBiddingData(this.c, new a(fbVar, arrayBlockingQueue));
        } catch (Exception e) {
            n9.d().a(e);
            str = "Exception while calling collectBiddingData - " + e.getMessage();
            IronLog.INTERNAL.error(str);
            w7Var = this.e;
            if (w7Var != null) {
                w7Var.a(str);
            }
        } catch (NoClassDefFoundError e2) {
            n9.d().a(e2);
            str = "Error while calling collectBiddingData - " + e2.getMessage();
            IronLog.INTERNAL.error(str);
            w7Var = this.e;
            if (w7Var != null) {
                w7Var.a(str);
            }
        }
        w7 w7Var2 = this.e;
        if (w7Var2 != null) {
            w7Var2.a(this.f);
        }
        return (z7) arrayBlockingQueue.take();
    }

    public x7 b() {
        return this.d;
    }

    public String c() {
        return this.b;
    }

    public int d() {
        return this.a;
    }
}
