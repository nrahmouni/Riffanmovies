package com.unity3d.services.ads.operation;

import com.unity3d.services.core.webview.bridge.invocation.IWebViewBridgeInvocation;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class AdOperation implements IAdOperation {
    private static String invocationClassName = "webview";
    private String _invocationMethodName;
    private IWebViewBridgeInvocation _webViewBridgeInvocation;

    @Override // com.unity3d.services.ads.operation.IAdOperation
    public void invoke(int i2, Object... objArr) {
        this._webViewBridgeInvocation.invoke(invocationClassName, this._invocationMethodName, i2, objArr);
    }

    public AdOperation(IWebViewBridgeInvocation iWebViewBridgeInvocation, String str) throws NullPointerException {
        this._invocationMethodName = str;
        if (str != null && !str.isEmpty()) {
            this._webViewBridgeInvocation = iWebViewBridgeInvocation;
            if (iWebViewBridgeInvocation != null) {
                return;
            } else {
                throw new IllegalArgumentException("webViewBridgeInvocation cannot be null");
            }
        }
        throw new IllegalArgumentException("invocationMethodName cannot be null");
    }
}
