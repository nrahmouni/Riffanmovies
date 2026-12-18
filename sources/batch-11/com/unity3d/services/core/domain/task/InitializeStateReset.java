package com.unity3d.services.core.domain.task;

import android.app.Application;
import com.unity3d.services.core.api.Lifecycle;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.properties.ClientProperties;
import hi.h;
import io.bidmachine.media3.common.C;
import kotlin.Result;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import nh.a;
import wh.p;

/* JADX INFO: compiled from: InitializeStateReset.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class InitializeStateReset extends MetricTask<Params, Configuration> {
    private final ISDKDispatchers dispatchers;

    /* JADX INFO: compiled from: InitializeStateReset.kt */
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
    public /* bridge */ /* synthetic */ Object m1doWorkgIAlus(BaseParams baseParams, c cVar) {
        return m1doWorkgIAlus((Params) baseParams, (c<? super Result<? extends Configuration>>) cVar);
    }

    /* JADX INFO: renamed from: doWork-gIAlu-s, reason: not valid java name and from bridge method before code generation */
    public Object m1doWorkgIAlus(Params params, c<? super Result<? extends Configuration>> cVar) {
        return m0doWorkgIAlus$suspendImpl(this, params, cVar);
    }

    public InitializeStateReset(ISDKDispatchers iSDKDispatchers) {
        p.g(iSDKDispatchers, "dispatchers");
        this.dispatchers = iSDKDispatchers;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX INFO: renamed from: doWork-gIAlu-s$suspendImpl, reason: not valid java name */
    public static /* synthetic */ Object m0doWorkgIAlus$suspendImpl(InitializeStateReset initializeStateReset, Params params, c<? super Result<? extends Configuration>> cVar) {
        InitializeStateReset$doWork$1 initializeStateReset$doWork$1;
        if (cVar instanceof InitializeStateReset$doWork$1) {
            initializeStateReset$doWork$1 = (InitializeStateReset$doWork$1) cVar;
            int i = initializeStateReset$doWork$1.label;
            if ((i & C.VIDEO_CHANGE_FRAME_RATE_STRATEGY_OFF) != 0) {
                initializeStateReset$doWork$1.label = i - C.VIDEO_CHANGE_FRAME_RATE_STRATEGY_OFF;
            } else {
                initializeStateReset$doWork$1 = new InitializeStateReset$doWork$1(initializeStateReset, cVar);
            }
        } else {
            initializeStateReset$doWork$1 = new InitializeStateReset$doWork$1(initializeStateReset, cVar);
        }
        Object objG = initializeStateReset$doWork$1.result;
        Object objF = a.f();
        int i2 = initializeStateReset$doWork$1.label;
        if (i2 == 0) {
            kotlin.c.b(objG);
            CoroutineDispatcher coroutineDispatcher = initializeStateReset.dispatchers.getDefault();
            InitializeStateReset$doWork$2 initializeStateReset$doWork$2 = new InitializeStateReset$doWork$2(params, initializeStateReset, null);
            initializeStateReset$doWork$1.label = 1;
            objG = h.g(coroutineDispatcher, initializeStateReset$doWork$2, initializeStateReset$doWork$1);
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

    @Override // com.unity3d.services.core.domain.task.MetricTask
    public String getMetricName() {
        return getMetricNameForInitializeTask("reset");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unregisterLifecycleCallbacks() {
        if (Lifecycle.getLifecycleListener() != null) {
            Application application = ClientProperties.getApplication();
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(Lifecycle.getLifecycleListener());
            }
            Lifecycle.setLifecycleListener(null);
        }
    }
}
