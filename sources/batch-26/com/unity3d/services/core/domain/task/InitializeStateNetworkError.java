package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.connectivity.ConnectivityMonitor;
import com.unity3d.services.core.connectivity.IConnectivityListener;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.log.DeviceLog;
import hi.h;
import ih.s;
import kotlin.Result;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import nh.a;
import wh.p;

/* JADX INFO: compiled from: InitializeStateNetworkError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class InitializeStateNetworkError extends MetricTask<Params, s> implements IConnectivityListener {
    private int connectedEventThreshold;
    private c<? super s> continuation;
    private final ISDKDispatchers dispatchers;
    private long lastConnectedEventTimeMs;
    private int maximumConnectedEvents;
    private int receivedConnectedEvents;

    /* JADX INFO: compiled from: InitializeStateNetworkError.kt */
    public static final class Params implements BaseParams {
        private final Configuration config;

        public static /* synthetic */ Params copy$default(Params params, Configuration configuration, int i, Object obj) {
            if ((i & 1) != 0) {
                configuration = params.config;
            }
            return params.copy(configuration);
        }

        public final Configuration component1() {
            return this.config;
        }

        public final Params copy(Configuration configuration) {
            p.g(configuration, "config");
            return new Params(configuration);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Params) && p.b(this.config, ((Params) obj).config);
        }

        public int hashCode() {
            return this.config.hashCode();
        }

        public String toString() {
            return "Params(config=" + this.config + ')';
        }

        public Params(Configuration configuration) {
            p.g(configuration, "config");
            this.config = configuration;
        }

        public final Configuration getConfig() {
            return this.config;
        }
    }

    /* JADX INFO: renamed from: doWork-gIAlu-s, reason: not valid java name */
    public /* bridge */ /* synthetic */ Object m240doWorkgIAlus(BaseParams baseParams, c cVar) {
        return m240doWorkgIAlus((Params) baseParams, (c<? super Result<s>>) cVar);
    }

    public InitializeStateNetworkError(ISDKDispatchers iSDKDispatchers) {
        p.g(iSDKDispatchers, "dispatchers");
        this.dispatchers = iSDKDispatchers;
        this.maximumConnectedEvents = 500;
        this.connectedEventThreshold = 10000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startListening(c<? super s> cVar) {
        this.continuation = cVar;
        ConnectivityMonitor.addListener(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX INFO: renamed from: doWork-gIAlu-s, reason: not valid java name and from bridge method before code generation */
    public Object m240doWorkgIAlus(Params params, c<? super Result<s>> cVar) {
        InitializeStateNetworkError$doWork$1 initializeStateNetworkError$doWork$1;
        if (cVar instanceof InitializeStateNetworkError$doWork$1) {
            initializeStateNetworkError$doWork$1 = (InitializeStateNetworkError$doWork$1) cVar;
            int i = initializeStateNetworkError$doWork$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                initializeStateNetworkError$doWork$1.label = i - Integer.MIN_VALUE;
            } else {
                initializeStateNetworkError$doWork$1 = new InitializeStateNetworkError$doWork$1(this, cVar);
            }
        } else {
            initializeStateNetworkError$doWork$1 = new InitializeStateNetworkError$doWork$1(this, cVar);
        }
        Object objG = initializeStateNetworkError$doWork$1.result;
        Object objF = a.f();
        int i2 = initializeStateNetworkError$doWork$1.label;
        if (i2 == 0) {
            kotlin.c.b(objG);
            CoroutineDispatcher coroutineDispatcher = this.dispatchers.getDefault();
            InitializeStateNetworkError$doWork$2 initializeStateNetworkError$doWork$2 = new InitializeStateNetworkError$doWork$2(this, params, null);
            initializeStateNetworkError$doWork$1.label = 1;
            objG = h.g(coroutineDispatcher, initializeStateNetworkError$doWork$2, initializeStateNetworkError$doWork$1);
            if (objG == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(objG);
        }
        return ((Result) objG).unbox-impl();
    }

    public String getMetricName() {
        return getMetricNameForInitializeTask("error_network");
    }

    public void onConnected() {
        this.receivedConnectedEvents++;
        DeviceLog.debug("Unity Ads init got connected event");
        if (shouldHandleConnectedEvent()) {
            c<? super s> cVar = this.continuation;
            if (cVar != null) {
                Result.a aVar = Result.Companion;
                cVar.resumeWith(Result.constructor-impl(s.a));
            }
            this.continuation = null;
        }
        if (this.receivedConnectedEvents > this.maximumConnectedEvents) {
            ConnectivityMonitor.removeListener(this);
        }
        this.lastConnectedEventTimeMs = System.currentTimeMillis();
    }

    public void onDisconnected() {
        DeviceLog.debug("Unity Ads init got disconnected event");
    }

    private final boolean shouldHandleConnectedEvent() {
        if (System.currentTimeMillis() - this.lastConnectedEventTimeMs >= this.connectedEventThreshold && this.receivedConnectedEvents <= this.maximumConnectedEvents) {
            return true;
        }
        return false;
    }
}
