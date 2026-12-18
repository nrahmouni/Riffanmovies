package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.utils.IronSourceUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gs {
    private final dk a = new dk();
    private final bj b = new bj(IronSourceThreadManager.INSTANCE.getInitHandler());
    private final rf c = qm.r.d().f();

    public static final class a extends lr {
        public final /* synthetic */ Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // com.ironsource.lr
        public void a() {
            this.a.run();
        }
    }

    public static /* synthetic */ void a(gs gsVar, lr lrVar, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        gsVar.a(lrVar, j);
    }

    public static /* synthetic */ void a(gs gsVar, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        gsVar.a(runnable, j);
    }

    public final qs a(Context context, String str) {
        wh.p.g(context, "context");
        wh.p.g(str, "appKey");
        return com.ironsource.mediationsdk.p.j().a(context, str);
    }

    public final String a(Context context) {
        wh.p.g(context, "context");
        String advertiserId = com.ironsource.mediationsdk.p.j().getAdvertiserId(context);
        wh.p.f(advertiserId, "getInstance().getAdvertiserId(context)");
        return advertiserId;
    }

    public final void a() {
        gq.c().a();
    }

    public final void a(long j, qs.a aVar) {
        wh.p.g(aVar, "responseOrigin");
        com.ironsource.mediationsdk.p.j().a(j, aVar);
    }

    public final void a(b4 b4Var) {
        wh.p.g(b4Var, "reporterSettings");
        n9.d().a(b4Var.b(), b4Var.d(), b4Var.c(), b4Var.e(), IronSourceUtils.getSessionId(), b4Var.a(), b4Var.g());
    }

    public final void a(es esVar) {
        wh.p.g(esVar, "initStatus");
        fs.a.a(esVar);
    }

    public final void a(lr lrVar) {
        wh.p.g(lrVar, "safeRunnable");
        a(this, lrVar, 0L, 2, (Object) null);
    }

    public final void a(lr lrVar, long j) {
        wh.p.g(lrVar, "safeRunnable");
        this.b.a(lrVar, j);
    }

    public final void a(Runnable runnable) {
        wh.p.g(runnable, "callback");
        this.b.a(runnable);
    }

    public final void a(Runnable runnable, long j) {
        wh.p.g(runnable, "runnable");
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(runnable, j);
    }

    public final void a(String str, String str2) {
        wh.p.g(str, "key");
        wh.p.g(str2, "value");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        ge.a().a(str, str2);
    }

    public final rf b() {
        return this.c;
    }

    public final String b(Context context) {
        wh.p.g(context, "context");
        String strM = this.c.M(context);
        wh.p.f(strM, "deviceInfoService.getOrG…UniqueIdentifier(context)");
        return strM;
    }

    public final void b(lr lrVar) {
        wh.p.g(lrVar, "safeRunnable");
        this.b.a(lrVar);
    }

    public final void b(Runnable runnable) {
        wh.p.g(runnable, "runnable");
        IronSourceThreadManager.postMediationBackgroundTask$default(IronSourceThreadManager.INSTANCE, runnable, 0L, 2, null);
    }

    public final dk c() {
        return this.a;
    }

    public final void c(Runnable runnable) {
        wh.p.g(runnable, "runnable");
        this.b.b(runnable);
    }

    public final boolean c(Context context) {
        wh.p.g(context, "context");
        return IronSourceUtils.isNetworkConnected(context);
    }

    public final IronSourceSegment d() {
        return com.ironsource.mediationsdk.p.j().q();
    }

    public final void d(Runnable runnable) {
        wh.p.g(runnable, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, runnable, 0L, 2, null);
    }

    public final void e(Runnable runnable) {
        wh.p.g(runnable, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new a(runnable), 0L, 2, null);
    }

    public final boolean e() {
        return IronSourceUtils.isEncryptedResponse();
    }

    public final void f() {
        com.ironsource.mediationsdk.p.j().R();
    }

    public final void g() {
        er.i().a(new wb(140, IronSourceUtils.getMediationAdditionalData(false)));
    }
}
