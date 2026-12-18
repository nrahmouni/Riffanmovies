package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.domain.ISDKDispatchers;
import hi.h;
import kotlin.Result;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import nh.a;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ConfigFileFromLocalStorage.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ConfigFileFromLocalStorage extends MetricTask<Params, Configuration> {
    private final ISDKDispatchers dispatchers;

    /* JADX INFO: compiled from: ConfigFileFromLocalStorage.kt */
    public static final class Params implements BaseParams {
        private final Configuration defaultConfiguration;

        public Params() {
            this(null, 1, null);
        }

        public Params(Configuration configuration) {
            p.g(configuration, "defaultConfiguration");
            this.defaultConfiguration = configuration;
        }

        public final Configuration getDefaultConfiguration() {
            return this.defaultConfiguration;
        }

        public /* synthetic */ Params(Configuration configuration, int i, i iVar) {
            this((i & 1) != 0 ? new Configuration() : configuration);
        }
    }

    /* JADX INFO: renamed from: doWork-gIAlu-s, reason: not valid java name */
    public /* bridge */ /* synthetic */ Object m12doWorkgIAlus(BaseParams baseParams, c cVar) {
        return m12doWorkgIAlus((Params) baseParams, (c<? super Result<? extends Configuration>>) cVar);
    }

    public ConfigFileFromLocalStorage(ISDKDispatchers iSDKDispatchers) {
        p.g(iSDKDispatchers, "dispatchers");
        this.dispatchers = iSDKDispatchers;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX INFO: renamed from: doWork-gIAlu-s, reason: not valid java name and from bridge method before code generation */
    public Object m12doWorkgIAlus(Params params, c<? super Result<? extends Configuration>> cVar) {
        ConfigFileFromLocalStorage$doWork$1 configFileFromLocalStorage$doWork$1;
        if (cVar instanceof ConfigFileFromLocalStorage$doWork$1) {
            configFileFromLocalStorage$doWork$1 = (ConfigFileFromLocalStorage$doWork$1) cVar;
            int i = configFileFromLocalStorage$doWork$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                configFileFromLocalStorage$doWork$1.label = i - Integer.MIN_VALUE;
            } else {
                configFileFromLocalStorage$doWork$1 = new ConfigFileFromLocalStorage$doWork$1(this, cVar);
            }
        } else {
            configFileFromLocalStorage$doWork$1 = new ConfigFileFromLocalStorage$doWork$1(this, cVar);
        }
        Object objG = configFileFromLocalStorage$doWork$1.result;
        Object objF = a.f();
        int i2 = configFileFromLocalStorage$doWork$1.label;
        if (i2 == 0) {
            kotlin.c.b(objG);
            CoroutineDispatcher io = this.dispatchers.getIo();
            ConfigFileFromLocalStorage$doWork$2 configFileFromLocalStorage$doWork$2 = new ConfigFileFromLocalStorage$doWork$2(params, null);
            configFileFromLocalStorage$doWork$1.label = 1;
            objG = h.g(io, configFileFromLocalStorage$doWork$2, configFileFromLocalStorage$doWork$1);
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
        return getMetricNameForInitializeTask("read_local_config");
    }
}
