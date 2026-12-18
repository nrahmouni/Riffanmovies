package com.vungle.ads.internal.network;

import androidx.annotation.VisibleForTesting;
import com.safedk.android.analytics.brandsafety.ImpressionLog;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.ErrorInfo;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.util.Logger;
import com.vungle.ads.internal.util.PathProvider;
import di.o;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.text.Regex;
import ri.h;
import wh.i;
import wh.p;
import wh.s;
import yi.c;

/* JADX INFO: compiled from: TpatSender.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class TpatSender {
    public static final Companion Companion = new Companion(null);
    private static final String FAILED_TPATS = "FAILED_TPATS";
    private static final String TAG = "TpatSender";
    private final Executor jobExecutor;
    private final SignalManager signalManager;
    private final FilePreferences tpatFilePreferences;
    private final Object tpatLock;
    private final VungleApiClient vungleApiClient;

    /* JADX INFO: compiled from: TpatSender.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public TpatSender(VungleApiClient vungleApiClient, Executor executor, Executor executor2, PathProvider pathProvider, SignalManager signalManager) {
        p.g(vungleApiClient, "vungleApiClient");
        p.g(executor, "ioExecutor");
        p.g(executor2, "jobExecutor");
        p.g(pathProvider, "pathProvider");
        this.vungleApiClient = vungleApiClient;
        this.jobExecutor = executor2;
        this.signalManager = signalManager;
        this.tpatFilePreferences = FilePreferences.Companion.get(executor, pathProvider, "vngFailedTpats");
        this.tpatLock = new Object();
    }

    private final Map<String, FailedTpat> getStoredTpats() {
        Object linkedHashMap;
        String string = this.tpatFilePreferences.getString(FAILED_TPATS);
        if (string != null) {
            try {
                Result.a aVar = Result.Companion;
                wi.a.a aVar2 = wi.a.d;
                c cVarA = aVar2.a();
                o.a aVar3 = o.c;
                ri.b bVarB = h.b(cVarA, s.d(s.m(Map.class, aVar3.a(s.k(String.class)), aVar3.a(s.k(FailedTpat.class)))));
                p.e(bVarB, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                linkedHashMap = Result.constructor-impl((Map) aVar2.b(bVarB, string));
            } catch (Throwable th) {
                Result.a aVar4 = Result.Companion;
                linkedHashMap = Result.constructor-impl(kotlin.c.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(linkedHashMap);
            if (th2 != null) {
                Logger.Companion.e(TAG, "Failed to decode stored tpats: " + th2);
            }
            if (Result.exceptionOrNull-impl(linkedHashMap) != null) {
                linkedHashMap = new LinkedHashMap();
            }
            Map<String, FailedTpat> map = (Map) linkedHashMap;
            if (map != null) {
                return map;
            }
        }
        return new LinkedHashMap();
    }

    private final boolean isPriorityTpat(String str) {
        return p.b(str, "checkpoint.0") || p.b(str, "clickUrl") || p.b(str, "impression") || p.b(str, "load_ad");
    }

    private final void logTpatError(TpatRequest tpatRequest, String str, ErrorInfo errorInfo, Sdk.SDKError.Reason reason) {
        String str2 = "tpat key: " + tpatRequest.getTpatKey() + ", error: " + errorInfo.getDescription() + ", errorIsTerminal: " + errorInfo.getErrorIsTerminal() + " url: " + str;
        Logger.Companion.e(TAG, str2);
        new TpatError(reason, str2).setLogEntry$vungle_ads_release(tpatRequest.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
    }

    private final void saveStoredTpats(Map<String, FailedTpat> map) {
        Object obj;
        try {
            Result.a aVar = Result.Companion;
            FilePreferences filePreferences = this.tpatFilePreferences;
            wi.a.a aVar2 = wi.a.d;
            c cVarA = aVar2.a();
            o.a aVar3 = o.c;
            ri.b bVarB = h.b(cVarA, s.d(s.m(Map.class, aVar3.a(s.k(String.class)), aVar3.a(s.k(FailedTpat.class)))));
            p.e(bVarB, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            filePreferences.put(FAILED_TPATS, aVar2.c(bVarB, map)).apply();
            obj = Result.constructor-impl(ih.s.a);
        } catch (Throwable th) {
            Result.a aVar4 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            Logger.Companion.e(TAG, "Failed to encode the about to storing tpats: " + map);
        }
    }

    public static /* synthetic */ void sendTpat$default(TpatSender tpatSender, TpatRequest tpatRequest, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        tpatSender.sendTpat(tpatRequest, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sendTpat$lambda-1, reason: not valid java name */
    public static final void m23sendTpat$lambda1(TpatSender tpatSender, TpatRequest tpatRequest, String str, boolean z) {
        FailedTpat failedTpat;
        p.g(tpatSender, "this$0");
        p.g(tpatRequest, "$request");
        p.g(str, "$urlWithSessionId");
        ErrorInfo errorInfoPerformPriorityRetry = tpatSender.performPriorityRetry(tpatRequest, str);
        if (tpatRequest.getRegularRetry()) {
            if (errorInfoPerformPriorityRetry != null && errorInfoPerformPriorityRetry.getErrorIsTerminal()) {
                return;
            }
            if (errorInfoPerformPriorityRetry != null || z) {
                synchronized (tpatSender.tpatLock) {
                    Map<String, FailedTpat> storedTpats = tpatSender.getStoredTpats();
                    FailedTpat failedTpat2 = storedTpats.get(tpatRequest.getUrl());
                    int retryAttempt = failedTpat2 != null ? failedTpat2.getRetryAttempt() : 0;
                    if (errorInfoPerformPriorityRetry == null && retryAttempt > 0) {
                        storedTpats.remove(tpatRequest.getUrl());
                        tpatSender.saveStoredTpats(storedTpats);
                    } else if (errorInfoPerformPriorityRetry != null && retryAttempt >= tpatRequest.getRegularRetryCount()) {
                        storedTpats.remove(tpatRequest.getUrl());
                        tpatSender.saveStoredTpats(storedTpats);
                        tpatSender.logTpatError(tpatRequest, str, errorInfoPerformPriorityRetry, Sdk.SDKError.Reason.TPAT_RETRY_FAILED);
                    } else if (errorInfoPerformPriorityRetry != null) {
                        FailedTpat failedTpat3 = storedTpats.get(tpatRequest.getUrl());
                        if (failedTpat3 == null || (failedTpat = FailedTpat.copy$default(failedTpat3, null, null, null, retryAttempt + 1, 0, null, 55, null)) == null) {
                            failedTpat = new FailedTpat(tpatRequest.getMethod(), tpatRequest.getHeaders(), tpatRequest.getBody(), 1, tpatRequest.getRegularRetryCount(), tpatRequest.getTpatKey());
                        }
                        storedTpats.put(tpatRequest.getUrl(), failedTpat);
                        tpatSender.saveStoredTpats(storedTpats);
                    }
                    ih.s sVar = ih.s.a;
                }
            }
        }
    }

    public final Executor getJobExecutor() {
        return this.jobExecutor;
    }

    public final SignalManager getSignalManager() {
        return this.signalManager;
    }

    public final VungleApiClient getVungleApiClient() {
        return this.vungleApiClient;
    }

    @VisibleForTesting
    public final String injectSessionIdToUrl(String str) {
        p.g(str, ImpressionLog.D);
        SignalManager signalManager = this.signalManager;
        String uuid = signalManager != null ? signalManager.getUuid() : null;
        if (uuid == null) {
            uuid = "";
        }
        if (!(uuid.length() > 0)) {
            return str;
        }
        String strQuote = Pattern.quote("{{{session_id}}}");
        p.f(strQuote, "quote(Constants.SESSION_ID)");
        return new Regex(strQuote).replace(str, uuid);
    }

    public final void sendTpat(TpatRequest tpatRequest, boolean z) {
        p.g(tpatRequest, "request");
        this.jobExecutor.execute(new a(this, tpatRequest, injectSessionIdToUrl(tpatRequest.getUrl()), z));
    }

    private final ErrorInfo performPriorityRetry(TpatRequest tpatRequest, String str) {
        boolean zIsPriorityTpat;
        boolean z;
        ErrorInfo errorInfoPingTPAT;
        Sdk.SDKError.Reason reason;
        boolean z2;
        Boolean priorityRetry = tpatRequest.getPriorityRetry();
        if (priorityRetry != null) {
            zIsPriorityTpat = priorityRetry.booleanValue();
        } else {
            zIsPriorityTpat = isPriorityTpat(tpatRequest.getTpatKey());
        }
        if (ConfigManager.INSTANCE.retryPriorityTPATs() && zIsPriorityTpat) {
            z = true;
        } else {
            z = false;
        }
        int i = 0;
        do {
            errorInfoPingTPAT = this.vungleApiClient.pingTPAT(str, tpatRequest.getHeaders(), tpatRequest.getBody(), tpatRequest.getMethod(), tpatRequest.getLogEntry());
            if (!z) {
                break;
            }
            if (errorInfoPingTPAT != null && errorInfoPingTPAT.isRetryCode()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                break;
            }
            i++;
        } while (i < tpatRequest.getPriorityRetryCount());
        if (errorInfoPingTPAT != null) {
            if (i >= tpatRequest.getPriorityRetryCount()) {
                reason = Sdk.SDKError.Reason.TPAT_RETRY_FAILED;
            } else {
                reason = Sdk.SDKError.Reason.TPAT_ERROR;
            }
            logTpatError(tpatRequest, str, errorInfoPingTPAT, reason);
        }
        return errorInfoPingTPAT;
    }

    public final void resendStoredTpats$vungle_ads_release() {
        for (Map.Entry<String, FailedTpat> entry : getStoredTpats().entrySet()) {
            String key = entry.getKey();
            FailedTpat value = entry.getValue();
            sendTpat(new TpatRequest.Builder(key).regularRetry(true).priorityRetry(false).headers(value.getHeaders()).body(value.getBody()).regularRetryCount(value.getRetryCount()).method(value.getMethod()).tpatKey(value.getTpatKey()).build(), true);
        }
    }

    public /* synthetic */ TpatSender(VungleApiClient vungleApiClient, Executor executor, Executor executor2, PathProvider pathProvider, SignalManager signalManager, int i, i iVar) {
        this(vungleApiClient, executor, executor2, pathProvider, (i & 16) != 0 ? null : signalManager);
    }
}
