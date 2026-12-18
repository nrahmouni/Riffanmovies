package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import gi.j;
import ih.i;
import ih.s;
import jh.k0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import oh.d;
import wh.p;

/* JADX INFO: compiled from: CommonCleanAssets.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class CommonCleanAssets implements CleanAssets {
    private final CacheRepository cacheRepository;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonCleanAssets$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: CommonCleanAssets.kt */
    @d(c = "com.unity3d.ads.core.domain.CommonCleanAssets", f = "CommonCleanAssets.kt", l = {18, 19}, m = "invoke")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public long J$0;
        public long J$1;
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonCleanAssets.this.invoke(this);
        }
    }

    public CommonCleanAssets(CacheRepository cacheRepository, SendDiagnosticEvent sendDiagnosticEvent) {
        p.g(cacheRepository, "cacheRepository");
        p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.cacheRepository = cacheRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object invoke(c<? super s> cVar) {
        AnonymousClass1 anonymousClass1;
        CommonCleanAssets commonCleanAssets;
        long j;
        CommonCleanAssets commonCleanAssets2;
        long j2;
        long j3;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object cacheSize = anonymousClass1.result;
        Object objF = nh.a.f();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                j = anonymousClass1.J$0;
                commonCleanAssets = (CommonCleanAssets) anonymousClass1.L$0;
                kotlin.c.b(cacheSize);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j3 = anonymousClass1.J$1;
                j2 = anonymousClass1.J$0;
                commonCleanAssets2 = (CommonCleanAssets) anonymousClass1.L$0;
                kotlin.c.b(cacheSize);
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(commonCleanAssets2.sendDiagnosticEvent, "native_clean_assets_task_success_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j2))), null, k0.f(i.a("size_kb", oh.a.c((int) (j3 / ((long) 1024))))), null, null, 52, null);
            return s.a;
        }
        kotlin.c.b(cacheSize);
        long jB = j.a.b();
        CacheRepository cacheRepository = this.cacheRepository;
        anonymousClass1.L$0 = this;
        anonymousClass1.J$0 = jB;
        anonymousClass1.label = 1;
        cacheSize = cacheRepository.getCacheSize(anonymousClass1);
        if (cacheSize == objF) {
            return objF;
        }
        commonCleanAssets = this;
        j = jB;
        long jLongValue = ((Number) cacheSize).longValue();
        CacheRepository cacheRepository2 = commonCleanAssets.cacheRepository;
        anonymousClass1.L$0 = commonCleanAssets;
        anonymousClass1.J$0 = j;
        anonymousClass1.J$1 = jLongValue;
        anonymousClass1.label = 2;
        if (cacheRepository2.clearCache(anonymousClass1) == objF) {
            return objF;
        }
        commonCleanAssets2 = commonCleanAssets;
        j2 = j;
        j3 = jLongValue;
        SendDiagnosticEvent.DefaultImpls.invoke$default(commonCleanAssets2.sendDiagnosticEvent, "native_clean_assets_task_success_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j2))), null, k0.f(i.a("size_kb", oh.a.c((int) (j3 / ((long) 1024))))), null, null, 52, null);
        return s.a;
    }
}
