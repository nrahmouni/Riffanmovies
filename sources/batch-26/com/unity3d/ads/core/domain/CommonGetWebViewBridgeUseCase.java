package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.CommonWebViewBridge;
import com.unity3d.ads.adplayer.WebViewBridge;
import hi.i0;
import hi.u0;
import kotlinx.coroutines.CoroutineDispatcher;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: CommonGetWebViewBridgeUseCase.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class CommonGetWebViewBridgeUseCase implements GetWebViewBridgeUseCase {
    private final CoroutineDispatcher dispatcher;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public CommonGetWebViewBridgeUseCase(CoroutineDispatcher coroutineDispatcher, SendDiagnosticEvent sendDiagnosticEvent) {
        p.g(coroutineDispatcher, "dispatcher");
        p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.dispatcher = coroutineDispatcher;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    public WebViewBridge invoke(AndroidWebViewContainer androidWebViewContainer, i0 i0Var) {
        p.g(androidWebViewContainer, "webViewContainer");
        p.g(i0Var, "adPlayerScope");
        return new CommonWebViewBridge(this.dispatcher, androidWebViewContainer, i0Var, this.sendDiagnosticEvent);
    }

    public /* synthetic */ CommonGetWebViewBridgeUseCase(CoroutineDispatcher coroutineDispatcher, SendDiagnosticEvent sendDiagnosticEvent, int i, i iVar) {
        this((i & 1) != 0 ? u0.a() : coroutineDispatcher, sendDiagnosticEvent);
    }
}
