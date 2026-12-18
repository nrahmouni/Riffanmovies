package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Ua extends WebChromeClient {
    public final /* synthetic */ Ya a;

    public static final void a(JsResult jsResult, DialogInterface dialogInterface, int i) {
        wh.p.g(jsResult, "$result");
        jsResult.confirm();
    }

    public static final boolean a(View view, MotionEvent motionEvent) {
        return true;
    }

    public static final void b(JsResult jsResult, DialogInterface dialogInterface, int i) {
        wh.p.g(jsResult, "$result");
        jsResult.confirm();
    }

    public Ua(Ya ya) {
        this.a = ya;
    }

    public static final boolean a(Ya ya, Ua ua, View view, int i, KeyEvent keyEvent) {
        wh.p.g(ya, "this$0");
        wh.p.g(ua, "this$1");
        if (4 != keyEvent.getKeyCode() || keyEvent.getAction() != 0) {
            return false;
        }
        f5 f5Var = ya.i;
        if (f5Var != null) {
            String str = Ya.P0;
            wh.p.f(str, "access$getTAG$cp(...)");
            ((g5) f5Var).a(str, "Back pressed when HTML5 video is playing.");
        }
        ua.a();
        return true;
    }

    public static final void b(GeolocationPermissions.Callback callback, String str, DialogInterface dialogInterface, int i) {
        wh.p.g(callback, "$callback");
        wh.p.g(str, "$origin");
        callback.invoke(str, false, false);
    }

    public static final void c(JsResult jsResult, DialogInterface dialogInterface, int i) {
        wh.p.g(jsResult, "$result");
        jsResult.cancel();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        wh.p.g(consoleMessage, "cm");
        String str = consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId();
        f5 f5Var = this.a.i;
        if (f5Var == null) {
            return true;
        }
        String str2 = Ya.P0;
        ((g5) f5Var).c(str2, k6.a(str2, "access$getTAG$cp(...)", "Console message:", str));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        wh.p.g(str, "origin");
        wh.p.g(callback, "callback");
        if (this.a.k.get() != null) {
            new AlertDialog.Builder((Context) this.a.k.get()).setTitle("Location Permission").setMessage("Allow location access").setPositiveButton(R.string.ok, new z6.e3(callback, str)).setNegativeButton(R.string.cancel, new z6.f3(callback, str)).create().show();
        }
        super.onGeolocationPermissionsShowPrompt(str, callback);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        wh.p.g(webView, "view");
        wh.p.g(str, "url");
        wh.p.g(str2, "message");
        wh.p.g(jsResult, "result");
        f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str3 = Ya.P0;
            wh.p.f(str3, "access$getTAG$cp(...)");
            ((g5) f5Var).a(str3, "jsAlert called with: " + str2 + str);
        }
        if (!Ya.a(this.a, jsResult)) {
            return true;
        }
        Activity fullScreenActivity = this.a.getFullScreenActivity();
        if (fullScreenActivity != null) {
            new AlertDialog.Builder(fullScreenActivity).setMessage(str2).setTitle(str).setPositiveButton(R.string.ok, new z6.g3(jsResult)).setCancelable(false).create().show();
            return true;
        }
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        wh.p.g(webView, "view");
        wh.p.g(str, "url");
        wh.p.g(str2, "message");
        wh.p.g(jsResult, "result");
        f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str3 = Ya.P0;
            wh.p.f(str3, "access$getTAG$cp(...)");
            ((g5) f5Var).a(str3, "jsConfirm called with: " + str2 + str);
        }
        if (!Ya.a(this.a, jsResult)) {
            return true;
        }
        if (this.a.getFullScreenActivity() != null) {
            new AlertDialog.Builder(this.a.getFullScreenActivity()).setMessage(str2).setPositiveButton(R.string.ok, new z6.h3(jsResult)).setNegativeButton(R.string.cancel, new z6.i3(jsResult)).create().show();
            return true;
        }
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        wh.p.g(webView, "view");
        wh.p.g(str, "url");
        wh.p.g(str2, "message");
        wh.p.g(str3, "defaultValue");
        wh.p.g(jsPromptResult, "result");
        f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str4 = Ya.P0;
            wh.p.f(str4, "access$getTAG$cp(...)");
            ((g5) f5Var).a(str4, "jsPrompt called with: " + str2 + str);
        }
        if (!Ya.a(this.a, jsPromptResult)) {
            return true;
        }
        if (this.a.getFullScreenActivity() != null) {
            return false;
        }
        jsPromptResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            ((g5) f5Var).c(str, x8.a(str, "access$getTAG$cp(...)", "webview progress changed - ", i));
        }
        super.onProgressChanged(webView, i);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        wh.p.g(view, "view");
        wh.p.g(customViewCallback, "callback");
        if (this.a.k.get() != null) {
            Ya ya = this.a;
            ya.I = view;
            ya.J = customViewCallback;
            if (view != null) {
                view.setOnTouchListener(new z6.c3());
            }
            Activity activity = (Activity) this.a.k.get();
            FrameLayout frameLayout = activity != null ? (FrameLayout) activity.findViewById(R.id.content) : null;
            View view2 = this.a.I;
            if (view2 != null) {
                view2.setBackgroundColor(-16777216);
            }
            if (frameLayout != null) {
                frameLayout.addView(this.a.I, new AbsoluteLayout.LayoutParams(-1, -1, 0, 0));
            }
            View view3 = this.a.I;
            if (view3 != null) {
                view3.requestFocus();
            }
            Ya ya2 = this.a;
            View view4 = ya2.I;
            z6.d3 d3Var = new z6.d3(ya2, this);
            if (view4 != null) {
                view4.setOnKeyListener(d3Var);
            }
            if (view4 != null) {
                view4.setFocusable(true);
            }
            if (view4 != null) {
                view4.setFocusableInTouchMode(true);
            }
            if (view4 != null) {
                view4.requestFocus();
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        Bitmap defaultVideoPoster = super.getDefaultVideoPoster();
        if (defaultVideoPoster == null) {
            return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }
        return defaultVideoPoster;
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        a();
        super.onHideCustomView();
    }

    public final void a() {
        Ya ya = this.a;
        if (ya.I == null) {
            return;
        }
        WebChromeClient.CustomViewCallback customViewCallback = ya.J;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
        Ya ya2 = this.a;
        ya2.J = null;
        View view = ya2.I;
        if ((view != null ? view.getParent() : null) != null) {
            View view2 = this.a.I;
            ViewParent parent = view2 != null ? view2.getParent() : null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.a.I);
            }
            this.a.I = null;
        }
    }

    public static final void a(GeolocationPermissions.Callback callback, String str, DialogInterface dialogInterface, int i) {
        wh.p.g(callback, "$callback");
        wh.p.g(str, "$origin");
        callback.invoke(str, true, false);
    }
}
