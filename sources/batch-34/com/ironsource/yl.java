package com.ironsource;

import android.content.Context;
import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayConfiguration;
import com.unity3d.mediation.LevelPlayInitError;
import com.unity3d.mediation.LevelPlayInitListener;
import com.unity3d.mediation.LevelPlayInitRequest;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import com.unity3d.mediation.segment.LevelPlaySegment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class yl {
    public static final yl a = new yl();
    private static final zl b = new zl();
    private static final boolean c = false;

    public static final class a implements ur {
        public final /* synthetic */ LevelPlayInitRequest a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ fb c;
        public final /* synthetic */ LevelPlayInitListener d;

        public a(LevelPlayInitRequest levelPlayInitRequest, Context context, fb fbVar, LevelPlayInitListener levelPlayInitListener) {
            this.a = levelPlayInitRequest;
            this.b = context;
            this.c = fbVar;
            this.d = levelPlayInitListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(LevelPlayInitListener levelPlayInitListener, fb fbVar, qr qrVar) {
            wh.p.g(fbVar, "$initDuration");
            wh.p.g(qrVar, "$error");
            yl.a.a(levelPlayInitListener, fbVar, qrVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(LevelPlayInitRequest levelPlayInitRequest, or orVar, Context context, fb fbVar, LevelPlayInitListener levelPlayInitListener) {
            wh.p.g(levelPlayInitRequest, "$initRequest");
            wh.p.g(orVar, "$sdkConfig");
            wh.p.g(context, "$context");
            wh.p.g(fbVar, "$initDuration");
            yl.a.a(levelPlayInitRequest, orVar, context, fbVar, levelPlayInitListener);
        }

        public void a(or orVar) {
            wh.p.g(orVar, "sdkConfig");
            yl.b.a(new u20(this.a, orVar, this.b, this.c, this.d));
        }

        public void a(qr qrVar) {
            wh.p.g(qrVar, "error");
            yl.b.a(new t20(this.d, this.c, qrVar));
        }
    }

    public static final class b implements ur {
        public final /* synthetic */ LevelPlayInitRequest a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ fb c;
        public final /* synthetic */ LevelPlayInitListener d;

        public b(LevelPlayInitRequest levelPlayInitRequest, Context context, fb fbVar, LevelPlayInitListener levelPlayInitListener) {
            this.a = levelPlayInitRequest;
            this.b = context;
            this.c = fbVar;
            this.d = levelPlayInitListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(LevelPlayInitListener levelPlayInitListener, fb fbVar, qr qrVar) {
            wh.p.g(fbVar, "$initDuration");
            wh.p.g(qrVar, "$error");
            yl.a.a(levelPlayInitListener, fbVar, qrVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(LevelPlayInitRequest levelPlayInitRequest, or orVar, Context context, fb fbVar, LevelPlayInitListener levelPlayInitListener) {
            wh.p.g(levelPlayInitRequest, "$initRequest");
            wh.p.g(orVar, "$sdkConfig");
            wh.p.g(context, "$context");
            wh.p.g(fbVar, "$initDuration");
            yl.a.a(levelPlayInitRequest, orVar, context, fbVar, levelPlayInitListener);
        }

        public void a(or orVar) {
            wh.p.g(orVar, "sdkConfig");
            yl.b.a(new w20(this.a, orVar, this.b, this.c, this.d));
        }

        public void a(qr qrVar) {
            wh.p.g(qrVar, "error");
            yl.b.a(new v20(this.d, this.c, qrVar));
        }
    }

    public static final class c extends Lambda implements vh.a<ih.s> {
        public final /* synthetic */ hl a;
        public final /* synthetic */ fb b;
        public final /* synthetic */ long c;
        public final /* synthetic */ LevelPlayInitListener d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(hl hlVar, fb fbVar, long j, LevelPlayInitListener levelPlayInitListener) {
            super(0);
            this.a = hlVar;
            this.b = fbVar;
            this.c = j;
            this.d = levelPlayInitListener;
        }

        public final void a() {
            yl.a.a(this.a, this.b, this.c, this.d);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return ih.s.a;
        }
    }

    private yl() {
    }

    private final IronSourceSegment a(LevelPlaySegment levelPlaySegment) {
        IronSourceSegment ironSourceSegment = new IronSourceSegment();
        ironSourceSegment.setLevel(levelPlaySegment.getLevel());
        ironSourceSegment.setIAPTotal(levelPlaySegment.getIapTotal());
        ironSourceSegment.setIsPaying(levelPlaySegment.isPaying());
        ironSourceSegment.setUserCreationDate(levelPlaySegment.getUserCreationDate());
        ironSourceSegment.setSegmentName(levelPlaySegment.getSegmentName());
        for (Pair pair : levelPlaySegment.getCustoms$mediationsdk_release()) {
            ironSourceSegment.setCustom((String) pair.getFirst(), (String) pair.getSecond());
        }
        return ironSourceSegment;
    }

    private final void a(long j, vh.a<ih.s> aVar) {
        if (qm.r.d().t().c() || j <= 0) {
            aVar.invoke();
        } else {
            b.a(aVar, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(hl hlVar, fb fbVar, long j, LevelPlayInitListener levelPlayInitListener) {
        qm.r.a().D().d();
        long jA = fb.a(fbVar);
        zl zlVar = b;
        zlVar.a(jA, hlVar.f(), j);
        zlVar.e(new q20(levelPlayInitListener, hlVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(qr qrVar, LevelPlayInitListener levelPlayInitListener) {
        wh.p.g(qrVar, "$error");
        IronLog.CALLBACK.info("LevelPlayInitListener.LevelPlayInitError() error: " + qrVar);
        if (levelPlayInitListener != null) {
            levelPlayInitListener.onInitFailed(new LevelPlayInitError(qrVar));
        }
    }

    public static /* synthetic */ void a(yl ylVar, Context context, LevelPlayInitRequest levelPlayInitRequest, LevelPlayInitListener levelPlayInitListener, int i, Object obj) {
        if ((i & 4) != 0) {
            levelPlayInitListener = null;
        }
        ylVar.a(context, levelPlayInitRequest, levelPlayInitListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(LevelPlayInitListener levelPlayInitListener, fb fbVar, qr qrVar) {
        long jA = fb.a(fbVar);
        zl zlVar = b;
        zlVar.a(qrVar, jA);
        zlVar.e(new r20(qrVar, levelPlayInitListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(LevelPlayInitListener levelPlayInitListener, hl hlVar) {
        wh.p.g(hlVar, "$levelPlayConfig");
        IronLog.CALLBACK.info("LevelPlayInitListener.onInitSuccess()");
        if (levelPlayInitListener != null) {
            levelPlayInitListener.onInitSuccess(new LevelPlayConfiguration(hlVar.j()));
        }
    }

    private final void a(LevelPlayInitRequest levelPlayInitRequest, hl hlVar) {
        LevelPlay.AdFormat adFormat = LevelPlay.AdFormat.REWARDED;
        if (a(levelPlayInitRequest, adFormat) && hlVar.d().c().f() != null) {
            wq.a aVar = wq.z;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
            wq wqVarA = aVar.a(new e1(ad_unit, pf.a.a(), RootConfig.DEFAULT_URL, null, null, null, 56, null), hlVar, true);
            List listC = hlVar.c(adFormat);
            c2.b bVar = c2.b.a;
            new bq(new u2(new m1(ad_unit, bVar), wqVarA, bVar), adFormat, listC, wqVarA).a();
        }
        LevelPlay.AdFormat adFormat2 = LevelPlay.AdFormat.INTERSTITIAL;
        if (a(levelPlayInitRequest, adFormat2) && hlVar.d().c().d() != null) {
            oj.a aVar2 = oj.z;
            IronSource.AD_UNIT ad_unit2 = IronSource.AD_UNIT.INTERSTITIAL;
            oj ojVarA = aVar2.a(new e1(ad_unit2, pf.a.a(), RootConfig.DEFAULT_URL, null, null, null, 56, null), hlVar, true);
            List listC2 = hlVar.c(adFormat2);
            c2.b bVar2 = c2.b.a;
            new bq(new u2(new m1(ad_unit2, bVar2), ojVarA, bVar2), adFormat2, listC2, ojVarA).a();
        }
        LevelPlay.AdFormat adFormat3 = LevelPlay.AdFormat.BANNER;
        if (!a(levelPlayInitRequest, adFormat3) || hlVar.d().c().c() == null) {
            return;
        }
        l6 l6VarA = l6.z.a(new i6(), hlVar, true);
        List listC3 = hlVar.c(adFormat3);
        IronSource.AD_UNIT ad_unit3 = IronSource.AD_UNIT.BANNER;
        c2.b bVar3 = c2.b.a;
        new bq(new u2(new m1(ad_unit3, bVar3), l6VarA, bVar3), adFormat3, listC3, l6VarA).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(LevelPlayInitRequest levelPlayInitRequest, or orVar, Context context, fb fbVar, LevelPlayInitListener levelPlayInitListener) {
        qm.b bVar = qm.r;
        ai.a aVarD = bVar.a().D();
        hl hlVar = new hl(orVar);
        if (hlVar.k()) {
            b.a(context);
        }
        dg.a aVarA = bVar.a().a();
        zl zlVar = b;
        hlVar.b(zlVar).a(aVarA);
        hlVar.a(zlVar).a(bVar.a().w());
        hlVar.c(zlVar).a(bVar.a().A());
        yl ylVar = a;
        ylVar.a(levelPlayInitRequest, hlVar);
        long jB = bVar.d().d().b();
        ylVar.a(jB, new c(hlVar, fbVar, jB, levelPlayInitListener));
        aVarD.a(hlVar);
        if (orVar.a().e()) {
            new iq(null, null, null, IronSourceThreadManager.INSTANCE.getThreadPoolExecutor(), 7, null).c(context);
        }
    }

    private final boolean a(LevelPlayInitRequest levelPlayInitRequest, LevelPlay.AdFormat adFormat) {
        return !levelPlayInitRequest.getLegacyAdFormats().contains(adFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Context context, LevelPlayInitRequest levelPlayInitRequest, LevelPlayInitListener levelPlayInitListener) {
        wh.p.g(context, "$context");
        wh.p.g(levelPlayInitRequest, "$initRequest");
        a.c(context, levelPlayInitRequest, levelPlayInitListener);
    }

    private final void c(Context context, LevelPlayInitRequest levelPlayInitRequest, LevelPlayInitListener levelPlayInitListener) {
        IronLog.API.info("LevelPlay.init() appkey: " + levelPlayInitRequest.getAppKey() + ", userId: " + levelPlayInitRequest.getUserId() + ", legacyAdFormats: " + levelPlayInitRequest.getLegacyAdFormats() + ", context: " + context.getClass().getSimpleName());
        fb fbVar = new fb();
        zl zlVar = b;
        LevelPlay.AdFormat[] adFormatArr = (LevelPlay.AdFormat[]) levelPlayInitRequest.getLegacyAdFormats().toArray(new LevelPlay.AdFormat[0]);
        wr wrVar = new wr(levelPlayInitRequest.getAppKey(), levelPlayInitRequest.getUserId(), jh.n.Z(zlVar.a((LevelPlay.AdFormat[]) Arrays.copyOf(adFormatArr, adFormatArr.length))));
        wrVar.e().isEmpty();
        ds.a.a(context, wrVar, new a(levelPlayInitRequest, context, fbVar, levelPlayInitListener));
    }

    public final void a(Context context, LevelPlayInitRequest levelPlayInitRequest, LevelPlayInitListener levelPlayInitListener) {
        wh.p.g(context, "context");
        wh.p.g(levelPlayInitRequest, "initRequest");
        b.d(new s20(context, levelPlayInitRequest, levelPlayInitListener));
    }

    public final void a(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        wh.p.g(levelPlayImpressionDataListener, "listener");
        com.ironsource.mediationsdk.p.j().b(new ll(levelPlayImpressionDataListener));
    }

    public final void a(String str, String str2) {
        wh.p.g(str, a9.h.W);
        wh.p.g(str2, a9.h.X);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        com.ironsource.mediationsdk.p.j().a(str, arrayList);
    }

    public final void b(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        wh.p.g(levelPlayImpressionDataListener, "listener");
        com.ironsource.mediationsdk.p.j().a(new ll(levelPlayImpressionDataListener));
    }

    public final void b(LevelPlaySegment levelPlaySegment) {
        wh.p.g(levelPlaySegment, z3.i);
        com.ironsource.mediationsdk.p.j().a(a(levelPlaySegment));
    }
}
