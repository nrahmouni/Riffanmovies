package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import gi.j;
import ih.i;
import io.bidmachine.media3.exoplayer.dash.manifest.BaseUrl;
import jh.k0;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import oh.d;
import org.json.JSONArray;
import wh.p;

/* JADX INFO: compiled from: CommonCacheFile.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class CommonCacheFile implements CacheFile {
    private final CacheRepository cacheRepository;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonCacheFile$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: CommonCacheFile.kt */
    @d(c = "com.unity3d.ads.core.domain.CommonCacheFile", f = "CommonCacheFile.kt", l = {26}, m = "invoke")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public long J$0;
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= BaseUrl.PRIORITY_UNSET;
            return CommonCacheFile.this.invoke(null, null, null, 0, this);
        }
    }

    public CommonCacheFile(CacheRepository cacheRepository, SendDiagnosticEvent sendDiagnosticEvent) {
        p.g(cacheRepository, "cacheRepository");
        p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.cacheRepository = cacheRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    public Object invoke(String str, AdObject adObject, JSONArray jSONArray, int i2, c<? super CacheResult> cVar) {
        AnonymousClass1 anonymousClass1;
        CommonCacheFile commonCacheFile;
        AdObject adObject2;
        long j;
        String message;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i4 = anonymousClass1.label;
            if ((i4 & BaseUrl.PRIORITY_UNSET) != 0) {
                anonymousClass1.label = i4 - BaseUrl.PRIORITY_UNSET;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object file = anonymousClass1.result;
        Object objF = nh.a.f();
        int i5 = anonymousClass1.label;
        if (i5 == 0) {
            kotlin.c.b(file);
            long jB = j.a.b();
            CacheRepository cacheRepository = this.cacheRepository;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = adObject;
            anonymousClass1.J$0 = jB;
            anonymousClass1.label = 1;
            file = cacheRepository.getFile(str, jSONArray, i2, anonymousClass1);
            if (file == objF) {
                return objF;
            }
            commonCacheFile = this;
            adObject2 = adObject;
            j = jB;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = anonymousClass1.J$0;
            AdObject adObject3 = (AdObject) anonymousClass1.L$1;
            commonCacheFile = (CommonCacheFile) anonymousClass1.L$0;
            kotlin.c.b(file);
            adObject2 = adObject3;
        }
        CacheResult cacheResult = (CacheResult) file;
        if (cacheResult instanceof CacheResult.Success) {
            CacheResult.Success success = (CacheResult.Success) cacheResult;
            SendDiagnosticEvent.DefaultImpls.invoke$default(commonCacheFile.sendDiagnosticEvent, "native_load_cache_success_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), kotlin.collections.a.k(new Pair[]{i.a("cache_source", success.getSource().toString()), i.a("protocol", success.getCachedFile().getProtocol())}), k0.f(i.a("size_kb", oh.a.c((int) (success.getCachedFile().getContentLength() / ((long) 1024))))), adObject2, null, 32, null);
        } else if (cacheResult instanceof CacheResult.Failure) {
            SendDiagnosticEvent sendDiagnosticEvent = commonCacheFile.sendDiagnosticEvent;
            Double dB = oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j)));
            Pair[] pairArr = new Pair[3];
            CacheResult.Failure failure = (CacheResult.Failure) cacheResult;
            pairArr[0] = i.a("cache_source", failure.getSource().toString());
            pairArr[1] = i.a("reason", failure.getError().toString());
            Throwable reason = failure.getReason();
            if (reason == null || (message = reason.getMessage()) == null) {
                message = "";
            }
            pairArr[2] = i.a("reason_debug", message);
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_load_cache_failure_time", dB, kotlin.collections.a.k(pairArr), null, adObject2, null, 40, null);
        }
        return cacheResult;
    }
}
