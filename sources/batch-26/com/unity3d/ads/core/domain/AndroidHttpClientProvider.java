package com.unity3d.ads.core.domain;

import android.content.Context;
import com.google.android.gms.net.CronetProviderInstaller;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.unity3d.ads.core.configuration.AlternativeFlowReader;
import com.unity3d.ads.core.configuration.MediationTraitsMetadataReader;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.IExperiments;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.domain.task.ConfigFileFromLocalStorage;
import com.unity3d.services.core.network.core.CronetClient;
import com.unity3d.services.core.network.core.CronetEngineBuilderFactory;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.core.LegacyHttpClient;
import com.unity3d.services.core.network.core.OkHttp3Client;
import com.unity3d.services.core.network.domain.CleanupDirectory;
import gi.b;
import gi.j;
import hi.h;
import hi.n;
import hi.o;
import java.io.File;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.TimeoutKt;
import mh.c;
import oh.d;
import oh.f;
import okhttp3.OkHttpClient;
import org.chromium.net.CronetEngine;
import th.i;
import wh.p;

/* JADX INFO: compiled from: AndroidHttpClientProvider.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AndroidHttpClientProvider implements HttpClientProvider {
    private final AlternativeFlowReader alternativeFlowReader;
    private final CleanupDirectory cleanupDirectory;
    private final ConfigFileFromLocalStorage configFileFromLocalStorage;
    private final Context context;
    private final CronetEngineBuilderFactory cronetEngineBuilderFactory;
    private final ISDKDispatchers dispatchers;
    private final MediationTraitsMetadataReader mediationTraitsMetadataReader;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHttpClientProvider$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHttpClientProvider.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidHttpClientProvider", f = "AndroidHttpClientProvider.kt", l = {54}, m = "invoke")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public long J$0;
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHttpClientProvider.this.invoke(null, this);
        }
    }

    public AndroidHttpClientProvider(ConfigFileFromLocalStorage configFileFromLocalStorage, AlternativeFlowReader alternativeFlowReader, ISDKDispatchers iSDKDispatchers, SendDiagnosticEvent sendDiagnosticEvent, Context context, CronetEngineBuilderFactory cronetEngineBuilderFactory, SessionRepository sessionRepository, CleanupDirectory cleanupDirectory, MediationTraitsMetadataReader mediationTraitsMetadataReader) {
        p.g(configFileFromLocalStorage, "configFileFromLocalStorage");
        p.g(alternativeFlowReader, "alternativeFlowReader");
        p.g(iSDKDispatchers, "dispatchers");
        p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        p.g(context, "context");
        p.g(cronetEngineBuilderFactory, "cronetEngineBuilderFactory");
        p.g(sessionRepository, "sessionRepository");
        p.g(cleanupDirectory, "cleanupDirectory");
        p.g(mediationTraitsMetadataReader, "mediationTraitsMetadataReader");
        this.configFileFromLocalStorage = configFileFromLocalStorage;
        this.alternativeFlowReader = alternativeFlowReader;
        this.dispatchers = iSDKDispatchers;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.context = context;
        this.cronetEngineBuilderFactory = cronetEngineBuilderFactory;
        this.sessionRepository = sessionRepository;
        this.cleanupDirectory = cleanupDirectory;
        this.mediationTraitsMetadataReader = mediationTraitsMetadataReader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object buildNetworkClient(final Context context, final ISDKDispatchers iSDKDispatchers, c<? super HttpClient> cVar) {
        final o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        oVar.E();
        CronetProviderInstaller.installProvider(context).addOnCompleteListener(new OnCompleteListener() { // from class: com.unity3d.ads.core.domain.AndroidHttpClientProvider$buildNetworkClient$2$1
            public final void onComplete(Task<Void> task) {
                long maxCachedAssetSizeMb;
                p.g(task, "it");
                if (!task.isSuccessful()) {
                    n<HttpClient> nVar = oVar;
                    Result.a aVar = Result.Companion;
                    nVar.resumeWith(Result.constructor-impl(new OkHttp3Client(iSDKDispatchers, new OkHttpClient(), context, this.this$0.sessionRepository, this.this$0.cleanupDirectory, this.this$0.alternativeFlowReader)));
                    return;
                }
                if (this.this$0.sessionRepository.getNativeConfiguration().hasCachedAssetsConfiguration()) {
                    long j = 1024;
                    maxCachedAssetSizeMb = ((long) this.this$0.sessionRepository.getNativeConfiguration().getCachedAssetsConfiguration().getMaxCachedAssetSizeMb()) * j * j;
                } else {
                    maxCachedAssetSizeMb = ServiceProvider.HTTP_CACHE_DISK_SIZE;
                }
                try {
                    CronetEngine cronetEngineBuild = this.this$0.cronetEngineBuilderFactory.createCronetEngineBuilder(context).setStoragePath(this.this$0.buildCronetCachePath(context)).enableHttpCache(3, maxCachedAssetSizeMb).enableQuic(true).addQuicHint(ServiceProvider.GATEWAY_HOST, 443, 443).addQuicHint(ServiceProvider.CDN_CREATIVES_HOST, 443, 443).build();
                    n<HttpClient> nVar2 = oVar;
                    Result.a aVar2 = Result.Companion;
                    p.f(cronetEngineBuild, "cronetEngine");
                    nVar2.resumeWith(Result.constructor-impl(new CronetClient(cronetEngineBuild, iSDKDispatchers)));
                } catch (Throwable unused) {
                    n<HttpClient> nVar3 = oVar;
                    Result.a aVar3 = Result.Companion;
                    nVar3.resumeWith(Result.constructor-impl(new OkHttp3Client(iSDKDispatchers, new OkHttpClient(), context, this.this$0.sessionRepository, this.this$0.cleanupDirectory, this.this$0.alternativeFlowReader)));
                }
            }
        });
        Object objY = oVar.y();
        if (objY == nh.a.f()) {
            f.c(cVar);
        }
        return objY;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // com.unity3d.ads.core.domain.HttpClientProvider
    public Object invoke(Boolean bool, c<? super HttpClient> cVar) {
        AnonymousClass1 anonymousClass1;
        IExperiments experiments;
        AndroidHttpClientProvider androidHttpClientProvider;
        ?? r3;
        long j;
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
        Object objD = anonymousClass1.result;
        Object objF = nh.a.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            kotlin.c.b(objD);
            ?? r4 = 0;
            r4 = 0;
            if (!this.alternativeFlowReader.invoke()) {
                Configuration configuration = (Configuration) h.f(null, new AndroidHttpClientProvider$invoke$config$1(this, null), 1, null);
                return (configuration == null || (experiments = configuration.getExperiments()) == null || !experiments.isOkHttpEnabled()) ? false : true ? new OkHttp3Client(this.dispatchers, new OkHttpClient(), this.context, this.sessionRepository, this.cleanupDirectory, this.alternativeFlowReader) : new LegacyHttpClient(this.dispatchers);
            }
            long jB = j.a.b();
            if (p.b(bool, oh.a.a(true)) && p.b(this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.USE_REFACTORED_HTTP_CLIENT), oh.a.a(true))) {
                r4 = 1;
            }
            AndroidHttpClientProvider$invoke$client$1 androidHttpClientProvider$invoke$client$1 = new AndroidHttpClientProvider$invoke$client$1(r4, this, null);
            anonymousClass1.L$0 = this;
            anonymousClass1.J$0 = jB;
            anonymousClass1.I$0 = r4;
            anonymousClass1.label = 1;
            objD = TimeoutKt.d(500L, androidHttpClientProvider$invoke$client$1, anonymousClass1);
            if (objD == objF) {
                return objF;
            }
            androidHttpClientProvider = this;
            r3 = r4;
            j = jB;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = anonymousClass1.I$0;
            j = anonymousClass1.J$0;
            androidHttpClientProvider = (AndroidHttpClientProvider) anonymousClass1.L$0;
            kotlin.c.b(objD);
            r3 = i3;
        }
        HttpClient httpClient = (HttpClient) objD;
        if (r3 == 0) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(androidHttpClientProvider.sendDiagnosticEvent, !(httpClient instanceof CronetClient) ? "native_cronet_failure_time" : "native_cronet_success_time", oh.a.b(b.F(j.a.e(j), DurationUnit.MILLISECONDS)), null, null, null, null, 60, null);
        }
        return httpClient == null ? new OkHttp3Client(androidHttpClientProvider.dispatchers, new OkHttpClient(), androidHttpClientProvider.context, androidHttpClientProvider.sessionRepository, androidHttpClientProvider.cleanupDirectory, androidHttpClientProvider.alternativeFlowReader) : httpClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildCronetCachePath(Context context) {
        File filesDir = context.getFilesDir();
        p.f(filesDir, "context.filesDir");
        File fileU = i.u(filesDir, "UnityAdsHttpCache");
        if (!fileU.exists()) {
            fileU.mkdirs();
        }
        String absolutePath = fileU.getAbsolutePath();
        p.f(absolutePath, "cacheDir.absolutePath");
        return absolutePath;
    }
}
