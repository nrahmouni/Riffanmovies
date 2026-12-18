package com.fyber.inneractive.sdk.flow;

import android.os.Handler;
import android.os.HandlerThread;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Locale;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.flow.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class AbstractC0035k implements com.fyber.inneractive.sdk.interfaces.c, com.fyber.inneractive.sdk.interfaces.b {
    public InneractiveAdRequest a;
    public com.fyber.inneractive.sdk.response.e b;
    public x c;
    public com.fyber.inneractive.sdk.interfaces.a d;
    public com.fyber.inneractive.sdk.interfaces.b e;
    public com.fyber.inneractive.sdk.config.S f;
    public com.fyber.inneractive.sdk.config.global.r g;
    public com.fyber.inneractive.sdk.network.timeouts.content.a j;
    public boolean h = false;
    public int i = 0;
    public final RunnableC0034j l = new RunnableC0034j(this);
    public C0028d k = new C0028d(this);

    public final void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar, com.fyber.inneractive.sdk.config.global.r rVar, com.fyber.inneractive.sdk.interfaces.a aVar, com.fyber.inneractive.sdk.interfaces.b bVar) {
        this.a = inneractiveAdRequest;
        this.b = eVar;
        this.d = aVar;
        this.e = bVar;
        this.k = new C0028d(this);
        this.g = rVar;
        UnitDisplayType unitDisplayType = eVar.p;
        this.j = new com.fyber.inneractive.sdk.network.timeouts.content.a((unitDisplayType == UnitDisplayType.INTERSTITIAL || unitDisplayType == UnitDisplayType.REWARDED) ? unitDisplayType.name().toLowerCase(Locale.US) : UnitDisplayType.BANNER.name().toLowerCase(Locale.US), com.fyber.inneractive.sdk.response.a.a(eVar.g) == com.fyber.inneractive.sdk.response.a.RETURNED_ADTYPE_VAST ? "video" : "display", (int) eVar.K, eVar.D, IAConfigManager.O.l, this.g);
        if (this.a == null) {
            this.f = com.fyber.inneractive.sdk.config.a.a(eVar.o);
        }
        try {
            h();
        } catch (Throwable th) {
            IAlog.f("Failed to start ContentLoader", new Object[]{IAlog.a(this)});
            com.fyber.inneractive.sdk.network.z.a(th, inneractiveAdRequest, eVar);
            this.k.a();
            a(new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, EnumC0033i.CONTENT_LOADER_START_FAILED));
        }
    }

    public final void b(InneractiveInfrastructureError inneractiveInfrastructureError) {
        com.fyber.inneractive.sdk.util.r.a.execute(new RunnableC0029e(new C0030f(this.b, this.a, d(), this.g.b()), inneractiveInfrastructureError));
    }

    public abstract void cancel();

    public abstract String d();

    public abstract void g();

    public InneractiveInfrastructureError c() {
        EnumC0033i enumC0033i = EnumC0033i.WEBVIEW_LOAD_TIMEOUT;
        com.fyber.inneractive.sdk.response.e eVar = this.b;
        if ("video".equalsIgnoreCase((eVar == null || com.fyber.inneractive.sdk.response.a.a(eVar.g) != com.fyber.inneractive.sdk.response.a.RETURNED_ADTYPE_VAST) ? "display" : "video")) {
            enumC0033i = EnumC0033i.VIDEO_AD_LOAD_TIMEOUT;
        }
        return new InneractiveInfrastructureError(InneractiveErrorCode.LOAD_TIMEOUT, enumC0033i);
    }

    public final com.fyber.inneractive.sdk.config.T e() {
        InneractiveAdRequest inneractiveAdRequest = this.a;
        return inneractiveAdRequest == null ? this.f : inneractiveAdRequest.getSelectedUnitConfig();
    }

    public final void f() {
        String str;
        this.k.a();
        InneractiveAdRequest inneractiveAdRequest = this.a;
        if (inneractiveAdRequest != null) {
            str = inneractiveAdRequest.b;
        } else {
            com.fyber.inneractive.sdk.response.e eVar = this.b;
            if (eVar == null || (str = eVar.B) == null) {
                str = null;
            }
        }
        com.fyber.inneractive.sdk.metrics.d.d.a(str).i();
        x xVar = this.c;
        if (xVar != null) {
            xVar.a(str);
        }
        com.fyber.inneractive.sdk.interfaces.a aVar = this.d;
        if (aVar != null) {
            aVar.a(this.a);
        }
    }

    public final void h() {
        int i;
        int i2 = this.i;
        this.i = i2 + 1;
        com.fyber.inneractive.sdk.network.timeouts.content.a aVar = this.j;
        if (aVar != null) {
            if (((com.fyber.inneractive.sdk.network.timeouts.a) aVar).g) {
                i2 = ((com.fyber.inneractive.sdk.network.timeouts.a) aVar).a - i2;
            }
            i = (((com.fyber.inneractive.sdk.network.timeouts.a) aVar).b * i2) + ((com.fyber.inneractive.sdk.network.timeouts.a) aVar).d + (i2 == ((com.fyber.inneractive.sdk.network.timeouts.a) aVar).a ? aVar.h : 0);
        } else {
            i = 0;
        }
        IAlog.a("%s : IAAdContentLoaderImpl : Start timeout: %d, attempt number: %d", new Object[]{IAlog.a(this), Integer.valueOf(i), Integer.valueOf(this.i - 1)});
        C0028d c0028d = this.k;
        if (c0028d.a == null) {
            HandlerThread handlerThread = new HandlerThread("TimeoutHandlerThread");
            handlerThread.start();
            c0028d.a = new Handler(handlerThread.getLooper());
        }
        c0028d.a.postDelayed(c0028d.d, i);
        g();
    }

    public final void b() {
        int i;
        String strA = IAlog.a(this);
        Integer numValueOf = Integer.valueOf(this.i - 1);
        int i2 = this.i - 1;
        com.fyber.inneractive.sdk.network.timeouts.content.a aVar = this.j;
        if (aVar != null) {
            if (((com.fyber.inneractive.sdk.network.timeouts.a) aVar).g) {
                i2 = ((com.fyber.inneractive.sdk.network.timeouts.a) aVar).a - i2;
            }
            i = (((com.fyber.inneractive.sdk.network.timeouts.a) aVar).b * i2) + ((com.fyber.inneractive.sdk.network.timeouts.a) aVar).d + (i2 == ((com.fyber.inneractive.sdk.network.timeouts.a) aVar).a ? aVar.h : 0);
        } else {
            i = 0;
        }
        IAlog.a("%s : IAAdContentLoaderImpl : onRetry() attempt: %d timeout: %d", new Object[]{strA, numValueOf, Integer.valueOf(i)});
        com.fyber.inneractive.sdk.interfaces.b bVar = this.e;
        if (bVar != null) {
            bVar.b();
        }
        h();
    }

    public void a() {
        int i;
        InneractiveInfrastructureError inneractiveInfrastructureError;
        String strA = IAlog.a(this);
        Integer numValueOf = Integer.valueOf(this.i - 1);
        int i2 = this.i - 1;
        com.fyber.inneractive.sdk.network.timeouts.content.a aVar = this.j;
        if (aVar != null) {
            if (((com.fyber.inneractive.sdk.network.timeouts.a) aVar).g) {
                i2 = ((com.fyber.inneractive.sdk.network.timeouts.a) aVar).a - i2;
            }
            i = (((com.fyber.inneractive.sdk.network.timeouts.a) aVar).b * i2) + ((com.fyber.inneractive.sdk.network.timeouts.a) aVar).d + (i2 == ((com.fyber.inneractive.sdk.network.timeouts.a) aVar).a ? aVar.h : 0);
        } else {
            i = 0;
        }
        IAlog.a("%s : IAAdContentLoaderImpl : onTimeout() attempt: %d timeout: %d", new Object[]{strA, numValueOf, Integer.valueOf(i)});
        com.fyber.inneractive.sdk.interfaces.b bVar = this.e;
        if (bVar != null) {
            bVar.a();
        }
        com.fyber.inneractive.sdk.network.timeouts.content.a aVar2 = this.j;
        if (this.i <= (aVar2 != null ? ((com.fyber.inneractive.sdk.network.timeouts.a) aVar2).a : 0)) {
            inneractiveInfrastructureError = c();
        } else {
            inneractiveInfrastructureError = new InneractiveInfrastructureError(InneractiveErrorCode.IN_FLIGHT_TIMEOUT, EnumC0033i.NO_TIME_TO_LOAD_AD_CONTENT);
        }
        b(inneractiveInfrastructureError);
        a(inneractiveInfrastructureError);
    }

    public final void a(InneractiveInfrastructureError inneractiveInfrastructureError) {
        IAlog.a("%s : IAAdContentLoaderImpl : Handle Retry for error: %s", new Object[]{IAlog.a(this), inneractiveInfrastructureError.getErrorCode().toString()});
        C0028d c0028d = this.k;
        c0028d.getClass();
        IAlog.a("%s : ContentLoadTimeoutHandler stopping timeout handler", new Object[]{IAlog.a(c0028d)});
        Handler handler = c0028d.a;
        if (handler != null) {
            handler.removeCallbacks(c0028d.d);
        }
        com.fyber.inneractive.sdk.network.timeouts.content.a aVar = this.j;
        boolean z = this.i <= (aVar != null ? ((com.fyber.inneractive.sdk.network.timeouts.a) aVar).a : 0);
        IAlog.a("%s : IAAdContentLoaderImpl : should retry: %s", new Object[]{IAlog.a(this), Boolean.valueOf(z)});
        if (z) {
            x xVar = this.c;
            if (xVar != null) {
                xVar.a();
                this.c = null;
            }
            com.fyber.inneractive.sdk.network.timeouts.content.a aVar2 = this.j;
            int i = aVar2 != null ? ((com.fyber.inneractive.sdk.network.timeouts.a) aVar2).e : 0;
            IAlog.a("%s : IAAdContentLoaderImpl : retryLoad : post load ad content retry task with delay: %d", new Object[]{IAlog.a(this), Integer.valueOf(i)});
            com.fyber.inneractive.sdk.util.r.b.postDelayed(this.l, i);
            return;
        }
        com.fyber.inneractive.sdk.interfaces.a aVar3 = this.d;
        if (aVar3 != null) {
            aVar3.a(inneractiveInfrastructureError);
        }
        cancel();
        InneractiveAdRequest inneractiveAdRequest = this.a;
        com.fyber.inneractive.sdk.response.e eVar = this.b;
        com.fyber.inneractive.sdk.config.global.r rVar = this.g;
        AbstractC0025a.a(inneractiveAdRequest, inneractiveInfrastructureError, this.c, eVar, rVar != null ? rVar.b() : null);
    }
}
