package com.unity3d.services.core.di;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.datastore.core.DataMigration;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.DataStoreFactory;
import com.unity3d.ads.core.data.datasource.AndroidByteStringDataSource;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.model.ByteStringSerializer;
import com.unity3d.ads.core.data.model.UniversalRequestStoreSerializer;
import com.unity3d.ads.core.data.model.WebViewConfigurationStoreSerializer;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.extensions.ContextExtensionsKt;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import com.unity3d.ads.datastore.WebviewConfigurationStore;
import com.unity3d.services.ads.measurements.MeasurementsService;
import com.unity3d.services.ads.token.AsyncTokenStorage;
import com.unity3d.services.ads.token.InMemoryAsyncTokenStorage;
import com.unity3d.services.ads.token.TokenStorage;
import com.unity3d.services.ads.topics.TopicsService;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.device.VolumeChange;
import com.unity3d.services.core.device.VolumeChangeMonitor;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.domain.SDKDispatchers;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.request.metrics.SDKMetrics;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import com.unity3d.services.core.webview.bridge.SharedInstances;
import com.vungle.ads.internal.protos.Sdk;
import gatewayprotocol.v1.AdOperationsConfigurationKt;
import gatewayprotocol.v1.DiagnosticEventsConfigurationKt;
import gatewayprotocol.v1.NativeConfigurationKt;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import gatewayprotocol.v1.RequestPolicyKt;
import gatewayprotocol.v1.RequestRetryPolicyKt;
import gatewayprotocol.v1.RequestTimeoutPolicyKt;
import hi.g0;
import hi.i0;
import hi.i2;
import hi.j0;
import hi.m1;
import hi.p1;
import hi.u0;
import hi.z;
import ih.s;
import io.bidmachine.media3.exoplayer.trackselection.TrackSelection;
import java.io.File;
import jh.r;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.b;
import vh.a;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: UnityAdsModule.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class UnityAdsModule {
    public final DataStore<ByteStringStoreOuterClass.ByteStringStore> glInfoDataStore(final Context context, CoroutineDispatcher coroutineDispatcher, DataMigration<ByteStringStoreOuterClass.ByteStringStore> dataMigration) {
        p.g(context, "context");
        p.g(coroutineDispatcher, "dispatcher");
        p.g(dataMigration, "fetchGLInfo");
        return DataStoreFactory.create$default(DataStoreFactory.INSTANCE, new ByteStringSerializer(), null, r.b(dataMigration), j0.a(coroutineDispatcher.plus(i2.b(null, 1, null))), new a<File>() { // from class: com.unity3d.services.core.di.UnityAdsModule.glInfoDataStore.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final File m21invoke() {
                return ContextExtensionsKt.unityAdsDataStoreFile(context, "glinfo.pb");
            }
        }, 2, null);
    }

    public final DataStore<ByteStringStoreOuterClass.ByteStringStore> iapTransactionDataStore(Context context, CoroutineDispatcher coroutineDispatcher) {
        p.g(context, "context");
        p.g(coroutineDispatcher, "dispatcher");
        return provideByteStringDataStore(context, coroutineDispatcher, "iap_transaction.pb");
    }

    public final DataStore<ByteStringStoreOuterClass.ByteStringStore> nativeConfigurationDataStore(Context context, CoroutineDispatcher coroutineDispatcher) {
        p.g(context, "context");
        p.g(coroutineDispatcher, "dispatcher");
        return provideByteStringDataStore(context, coroutineDispatcher, "native_configuration.pb");
    }

    public final DataStore<ByteStringStoreOuterClass.ByteStringStore> privacyDataStore(Context context, CoroutineDispatcher coroutineDispatcher) {
        p.g(context, "context");
        p.g(coroutineDispatcher, "dispatcher");
        return provideByteStringDataStore(context, coroutineDispatcher, "privacy.pb");
    }

    public final DataStore<ByteStringStoreOuterClass.ByteStringStore> privacyFsmDataStore(Context context, CoroutineDispatcher coroutineDispatcher) {
        p.g(context, "context");
        p.g(coroutineDispatcher, "dispatcher");
        return provideByteStringDataStore(context, coroutineDispatcher, "privacy_fsm.pb");
    }

    private final NativeConfigurationOuterClass.AdOperationsConfiguration getDefaultAdOperations() {
        AdOperationsConfigurationKt.Dsl.Companion companion = AdOperationsConfigurationKt.Dsl.Companion;
        NativeConfigurationOuterClass.AdOperationsConfiguration.Builder builderNewBuilder = NativeConfigurationOuterClass.AdOperationsConfiguration.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        AdOperationsConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setLoadTimeoutMs(30000);
        dsl_create.setShowTimeoutMs(TrackSelection.TYPE_CUSTOM_BASE);
        dsl_create.setGetTokenTimeoutMs(750);
        return dsl_create._build();
    }

    private final NativeConfigurationOuterClass.RequestPolicy getDefaultRequestPolicy() {
        RequestPolicyKt.Dsl.Companion companion = RequestPolicyKt.Dsl.Companion;
        NativeConfigurationOuterClass.RequestPolicy.Builder builderNewBuilder = NativeConfigurationOuterClass.RequestPolicy.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        RequestPolicyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setRetryPolicy(getDefaultRequestRetryPolicy());
        dsl_create.setTimeoutPolicy(getDefaultRequestTimeoutPolicy());
        return dsl_create._build();
    }

    private final NativeConfigurationOuterClass.RequestRetryPolicy getDefaultRequestRetryPolicy() {
        RequestRetryPolicyKt.Dsl.Companion companion = RequestRetryPolicyKt.Dsl.Companion;
        NativeConfigurationOuterClass.RequestRetryPolicy.Builder builderNewBuilder = NativeConfigurationOuterClass.RequestRetryPolicy.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        RequestRetryPolicyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setMaxDuration(120000);
        dsl_create.setRetryWaitBase(Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE);
        dsl_create.setRetryJitterPct(0.1f);
        dsl_create.setShouldStoreLocally(false);
        dsl_create.setRetryMaxInterval(2500);
        dsl_create.setRetryScalingFactor(2.0f);
        return dsl_create._build();
    }

    private final NativeConfigurationOuterClass.RequestTimeoutPolicy getDefaultRequestTimeoutPolicy() {
        RequestTimeoutPolicyKt.Dsl.Companion companion = RequestTimeoutPolicyKt.Dsl.Companion;
        NativeConfigurationOuterClass.RequestTimeoutPolicy.Builder builderNewBuilder = NativeConfigurationOuterClass.RequestTimeoutPolicy.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        RequestTimeoutPolicyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setConnectTimeoutMs(30000);
        dsl_create.setReadTimeoutMs(30000);
        dsl_create.setWriteTimeoutMs(30000);
        dsl_create.setOverallTimeoutMs(30000);
        return dsl_create._build();
    }

    private final ByteStringDataSource provideByteStringDataSource(DataStore<ByteStringStoreOuterClass.ByteStringStore> dataStore) {
        return new AndroidByteStringDataSource(dataStore);
    }

    private final DataStore<ByteStringStoreOuterClass.ByteStringStore> provideByteStringDataStore(final Context context, CoroutineDispatcher coroutineDispatcher, final String str) {
        return DataStoreFactory.create$default(DataStoreFactory.INSTANCE, new ByteStringSerializer(), null, null, j0.a(coroutineDispatcher.plus(i2.b(null, 1, null))), new a<File>() { // from class: com.unity3d.services.core.di.UnityAdsModule.provideByteStringDataStore.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final File m22invoke() {
                return ContextExtensionsKt.unityAdsDataStoreFile(context, str);
            }
        }, 4, null);
    }

    public final AsyncTokenStorage asyncTokenStorage(TokenStorage tokenStorage, SDKMetricsSender sDKMetricsSender) {
        p.g(tokenStorage, "tokenStorage");
        p.g(sDKMetricsSender, "sdkMetricsSender");
        return new InMemoryAsyncTokenStorage(null, new Handler(Looper.getMainLooper()), sDKMetricsSender, tokenStorage);
    }

    public final ByteStringDataSource auidDataStore(DataStore<ByteStringStoreOuterClass.ByteStringStore> dataStore) {
        p.g(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final NativeConfigurationOuterClass.NativeConfiguration defaultNativeConfiguration() {
        NativeConfigurationKt.Dsl.Companion companion = NativeConfigurationKt.Dsl.Companion;
        NativeConfigurationOuterClass.NativeConfiguration.Builder builderNewBuilder = NativeConfigurationOuterClass.NativeConfiguration.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        NativeConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setAdOperations(getDefaultAdOperations());
        dsl_create.setInitPolicy(getDefaultRequestPolicy());
        dsl_create.setAdPolicy(getDefaultRequestPolicy());
        dsl_create.setOtherPolicy(getDefaultRequestPolicy());
        dsl_create.setOperativeEventPolicy(getDefaultRequestPolicy());
        DiagnosticEventsConfigurationKt.Dsl.Companion companion2 = DiagnosticEventsConfigurationKt.Dsl.Companion;
        NativeConfigurationOuterClass.DiagnosticEventsConfiguration.Builder builderNewBuilder2 = NativeConfigurationOuterClass.DiagnosticEventsConfiguration.newBuilder();
        p.f(builderNewBuilder2, "newBuilder()");
        DiagnosticEventsConfigurationKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setEnabled(true);
        dsl_create2.setMaxBatchSize(10);
        dsl_create2.setMaxBatchIntervalMs(30000);
        dsl_create2.setTtmEnabled(false);
        dsl_create.setDiagnosticEvents(dsl_create2._build());
        return dsl_create._build();
    }

    public final ByteStringDataSource gatewayCacheDataStore(DataStore<ByteStringStoreOuterClass.ByteStringStore> dataStore) {
        p.g(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final DataStore<ByteStringStoreOuterClass.ByteStringStore> gatewayDataStore(Context context, CoroutineDispatcher coroutineDispatcher) {
        p.g(context, "context");
        p.g(coroutineDispatcher, "dispatcher");
        return provideByteStringDataStore(context, coroutineDispatcher, "gateway_cache.pb");
    }

    public final i0 getTokenCoroutineScope(ISDKDispatchers iSDKDispatchers, g0 g0Var, m1 m1Var) {
        p.g(iSDKDispatchers, "dispatchers");
        p.g(g0Var, "errorHandler");
        p.g(m1Var, "parentJob");
        return j0.a(m1Var.plus(iSDKDispatchers.getDefault()).plus(new b("get_token_scope")).plus(g0Var));
    }

    public final ByteStringDataSource iapTransactionDataStore(DataStore<ByteStringStoreOuterClass.ByteStringStore> dataStore) {
        p.g(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final ByteStringDataSource idfiDataStore(DataStore<ByteStringStoreOuterClass.ByteStringStore> dataStore) {
        p.g(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final i0 initCoroutineScope(ISDKDispatchers iSDKDispatchers, g0 g0Var, m1 m1Var) {
        p.g(iSDKDispatchers, "dispatchers");
        p.g(g0Var, "errorHandler");
        p.g(m1Var, "parentJob");
        return j0.a(m1Var.plus(iSDKDispatchers.getDefault()).plus(new b("init_scope")).plus(g0Var));
    }

    public final i0 loadCoroutineScope(ISDKDispatchers iSDKDispatchers, g0 g0Var, m1 m1Var) {
        p.g(iSDKDispatchers, "dispatchers");
        p.g(g0Var, "errorHandler");
        p.g(m1Var, "parentJob");
        return j0.a(m1Var.plus(iSDKDispatchers.getDefault()).plus(new b("load_scope")).plus(g0Var));
    }

    public final MeasurementsService measurementService(Context context, ISDKDispatchers iSDKDispatchers) {
        p.g(context, "context");
        p.g(iSDKDispatchers, "dispatchers");
        return new MeasurementsService(context, iSDKDispatchers, SharedInstances.INSTANCE.getWebViewEventSender());
    }

    public final JsonStorage memoryJsonStorage() {
        return provideJsonStorage(StorageManager.StorageType.MEMORY);
    }

    public final ByteStringDataSource nativeConfigurationDataStore(DataStore<ByteStringStoreOuterClass.ByteStringStore> dataStore) {
        p.g(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final i0 offerwallSignalsCoroutineScope(ISDKDispatchers iSDKDispatchers, g0 g0Var, m1 m1Var) {
        p.g(iSDKDispatchers, "dispatchers");
        p.g(g0Var, "errorHandler");
        p.g(m1Var, "parentJob");
        return j0.a(m1Var.plus(iSDKDispatchers.getDefault()).plus(new b("offerwall_scope")).plus(g0Var));
    }

    public final i0 omidCoroutineScope(ISDKDispatchers iSDKDispatchers, g0 g0Var, m1 m1Var) {
        p.g(iSDKDispatchers, "dispatchers");
        p.g(g0Var, "errorHandler");
        p.g(m1Var, "parentJob");
        return j0.a(m1Var.plus(iSDKDispatchers.getDefault()).plus(new b("omid_scope")).plus(g0Var));
    }

    public final ByteStringDataSource privacyDataStore(DataStore<ByteStringStoreOuterClass.ByteStringStore> dataStore) {
        p.g(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final ByteStringDataSource privacyFsmDataStore(DataStore<ByteStringStoreOuterClass.ByteStringStore> dataStore) {
        p.g(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final JsonStorage privateJsonStorage() {
        return provideJsonStorage(StorageManager.StorageType.PRIVATE);
    }

    public final m1 publicApiJob(final DiagnosticEventRepository diagnosticEventRepository) {
        p.g(diagnosticEventRepository, "diagnosticEventRepository");
        z zVarB = p1.b(null, 1, null);
        zVarB.s(new l<Throwable, s>() { // from class: com.unity3d.services.core.di.UnityAdsModule$publicApiJob$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return s.a;
            }

            public final void invoke(Throwable th) {
                diagnosticEventRepository.flush();
            }
        });
        return zVarB;
    }

    public final JsonStorage publicJsonStorage() {
        return provideJsonStorage(StorageManager.StorageType.PUBLIC);
    }

    public final i0 scarSignalsCoroutineScope(ISDKDispatchers iSDKDispatchers, g0 g0Var, m1 m1Var) {
        p.g(iSDKDispatchers, "dispatchers");
        p.g(g0Var, "errorHandler");
        p.g(m1Var, "parentJob");
        return j0.a(m1Var.plus(iSDKDispatchers.getDefault()).plus(new b("scar_scope")).plus(g0Var));
    }

    public final ISDKDispatchers sdkDispatchers() {
        return new SDKDispatchers();
    }

    public final i0 showCoroutineScope(ISDKDispatchers iSDKDispatchers, g0 g0Var, m1 m1Var) {
        p.g(iSDKDispatchers, "dispatchers");
        p.g(g0Var, "errorHandler");
        p.g(m1Var, "parentJob");
        return j0.a(m1Var.plus(iSDKDispatchers.getDefault()).plus(new b("show_scope")).plus(g0Var));
    }

    public final TopicsService topicsService(Context context, ISDKDispatchers iSDKDispatchers) {
        p.g(context, "context");
        p.g(iSDKDispatchers, "dispatchers");
        return new TopicsService(context, iSDKDispatchers, SharedInstances.INSTANCE.getWebViewEventSender());
    }

    public final i0 transactionCoroutineScope(ISDKDispatchers iSDKDispatchers, g0 g0Var, m1 m1Var) {
        p.g(iSDKDispatchers, "dispatchers");
        p.g(g0Var, "errorHandler");
        p.g(m1Var, "parentJob");
        return j0.a(m1Var.plus(iSDKDispatchers.getDefault()).plus(new b("transaction_scope")).plus(g0Var));
    }

    public final DataStore<UniversalRequestStoreOuterClass.UniversalRequestStore> universalRequestDataStore(final Context context, CoroutineDispatcher coroutineDispatcher) {
        p.g(context, "context");
        p.g(coroutineDispatcher, "dispatcher");
        return DataStoreFactory.create$default(DataStoreFactory.INSTANCE, new UniversalRequestStoreSerializer(), null, null, j0.a(coroutineDispatcher.plus(i2.b(null, 1, null))), new a<File>() { // from class: com.unity3d.services.core.di.UnityAdsModule.universalRequestDataStore.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final File m23invoke() {
                return ContextExtensionsKt.unityAdsDataStoreFile(context, "universal_request.pb");
            }
        }, 4, null);
    }

    public final VolumeChangeMonitor volumeChangeMonitor(VolumeChange volumeChange) {
        p.g(volumeChange, "volumeChange");
        return new VolumeChangeMonitor(SharedInstances.INSTANCE.getWebViewEventSender(), volumeChange);
    }

    public final DataStore<WebviewConfigurationStore.WebViewConfigurationStore> webViewConfigurationDataStore(final Context context, CoroutineDispatcher coroutineDispatcher) {
        p.g(context, "context");
        p.g(coroutineDispatcher, "dispatcher");
        return DataStoreFactory.create$default(DataStoreFactory.INSTANCE, new WebViewConfigurationStoreSerializer(), null, null, j0.a(coroutineDispatcher.plus(i2.b(null, 1, null))), new a<File>() { // from class: com.unity3d.services.core.di.UnityAdsModule.webViewConfigurationDataStore.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final File m24invoke() {
                return ContextExtensionsKt.unityAdsDataStoreFile(context, "webview_config.pb");
            }
        }, 4, null);
    }

    private final JsonStorage provideJsonStorage(StorageManager.StorageType storageType) {
        if (StorageManager.init(ClientProperties.getApplicationContext())) {
            Storage storage = StorageManager.getStorage(storageType);
            p.f(storage, "getStorage(storageType)");
            return storage;
        }
        throw new IllegalStateException("StorageManager failed to initialize".toString());
    }

    public final Context androidContext() {
        Context applicationContext = ClientProperties.getApplicationContext();
        p.f(applicationContext, "getApplicationContext()");
        return applicationContext;
    }

    public final CoroutineDispatcher defaultDispatcher() {
        return u0.a();
    }

    public final CoroutineDispatcher ioDispatcher() {
        return u0.b();
    }

    public final CoroutineDispatcher mainDispatcher() {
        return u0.c();
    }

    public final SDKMetricsSender sdkMetrics() {
        SDKMetricsSender sDKMetrics = SDKMetrics.getInstance();
        p.f(sDKMetrics, "getInstance()");
        return sDKMetrics;
    }

    public final ByteStringDataSource glInfoDataStore(DataStore<ByteStringStoreOuterClass.ByteStringStore> dataStore) {
        p.g(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }
}
