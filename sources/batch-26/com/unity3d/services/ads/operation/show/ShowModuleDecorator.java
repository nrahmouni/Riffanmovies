package com.unity3d.services.ads.operation.show;

import com.unity3d.ads.UnityAds;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ShowModuleDecorator implements IShowModule {
    private final IShowModule _showModule;

    public void executeAdOperation(IWebViewBridgeInvoker iWebViewBridgeInvoker, ShowOperationState showOperationState) {
        this._showModule.executeAdOperation(iWebViewBridgeInvoker, showOperationState);
    }

    /* JADX INFO: renamed from: get, reason: from bridge method before code generation */
    public IShowOperation m18get(String str) {
        return (IShowOperation) this._showModule.get(str);
    }

    public SDKMetricsSender getMetricSender() {
        return this._showModule.getMetricSender();
    }

    public void onUnityAdsShowClick(String str) {
        this._showModule.onUnityAdsShowClick(str);
    }

    public void onUnityAdsShowComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
        this._showModule.onUnityAdsShowComplete(str, unityAdsShowCompletionState);
    }

    public void onUnityAdsShowConsent(String str) {
        this._showModule.onUnityAdsShowConsent(str);
    }

    public void onUnityAdsShowFailure(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
        this._showModule.onUnityAdsShowFailure(str, unityAdsShowError, str2);
    }

    public void onUnityAdsShowStart(String str) {
        this._showModule.onUnityAdsShowStart(str);
    }

    public void remove(String str) {
        this._showModule.remove(str);
    }

    public void set(IShowOperation iShowOperation) {
        this._showModule.set(iShowOperation);
    }

    public ShowModuleDecorator(IShowModule iShowModule) {
        this._showModule = iShowModule;
    }
}
