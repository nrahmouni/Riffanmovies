package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.domain.ISDKDispatchers;
import hi.h;
import ih.s;
import kotlin.Result;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import nh.a;
import wh.p;

/* JADX INFO: compiled from: InitializeStateComplete.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class InitializeStateComplete extends MetricTask<Params, s> {
    private final ISDKDispatchers dispatchers;

    /* JADX INFO: compiled from: InitializeStateComplete.kt */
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
    public /* bridge */ /* synthetic */ Object m234doWorkgIAlus(BaseParams baseParams, c cVar) {
        return m234doWorkgIAlus((Params) baseParams, (c<? super Result<s>>) cVar);
    }

    public InitializeStateComplete(ISDKDispatchers iSDKDispatchers) {
        p.g(iSDKDispatchers, "dispatchers");
        this.dispatchers = iSDKDispatchers;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX INFO: renamed from: doWork-gIAlu-s, reason: not valid java name and from bridge method before code generation */
    public Object m234doWorkgIAlus(Params params, c<? super Result<s>> cVar) {
        InitializeStateComplete$doWork$1 initializeStateComplete$doWork$1;
        if (cVar instanceof InitializeStateComplete$doWork$1) {
            initializeStateComplete$doWork$1 = (InitializeStateComplete$doWork$1) cVar;
            int i = initializeStateComplete$doWork$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                initializeStateComplete$doWork$1.label = i - Integer.MIN_VALUE;
            } else {
                initializeStateComplete$doWork$1 = new InitializeStateComplete$doWork$1(this, cVar);
            }
        } else {
            initializeStateComplete$doWork$1 = new InitializeStateComplete$doWork$1(this, cVar);
        }
        Object objG = initializeStateComplete$doWork$1.result;
        Object objF = a.f();
        int i2 = initializeStateComplete$doWork$1.label;
        if (i2 == 0) {
            kotlin.c.b(objG);
            CoroutineDispatcher coroutineDispatcher = this.dispatchers.getDefault();
            InitializeStateComplete$doWork$2 initializeStateComplete$doWork$2 = new InitializeStateComplete$doWork$2(params, null);
            initializeStateComplete$doWork$1.label = 1;
            objG = h.g(coroutineDispatcher, initializeStateComplete$doWork$2, initializeStateComplete$doWork$1);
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
        return getMetricNameForInitializeTask("completion");
    }
}
