package com.fyber.inneractive.sdk.web;

import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class J extends WebChromeClient {
    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        IAlog.e("%sonJsAlert: %s", new Object[]{"IAwebChromeClient", str2});
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        IAlog.e("%sonJsBeforeUnload: %s", new Object[]{"IAwebChromeClient", str2});
        jsResult.confirm();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        IAlog.e("%sonJsConfirm: %s", new Object[]{"IAwebChromeClient", str2});
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        IAlog.e("%sonJsPrompt: %s", new Object[]{"IAwebChromeClient", str2});
        jsPromptResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        IAlog.e("%s onConsoleMessage: %s", new Object[]{"IAwebChromeClient", consoleMessage.message()});
        if (IAlog.a >= 1) {
            IAlog.d(consoleMessage.message().replaceAll("%", "%%"), new Object[]{"VPAID"});
        }
        return true;
    }
}
