package io.bidmachine.ads.networks.gam_dynamic;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.UInt32Value;
import com.explorestack.protobuf.UInt64Value;
import ed.g;
import ed.j;
import ed.j0;
import ed.k0;
import ed.l0;
import ed.m0;
import ed.n0;
import ed.o;
import ed.o0;
import ed.p0;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam_dynamic.versions.VersionWrapper;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.util.taskmanager.TaskManager;
import io.bidmachine.util.taskmanager.coroutine.NetworkTaskManager;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.Tag;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: WaterfallController.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a {

    @NonNull
    private static final TaskManager TASK_MANAGER = new NetworkTaskManager();

    @NonNull
    @VisibleForTesting
    public final AdsFormat adsFormat;

    @NonNull
    private final Context applicationContext;

    @VisibleForTesting
    public int cacheSize;

    @NonNull
    private final g gamAdManager;

    @NonNull
    private final j gamEventTracker;

    @NonNull
    private final o gamNetwork;

    @Nullable
    @VisibleForTesting
    public String id;

    @VisibleForTesting
    public int maxRetryDegree;

    @NonNull
    private final NetworkParams networkParams;

    @VisibleForTesting
    public long refreshTimeOutMs;

    @Nullable
    @VisibleForTesting
    public String refreshUrl;

    @VisibleForTesting
    public int retryBaseSec;

    @Nullable
    @VisibleForTesting
    public StringValue serverParams;

    @NonNull
    private final Tag tag;

    @NonNull
    private final TaskExecutor taskExecutor;

    @NonNull
    private final VersionWrapper versionWrapper;

    @Nullable
    @VisibleForTesting
    public WaterfallLoader waterfallLoader;

    @NonNull
    @VisibleForTesting
    public final List<Waterfall.Configuration.AdUnit> adUnitList = new LinkedList();

    @NonNull
    @VisibleForTesting
    public final AtomicBoolean isLoading = new AtomicBoolean(false);

    @NonNull
    @VisibleForTesting
    public final AtomicBoolean isPolling = new AtomicBoolean(false);

    @NonNull
    @VisibleForTesting
    public final AtomicBoolean isShouldPollAfter = new AtomicBoolean(false);

    @NonNull
    @VisibleForTesting
    public final AtomicInteger failedWaterfallLoadAttempts = new AtomicInteger(0);

    /* JADX INFO: renamed from: io.bidmachine.ads.networks.gam_dynamic.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WaterfallController.java */
    @VisibleForTesting
    public class C0021a implements WaterfallNetworkRequest.Callback {
        public C0021a() {
        }

        public void onCanceled() {
            a.this.onWaterfallRequestFail("Request is canceled");
        }

        public void onFail(@Nullable BMError bMError) {
            a.this.onWaterfallRequestFail(bMError != null ? bMError.getMessage() : "Unknown");
        }

        public void onSuccess(@Nullable Waterfall.Configuration configuration) {
            if (configuration != null) {
                a.this.onWaterfallRequestSuccess(configuration);
            } else {
                a.this.onWaterfallRequestFail("Configuration response is null");
            }
        }
    }

    /* JADX INFO: compiled from: WaterfallController.java */
    @VisibleForTesting
    public class b implements WaterfallLoader.Listener {

        @NonNull
        @VisibleForTesting
        public final AtomicBoolean isAdLoaded = new AtomicBoolean(false);

        public b() {
        }

        @Override // io.bidmachine.ads.networks.gam_dynamic.WaterfallLoader.Listener
        public void onAdLoaded() {
            this.isAdLoaded.set(true);
            a.this.failedWaterfallLoadAttempts.set(0);
        }

        @Override // io.bidmachine.ads.networks.gam_dynamic.WaterfallLoader.Listener
        public void onWaterfallLoadCompleted(@NonNull Queue<Waterfall.Result.AdUnit> queue) {
            a.this.isPolling.set(false);
            if (!this.isAdLoaded.get()) {
                a.this.failedWaterfallLoadAttempts.incrementAndGet();
            }
            a.this.requestNextWaterfall(queue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$loadWaterfall$0(long j) {
        return String.format("(%s) Execution waterfall load started after - %s ms (failedAttempts - %s, maxRetryDegree - %s, retryBase - %s sec)", this.adsFormat, Long.valueOf(j), Integer.valueOf(this.failedWaterfallLoadAttempts.get()), Integer.valueOf(this.maxRetryDegree), Integer.valueOf(this.retryBaseSec));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$loadWaterfall$1() {
        return String.format("(%s) Fail to start loading waterfall", this.adsFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$onWaterfallRequestFail$4(String str) {
        return String.format("(%s) onWaterfallRequestFail - %s", this.adsFormat, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$onWaterfallRequestSuccess$3() {
        return String.format("(%s) onWaterfallRequestSuccess", this.adsFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$processLoadCompleted$5() {
        return String.format("(%s) Loading completed", this.adsFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$requestNextWaterfall$2() {
        return String.format("(%s) Request next waterfall", this.adsFormat);
    }

    @VisibleForTesting
    public void clearWaterfall() {
        this.waterfallLoader = null;
    }

    @VisibleForTesting
    public long calculateLoadingDelayMs() {
        return (long) (Math.pow(this.retryBaseSec, Math.min(this.failedWaterfallLoadAttempts.get(), this.maxRetryDegree)) * 1000.0d);
    }

    public void load(boolean z) {
        if (this.isLoading.compareAndSet(false, true)) {
            this.isPolling.set(true);
            this.failedWaterfallLoadAttempts.set(0);
            loadWaterfall();
        } else {
            if (!z || this.isPolling.get()) {
                return;
            }
            this.isShouldPollAfter.set(true);
        }
    }

    @VisibleForTesting
    public void loadWaterfall() {
        this.isShouldPollAfter.set(false);
        this.waterfallLoader = new WaterfallLoader(this.applicationContext, this.networkParams, this.adsFormat, this.versionWrapper, this.gamNetwork, this.gamAdManager, this.gamEventTracker, this.taskExecutor, this.id, this.adUnitList, this.cacheSize, new b());
        long jCalculateLoadingDelayMs = calculateLoadingDelayMs();
        Logger.d(this.tag, new j0(this, jCalculateLoadingDelayMs));
        if (this.taskExecutor.execute(this.waterfallLoader, jCalculateLoadingDelayMs)) {
            return;
        }
        Logger.d(this.tag, new k0(this));
        processLoadCompleted();
    }

    @VisibleForTesting
    public void onWaterfallRequestFail(@NonNull String str) {
        Logger.d(this.tag, new p0(this, str));
        loadWaterfall();
    }

    @VisibleForTesting
    public void onWaterfallRequestSuccess(@NonNull Waterfall.Configuration configuration) {
        Logger.d(this.tag, new m0(this));
        setWaterfallConfiguration(configuration);
        if (this.isShouldPollAfter.get() || !configuration.getShouldBreak()) {
            loadWaterfall();
        } else {
            processLoadCompleted();
        }
    }

    @VisibleForTesting
    public void processLoadCompleted() {
        Logger.d(this.tag, new n0(this));
        clearWaterfall();
        this.isLoading.set(false);
    }

    @VisibleForTesting
    public void requestNextWaterfall(@NonNull Queue<Waterfall.Result.AdUnit> queue) {
        Logger.d(this.tag, new o0(this));
        if (TextUtils.isEmpty(this.refreshUrl) || !Utils.isHttpUrl(this.refreshUrl)) {
            onWaterfallRequestFail("Request next waterfall failed (refreshUrl is null or empty or incorrect)");
            return;
        }
        Waterfall.Result.Builder builderAddAllAdUnitResults = Waterfall.Result.newBuilder().setFormat(StringValue.newBuilder().setValue(this.adsFormat.getRemoteName()).build()).addAllAdUnitResults(queue);
        String str = this.id;
        if (str != null) {
            builderAddAllAdUnitResults.setWaterfallId(str);
        }
        List cachedAdUnitList = this.gamAdManager.getCachedAdUnitList(this.adsFormat);
        if (cachedAdUnitList != null && !cachedAdUnitList.isEmpty()) {
            builderAddAllAdUnitResults.addAllCachedAdUnits(cachedAdUnitList);
        }
        Struct ext = this.networkParams.getExt(this.applicationContext);
        if (ext != null) {
            builderAddAllAdUnitResults.setExt(ext);
        }
        StringValue stringValue = this.serverParams;
        if (stringValue != null) {
            builderAddAllAdUnitResults.setServerParams(stringValue);
        }
        C0021a c0021a = new C0021a();
        WaterfallNetworkRequest waterfallNetworkRequest = new WaterfallNetworkRequest(this.refreshUrl, builderAddAllAdUnitResults.build(), (int) this.refreshTimeOutMs);
        waterfallNetworkRequest.setCallback(c0021a);
        waterfallNetworkRequest.setCancelCallback(c0021a);
        waterfallNetworkRequest.request(TASK_MANAGER);
    }

    @VisibleForTesting
    public void sortDescByPrice(@NonNull List<Waterfall.Configuration.AdUnit> list) {
        Collections.sort(list, new l0());
    }

    public a(@NonNull Context context, @NonNull NetworkParams networkParams, @NonNull AdsFormat adsFormat, @NonNull Waterfall.Configuration configuration, @NonNull VersionWrapper versionWrapper, @NonNull o oVar, @NonNull g gVar, @NonNull j jVar, @NonNull TaskExecutor taskExecutor) {
        this.tag = new Tag(networkParams.getNetworkName() + "WaterfallController");
        this.applicationContext = context.getApplicationContext();
        this.networkParams = networkParams;
        this.adsFormat = adsFormat;
        this.versionWrapper = versionWrapper;
        this.gamNetwork = oVar;
        this.gamAdManager = gVar;
        this.taskExecutor = taskExecutor;
        this.gamEventTracker = jVar;
        setWaterfallConfiguration(configuration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$sortDescByPrice$6(Waterfall.Configuration.AdUnit adUnit, Waterfall.Configuration.AdUnit adUnit2) {
        return -Double.compare(adUnit.getPrice(), adUnit2.getPrice());
    }

    @VisibleForTesting
    public void setWaterfallConfiguration(@NonNull Waterfall.Configuration configuration) {
        StringValue refreshUrl;
        UInt32Value cacheSize;
        int value;
        UInt32Value retryBase;
        int value2;
        UInt32Value maxRetryDegree;
        int value3;
        UInt64Value refreshTimeout;
        long value4;
        this.id = configuration.getId();
        this.adUnitList.clear();
        List adUnitsList = configuration.getAdUnitsList();
        if (adUnitsList != null && !adUnitsList.isEmpty()) {
            this.adUnitList.addAll(adUnitsList);
            sortDescByPrice(this.adUnitList);
        }
        StringValue serverParams = null;
        if (configuration.hasRefreshUrl()) {
            refreshUrl = configuration.getRefreshUrl();
        } else {
            refreshUrl = null;
        }
        if (refreshUrl != null) {
            String value5 = refreshUrl.getValue();
            if (!TextUtils.isEmpty(value5) && Utils.isHttpUrl(value5)) {
                this.refreshUrl = refreshUrl.getValue();
            }
        }
        if (configuration.hasCacheSize()) {
            cacheSize = configuration.getCacheSize();
        } else {
            cacheSize = null;
        }
        if (cacheSize != null) {
            value = cacheSize.getValue();
        } else {
            value = 1;
        }
        this.cacheSize = value;
        if (configuration.hasRetryBase()) {
            retryBase = configuration.getRetryBase();
        } else {
            retryBase = null;
        }
        if (retryBase != null) {
            value2 = retryBase.getValue();
        } else {
            value2 = 2;
        }
        this.retryBaseSec = value2;
        if (configuration.hasMaxRetryDegree()) {
            maxRetryDegree = configuration.getMaxRetryDegree();
        } else {
            maxRetryDegree = null;
        }
        if (maxRetryDegree != null) {
            value3 = maxRetryDegree.getValue();
        } else {
            value3 = 5;
        }
        this.maxRetryDegree = value3;
        if (configuration.hasRefreshTimeout()) {
            refreshTimeout = configuration.getRefreshTimeout();
        } else {
            refreshTimeout = null;
        }
        if (refreshTimeout != null) {
            value4 = refreshTimeout.getValue();
        } else {
            value4 = 10000;
        }
        this.refreshTimeOutMs = value4;
        if (configuration.hasServerParams()) {
            serverParams = configuration.getServerParams();
        }
        this.serverParams = serverParams;
    }
}
