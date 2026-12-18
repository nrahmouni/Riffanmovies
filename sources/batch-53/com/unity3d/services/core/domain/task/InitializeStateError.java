package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.domain.ISDKDispatchers;
import hi.h;
import ih.s;
import kotlin.Result;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import nh.a;
import wh.p;

/* JADX INFO: compiled from: InitializeStateError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class InitializeStateError extends MetricTask<Params, s> {
    private final ISDKDispatchers dispatchers;

    /* JADX INFO: compiled from: InitializeStateError.kt */
    public static final class Params implements BaseParams {
        private final Configuration config;
        private final ErrorState errorState;
        private final Exception exception;

        public static /* synthetic */ Params copy$default(Params params, ErrorState errorState, Exception exc, Configuration configuration, int i, Object obj) {
            if ((i & 1) != 0) {
                errorState = params.errorState;
            }
            if ((i & 2) != 0) {
                exc = params.exception;
            }
            if ((i & 4) != 0) {
                configuration = params.config;
            }
            return params.copy(errorState, exc, configuration);
        }

        public final ErrorState component1() {
            return this.errorState;
        }

        public final Exception component2() {
            return this.exception;
        }

        public final Configuration component3() {
            return this.config;
        }

        public final Params copy(ErrorState errorState, Exception exc, Configuration configuration) {
            p.g(errorState, "errorState");
            p.g(exc, "exception");
            p.g(configuration, "config");
            return new Params(errorState, exc, configuration);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Params)) {
                return false;
            }
            Params params = (Params) obj;
            return this.errorState == params.errorState && p.b(this.exception, params.exception) && p.b(this.config, params.config);
        }

        public int hashCode() {
            return (((this.errorState.hashCode() * 31) + this.exception.hashCode()) * 31) + this.config.hashCode();
        }

        public String toString() {
            return "Params(errorState=" + this.errorState + ", exception=" + this.exception + ", config=" + this.config + ')';
        }

        public Params(ErrorState errorState, Exception exc, Configuration configuration) {
            p.g(errorState, "errorState");
            p.g(exc, "exception");
            p.g(configuration, "config");
            this.errorState = errorState;
            this.exception = exc;
            this.config = configuration;
        }

        public final Configuration getConfig() {
            return this.config;
        }

        public final ErrorState getErrorState() {
            return this.errorState;
        }

        public final Exception getException() {
            return this.exception;
        }
    }

    /* JADX INFO: renamed from: doWork-gIAlu-s, reason: not valid java name */
    public /* bridge */ /* synthetic */ Object m4doWorkgIAlus(BaseParams baseParams, c cVar) {
        return m4doWorkgIAlus((Params) baseParams, (c<? super Result<s>>) cVar);
    }

    public InitializeStateError(ISDKDispatchers iSDKDispatchers) {
        p.g(iSDKDispatchers, "dispatchers");
        this.dispatchers = iSDKDispatchers;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX INFO: renamed from: doWork-gIAlu-s, reason: not valid java name and from bridge method before code generation */
    public Object m4doWorkgIAlus(Params params, c<? super Result<s>> cVar) {
        InitializeStateError$doWork$1 initializeStateError$doWork$1;
        if (cVar instanceof InitializeStateError$doWork$1) {
            initializeStateError$doWork$1 = (InitializeStateError$doWork$1) cVar;
            int i = initializeStateError$doWork$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                initializeStateError$doWork$1.label = i - Integer.MIN_VALUE;
            } else {
                initializeStateError$doWork$1 = new InitializeStateError$doWork$1(this, cVar);
            }
        } else {
            initializeStateError$doWork$1 = new InitializeStateError$doWork$1(this, cVar);
        }
        Object objG = initializeStateError$doWork$1.result;
        Object objF = a.f();
        int i2 = initializeStateError$doWork$1.label;
        if (i2 == 0) {
            kotlin.c.b(objG);
            CoroutineDispatcher coroutineDispatcher = this.dispatchers.getDefault();
            InitializeStateError$doWork$2 initializeStateError$doWork$2 = new InitializeStateError$doWork$2(params, null);
            initializeStateError$doWork$1.label = 1;
            objG = h.g(coroutineDispatcher, initializeStateError$doWork$2, initializeStateError$doWork$1);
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
        return getMetricNameForInitializeTask("error");
    }
}
