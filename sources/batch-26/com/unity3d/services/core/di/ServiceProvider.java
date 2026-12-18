package com.unity3d.services.core.di;

import android.content.Context;
import androidx.datastore.core.DataMigration;
import androidx.datastore.core.DataStore;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.unity3d.ads.adplayer.AdPlayerScope;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.ads.core.configuration.AlternativeFlowReader;
import com.unity3d.ads.core.configuration.AndroidManifestIntPropertyReader;
import com.unity3d.ads.core.configuration.GameServerIdReader;
import com.unity3d.ads.core.configuration.MediationInitBlobMetadataReader;
import com.unity3d.ads.core.configuration.MediationTraitsMetadataReader;
import com.unity3d.ads.core.data.datasource.AnalyticsDataSource;
import com.unity3d.ads.core.data.datasource.AndroidAnalyticsDataSource;
import com.unity3d.ads.core.data.datasource.AndroidDeveloperConsentDataSource;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidFIdDataSource;
import com.unity3d.ads.core.data.datasource.AndroidFIdExistenceDataSource;
import com.unity3d.ads.core.data.datasource.AndroidLegacyConfigStoreDataSource;
import com.unity3d.ads.core.data.datasource.AndroidLegacyUserConsentDataSource;
import com.unity3d.ads.core.data.datasource.AndroidLifecycleDataSource;
import com.unity3d.ads.core.data.datasource.AndroidLocalCacheDataSource;
import com.unity3d.ads.core.data.datasource.AndroidMediationDataSource;
import com.unity3d.ads.core.data.datasource.AndroidPrivacyDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidStoreDataSource;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.datasource.CacheDataSource;
import com.unity3d.ads.core.data.datasource.DeveloperConsentDataSource;
import com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.FIdDataSource;
import com.unity3d.ads.core.data.datasource.FIdExistenceDataSource;
import com.unity3d.ads.core.data.datasource.FetchGLInfoDataMigration;
import com.unity3d.ads.core.data.datasource.LegacyUserConsentDataSource;
import com.unity3d.ads.core.data.datasource.LifecycleDataSource;
import com.unity3d.ads.core.data.datasource.MediationDataSource;
import com.unity3d.ads.core.data.datasource.PrivacyDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.StoreDataSource;
import com.unity3d.ads.core.data.datasource.TcfDataSource;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource;
import com.unity3d.ads.core.data.manager.AndroidOfferwallManager;
import com.unity3d.ads.core.data.manager.AndroidOmidManager;
import com.unity3d.ads.core.data.manager.AndroidSDKPropertiesManager;
import com.unity3d.ads.core.data.manager.AndroidScarManager;
import com.unity3d.ads.core.data.manager.AndroidStorageManager;
import com.unity3d.ads.core.data.manager.OfferwallManager;
import com.unity3d.ads.core.data.manager.OmidManager;
import com.unity3d.ads.core.data.manager.SDKPropertiesManager;
import com.unity3d.ads.core.data.manager.ScarManager;
import com.unity3d.ads.core.data.manager.StorageManager;
import com.unity3d.ads.core.data.manager.TransactionEventManager;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.AndroidAdRepository;
import com.unity3d.ads.core.data.repository.AndroidCacheRepository;
import com.unity3d.ads.core.data.repository.AndroidCampaignRepository;
import com.unity3d.ads.core.data.repository.AndroidDeveloperConsentRepository;
import com.unity3d.ads.core.data.repository.AndroidDeviceInfoRepository;
import com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.AndroidLegacyUserConsentRepository;
import com.unity3d.ads.core.data.repository.AndroidMediationRepository;
import com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository;
import com.unity3d.ads.core.data.repository.AndroidSessionRepository;
import com.unity3d.ads.core.data.repository.AndroidTcfRepository;
import com.unity3d.ads.core.data.repository.AndroidTransactionEventRepository;
import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeveloperConsentRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.FocusRepository;
import com.unity3d.ads.core.data.repository.LegacyUserConsentRepository;
import com.unity3d.ads.core.data.repository.MediationRepository;
import com.unity3d.ads.core.data.repository.OpenMeasurementRepository;
import com.unity3d.ads.core.data.repository.OperativeEventRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.core.data.repository.TransactionEventRepository;
import com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken;
import com.unity3d.ads.core.domain.AndroidCacheWebViewAssets;
import com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest;
import com.unity3d.ads.core.domain.AndroidGenerateByteStringId;
import com.unity3d.ads.core.domain.AndroidGetAdDataRefreshRequest;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerConfigRequest;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import com.unity3d.ads.core.domain.AndroidGetAdRequest;
import com.unity3d.ads.core.domain.AndroidGetAdRequestPolicy;
import com.unity3d.ads.core.domain.AndroidGetClientInfo;
import com.unity3d.ads.core.domain.AndroidGetInitializationCompletedRequest;
import com.unity3d.ads.core.domain.AndroidGetInitializationData;
import com.unity3d.ads.core.domain.AndroidGetInitializationRequest;
import com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload;
import com.unity3d.ads.core.domain.AndroidGetIsAdActivity;
import com.unity3d.ads.core.domain.AndroidGetLifecycleFlow;
import com.unity3d.ads.core.domain.AndroidGetLimitedSessionToken;
import com.unity3d.ads.core.domain.AndroidGetOpenGLRendererInfo;
import com.unity3d.ads.core.domain.AndroidGetSharedDataTimestamps;
import com.unity3d.ads.core.domain.AndroidGetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.AndroidGetUniversalRequestSharedData;
import com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase;
import com.unity3d.ads.core.domain.AndroidHandleFocusCounters;
import com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse;
import com.unity3d.ads.core.domain.AndroidHandleGatewayInitializationResponse;
import com.unity3d.ads.core.domain.AndroidHandleGatewayUniversalResponse;
import com.unity3d.ads.core.domain.AndroidHandleOpenUrl;
import com.unity3d.ads.core.domain.AndroidHttpClientProvider;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import com.unity3d.ads.core.domain.AndroidLoad;
import com.unity3d.ads.core.domain.AndroidRefresh;
import com.unity3d.ads.core.domain.AndroidRemoveUrlQuery;
import com.unity3d.ads.core.domain.AndroidSendDiagnosticEvent;
import com.unity3d.ads.core.domain.AndroidSendWebViewClientErrorDiagnostics;
import com.unity3d.ads.core.domain.AndroidShow;
import com.unity3d.ads.core.domain.AndroidTestDataInfo;
import com.unity3d.ads.core.domain.AndroidTriggerInitializationCompletedRequest;
import com.unity3d.ads.core.domain.AwaitInitialization;
import com.unity3d.ads.core.domain.BuildHeaderBiddingToken;
import com.unity3d.ads.core.domain.CacheFile;
import com.unity3d.ads.core.domain.CacheWebViewAssets;
import com.unity3d.ads.core.domain.CheckForGameIdAndTestModeChanges;
import com.unity3d.ads.core.domain.CleanAssets;
import com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires;
import com.unity3d.ads.core.domain.CommonAwaitInitialization;
import com.unity3d.ads.core.domain.CommonCacheFile;
import com.unity3d.ads.core.domain.CommonCheckForGameIdAndTestModeChanges;
import com.unity3d.ads.core.domain.CommonCleanAssets;
import com.unity3d.ads.core.domain.CommonCreateFile;
import com.unity3d.ads.core.domain.CommonGetAdObject;
import com.unity3d.ads.core.domain.CommonGetAdPlayer;
import com.unity3d.ads.core.domain.CommonGetCacheDirectory;
import com.unity3d.ads.core.domain.CommonGetFileExtensionFromUrl;
import com.unity3d.ads.core.domain.CommonGetGameId;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.CommonGetInitializationState;
import com.unity3d.ads.core.domain.CommonGetIsFileCache;
import com.unity3d.ads.core.domain.CommonGetWebViewBridgeUseCase;
import com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.CommonSafeCallbackInvoke;
import com.unity3d.ads.core.domain.CommonSetGameId;
import com.unity3d.ads.core.domain.CommonSetInitializationState;
import com.unity3d.ads.core.domain.CommonShouldAllowInitialization;
import com.unity3d.ads.core.domain.CommonTokenNumberProvider;
import com.unity3d.ads.core.domain.CommonValidateGameId;
import com.unity3d.ads.core.domain.CreateFile;
import com.unity3d.ads.core.domain.ExecuteAdViewerRequest;
import com.unity3d.ads.core.domain.GetAdDataRefreshRequest;
import com.unity3d.ads.core.domain.GetAdObject;
import com.unity3d.ads.core.domain.GetAdPlayer;
import com.unity3d.ads.core.domain.GetAdPlayerConfigRequest;
import com.unity3d.ads.core.domain.GetAdRequest;
import com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetByteStringId;
import com.unity3d.ads.core.domain.GetCacheDirectory;
import com.unity3d.ads.core.domain.GetCachedAsset;
import com.unity3d.ads.core.domain.GetClientInfo;
import com.unity3d.ads.core.domain.GetFileExtensionFromUrl;
import com.unity3d.ads.core.domain.GetGameId;
import com.unity3d.ads.core.domain.GetHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetInitRequestPolicy;
import com.unity3d.ads.core.domain.GetInitializationCompletedRequest;
import com.unity3d.ads.core.domain.GetInitializationData;
import com.unity3d.ads.core.domain.GetInitializationRequest;
import com.unity3d.ads.core.domain.GetInitializationRequestPayload;
import com.unity3d.ads.core.domain.GetInitializationState;
import com.unity3d.ads.core.domain.GetIsFileCache;
import com.unity3d.ads.core.domain.GetLatestWebViewConfiguration;
import com.unity3d.ads.core.domain.GetLimitedSessionToken;
import com.unity3d.ads.core.domain.GetOpenGLRendererInfo;
import com.unity3d.ads.core.domain.GetOperativeEventRequestPolicy;
import com.unity3d.ads.core.domain.GetOtherRequestPolicy;
import com.unity3d.ads.core.domain.GetPrivacyUpdateRequest;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetSharedDataTimestamps;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.GetUniversalRequestSharedData;
import com.unity3d.ads.core.domain.GetWebViewBridgeUseCase;
import com.unity3d.ads.core.domain.HandleGatewayAdResponse;
import com.unity3d.ads.core.domain.HandleGatewayInitializationResponse;
import com.unity3d.ads.core.domain.HandleGatewayUniversalResponse;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.HandleOpenUrl;
import com.unity3d.ads.core.domain.HttpClientProvider;
import com.unity3d.ads.core.domain.InitializeBoldSDK;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import com.unity3d.ads.core.domain.Load;
import com.unity3d.ads.core.domain.Refresh;
import com.unity3d.ads.core.domain.RemoveUrlQuery;
import com.unity3d.ads.core.domain.SafeCallbackInvoke;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.SendPrivacyUpdateRequest;
import com.unity3d.ads.core.domain.SendWebViewClientErrorDiagnostics;
import com.unity3d.ads.core.domain.SetGameId;
import com.unity3d.ads.core.domain.SetInitializationState;
import com.unity3d.ads.core.domain.ShouldAllowInitialization;
import com.unity3d.ads.core.domain.Show;
import com.unity3d.ads.core.domain.TokenNumberProvider;
import com.unity3d.ads.core.domain.TriggerInitializationCompletedRequest;
import com.unity3d.ads.core.domain.TriggerInitializeListener;
import com.unity3d.ads.core.domain.ValidateGameId;
import com.unity3d.ads.core.domain.attribution.AndroidAttribution;
import com.unity3d.ads.core.domain.events.AndroidGetTransactionData;
import com.unity3d.ads.core.domain.events.AndroidHandleGatewayEventResponse;
import com.unity3d.ads.core.domain.events.CommonGetTransactionRequest;
import com.unity3d.ads.core.domain.events.CommonUniversalRequestTtlValidator;
import com.unity3d.ads.core.domain.events.DiagnosticEventObserver;
import com.unity3d.ads.core.domain.events.EventObservers;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventBatchRequest;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventRequest;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.domain.events.GetOperativeEventRequest;
import com.unity3d.ads.core.domain.events.GetTransactionData;
import com.unity3d.ads.core.domain.events.GetTransactionRequest;
import com.unity3d.ads.core.domain.events.HandleGatewayEventResponse;
import com.unity3d.ads.core.domain.events.OperativeEventObserver;
import com.unity3d.ads.core.domain.events.TransactionEventObserver;
import com.unity3d.ads.core.domain.events.UniversalRequestEventSender;
import com.unity3d.ads.core.domain.events.UniversalRequestTtlValidator;
import com.unity3d.ads.core.domain.offerwall.GetIsOfferwallAdReady;
import com.unity3d.ads.core.domain.offerwall.LoadOfferwallAd;
import com.unity3d.ads.core.domain.om.AndroidInitializeOMSDK;
import com.unity3d.ads.core.domain.om.AndroidOmFinishSession;
import com.unity3d.ads.core.domain.om.AndroidOmImpressionOccurred;
import com.unity3d.ads.core.domain.om.AndroidOmInteraction;
import com.unity3d.ads.core.domain.om.AndroidOmStartSession;
import com.unity3d.ads.core.domain.om.CommonGetOmData;
import com.unity3d.ads.core.domain.om.CommonIsOMActivated;
import com.unity3d.ads.core.domain.om.GetOmData;
import com.unity3d.ads.core.domain.om.InitializeOMSDK;
import com.unity3d.ads.core.domain.om.IsOMActivated;
import com.unity3d.ads.core.domain.om.OmFinishSession;
import com.unity3d.ads.core.domain.om.OmImpressionOccurred;
import com.unity3d.ads.core.domain.privacy.DeveloperConsentFlattenerRulesUseCase;
import com.unity3d.ads.core.domain.privacy.FlattenerRulesUseCase;
import com.unity3d.ads.core.domain.privacy.LegacyUserConsentFlattenerRulesUseCase;
import com.unity3d.ads.core.domain.scar.AndroidFetchSignalsAndSendUseCase;
import com.unity3d.ads.core.domain.scar.CommonScarEventReceiver;
import com.unity3d.ads.core.domain.scar.FetchSignalsAndSendUseCase;
import com.unity3d.ads.core.domain.scar.GetAndroidTokenEventRequest;
import com.unity3d.ads.core.domain.scar.GetHbTokenEventRequest;
import com.unity3d.ads.core.domain.scar.HandleAndroidGetTokenRequest;
import com.unity3d.ads.core.domain.scar.HandleGetTokenRequest;
import com.unity3d.ads.core.domain.scar.LoadScarAd;
import com.unity3d.ads.core.domain.scar.ScarTimeHackFixer;
import com.unity3d.ads.core.domain.work.BackgroundWorker;
import com.unity3d.ads.core.domain.work.DiagnosticEventRequestWorkModifier;
import com.unity3d.ads.core.domain.work.DownloadPriorityQueue;
import com.unity3d.ads.core.utils.CommonCoroutineTimer;
import com.unity3d.ads.core.utils.CoroutineTimer;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import com.unity3d.ads.datastore.WebviewConfigurationStore;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.services.SDKErrorHandler;
import com.unity3d.services.ads.gmascar.GMA;
import com.unity3d.services.ads.gmascar.GMAScarAdapterBridge;
import com.unity3d.services.ads.gmascar.utils.GMAEventSender;
import com.unity3d.services.ads.measurements.MeasurementsService;
import com.unity3d.services.ads.offerwall.OfferwallAdapterBridge;
import com.unity3d.services.ads.token.AsyncTokenStorage;
import com.unity3d.services.ads.token.InMemoryTokenStorage;
import com.unity3d.services.ads.token.TokenStorage;
import com.unity3d.services.ads.topics.TopicsService;
import com.unity3d.services.core.configuration.ConfigurationReader;
import com.unity3d.services.core.device.VolumeChange;
import com.unity3d.services.core.device.VolumeChangeContentObserver;
import com.unity3d.services.core.device.VolumeChangeMonitor;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.domain.task.ConfigFileFromLocalStorage;
import com.unity3d.services.core.domain.task.InitializeSDK;
import com.unity3d.services.core.domain.task.InitializeStateComplete;
import com.unity3d.services.core.domain.task.InitializeStateConfig;
import com.unity3d.services.core.domain.task.InitializeStateConfigWithLoader;
import com.unity3d.services.core.domain.task.InitializeStateCreate;
import com.unity3d.services.core.domain.task.InitializeStateError;
import com.unity3d.services.core.domain.task.InitializeStateLoadCache;
import com.unity3d.services.core.domain.task.InitializeStateLoadWeb;
import com.unity3d.services.core.domain.task.InitializeStateNetworkError;
import com.unity3d.services.core.domain.task.InitializeStateReset;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.network.core.CronetEngineBuilderFactory;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.domain.CleanupDirectory;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import com.unity3d.services.core.webview.bridge.IEventSender;
import com.unity3d.services.core.webview.bridge.SharedInstances;
import com.unity3d.services.store.StoreMonitor;
import com.unity3d.services.store.StoreWebViewEventSender;
import com.unity3d.services.store.core.GatewayStoreExceptionHandler;
import com.unity3d.services.store.core.StoreEventListenerFactory;
import com.unity3d.services.store.core.StoreExceptionHandler;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import hi.g0;
import hi.h;
import hi.i0;
import hi.m1;
import ih.s;
import kotlin.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import oh.d;
import vh.a;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: ServiceProvider.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ServiceProvider implements IServiceProvider {
    public static final String CDN_CREATIVES_HOST = "cdn-creatives-cf-prd.acquire.unity3dusercontent.com";
    public static final int CDN_CREATIVES_PORT = 443;
    public static final String DATA_STORE_GATEWAY_CACHE = "gateway_cache.pb";
    public static final String DATA_STORE_GL_INFO = "glinfo.pb";
    public static final String DATA_STORE_IAP_TRANSACTION = "iap_transaction.pb";
    public static final String DATA_STORE_NATIVE_CONFIG = "native_configuration.pb";
    public static final String DATA_STORE_PRIVACY = "privacy.pb";
    public static final String DATA_STORE_PRIVACY_FSM = "privacy_fsm.pb";
    public static final String DATA_STORE_UNIVERSAL_REQUEST = "universal_request.pb";
    public static final String DATA_STORE_WEBVIEW_CONFIG = "webview_config.pb";
    public static final String DEFAULT_DISPATCHER = "default_dispatcher";
    public static final String DEV_CONSENT_PRIVACY_RULES = "dev_consent_privacy_rules";
    public static final String GATEWAY_HOST = "gateway.unityads.unity3d.com";
    public static final int GATEWAY_PORT = 443;
    public static final long HTTP_CACHE_DISK_SIZE = 20971520;
    public static final long HTTP_CLIENT_FETCH_TIMEOUT = 500;
    public static final ServiceProvider INSTANCE;
    public static final String IO_DISPATCHER = "io_dispatcher";
    public static final String LEGACY_PRIVACY_RULES = "legacy_privacy_rules";
    public static final String MAIN_DISPATCHER = "main_dispatcher";
    public static final String NAMED_AD_REQ = "ad_req";
    public static final String NAMED_GATEWAY_HTTP_CLIENT = "gateway_http_client";
    public static final String NAMED_GET_TOKEN_SCOPE = "get_token_scope";
    public static final String NAMED_INIT_REQ = "init_req";
    public static final String NAMED_INIT_SCOPE = "init_scope";
    public static final String NAMED_LOAD_SCOPE = "load_scope";
    public static final String NAMED_LOCAL = "local";
    public static final String NAMED_OFFERWALL_SCOPE = "offerwall_scope";
    public static final String NAMED_OMID_SCOPE = "omid_scope";
    public static final String NAMED_OPERATIVE_REQ = "op_event_req";
    public static final String NAMED_OTHER_REQ = "other_req";
    public static final String NAMED_PUBLIC_JOB = "public_job";
    public static final String NAMED_REMOTE = "remote";
    public static final String NAMED_SCAR_SCOPE = "scar_scope";
    public static final String NAMED_SDK = "sdk";
    public static final String NAMED_SHOW_SCOPE = "show_scope";
    public static final String NAMED_TRANSACTION_SCOPE = "transaction_scope";
    public static final String PREF_GL_INFO = "glinfo";
    public static final long SCAR_SIGNALS_FETCH_TIMEOUT = 50000;
    public static final long SCAR_VERSION_FETCH_TIMEOUT = 5000;
    private static final IServicesRegistry serviceRegistry;

    private ServiceProvider() {
    }

    static {
        ServiceProvider serviceProvider = new ServiceProvider();
        INSTANCE = serviceProvider;
        serviceRegistry = serviceProvider.initialize();
    }

    public IServicesRegistry getRegistry() {
        return serviceRegistry;
    }

    public IServicesRegistry initialize() {
        return ServicesRegistryKt.registry(new l<ServicesRegistry, s>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ServicesRegistry) obj);
                return s.a;
            }

            public final void invoke(final ServicesRegistry servicesRegistry) {
                p.g(servicesRegistry, "$this$registry");
                final UnityAdsModule unityAdsModule = new UnityAdsModule();
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class)), b.b(new a<Context>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.1
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final Context m19invoke() {
                        return ClientProperties.getApplicationContext();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.MAIN_DISPATCHER, wh.s.b(CoroutineDispatcher.class)), b.b(new a<CoroutineDispatcher>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public final CoroutineDispatcher invoke() {
                        return unityAdsModule.mainDispatcher();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class)), b.b(new a<CoroutineDispatcher>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public final CoroutineDispatcher invoke() {
                        return unityAdsModule.defaultDispatcher();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.IO_DISPATCHER, wh.s.b(CoroutineDispatcher.class)), b.b(new a<CoroutineDispatcher>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public final CoroutineDispatcher invoke() {
                        return unityAdsModule.ioDispatcher();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class)), b.b(new a<ISDKDispatchers>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final ISDKDispatchers m175invoke() {
                        return unityAdsModule.sdkDispatchers();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SDKMetricsSender.class)), b.b(new a<SDKMetricsSender>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final SDKMetricsSender m186invoke() {
                        return unityAdsModule.sdkMetrics();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_INIT_SCOPE, wh.s.b(i0.class)), ServiceFactoryKt.factoryOf(new a<i0>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final i0 m197invoke() {
                        return unityAdsModule.initCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))), (g0) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_SDK, wh.s.b(g0.class))), (m1) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_PUBLIC_JOB, wh.s.b(m1.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_LOAD_SCOPE, wh.s.b(i0.class)), ServiceFactoryKt.factoryOf(new a<i0>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final i0 m208invoke() {
                        return unityAdsModule.loadCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))), (g0) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_SDK, wh.s.b(g0.class))), (m1) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_PUBLIC_JOB, wh.s.b(m1.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_SHOW_SCOPE, wh.s.b(i0.class)), ServiceFactoryKt.factoryOf(new a<i0>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final i0 m219invoke() {
                        return unityAdsModule.showCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))), (g0) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_SDK, wh.s.b(g0.class))), (m1) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_PUBLIC_JOB, wh.s.b(m1.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_TRANSACTION_SCOPE, wh.s.b(i0.class)), ServiceFactoryKt.factoryOf(new a<i0>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final i0 m20invoke() {
                        return unityAdsModule.transactionCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))), (g0) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_SDK, wh.s.b(g0.class))), (m1) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_PUBLIC_JOB, wh.s.b(m1.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_GET_TOKEN_SCOPE, wh.s.b(i0.class)), ServiceFactoryKt.factoryOf(new a<i0>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.11
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final i0 m31invoke() {
                        return unityAdsModule.getTokenCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))), (g0) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_SDK, wh.s.b(g0.class))), (m1) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_PUBLIC_JOB, wh.s.b(m1.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_SCAR_SCOPE, wh.s.b(i0.class)), ServiceFactoryKt.factoryOf(new a<i0>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.12
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final i0 m42invoke() {
                        return unityAdsModule.scarSignalsCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))), (g0) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_SDK, wh.s.b(g0.class))), (m1) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_PUBLIC_JOB, wh.s.b(m1.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_OFFERWALL_SCOPE, wh.s.b(i0.class)), ServiceFactoryKt.factoryOf(new a<i0>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.13
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final i0 m53invoke() {
                        return unityAdsModule.offerwallSignalsCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))), (g0) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_SDK, wh.s.b(g0.class))), (m1) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_PUBLIC_JOB, wh.s.b(m1.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_OMID_SCOPE, wh.s.b(i0.class)), ServiceFactoryKt.factoryOf(new a<i0>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.14
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final i0 m64invoke() {
                        return unityAdsModule.omidCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))), (g0) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_SDK, wh.s.b(g0.class))), (m1) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_PUBLIC_JOB, wh.s.b(m1.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_PUBLIC_JOB, wh.s.b(m1.class)), ServiceFactoryKt.factoryOf(new a<m1>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.15
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final m1 m75invoke() {
                        return unityAdsModule.publicApiJob((DiagnosticEventRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DiagnosticEventRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.DATA_STORE_GATEWAY_CACHE, wh.s.b(ByteStringDataSource.class)), b.b(new a<ByteStringDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.16
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final ByteStringDataSource m86invoke() {
                        return new AndroidLegacyConfigStoreDataSource((StorageManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(StorageManager.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.DATA_STORE_PRIVACY, wh.s.b(DataStore.class)), b.b(new a<DataStore<ByteStringStoreOuterClass.ByteStringStore>>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.17
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DataStore<ByteStringStoreOuterClass.ByteStringStore> m97invoke() {
                        return unityAdsModule.privacyDataStore((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.IO_DISPATCHER, wh.s.b(CoroutineDispatcher.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.DATA_STORE_PRIVACY, wh.s.b(ByteStringDataSource.class)), b.b(new a<ByteStringDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.18
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final ByteStringDataSource m108invoke() {
                        return unityAdsModule.privacyDataStore((DataStore) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DATA_STORE_PRIVACY, wh.s.b(DataStore.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.DATA_STORE_PRIVACY_FSM, wh.s.b(DataStore.class)), b.b(new a<DataStore<ByteStringStoreOuterClass.ByteStringStore>>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.19
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DataStore<ByteStringStoreOuterClass.ByteStringStore> m119invoke() {
                        return unityAdsModule.privacyFsmDataStore((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.IO_DISPATCHER, wh.s.b(CoroutineDispatcher.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.DATA_STORE_PRIVACY_FSM, wh.s.b(ByteStringDataSource.class)), b.b(new a<ByteStringDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.20
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final ByteStringDataSource m131invoke() {
                        return unityAdsModule.privacyFsmDataStore((DataStore) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DATA_STORE_PRIVACY_FSM, wh.s.b(DataStore.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.DATA_STORE_NATIVE_CONFIG, wh.s.b(DataStore.class)), b.b(new a<DataStore<ByteStringStoreOuterClass.ByteStringStore>>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.21
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DataStore<ByteStringStoreOuterClass.ByteStringStore> m142invoke() {
                        return unityAdsModule.nativeConfigurationDataStore((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.IO_DISPATCHER, wh.s.b(CoroutineDispatcher.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.DATA_STORE_NATIVE_CONFIG, wh.s.b(ByteStringDataSource.class)), b.b(new a<ByteStringDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.22
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final ByteStringDataSource m145invoke() {
                        return unityAdsModule.nativeConfigurationDataStore((DataStore) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DATA_STORE_NATIVE_CONFIG, wh.s.b(DataStore.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.DATA_STORE_GL_INFO, wh.s.b(DataStore.class)), b.b(new a<DataStore<ByteStringStoreOuterClass.ByteStringStore>>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.23
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DataStore<ByteStringStoreOuterClass.ByteStringStore> m146invoke() {
                        return unityAdsModule.glInfoDataStore((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.IO_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (DataMigration) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.PREF_GL_INFO, wh.s.b(DataMigration.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.DATA_STORE_GL_INFO, wh.s.b(ByteStringDataSource.class)), b.b(new a<ByteStringDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.24
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final ByteStringDataSource m147invoke() {
                        return unityAdsModule.glInfoDataStore((DataStore) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DATA_STORE_GL_INFO, wh.s.b(DataStore.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.DATA_STORE_UNIVERSAL_REQUEST, wh.s.b(DataStore.class)), b.b(new a<DataStore<UniversalRequestStoreOuterClass.UniversalRequestStore>>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.25
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DataStore<UniversalRequestStoreOuterClass.UniversalRequestStore> m148invoke() {
                        return unityAdsModule.universalRequestDataStore((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.IO_DISPATCHER, wh.s.b(CoroutineDispatcher.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.DATA_STORE_IAP_TRANSACTION, wh.s.b(DataStore.class)), b.b(new a<DataStore<ByteStringStoreOuterClass.ByteStringStore>>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.26
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DataStore<ByteStringStoreOuterClass.ByteStringStore> m149invoke() {
                        return unityAdsModule.iapTransactionDataStore((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.IO_DISPATCHER, wh.s.b(CoroutineDispatcher.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.DATA_STORE_IAP_TRANSACTION, wh.s.b(ByteStringDataSource.class)), b.b(new a<ByteStringDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.27
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final ByteStringDataSource m150invoke() {
                        return unityAdsModule.iapTransactionDataStore((DataStore) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DATA_STORE_IAP_TRANSACTION, wh.s.b(DataStore.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.DATA_STORE_WEBVIEW_CONFIG, wh.s.b(DataStore.class)), b.b(new a<DataStore<WebviewConfigurationStore.WebViewConfigurationStore>>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.28
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DataStore<WebviewConfigurationStore.WebViewConfigurationStore> m151invoke() {
                        return unityAdsModule.webViewConfigurationDataStore((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.IO_DISPATCHER, wh.s.b(CoroutineDispatcher.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AsyncTokenStorage.class)), b.b(new a<AsyncTokenStorage>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.29
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AsyncTokenStorage m152invoke() {
                        return unityAdsModule.asyncTokenStorage((TokenStorage) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TokenStorage.class))), (SDKMetricsSender) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SDKMetricsSender.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(VolumeChangeMonitor.class)), b.b(new a<VolumeChangeMonitor>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.30
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final VolumeChangeMonitor m154invoke() {
                        return unityAdsModule.volumeChangeMonitor((VolumeChange) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(VolumeChange.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey("PUBLIC", wh.s.b(JsonStorage.class)), b.b(new a<JsonStorage>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.31
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final JsonStorage m155invoke() {
                        return unityAdsModule.publicJsonStorage();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey("PRIVATE", wh.s.b(JsonStorage.class)), b.b(new a<JsonStorage>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.32
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final JsonStorage m156invoke() {
                        return unityAdsModule.privateJsonStorage();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey("MEMORY", wh.s.b(JsonStorage.class)), b.b(new a<JsonStorage>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.33
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final JsonStorage m157invoke() {
                        return unityAdsModule.memoryJsonStorage();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(NativeConfigurationOuterClass.NativeConfiguration.class)), b.b(new a<NativeConfigurationOuterClass.NativeConfiguration>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.34
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final NativeConfigurationOuterClass.NativeConfiguration m158invoke() {
                        return unityAdsModule.defaultNativeConfiguration();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(MeasurementsService.class)), b.b(new a<MeasurementsService>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.35
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final MeasurementsService m159invoke() {
                        return unityAdsModule.measurementService((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TopicsService.class)), b.b(new a<TopicsService>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.36
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final TopicsService m160invoke() {
                        return unityAdsModule.topicsService((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CronetEngineBuilderFactory.class)), b.b(new a<CronetEngineBuilderFactory>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.37
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final CronetEngineBuilderFactory m161invoke() {
                        return new CronetEngineBuilderFactory();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HttpClientProvider.class)), b.b(new a<HttpClientProvider>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.38
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final HttpClientProvider m162invoke() {
                        return new AndroidHttpClientProvider((ConfigFileFromLocalStorage) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ConfigFileFromLocalStorage.class))), (AlternativeFlowReader) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AlternativeFlowReader.class))), (ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))), (Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (CronetEngineBuilderFactory) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CronetEngineBuilderFactory.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (CleanupDirectory) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CleanupDirectory.class))), (MediationTraitsMetadataReader) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(MediationTraitsMetadataReader.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HttpClient.class)), b.b(new a<HttpClient>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.39
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final HttpClient m163invoke() {
                        return (HttpClient) h.f(null, new C00131(servicesRegistry, null), 1, null);
                    }

                    /* JADX INFO: renamed from: com.unity3d.services.core.di.ServiceProvider$initialize$1$39$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: ServiceProvider.kt */
                    @d(c = "com.unity3d.services.core.di.ServiceProvider$initialize$1$39$1", f = "ServiceProvider.kt", l = {444}, m = "invokeSuspend")
                    public static final class C00131 extends SuspendLambda implements vh.p<i0, c<? super HttpClient>, Object> {
                        public final /* synthetic */ ServicesRegistry $this_registry;
                        public int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C00131(ServicesRegistry servicesRegistry, c<? super C00131> cVar) {
                            super(2, cVar);
                            this.$this_registry = servicesRegistry;
                        }

                        public final c<s> create(Object obj, c<?> cVar) {
                            return new C00131(this.$this_registry, cVar);
                        }

                        public final Object invoke(i0 i0Var, c<? super HttpClient> cVar) {
                            return ((C00131) create(i0Var, cVar)).invokeSuspend(s.a);
                        }

                        public final Object invokeSuspend(Object obj) {
                            Object objF = nh.a.f();
                            int i = this.label;
                            if (i != 0) {
                                if (i == 1) {
                                    kotlin.c.b(obj);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                kotlin.c.b(obj);
                                HttpClientProvider httpClientProvider = (HttpClientProvider) this.$this_registry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HttpClientProvider.class)));
                                this.label = 1;
                                obj = HttpClientProvider.DefaultImpls.invoke$default(httpClientProvider, null, this, 1, null);
                                if (obj == objF) {
                                    return objF;
                                }
                            }
                            return obj;
                        }
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_GATEWAY_HTTP_CLIENT, wh.s.b(HttpClient.class)), b.b(new a<HttpClient>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.40
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final HttpClient m165invoke() {
                        return (HttpClient) h.f(null, new C00141(servicesRegistry, null), 1, null);
                    }

                    /* JADX INFO: renamed from: com.unity3d.services.core.di.ServiceProvider$initialize$1$40$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: ServiceProvider.kt */
                    @d(c = "com.unity3d.services.core.di.ServiceProvider$initialize$1$40$1", f = "ServiceProvider.kt", l = {445}, m = "invokeSuspend")
                    public static final class C00141 extends SuspendLambda implements vh.p<i0, c<? super HttpClient>, Object> {
                        public final /* synthetic */ ServicesRegistry $this_registry;
                        public int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C00141(ServicesRegistry servicesRegistry, c<? super C00141> cVar) {
                            super(2, cVar);
                            this.$this_registry = servicesRegistry;
                        }

                        public final c<s> create(Object obj, c<?> cVar) {
                            return new C00141(this.$this_registry, cVar);
                        }

                        public final Object invoke(i0 i0Var, c<? super HttpClient> cVar) {
                            return ((C00141) create(i0Var, cVar)).invokeSuspend(s.a);
                        }

                        public final Object invokeSuspend(Object obj) {
                            Object objF = nh.a.f();
                            int i = this.label;
                            if (i != 0) {
                                if (i == 1) {
                                    kotlin.c.b(obj);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                kotlin.c.b(obj);
                                HttpClientProvider httpClientProvider = (HttpClientProvider) this.$this_registry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HttpClientProvider.class)));
                                Boolean boolA = oh.a.a(true);
                                this.label = 1;
                                obj = httpClientProvider.invoke(boolA, this);
                                if (obj == objF) {
                                    return objF;
                                }
                            }
                            return obj;
                        }
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(MediationTraitsMetadataReader.class)), ServiceFactoryKt.factoryOf(new a<MediationTraitsMetadataReader>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.41
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final MediationTraitsMetadataReader m166invoke() {
                        return new MediationTraitsMetadataReader((JsonStorage) servicesRegistry.resolveService(new ServiceKey("MEMORY", wh.s.b(JsonStorage.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AlternativeFlowReader.class)), b.b(new a<AlternativeFlowReader>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.42
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AlternativeFlowReader m167invoke() {
                        return new AlternativeFlowReader((ConfigurationReader) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ConfigurationReader.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (MediationTraitsMetadataReader) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(MediationTraitsMetadataReader.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TcfDataSource.class)), b.b(new a<TcfDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.43
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final TcfDataSource m168invoke() {
                        return new AndroidTcfDataSource();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TcfRepository.class)), b.b(new a<TcfRepository>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.44
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final TcfRepository m169invoke() {
                        return new AndroidTcfRepository((TcfDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TcfDataSource.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidManifestIntPropertyReader.class)), b.b(new a<AndroidManifestIntPropertyReader>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.45
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AndroidManifestIntPropertyReader m170invoke() {
                        return new AndroidManifestIntPropertyReader((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidTestDataInfo.class)), b.b(new a<AndroidTestDataInfo>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.46
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AndroidTestDataInfo m171invoke() {
                        return new AndroidTestDataInfo((AndroidManifestIntPropertyReader) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidManifestIntPropertyReader.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GameServerIdReader.class)), b.b(new a<GameServerIdReader>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.47
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GameServerIdReader m172invoke() {
                        return new GameServerIdReader((JsonStorage) servicesRegistry.resolveService(new ServiceKey("PUBLIC", wh.s.b(JsonStorage.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(StoreDataSource.class)), b.b(new a<StoreDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.48
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final StoreDataSource m173invoke() {
                        return new AndroidStoreDataSource((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AnalyticsDataSource.class)), b.b(new a<AnalyticsDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.49
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AnalyticsDataSource m174invoke() {
                        return new AndroidAnalyticsDataSource();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeveloperConsentDataSource.class)), b.b(new a<DeveloperConsentDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.50
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DeveloperConsentDataSource m176invoke() {
                        return new AndroidDeveloperConsentDataSource((FlattenerRulesUseCase) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEV_CONSENT_PRIVACY_RULES, wh.s.b(FlattenerRulesUseCase.class))), (JsonStorage) servicesRegistry.resolveService(new ServiceKey("PUBLIC", wh.s.b(JsonStorage.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DynamicDeviceInfoDataSource.class)), b.b(new a<DynamicDeviceInfoDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.51
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DynamicDeviceInfoDataSource m177invoke() {
                        return new AndroidDynamicDeviceInfoDataSource((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (LifecycleDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(LifecycleDataSource.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(LegacyUserConsentDataSource.class)), b.b(new a<LegacyUserConsentDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.52
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final LegacyUserConsentDataSource m178invoke() {
                        return new AndroidLegacyUserConsentDataSource((FlattenerRulesUseCase) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.LEGACY_PRIVACY_RULES, wh.s.b(FlattenerRulesUseCase.class))), (JsonStorage) servicesRegistry.resolveService(new ServiceKey("PRIVATE", wh.s.b(JsonStorage.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(LifecycleDataSource.class)), b.b(new a<LifecycleDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.53
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final LifecycleDataSource m179invoke() {
                        return new AndroidLifecycleDataSource();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_LOCAL, wh.s.b(CacheDataSource.class)), b.b(new a<CacheDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.54
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final CacheDataSource m180invoke() {
                        return new AndroidLocalCacheDataSource((CreateFile) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CreateFile.class))), (GetFileExtensionFromUrl) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetFileExtensionFromUrl.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CreateFile.class)), b.b(new a<CreateFile>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.55
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final CreateFile m181invoke() {
                        return new CommonCreateFile();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetFileExtensionFromUrl.class)), b.b(new a<GetFileExtensionFromUrl>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.56
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetFileExtensionFromUrl m182invoke() {
                        return new CommonGetFileExtensionFromUrl((RemoveUrlQuery) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(RemoveUrlQuery.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(RemoveUrlQuery.class)), b.b(new a<RemoveUrlQuery>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.57
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final RemoveUrlQuery m183invoke() {
                        return new AndroidRemoveUrlQuery();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(MediationDataSource.class)), b.b(new a<MediationDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.58
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final MediationDataSource m184invoke() {
                        return new AndroidMediationDataSource((JsonStorage) servicesRegistry.resolveService(new ServiceKey("MEMORY", wh.s.b(JsonStorage.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(PrivacyDeviceInfoDataSource.class)), b.b(new a<PrivacyDeviceInfoDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.59
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final PrivacyDeviceInfoDataSource m185invoke() {
                        return new AndroidPrivacyDeviceInfoDataSource((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (FIdDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(FIdDataSource.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_REMOTE, wh.s.b(CacheDataSource.class)), b.b(new a<CacheDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.60
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final CacheDataSource m187invoke() {
                        return new AndroidRemoteCacheDataSource((CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.IO_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (CreateFile) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CreateFile.class))), (GetFileExtensionFromUrl) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetFileExtensionFromUrl.class))), (HttpClient) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HttpClient.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(StaticDeviceInfoDataSource.class)), b.b(new a<StaticDeviceInfoDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.61
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final StaticDeviceInfoDataSource m188invoke() {
                        return new AndroidStaticDeviceInfoDataSource((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DATA_STORE_GL_INFO, wh.s.b(ByteStringDataSource.class))), (AnalyticsDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AnalyticsDataSource.class))), (StoreDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(StoreDataSource.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.PREF_GL_INFO, wh.s.b(DataMigration.class)), b.b(new a<DataMigration<ByteStringStoreOuterClass.ByteStringStore>>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.62
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DataMigration<ByteStringStoreOuterClass.ByteStringStore> m189invoke() {
                        return new FetchGLInfoDataMigration((GetOpenGLRendererInfo) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetOpenGLRendererInfo.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(UniversalRequestDataSource.class)), b.b(new a<UniversalRequestDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.63
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final UniversalRequestDataSource m190invoke() {
                        return new UniversalRequestDataSource((DataStore) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DATA_STORE_UNIVERSAL_REQUEST, wh.s.b(DataStore.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(WebviewConfigurationDataSource.class)), b.b(new a<WebviewConfigurationDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.64
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final WebviewConfigurationDataSource m191invoke() {
                        return new WebviewConfigurationDataSource((DataStore) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DATA_STORE_WEBVIEW_CONFIG, wh.s.b(DataStore.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OmidManager.class)), b.b(new a<OmidManager>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.65
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final OmidManager m192invoke() {
                        return new AndroidOmidManager();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SDKPropertiesManager.class)), b.b(new a<SDKPropertiesManager>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.66
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final SDKPropertiesManager m193invoke() {
                        return new AndroidSDKPropertiesManager();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(StorageManager.class)), b.b(new a<StorageManager>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.67
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final StorageManager m194invoke() {
                        return new AndroidStorageManager();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TransactionEventManager.class)), b.b(new a<TransactionEventManager>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.68
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final TransactionEventManager m195invoke() {
                        return new TransactionEventManager((i0) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_TRANSACTION_SCOPE, wh.s.b(i0.class))), (StoreMonitor) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(StoreMonitor.class))), (GetTransactionData) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetTransactionData.class))), (GetTransactionRequest) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetTransactionRequest.class))), (TransactionEventRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TransactionEventRepository.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DATA_STORE_IAP_TRANSACTION, wh.s.b(ByteStringDataSource.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AdRepository.class)), b.b(new a<AdRepository>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.69
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AdRepository m196invoke() {
                        return new AndroidAdRepository();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CacheRepository.class)), b.b(new a<CacheRepository>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.70
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final CacheRepository m198invoke() {
                        return new AndroidCacheRepository((CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.IO_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (GetCacheDirectory) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetCacheDirectory.class))), (CacheDataSource) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_LOCAL, wh.s.b(CacheDataSource.class))), (CacheDataSource) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_REMOTE, wh.s.b(CacheDataSource.class))), (Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (CleanupDirectory) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CleanupDirectory.class))), (DownloadPriorityQueue) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DownloadPriorityQueue.class))), (CreateFile) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CreateFile.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetCacheDirectory.class)), b.b(new a<GetCacheDirectory>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.71
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetCacheDirectory m199invoke() {
                        return new CommonGetCacheDirectory();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CampaignRepository.class)), b.b(new a<CampaignRepository>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.72
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final CampaignRepository m200invoke() {
                        return new AndroidCampaignRepository((GetSharedDataTimestamps) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetSharedDataTimestamps.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeveloperConsentRepository.class)), b.b(new a<DeveloperConsentRepository>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.73
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DeveloperConsentRepository m201invoke() {
                        return new AndroidDeveloperConsentRepository((DeveloperConsentDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeveloperConsentDataSource.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeviceInfoRepository.class)), b.b(new a<DeviceInfoRepository>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.74
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DeviceInfoRepository m202invoke() {
                        return new AndroidDeviceInfoRepository((StaticDeviceInfoDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(StaticDeviceInfoDataSource.class))), (DynamicDeviceInfoDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DynamicDeviceInfoDataSource.class))), (PrivacyDeviceInfoDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(PrivacyDeviceInfoDataSource.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DiagnosticEventRepository.class)), b.b(new a<DiagnosticEventRepository>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.75
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DiagnosticEventRepository m203invoke() {
                        return new AndroidDiagnosticEventRepository((CoroutineTimer) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CoroutineTimer.class))), (GetDiagnosticEventRequest) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetDiagnosticEventRequest.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(LegacyUserConsentRepository.class)), b.b(new a<LegacyUserConsentRepository>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.76
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final LegacyUserConsentRepository m204invoke() {
                        return new AndroidLegacyUserConsentRepository((LegacyUserConsentDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(LegacyUserConsentDataSource.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(MediationRepository.class)), b.b(new a<MediationRepository>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.77
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final MediationRepository m205invoke() {
                        return new AndroidMediationRepository((MediationDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(MediationDataSource.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OpenMeasurementRepository.class)), b.b(new a<OpenMeasurementRepository>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.78
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final OpenMeasurementRepository m206invoke() {
                        return new AndroidOpenMeasurementRepository((CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.MAIN_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (OmidManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OmidManager.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class)), b.b(new a<SessionRepository>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.79
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final SessionRepository m207invoke() {
                        return new AndroidSessionRepository((ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DATA_STORE_GATEWAY_CACHE, wh.s.b(ByteStringDataSource.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DATA_STORE_PRIVACY, wh.s.b(ByteStringDataSource.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DATA_STORE_PRIVACY_FSM, wh.s.b(ByteStringDataSource.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DATA_STORE_NATIVE_CONFIG, wh.s.b(ByteStringDataSource.class))), (NativeConfigurationOuterClass.NativeConfiguration) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(NativeConfigurationOuterClass.NativeConfiguration.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.IO_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TransactionEventRepository.class)), b.b(new a<TransactionEventRepository>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.80
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final TransactionEventRepository m209invoke() {
                        return new AndroidTransactionEventRepository();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OperativeEventRepository.class)), b.b(new a<OperativeEventRepository>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.81
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final OperativeEventRepository m210invoke() {
                        return new OperativeEventRepository();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ExecuteAdViewerRequest.class)), b.b(new a<ExecuteAdViewerRequest>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.82
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final ExecuteAdViewerRequest m211invoke() {
                        return new AndroidExecuteAdViewerRequest((CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.IO_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (HttpClient) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HttpClient.class))), (GetCachedAsset) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetCachedAsset.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetByteStringId.class)), b.b(new a<GetByteStringId>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.83
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetByteStringId m212invoke() {
                        return new AndroidGenerateByteStringId();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HandleOpenUrl.class)), b.b(new a<HandleOpenUrl>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.84
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final HandleOpenUrl m213invoke() {
                        return new AndroidHandleOpenUrl((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Refresh.class)), b.b(new a<Refresh>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.85
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final Refresh m214invoke() {
                        return new AndroidRefresh((CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (GetAdDataRefreshRequest) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetAdDataRefreshRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_AD_REQ, wh.s.b(GetRequestPolicy.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GatewayClient.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class)), b.b(new a<SendDiagnosticEvent>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.86
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final SendDiagnosticEvent m215invoke() {
                        return new AndroidSendDiagnosticEvent((DiagnosticEventRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DiagnosticEventRepository.class))), (GetDiagnosticEventRequest) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetDiagnosticEventRequest.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendWebViewClientErrorDiagnostics.class)), b.b(new a<SendWebViewClientErrorDiagnostics>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.87
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final SendWebViewClientErrorDiagnostics m216invoke() {
                        return new AndroidSendWebViewClientErrorDiagnostics((SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Show.class)), b.b(new a<Show>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.88
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final Show m217invoke() {
                        return new AndroidShow((AdRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AdRepository.class))), (GameServerIdReader) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GameServerIdReader.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CacheFile.class)), b.b(new a<CacheFile>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.89
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final CacheFile m218invoke() {
                        return new CommonCacheFile((CacheRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CacheRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CleanAssets.class)), b.b(new a<CleanAssets>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.90
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final CleanAssets m220invoke() {
                        return new CommonCleanAssets((CacheRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CacheRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetAdObject.class)), b.b(new a<GetAdObject>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.91
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetAdObject m221invoke() {
                        return new CommonGetAdObject((AdRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AdRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetHeaderBiddingToken.class)), ServiceFactoryKt.factoryOf(new a<GetHeaderBiddingToken>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.92
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetHeaderBiddingToken m222invoke() {
                        return new CommonGetHeaderBiddingToken((BuildHeaderBiddingToken) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(BuildHeaderBiddingToken.class))), (FetchSignalsAndSendUseCase) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(FetchSignalsAndSendUseCase.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(BuildHeaderBiddingToken.class)), ServiceFactoryKt.factoryOf(new a<BuildHeaderBiddingToken>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.93
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final BuildHeaderBiddingToken m223invoke() {
                        return new AndroidBuildHeaderBiddingToken((GetByteStringId) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetByteStringId.class))), (GetClientInfo) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetClientInfo.class))), (GetSharedDataTimestamps) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetSharedDataTimestamps.class))), (GetLimitedSessionToken) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetLimitedSessionToken.class))), (GetInitializationData) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetInitializationData.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeviceInfoRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CampaignRepository.class))), (TcfRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TcfRepository.class))), (AndroidTestDataInfo) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidTestDataInfo.class))), (OfferwallManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OfferwallManager.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TokenNumberProvider.class)), ServiceFactoryKt.factoryOf(new a<TokenNumberProvider>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.94
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final TokenNumberProvider m224invoke() {
                        return new CommonTokenNumberProvider((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetInitializationData.class)), b.b(new a<GetInitializationData>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.95
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetInitializationData m225invoke() {
                        return new AndroidGetInitializationData((GetInitializationRequestPayload) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetInitializationRequestPayload.class))), (GetUniversalRequestSharedData) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetUniversalRequestSharedData.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(MediationInitBlobMetadataReader.class)), ServiceFactoryKt.factoryOf(new a<MediationInitBlobMetadataReader>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.96
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final MediationInitBlobMetadataReader m226invoke() {
                        return new MediationInitBlobMetadataReader((JsonStorage) servicesRegistry.resolveService(new ServiceKey("MEMORY", wh.s.b(JsonStorage.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetInitializationRequestPayload.class)), b.b(new a<GetInitializationRequestPayload>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.97
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetInitializationRequestPayload m227invoke() {
                        return new AndroidGetInitializationRequestPayload((GetClientInfo) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetClientInfo.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeviceInfoRepository.class))), (LegacyUserConsentRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(LegacyUserConsentRepository.class))), (MediationInitBlobMetadataReader) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(MediationInitBlobMetadataReader.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetInitializationState.class)), b.b(new a<GetInitializationState>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.98
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetInitializationState m228invoke() {
                        return new CommonGetInitializationState((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (SDKPropertiesManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SDKPropertiesManager.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetIsFileCache.class)), b.b(new a<GetIsFileCache>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.99
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetIsFileCache m229invoke() {
                        return new CommonGetIsFileCache((CacheRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CacheRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SetInitializationState.class)), b.b(new a<SetInitializationState>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.100
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final SetInitializationState m21invoke() {
                        return new CommonSetInitializationState((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (SDKPropertiesManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SDKPropertiesManager.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_AD_REQ, wh.s.b(GetRequestPolicy.class)), b.b(new a<GetRequestPolicy>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.101
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetRequestPolicy m22invoke() {
                        return new AndroidGetAdRequestPolicy((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetAdDataRefreshRequest.class)), b.b(new a<GetAdDataRefreshRequest>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.102
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetAdDataRefreshRequest m23invoke() {
                        return new AndroidGetAdDataRefreshRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetUniversalRequestForPayLoad.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeviceInfoRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CampaignRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetAdPlayerConfigRequest.class)), b.b(new a<GetAdPlayerConfigRequest>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.103
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetAdPlayerConfigRequest m24invoke() {
                        return new AndroidGetAdPlayerConfigRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetUniversalRequestForPayLoad.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidGetAdPlayerContext.class)), b.b(new a<AndroidGetAdPlayerContext>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.104
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AndroidGetAdPlayerContext m25invoke() {
                        return new AndroidGetAdPlayerContext((DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeviceInfoRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetAdRequest.class)), b.b(new a<GetAdRequest>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.105
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetAdRequest m26invoke() {
                        return new AndroidGetAdRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetUniversalRequestForPayLoad.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeviceInfoRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CampaignRepository.class))), (WebviewConfigurationDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(WebviewConfigurationDataSource.class))), (TcfRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TcfRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetHbTokenEventRequest.class)), b.b(new a<GetHbTokenEventRequest>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.106
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetHbTokenEventRequest m27invoke() {
                        return new GetAndroidTokenEventRequest();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CommonScarEventReceiver.class)), b.b(new a<CommonScarEventReceiver>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.107
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final CommonScarEventReceiver m28invoke() {
                        return new CommonScarEventReceiver((i0) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_SCAR_SCOPE, wh.s.b(i0.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GMAScarAdapterBridge.class)), b.b(new a<GMAScarAdapterBridge>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.108
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GMAScarAdapterBridge m29invoke() {
                        GMAScarAdapterBridge bridge = GMA.getInstance(new GMAEventSender((IEventSender) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CommonScarEventReceiver.class))))).getBridge();
                        p.f(bridge, "getInstance(GMAEventSend…EventReceiver>())).bridge");
                        return bridge;
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ScarTimeHackFixer.class)), b.b(new a<ScarTimeHackFixer>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.109
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final ScarTimeHackFixer m30invoke() {
                        return new ScarTimeHackFixer((SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ScarManager.class)), b.b(new a<ScarManager>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.110
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final ScarManager m32invoke() {
                        return new AndroidScarManager((CommonScarEventReceiver) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CommonScarEventReceiver.class))), (GMAScarAdapterBridge) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GMAScarAdapterBridge.class))), (ScarTimeHackFixer) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ScarTimeHackFixer.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(FetchSignalsAndSendUseCase.class)), b.b(new a<FetchSignalsAndSendUseCase>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.111
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final FetchSignalsAndSendUseCase m33invoke() {
                        return new AndroidFetchSignalsAndSendUseCase((i0) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_SCAR_SCOPE, wh.s.b(i0.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (ScarManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ScarManager.class))), (HandleGetTokenRequest) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HandleGetTokenRequest.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(LoadScarAd.class)), b.b(new a<LoadScarAd>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.112
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final LoadScarAd m34invoke() {
                        return new LoadScarAd((ScarManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ScarManager.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HandleGetTokenRequest.class)), b.b(new a<HandleGetTokenRequest>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.113
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final HandleGetTokenRequest m35invoke() {
                        return new HandleAndroidGetTokenRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetUniversalRequestForPayLoad.class))), (GetHbTokenEventRequest) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetHbTokenEventRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_OTHER_REQ, wh.s.b(GetRequestPolicy.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GatewayClient.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetClientInfo.class)), b.b(new a<GetClientInfo>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.114
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetClientInfo m36invoke() {
                        return new AndroidGetClientInfo((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (MediationRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(MediationRepository.class))), (OmidManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OmidManager.class))), (ScarManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ScarManager.class))), (OfferwallManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OfferwallManager.class))), (FIdExistenceDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(FIdExistenceDataSource.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetInitializationCompletedRequest.class)), b.b(new a<GetInitializationCompletedRequest>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.115
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetInitializationCompletedRequest m37invoke() {
                        return new AndroidGetInitializationCompletedRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetUniversalRequestForPayLoad.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeviceInfoRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetInitializationRequest.class)), b.b(new a<GetInitializationRequest>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.116
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetInitializationRequest m38invoke() {
                        return new AndroidGetInitializationRequest((GetInitializationRequestPayload) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetInitializationRequestPayload.class))), (GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetUniversalRequestForPayLoad.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetLimitedSessionToken.class)), b.b(new a<GetLimitedSessionToken>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.117
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetLimitedSessionToken m39invoke() {
                        return new AndroidGetLimitedSessionToken((DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeviceInfoRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (MediationRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(MediationRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetOpenGLRendererInfo.class)), b.b(new a<GetOpenGLRendererInfo>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.118
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetOpenGLRendererInfo m40invoke() {
                        return new AndroidGetOpenGLRendererInfo((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetSharedDataTimestamps.class)), b.b(new a<GetSharedDataTimestamps>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.119
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetSharedDataTimestamps m41invoke() {
                        return new AndroidGetSharedDataTimestamps();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetUniversalRequestForPayLoad.class)), b.b(new a<GetUniversalRequestForPayLoad>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.120
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetUniversalRequestForPayLoad m43invoke() {
                        return new AndroidGetUniversalRequestForPayLoad((GetUniversalRequestSharedData) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetUniversalRequestSharedData.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetUniversalRequestSharedData.class)), b.b(new a<GetUniversalRequestSharedData>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.121
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetUniversalRequestSharedData m44invoke() {
                        return new AndroidGetUniversalRequestSharedData((GetSharedDataTimestamps) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetSharedDataTimestamps.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeviceInfoRepository.class))), (GetLimitedSessionToken) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetLimitedSessionToken.class))), (DeveloperConsentRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeveloperConsentRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetCachedAsset.class)), b.b(new a<GetCachedAsset>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.122
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetCachedAsset m45invoke() {
                        return new GetCachedAsset((CacheRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CacheRepository.class))), (Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (CacheWebViewAssets) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CacheWebViewAssets.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetWebViewBridgeUseCase.class)), b.b(new a<GetWebViewBridgeUseCase>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.123
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetWebViewBridgeUseCase m46invoke() {
                        return new CommonGetWebViewBridgeUseCase((CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_INIT_REQ, wh.s.b(GetRequestPolicy.class)), b.b(new a<GetRequestPolicy>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.124
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetRequestPolicy m47invoke() {
                        return new GetInitRequestPolicy((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetLatestWebViewConfiguration.class)), b.b(new a<GetLatestWebViewConfiguration>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.125
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetLatestWebViewConfiguration m48invoke() {
                        return new GetLatestWebViewConfiguration((WebviewConfigurationDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(WebviewConfigurationDataSource.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_OPERATIVE_REQ, wh.s.b(GetRequestPolicy.class)), b.b(new a<GetRequestPolicy>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.126
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetRequestPolicy m49invoke() {
                        return new GetOperativeEventRequestPolicy((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_OTHER_REQ, wh.s.b(GetRequestPolicy.class)), b.b(new a<GetRequestPolicy>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.127
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetRequestPolicy m50invoke() {
                        return new GetOtherRequestPolicy((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetPrivacyUpdateRequest.class)), b.b(new a<GetPrivacyUpdateRequest>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.128
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetPrivacyUpdateRequest m51invoke() {
                        return new GetPrivacyUpdateRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetUniversalRequestForPayLoad.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HandleGatewayInitializationResponse.class)), b.b(new a<HandleGatewayInitializationResponse>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.129
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final HandleGatewayInitializationResponse m52invoke() {
                        return new AndroidHandleGatewayInitializationResponse((TransactionEventManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TransactionEventManager.class))), (TriggerInitializationCompletedRequest) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TriggerInitializationCompletedRequest.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (i0) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_INIT_SCOPE, wh.s.b(i0.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HandleGatewayUniversalResponse.class)), b.b(new a<HandleGatewayUniversalResponse>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.130
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final HandleGatewayUniversalResponse m54invoke() {
                        return new AndroidHandleGatewayUniversalResponse((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeviceInfoRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeBoldSDK.class)), b.b(new a<InitializeBoldSDK>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.131
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final InitializeBoldSDK m55invoke() {
                        return new AndroidInitializeBoldSDK((CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (InitializeOMSDK) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeOMSDK.class))), (GetInitializationRequest) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetInitializationRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_INIT_REQ, wh.s.b(GetRequestPolicy.class))), (CleanAssets) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CleanAssets.class))), (HandleGatewayInitializationResponse) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HandleGatewayInitializationResponse.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GatewayClient.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (EventObservers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(EventObservers.class))), (TriggerInitializeListener) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TriggerInitializeListener.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))), (DiagnosticEventRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DiagnosticEventRepository.class))), (StorageManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(StorageManager.class))), (ConfigurationReader) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ConfigurationReader.class))), (SDKPropertiesManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SDKPropertiesManager.class))), (GetGameId) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetGameId.class))), (AndroidHandleFocusCounters) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidHandleFocusCounters.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(LegacyShowUseCase.class)), ServiceFactoryKt.factoryOf(new a<LegacyShowUseCase>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.132
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final LegacyShowUseCase m56invoke() {
                        return new LegacyShowUseCase((Show) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Show.class))), (AdRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AdRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))), (GetOperativeEventApi) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetOperativeEventApi.class))), (GetInitializationState) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetInitializationState.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (SafeCallbackInvoke) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SafeCallbackInvoke.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendPrivacyUpdateRequest.class)), b.b(new a<SendPrivacyUpdateRequest>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.133
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final SendPrivacyUpdateRequest m57invoke() {
                        return new SendPrivacyUpdateRequest((GetPrivacyUpdateRequest) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetPrivacyUpdateRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_OTHER_REQ, wh.s.b(GetRequestPolicy.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GatewayClient.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TriggerInitializationCompletedRequest.class)), b.b(new a<TriggerInitializationCompletedRequest>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.134
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final TriggerInitializationCompletedRequest m58invoke() {
                        return new AndroidTriggerInitializationCompletedRequest((GetInitializationCompletedRequest) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetInitializationCompletedRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_INIT_REQ, wh.s.b(GetRequestPolicy.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GatewayClient.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TriggerInitializeListener.class)), b.b(new a<TriggerInitializeListener>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.135
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final TriggerInitializeListener m59invoke() {
                        return new TriggerInitializeListener((CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.MAIN_DISPATCHER, wh.s.b(CoroutineDispatcher.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DiagnosticEventObserver.class)), b.b(new a<DiagnosticEventObserver>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.136
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DiagnosticEventObserver m60invoke() {
                        return new DiagnosticEventObserver((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetUniversalRequestForPayLoad.class))), (GetDiagnosticEventBatchRequest) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetDiagnosticEventBatchRequest.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (DiagnosticEventRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DiagnosticEventRepository.class))), (UniversalRequestDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(UniversalRequestDataSource.class))), (BackgroundWorker) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(BackgroundWorker.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(EventObservers.class)), b.b(new a<EventObservers>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.137
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final EventObservers m61invoke() {
                        return new EventObservers((OperativeEventObserver) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OperativeEventObserver.class))), (DiagnosticEventObserver) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DiagnosticEventObserver.class))), (TransactionEventObserver) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TransactionEventObserver.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetTransactionData.class)), b.b(new a<GetTransactionData>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.138
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetTransactionData m62invoke() {
                        return new AndroidGetTransactionData((GetByteStringId) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetByteStringId.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetTransactionRequest.class)), b.b(new a<GetTransactionRequest>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.139
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetTransactionRequest m63invoke() {
                        return new CommonGetTransactionRequest((DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeviceInfoRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetDiagnosticEventBatchRequest.class)), b.b(new a<GetDiagnosticEventBatchRequest>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.140
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetDiagnosticEventBatchRequest m65invoke() {
                        return new GetDiagnosticEventBatchRequest();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetDiagnosticEventRequest.class)), b.b(new a<GetDiagnosticEventRequest>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.141
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetDiagnosticEventRequest m66invoke() {
                        return new GetDiagnosticEventRequest((GetSharedDataTimestamps) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetSharedDataTimestamps.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetOperativeEventApi.class)), b.b(new a<GetOperativeEventApi>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.142
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetOperativeEventApi m67invoke() {
                        return new GetOperativeEventApi((OperativeEventRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OperativeEventRepository.class))), (GetOperativeEventRequest) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetOperativeEventRequest.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetOperativeEventRequest.class)), b.b(new a<GetOperativeEventRequest>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.143
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetOperativeEventRequest m68invoke() {
                        return new GetOperativeEventRequest((GetByteStringId) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetByteStringId.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeviceInfoRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CampaignRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HandleGatewayEventResponse.class)), b.b(new a<HandleGatewayEventResponse>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.144
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final HandleGatewayEventResponse m69invoke() {
                        return new AndroidHandleGatewayEventResponse();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OperativeEventObserver.class)), b.b(new a<OperativeEventObserver>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.145
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final OperativeEventObserver m70invoke() {
                        return new OperativeEventObserver((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetUniversalRequestForPayLoad.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (OperativeEventRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OperativeEventRepository.class))), (UniversalRequestDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(UniversalRequestDataSource.class))), (BackgroundWorker) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(BackgroundWorker.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TransactionEventObserver.class)), b.b(new a<TransactionEventObserver>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.146
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final TransactionEventObserver m71invoke() {
                        return new TransactionEventObserver((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetUniversalRequestForPayLoad.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (TransactionEventRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TransactionEventRepository.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GatewayClient.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_OTHER_REQ, wh.s.b(GetRequestPolicy.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DATA_STORE_IAP_TRANSACTION, wh.s.b(ByteStringDataSource.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(UniversalRequestTtlValidator.class)), b.b(new a<UniversalRequestTtlValidator>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.147
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final UniversalRequestTtlValidator m72invoke() {
                        return new CommonUniversalRequestTtlValidator();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(UniversalRequestEventSender.class)), b.b(new a<UniversalRequestEventSender>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.148
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final UniversalRequestEventSender m73invoke() {
                        return new UniversalRequestEventSender((GatewayClient) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GatewayClient.class))), (HandleGatewayEventResponse) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HandleGatewayEventResponse.class))), (UniversalRequestTtlValidator) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(UniversalRequestTtlValidator.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OmFinishSession.class)), b.b(new a<OmFinishSession>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.149
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final OmFinishSession m74invoke() {
                        return new AndroidOmFinishSession((OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OpenMeasurementRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OmImpressionOccurred.class)), b.b(new a<OmImpressionOccurred>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.150
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final OmImpressionOccurred m76invoke() {
                        return new AndroidOmImpressionOccurred((OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OpenMeasurementRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidOmInteraction.class)), b.b(new a<AndroidOmInteraction>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.151
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AndroidOmInteraction m77invoke() {
                        return new AndroidOmStartSession((OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OpenMeasurementRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetOmData.class)), b.b(new a<GetOmData>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.152
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetOmData m78invoke() {
                        return new CommonGetOmData((OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OpenMeasurementRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(IsOMActivated.class)), b.b(new a<IsOMActivated>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.153
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final IsOMActivated m79invoke() {
                        return new CommonIsOMActivated((OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OpenMeasurementRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeOMSDK.class)), b.b(new a<InitializeOMSDK>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.154
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final InitializeOMSDK m80invoke() {
                        return new AndroidInitializeOMSDK((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OpenMeasurementRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.DEV_CONSENT_PRIVACY_RULES, wh.s.b(FlattenerRulesUseCase.class)), b.b(new a<FlattenerRulesUseCase>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.155
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final FlattenerRulesUseCase m81invoke() {
                        return new DeveloperConsentFlattenerRulesUseCase();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.LEGACY_PRIVACY_RULES, wh.s.b(FlattenerRulesUseCase.class)), b.b(new a<FlattenerRulesUseCase>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.156
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final FlattenerRulesUseCase m82invoke() {
                        return new LegacyUserConsentFlattenerRulesUseCase();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(BackgroundWorker.class)), b.b(new a<BackgroundWorker>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.157
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final BackgroundWorker m83invoke() {
                        return new BackgroundWorker((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DiagnosticEventRequestWorkModifier.class)), b.b(new a<DiagnosticEventRequestWorkModifier>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.158
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DiagnosticEventRequestWorkModifier m84invoke() {
                        return new DiagnosticEventRequestWorkModifier((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (LifecycleDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(LifecycleDataSource.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GatewayClient.class)), b.b(new a<GatewayClient>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.159
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GatewayClient m85invoke() {
                        return new CommonGatewayClient((HttpClient) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_GATEWAY_HTTP_CLIENT, wh.s.b(HttpClient.class))), (HandleGatewayUniversalResponse) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HandleGatewayUniversalResponse.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ServiceProvider.NAMED_SDK, wh.s.b(g0.class)), b.b(new a<g0>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.160
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final g0 m87invoke() {
                        return new SDKErrorHandler((CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.IO_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (AlternativeFlowReader) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AlternativeFlowReader.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))), (SDKMetricsSender) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SDKMetricsSender.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TokenStorage.class)), b.b(new a<TokenStorage>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.161
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final TokenStorage m88invoke() {
                        return new InMemoryTokenStorage();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(VolumeChange.class)), b.b(new a<VolumeChange>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.162
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final VolumeChange m89invoke() {
                        return new VolumeChangeContentObserver();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ConfigFileFromLocalStorage.class)), b.b(new a<ConfigFileFromLocalStorage>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.163
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final ConfigFileFromLocalStorage m90invoke() {
                        return new ConfigFileFromLocalStorage((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeSDK.class)), b.b(new a<InitializeSDK>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.164
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final InitializeSDK m91invoke() {
                        return new InitializeSDK((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))), (ConfigFileFromLocalStorage) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ConfigFileFromLocalStorage.class))), (InitializeStateReset) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateReset.class))), (InitializeStateError) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateError.class))), (InitializeStateConfig) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateConfig.class))), (InitializeStateCreate) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateCreate.class))), (InitializeStateLoadCache) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateLoadCache.class))), (InitializeStateLoadWeb) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateLoadWeb.class))), (InitializeStateComplete) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateComplete.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateComplete.class)), b.b(new a<InitializeStateComplete>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.165
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final InitializeStateComplete m92invoke() {
                        return new InitializeStateComplete((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateConfig.class)), b.b(new a<InitializeStateConfig>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.166
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final InitializeStateConfig m93invoke() {
                        return new InitializeStateConfig((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))), (InitializeStateConfigWithLoader) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateConfigWithLoader.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateConfigWithLoader.class)), b.b(new a<InitializeStateConfigWithLoader>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.167
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final InitializeStateConfigWithLoader m94invoke() {
                        return new InitializeStateConfigWithLoader((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))), (InitializeStateNetworkError) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateNetworkError.class))), (TokenStorage) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(TokenStorage.class))), (SDKMetricsSender) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SDKMetricsSender.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateCreate.class)), b.b(new a<InitializeStateCreate>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.168
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final InitializeStateCreate m95invoke() {
                        return new InitializeStateCreate((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateError.class)), b.b(new a<InitializeStateError>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.169
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final InitializeStateError m96invoke() {
                        return new InitializeStateError((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateLoadCache.class)), b.b(new a<InitializeStateLoadCache>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.170
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final InitializeStateLoadCache m98invoke() {
                        return new InitializeStateLoadCache((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateLoadWeb.class)), b.b(new a<InitializeStateLoadWeb>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.171
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final InitializeStateLoadWeb m99invoke() {
                        return new InitializeStateLoadWeb((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))), (InitializeStateNetworkError) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateNetworkError.class))), (HttpClient) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HttpClient.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateReset.class)), b.b(new a<InitializeStateReset>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.172
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final InitializeStateReset m100invoke() {
                        return new InitializeStateReset((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(StoreMonitor.class)), b.b(new a<StoreMonitor>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.173
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final StoreMonitor m101invoke() {
                        return new StoreMonitor((StoreExceptionHandler) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(StoreExceptionHandler.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(StoreWebViewEventSender.class)), b.b(new a<StoreWebViewEventSender>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.174
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final StoreWebViewEventSender m102invoke() {
                        return new StoreWebViewEventSender((IEventSender) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(IEventSender.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(StoreExceptionHandler.class)), b.b(new a<StoreExceptionHandler>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.175
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final StoreExceptionHandler m103invoke() {
                        return new GatewayStoreExceptionHandler();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(StoreEventListenerFactory.class)), b.b(new a<StoreEventListenerFactory>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.176
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final StoreEventListenerFactory m104invoke() {
                        return new StoreEventListenerFactory((StoreWebViewEventSender) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(StoreWebViewEventSender.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ConfigurationReader.class)), b.b(new a<ConfigurationReader>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.177
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final ConfigurationReader m105invoke() {
                        return new ConfigurationReader();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidAttribution.class)), b.b(new a<AndroidAttribution>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.178
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AndroidAttribution m106invoke() {
                        return new AndroidAttribution((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AdPlayerScope.class)), ServiceFactoryKt.factoryOf(new a<AdPlayerScope>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.179
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AdPlayerScope m107invoke() {
                        return new AdPlayerScope((CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidWebViewClient.class)), ServiceFactoryKt.factoryOf(new a<AndroidWebViewClient>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.180
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AndroidWebViewClient m109invoke() {
                        return new AndroidWebViewClient((GetCachedAsset) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetCachedAsset.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidGetWebViewContainerUseCase.class)), ServiceFactoryKt.factoryOf(new a<AndroidGetWebViewContainerUseCase>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.181
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AndroidGetWebViewContainerUseCase m110invoke() {
                        return new AndroidGetWebViewContainerUseCase((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))), (AndroidWebViewClient) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidWebViewClient.class))), (SendWebViewClientErrorDiagnostics) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendWebViewClientErrorDiagnostics.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.MAIN_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Load.class)), ServiceFactoryKt.factoryOf(new a<Load>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.182
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final Load m111invoke() {
                        return new AndroidLoad((CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (GetAdRequest) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetAdRequest.class))), (GetAdPlayerConfigRequest) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetAdPlayerConfigRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_AD_REQ, wh.s.b(GetRequestPolicy.class))), (HandleGatewayAdResponse) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HandleGatewayAdResponse.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GatewayClient.class))), (AdRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AdRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AwaitInitialization.class)), ServiceFactoryKt.factoryOf(new a<AwaitInitialization>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.183
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AwaitInitialization m112invoke() {
                        return new CommonAwaitInitialization((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetAsyncHeaderBiddingToken.class)), ServiceFactoryKt.factoryOf(new a<GetAsyncHeaderBiddingToken>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.184
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetAsyncHeaderBiddingToken m113invoke() {
                        return new CommonInitAwaitingGetHeaderBiddingToken((GetHeaderBiddingToken) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetHeaderBiddingToken.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))), (GetInitializationState) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetInitializationState.class))), (AwaitInitialization) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AwaitInitialization.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (SafeCallbackInvoke) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SafeCallbackInvoke.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetAdPlayer.class)), ServiceFactoryKt.factoryOf(new a<GetAdPlayer>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.185
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetAdPlayer m114invoke() {
                        return new CommonGetAdPlayer((DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeviceInfoRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), (i0) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AdPlayerScope.class))), (OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OpenMeasurementRepository.class))), (ScarManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ScarManager.class))), (OfferwallManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OfferwallManager.class))), (AdRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AdRepository.class))), (LifecycleDataSource) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(LifecycleDataSource.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CacheWebViewAssets.class)), b.b(new a<CacheWebViewAssets>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.186
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final CacheWebViewAssets m115invoke() {
                        return new AndroidCacheWebViewAssets((CacheRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CacheRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HandleGatewayAdResponse.class)), ServiceFactoryKt.factoryOf(new a<HandleGatewayAdResponse>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.187
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final HandleGatewayAdResponse m116invoke() {
                        return new AndroidHandleGatewayAdResponse((AdRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AdRepository.class))), (AndroidGetWebViewContainerUseCase) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidGetWebViewContainerUseCase.class))), (GetWebViewBridgeUseCase) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetWebViewBridgeUseCase.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DeviceInfoRepository.class))), (HandleInvocationsFromAdViewer) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HandleInvocationsFromAdViewer.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CampaignRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))), (GetOperativeEventApi) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetOperativeEventApi.class))), (GetLatestWebViewConfiguration) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetLatestWebViewConfiguration.class))), (AdPlayerScope) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AdPlayerScope.class))), (GetAdPlayer) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetAdPlayer.class))), (CacheWebViewAssets) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CacheWebViewAssets.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(HandleInvocationsFromAdViewer.class)), ServiceFactoryKt.factoryOf(new a<HandleInvocationsFromAdViewer>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.188
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final HandleInvocationsFromAdViewer m117invoke() {
                        return new HandleInvocationsFromAdViewer();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(LegacyLoadUseCase.class)), ServiceFactoryKt.factoryOf(new a<LegacyLoadUseCase>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.189
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final LegacyLoadUseCase m118invoke() {
                        return new LegacyLoadUseCase((Load) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Load.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))), (GetInitializationState) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetInitializationState.class))), (AwaitInitialization) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AwaitInitialization.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (AdRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AdRepository.class))), (SafeCallbackInvoke) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SafeCallbackInvoke.class))), (CleanUpWhenOpportunityExpires) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CleanUpWhenOpportunityExpires.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SafeCallbackInvoke.class)), b.b(new a<SafeCallbackInvoke>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.190
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final SafeCallbackInvoke m120invoke() {
                        return new CommonSafeCallbackInvoke((CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.MAIN_DISPATCHER, wh.s.b(CoroutineDispatcher.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(InitializeStateNetworkError.class)), ServiceFactoryKt.factoryOf(new a<InitializeStateNetworkError>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.191
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final InitializeStateNetworkError m121invoke() {
                        return new InitializeStateNetworkError((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ISDKDispatchers.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CoroutineTimer.class)), ServiceFactoryKt.factoryOf(new a<CoroutineTimer>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.192
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final CoroutineTimer m122invoke() {
                        return new CommonCoroutineTimer((CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(IEventSender.class)), b.b(new a<IEventSender>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.193
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final IEventSender m123invoke() {
                        return SharedInstances.INSTANCE.getWebViewEventSender();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SetGameId.class)), b.b(new a<SetGameId>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.194
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final SetGameId m124invoke() {
                        return new CommonSetGameId((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetGameId.class)), b.b(new a<GetGameId>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.195
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetGameId m125invoke() {
                        return new CommonGetGameId((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ValidateGameId.class)), b.b(new a<ValidateGameId>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.196
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final ValidateGameId m126invoke() {
                        return new CommonValidateGameId((GetGameId) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetGameId.class))), (SetGameId) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SetGameId.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ShouldAllowInitialization.class)), b.b(new a<ShouldAllowInitialization>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.197
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final ShouldAllowInitialization m127invoke() {
                        return new CommonShouldAllowInitialization((AlternativeFlowReader) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AlternativeFlowReader.class))), (CheckForGameIdAndTestModeChanges) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CheckForGameIdAndTestModeChanges.class))), (GetInitializationState) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetInitializationState.class))), (SetInitializationState) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SetInitializationState.class))), (ValidateGameId) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(ValidateGameId.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CheckForGameIdAndTestModeChanges.class)), b.b(new a<CheckForGameIdAndTestModeChanges>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.198
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final CheckForGameIdAndTestModeChanges m128invoke() {
                        return new CommonCheckForGameIdAndTestModeChanges((GetGameId) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetGameId.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SendDiagnosticEvent.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(DownloadPriorityQueue.class)), b.b(new a<DownloadPriorityQueue>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.199
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final DownloadPriorityQueue m129invoke() {
                        return new DownloadPriorityQueue();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CleanupDirectory.class)), b.b(new a<CleanupDirectory>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.200
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final CleanupDirectory m132invoke() {
                        return new CleanupDirectory();
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(FocusRepository.class)), b.b(new a<FocusRepository>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.201
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final FocusRepository m133invoke() {
                        return new FocusRepository((AndroidGetLifecycleFlow) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidGetLifecycleFlow.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidGetIsAdActivity.class)), b.b(new a<AndroidGetIsAdActivity>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.202
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AndroidGetIsAdActivity m134invoke() {
                        return new AndroidGetIsAdActivity((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidGetLifecycleFlow.class)), b.b(new a<AndroidGetLifecycleFlow>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.203
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AndroidGetLifecycleFlow m135invoke() {
                        return new AndroidGetLifecycleFlow((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidHandleFocusCounters.class)), b.b(new a<AndroidHandleFocusCounters>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.204
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final AndroidHandleFocusCounters m136invoke() {
                        return new AndroidHandleFocusCounters((SessionRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(SessionRepository.class))), (FocusRepository) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(FocusRepository.class))), (AndroidGetIsAdActivity) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(AndroidGetIsAdActivity.class))), (CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class))), null, 16, null);
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OfferwallAdapterBridge.class)), b.b(new a<OfferwallAdapterBridge>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.205
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final OfferwallAdapterBridge m137invoke() {
                        return new OfferwallAdapterBridge((i0) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.NAMED_OFFERWALL_SCOPE, wh.s.b(i0.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OfferwallManager.class)), b.b(new a<OfferwallManager>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.206
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final OfferwallManager m138invoke() {
                        return new AndroidOfferwallManager((OfferwallAdapterBridge) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OfferwallAdapterBridge.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(LoadOfferwallAd.class)), b.b(new a<LoadOfferwallAd>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.207
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final LoadOfferwallAd m139invoke() {
                        return new LoadOfferwallAd((OfferwallManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OfferwallManager.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(GetIsOfferwallAdReady.class)), b.b(new a<GetIsOfferwallAdReady>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.208
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final GetIsOfferwallAdReady m140invoke() {
                        return new GetIsOfferwallAdReady((OfferwallManager) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(OfferwallManager.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(FIdDataSource.class)), b.b(new a<FIdDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.209
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final FIdDataSource m141invoke() {
                        return new AndroidFIdDataSource((Context) servicesRegistry.resolveService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(Context.class))));
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(FIdExistenceDataSource.class)), b.b(new a<FIdExistenceDataSource>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.210
                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final FIdExistenceDataSource m143invoke() {
                        return new AndroidFIdExistenceDataSource("com.google.firebase.analytics.FirebaseAnalytics");
                    }
                }));
                servicesRegistry.updateService(new ServiceKey(ShapeEntity.ShapeArgs.DEFAULT_D, wh.s.b(CleanUpWhenOpportunityExpires.class)), b.b(new a<CleanUpWhenOpportunityExpires>() { // from class: com.unity3d.services.core.di.ServiceProvider.initialize.1.211
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                    public final CleanUpWhenOpportunityExpires m144invoke() {
                        return new CleanUpWhenOpportunityExpires((CoroutineDispatcher) servicesRegistry.resolveService(new ServiceKey(ServiceProvider.DEFAULT_DISPATCHER, wh.s.b(CoroutineDispatcher.class))));
                    }
                }));
            }
        });
    }
}
