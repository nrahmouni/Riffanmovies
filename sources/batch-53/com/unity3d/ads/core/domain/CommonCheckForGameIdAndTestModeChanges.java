package com.unity3d.ads.core.domain;

import com.unity3d.services.core.configuration.InitializeEventsMetricSender;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import com.unity3d.services.core.request.metrics.Metric;
import ih.i;
import io.bidmachine.ads.networks.gam.BuildConfig;
import java.util.Map;
import kotlin.Pair;
import wh.p;

/* JADX INFO: compiled from: CommonCheckForGameIdAndTestModeChanges.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class CommonCheckForGameIdAndTestModeChanges implements CheckForGameIdAndTestModeChanges {
    private final GetGameId getGameId;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public CommonCheckForGameIdAndTestModeChanges(GetGameId getGameId, SendDiagnosticEvent sendDiagnosticEvent) {
        p.g(getGameId, "getGameId");
        p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.getGameId = getGameId;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    private final void sendDiagnostic(String str, Map<String, String> map, boolean z) {
        if (z) {
            InitializeEventsMetricSender.getInstance().sendMetric(new Metric(str, map, null, 4, null));
        } else {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, str, null, map, null, null, null, 58, null);
        }
    }

    @Override // com.unity3d.ads.core.domain.CheckForGameIdAndTestModeChanges
    public void invoke(boolean z) {
        String strInvoke = this.getGameId.invoke();
        if (strInvoke == null) {
            strInvoke = BuildConfig.ADAPTER_SDK_VERSION_NAME;
        }
        String previousGameId = ClientProperties.getPreviousGameId();
        if (previousGameId == null) {
            previousGameId = BuildConfig.ADAPTER_SDK_VERSION_NAME;
        }
        Map<String, String> mapK = kotlin.collections.a.k(new Pair[]{i.a("previous_game_id", previousGameId), i.a("game_id", strInvoke)});
        if (p.b(previousGameId, BuildConfig.ADAPTER_SDK_VERSION_NAME)) {
            return;
        }
        if (p.b(strInvoke, previousGameId)) {
            sendDiagnostic("native_initialize_game_id_same", mapK, z);
        } else {
            sendDiagnostic("native_initialize_game_id_changed", mapK, z);
        }
        boolean zIsTestMode = SdkProperties.isTestMode();
        boolean previousTestMode = SdkProperties.getPreviousTestMode();
        Map<String, String> mapK2 = kotlin.collections.a.k(new Pair[]{i.a("previous_test_mode", String.valueOf(previousTestMode)), i.a("test_mode", String.valueOf(zIsTestMode))});
        if (zIsTestMode != previousTestMode) {
            sendDiagnostic("native_initialize_test_mode_changed", mapK2, z);
        } else {
            sendDiagnostic("native_initialize_test_mode_same", mapK2, z);
        }
    }
}
