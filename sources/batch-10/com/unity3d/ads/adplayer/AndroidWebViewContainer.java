package com.unity3d.ads.adplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.safedk.android.internal.partials.UnityAdsNetworkBridge;
import com.unity3d.ads.adplayer.model.ErrorReason;
import com.unity3d.ads.adplayer.model.WebViewBridgeInterface;
import com.unity3d.ads.adplayer.model.WebViewClientError;
import com.unity3d.ads.core.domain.SendWebViewClientErrorDiagnostics;
import hi.i0;
import hi.j0;
import hi.m0;
import hi.z1;
import ih.s;
import java.util.List;
import java.util.concurrent.CancellationException;
import ki.h;
import ki.q;
import ki.r;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: AndroidWebViewContainer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@SuppressLint({"ClickableViewAccessibility"})
public final class AndroidWebViewContainer implements WebViewContainer {
    private final h<InputEvent> _lastInputEvent;
    private final Context context;
    private final q<InputEvent> lastInputEvent;
    private final i0 scope;
    private final SendWebViewClientErrorDiagnostics sendWebViewClientErrorDiagnostics;
    private final WebView webView;
    private final AndroidWebViewClient webViewClient;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$addJavascriptInterface$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidWebViewContainer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer", f = "AndroidWebViewContainer.kt", l = {98}, m = "addJavascriptInterface")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Cue.TYPE_UNSET;
            return AndroidWebViewContainer.this.addJavascriptInterface(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$destroy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidWebViewContainer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer", f = "AndroidWebViewContainer.kt", l = {116}, m = "destroy")
    public static final class C00231 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C00231(c<? super C00231> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Cue.TYPE_UNSET;
            return AndroidWebViewContainer.this.destroy(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$evaluateJavascript$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidWebViewContainer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer", f = "AndroidWebViewContainer.kt", l = {88}, m = "evaluateJavascript")
    public static final class C00251 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C00251(c<? super C00251> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Cue.TYPE_UNSET;
            return AndroidWebViewContainer.this.evaluateJavascript(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$loadUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidWebViewContainer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer", f = "AndroidWebViewContainer.kt", l = {74, 78, 80}, m = "loadUrl")
    public static final class C00271 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C00271(c<? super C00271> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Cue.TYPE_UNSET;
            return AndroidWebViewContainer.this.loadUrl(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$onRenderProcessGone$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidWebViewContainer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer", f = "AndroidWebViewContainer.kt", l = {62}, m = "onRenderProcessGone")
    public static final class C00291 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C00291(c<? super C00291> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Cue.TYPE_UNSET;
            return AndroidWebViewContainer.this.onRenderProcessGone(this);
        }
    }

    private static final int applySafeAreaInsets$lambda$3$toPx(int i, float f) {
        return (int) (i / f);
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidWebViewContainer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer$2", f = "AndroidWebViewContainer.kt", l = {42}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<Boolean, c<? super s>, Object> {
        public int label;

        public AnonymousClass2(c<? super AnonymousClass2> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidWebViewContainer.this.new AnonymousClass2(cVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (c<? super s>) obj2);
        }

        public final Object invoke(boolean z, c<? super s> cVar) {
            return ((AnonymousClass2) create(Boolean.valueOf(z), cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                AndroidWebViewContainer androidWebViewContainer = AndroidWebViewContainer.this;
                this.label = 1;
                if (androidWebViewContainer.onRenderProcessGone(this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$addJavascriptInterface$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidWebViewContainer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer$addJavascriptInterface$2", f = "AndroidWebViewContainer.kt", l = {}, m = "invokeSuspend")
    public static final class C00222 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ String $name;
        public final /* synthetic */ WebViewBridge $webViewBridgeInterface;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00222(String str, WebViewBridge webViewBridge, c<? super C00222> cVar) {
            super(2, cVar);
            this.$name = str;
            this.$webViewBridgeInterface = webViewBridge;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidWebViewContainer.this.new C00222(this.$name, this.$webViewBridgeInterface, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((C00222) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                final WebViewBridge webViewBridge = this.$webViewBridgeInterface;
                UnityAdsNetworkBridge.onAddedJavascriptInterface(AndroidWebViewContainer.this.getWebView(), new WebViewBridgeInterface() { // from class: com.unity3d.ads.adplayer.AndroidWebViewContainer$addJavascriptInterface$2$wrapper$1
                    @JavascriptInterface
                    public void handleCallback(String str, String str2, String str3) {
                        wh.p.g(str, "callbackId");
                        wh.p.g(str2, "callbackStatus");
                        wh.p.g(str3, "rawParameters");
                        webViewBridge.handleCallback(str, str2, str3);
                    }

                    @JavascriptInterface
                    public void handleInvocation(String str) {
                        wh.p.g(str, "message");
                        webViewBridge.handleInvocation(str);
                    }
                }, this.$name);
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$destroy$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidWebViewContainer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer$destroy$2", f = "AndroidWebViewContainer.kt", l = {}, m = "invokeSuspend")
    public static final class C00242 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public int label;

        public C00242(c<? super C00242> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidWebViewContainer.this.new C00242(cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((C00242) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            ViewGroup viewGroup;
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                ViewParent parent = AndroidWebViewContainer.this.getWebView().getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    viewGroup.removeView(AndroidWebViewContainer.this.getWebView());
                }
                AndroidWebViewContainer.this.getWebView().destroy();
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$evaluateJavascript$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidWebViewContainer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer$evaluateJavascript$2", f = "AndroidWebViewContainer.kt", l = {}, m = "invokeSuspend")
    public static final class C00262 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ String $script;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00262(String str, c<? super C00262> cVar) {
            super(2, cVar);
            this.$script = str;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidWebViewContainer.this.new C00262(this.$script, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((C00262) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                AndroidWebViewContainer.this.getWebView().evaluateJavascript("javascript:" + this.$script, null);
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$loadUrl$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidWebViewContainer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer$loadUrl$2", f = "AndroidWebViewContainer.kt", l = {}, m = "invokeSuspend")
    public static final class C00282 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ String $url;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00282(String str, c<? super C00282> cVar) {
            super(2, cVar);
            this.$url = str;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidWebViewContainer.this.new C00282(this.$url, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((C00282) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                UnityAdsNetworkBridge.webviewLoadUrl(AndroidWebViewContainer.this.getWebView(), this.$url);
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public AndroidWebViewContainer(WebView webView, AndroidWebViewClient androidWebViewClient, SendWebViewClientErrorDiagnostics sendWebViewClientErrorDiagnostics, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, i0 i0Var, Context context) {
        wh.p.g(webView, "webView");
        wh.p.g(androidWebViewClient, "webViewClient");
        wh.p.g(sendWebViewClientErrorDiagnostics, "sendWebViewClientErrorDiagnostics");
        wh.p.g(coroutineDispatcher, "mainDispatcher");
        wh.p.g(coroutineDispatcher2, "defaultDispatcher");
        wh.p.g(i0Var, "adPlayerScope");
        wh.p.g(context, "context");
        this.webView = webView;
        this.webViewClient = androidWebViewClient;
        this.sendWebViewClientErrorDiagnostics = sendWebViewClientErrorDiagnostics;
        this.context = context;
        i0 i0VarH = j0.h(j0.h(i0Var, coroutineDispatcher), new kotlinx.coroutines.b("AndroidWebViewContainer"));
        this.scope = i0VarH;
        h<InputEvent> hVarA = r.a(null);
        this._lastInputEvent = hVarA;
        this.lastInputEvent = ki.d.b(hVarA);
        final q qVarIsRenderProcessGone = androidWebViewClient.isRenderProcessGone();
        ki.d.w(ki.d.z(new ki.b<Boolean>() { // from class: com.unity3d.ads.adplayer.AndroidWebViewContainer$special$$inlined$filter$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$special$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ ki.c $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$special$$inlined$filter$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer$special$$inlined$filter$1$2", f = "AndroidWebViewContainer.kt", l = {223}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(c cVar) {
                        super(cVar);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Cue.TYPE_UNSET;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ki.c cVar) {
                    this.$this_unsafeFlow = cVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                @Override // ki.c
                public final Object emit(Object obj, c cVar) {
                    AnonymousClass1 anonymousClass1;
                    if (cVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) cVar;
                        int i = anonymousClass1.label;
                        if ((i & Cue.TYPE_UNSET) != 0) {
                            anonymousClass1.label = i - Cue.TYPE_UNSET;
                        } else {
                            anonymousClass1 = new AnonymousClass1(cVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(cVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = nh.a.f();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        kotlin.c.b(obj2);
                        ki.c cVar2 = this.$this_unsafeFlow;
                        if (((Boolean) obj).booleanValue()) {
                            anonymousClass1.label = 1;
                            if (cVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.c.b(obj2);
                    }
                    return s.a;
                }
            }

            @Override // ki.b
            public Object collect(ki.c<? super Boolean> cVar, c cVar2) {
                Object objCollect = qVarIsRenderProcessGone.collect(new AnonymousClass2(cVar), cVar2);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        }, new AnonymousClass2(null)), j0.h(i0VarH, coroutineDispatcher2));
        webView.setOnTouchListener(new a(this));
        applySafeAreaInsets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1(AndroidWebViewContainer androidWebViewContainer, View view, MotionEvent motionEvent) {
        wh.p.g(androidWebViewContainer, "this$0");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 1 && actionMasked != 5 && actionMasked != 6) {
            return false;
        }
        androidWebViewContainer._lastInputEvent.setValue(motionEvent);
        return false;
    }

    private final void applySafeAreaInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(this.webView, new b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat applySafeAreaInsets$lambda$3(AndroidWebViewContainer androidWebViewContainer, View view, WindowInsetsCompat windowInsetsCompat) {
        Object obj;
        wh.p.g(androidWebViewContainer, "this$0");
        wh.p.g(view, "v");
        wh.p.g(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        wh.p.f(insets, "insets.getInsets(WindowI…Compat.Type.systemBars())");
        Insets insets2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.displayCutout());
        wh.p.f(insets2, "insets.getInsets(WindowI…pat.Type.displayCutout())");
        try {
            Result.a aVar = Result.Companion;
            obj = Result.constructor-impl(Float.valueOf(androidWebViewContainer.context.getResources().getDisplayMetrics().density));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
        }
        Float fValueOf = Float.valueOf(1.0f);
        if (Result.isFailure-impl(obj)) {
            obj = fValueOf;
        }
        float fFloatValue = ((Number) obj).floatValue();
        int iApplySafeAreaInsets$lambda$3$toPx = applySafeAreaInsets$lambda$3$toPx(Math.max(insets.left, insets2.left), fFloatValue);
        int iApplySafeAreaInsets$lambda$3$toPx2 = applySafeAreaInsets$lambda$3$toPx(Math.max(insets.top, insets2.top), fFloatValue);
        hi.h.d(androidWebViewContainer.scope, null, null, new AndroidWebViewContainer$applySafeAreaInsets$1$1(androidWebViewContainer, fi.r.j("\n                (function() {\n                    const root = document.documentElement;\n                    root.style.setProperty('--safe-area-inset-left', '" + iApplySafeAreaInsets$lambda$3$toPx + "px');\n                    root.style.setProperty('--safe-area-inset-right', '" + applySafeAreaInsets$lambda$3$toPx(Math.max(insets.right, insets2.right), fFloatValue) + "px');\n                    root.style.setProperty('--safe-area-inset-top', '" + iApplySafeAreaInsets$lambda$3$toPx2 + "px');\n                    root.style.setProperty('--safe-area-inset-bottom', '" + applySafeAreaInsets$lambda$3$toPx(Math.max(insets.bottom, insets2.bottom), fFloatValue) + "px');\n                })();\n            "), null), 3, null);
        return windowInsetsCompat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object onRenderProcessGone(c<? super s> cVar) {
        C00291 c00291;
        AndroidWebViewContainer androidWebViewContainer;
        if (cVar instanceof C00291) {
            c00291 = (C00291) cVar;
            int i = c00291.label;
            if ((i & Cue.TYPE_UNSET) != 0) {
                c00291.label = i - Cue.TYPE_UNSET;
            } else {
                c00291 = new C00291(cVar);
            }
        } else {
            c00291 = new C00291(cVar);
        }
        Object obj = c00291.result;
        Object objF = nh.a.f();
        int i2 = c00291.label;
        if (i2 == 0) {
            kotlin.c.b(obj);
            c00291.L$0 = this;
            c00291.label = 1;
            if (destroy(c00291) == objF) {
                return objF;
            }
            androidWebViewContainer = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            androidWebViewContainer = (AndroidWebViewContainer) c00291.L$0;
            kotlin.c.b(obj);
        }
        androidWebViewContainer.sendWebViewClientErrorDiagnostics.invoke(jh.r.b(new WebViewClientError("Render process gone", ErrorReason.REASON_WEBVIEW_RENDER_PROCESS_GONE, null, 4, null)));
        return s.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object addJavascriptInterface(WebViewBridge webViewBridge, String str, c<? super s> cVar) {
        AnonymousClass1 anonymousClass1;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i = anonymousClass1.label;
            if ((i & Cue.TYPE_UNSET) != 0) {
                anonymousClass1.label = i - Cue.TYPE_UNSET;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object obj = anonymousClass1.result;
        Object objF = nh.a.f();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                kotlin.c.b(obj);
                kotlin.coroutines.d coroutineContext = this.scope.getCoroutineContext();
                C00222 c00222 = new C00222(str, webViewBridge, null);
                anonymousClass1.label = 1;
                if (hi.h.g(coroutineContext, c00222, anonymousClass1) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
        } catch (CancellationException unused) {
        }
        return s.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object destroy(c<? super s> cVar) {
        C00231 c00231;
        AndroidWebViewContainer androidWebViewContainer;
        if (cVar instanceof C00231) {
            c00231 = (C00231) cVar;
            int i = c00231.label;
            if ((i & Cue.TYPE_UNSET) != 0) {
                c00231.label = i - Cue.TYPE_UNSET;
            } else {
                c00231 = new C00231(cVar);
            }
        } else {
            c00231 = new C00231(cVar);
        }
        Object obj = c00231.result;
        Object objF = nh.a.f();
        int i2 = c00231.label;
        if (i2 == 0) {
            kotlin.c.b(obj);
            kotlin.coroutines.d dVarPlus = this.scope.getCoroutineContext().plus(z1.a);
            C00242 c00242 = new C00242(null);
            c00231.L$0 = this;
            c00231.label = 1;
            if (hi.h.g(dVarPlus, c00242, c00231) == objF) {
                return objF;
            }
            androidWebViewContainer = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            androidWebViewContainer = (AndroidWebViewContainer) c00231.L$0;
            kotlin.c.b(obj);
        }
        j0.d(androidWebViewContainer.scope, null, 1, null);
        return s.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object evaluateJavascript(String str, c<? super s> cVar) {
        C00251 c00251;
        if (cVar instanceof C00251) {
            c00251 = (C00251) cVar;
            int i = c00251.label;
            if ((i & Cue.TYPE_UNSET) != 0) {
                c00251.label = i - Cue.TYPE_UNSET;
            } else {
                c00251 = new C00251(cVar);
            }
        } else {
            c00251 = new C00251(cVar);
        }
        Object obj = c00251.result;
        Object objF = nh.a.f();
        int i2 = c00251.label;
        try {
            if (i2 == 0) {
                kotlin.c.b(obj);
                kotlin.coroutines.d coroutineContext = this.scope.getCoroutineContext();
                C00262 c00262 = new C00262(str, null);
                c00251.label = 1;
                if (hi.h.g(coroutineContext, c00262, c00251) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
        } catch (CancellationException unused) {
        }
        return s.a;
    }

    public q<InputEvent> getLastInputEvent() {
        return this.lastInputEvent;
    }

    public final i0 getScope() {
        return this.scope;
    }

    public final WebView getWebView() {
        return this.webView;
    }

    public final h<InputEvent> get_lastInputEvent() {
        return this._lastInputEvent;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0084 */
    /* JADX WARN: Code duplicated, block: B:29:0x0090 */
    /* JADX WARN: Code duplicated, block: B:30:0x0091 */
    /* JADX WARN: Code duplicated, block: B:33:0x009e */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object loadUrl(String str, c<? super s> cVar) throws LoadWebViewError {
        C00271 c00271;
        AndroidWebViewContainer androidWebViewContainer;
        List list;
        AndroidWebViewContainer androidWebViewContainer2;
        List list2;
        if (cVar instanceof C00271) {
            c00271 = (C00271) cVar;
            int i = c00271.label;
            if ((i & Cue.TYPE_UNSET) != 0) {
                c00271.label = i - Cue.TYPE_UNSET;
            } else {
                c00271 = new C00271(cVar);
            }
        } else {
            c00271 = new C00271(cVar);
        }
        Object objQ = c00271.result;
        Object objF = nh.a.f();
        int i2 = c00271.label;
        if (i2 != 0) {
            if (i2 == 1) {
                androidWebViewContainer = (AndroidWebViewContainer) c00271.L$0;
                kotlin.c.b(objQ);
            } else if (i2 == 2) {
                androidWebViewContainer = (AndroidWebViewContainer) c00271.L$0;
                kotlin.c.b(objQ);
                list = (List) objQ;
                if (!list.isEmpty()) {
                    return s.a;
                }
                c00271.L$0 = androidWebViewContainer;
                c00271.L$1 = list;
                c00271.label = 3;
                if (androidWebViewContainer.destroy(c00271) == objF) {
                    return objF;
                }
                androidWebViewContainer2 = androidWebViewContainer;
                list2 = list;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list2 = (List) c00271.L$1;
                androidWebViewContainer2 = (AndroidWebViewContainer) c00271.L$0;
                kotlin.c.b(objQ);
            }
            androidWebViewContainer2.sendWebViewClientErrorDiagnostics.invoke(list2);
            throw new LoadWebViewError(list2);
        }
        kotlin.c.b(objQ);
        kotlin.coroutines.d coroutineContext = this.scope.getCoroutineContext();
        C00282 c00282 = new C00282(str, null);
        c00271.L$0 = this;
        c00271.label = 1;
        if (hi.h.g(coroutineContext, c00282, c00271) == objF) {
            return objF;
        }
        androidWebViewContainer = this;
        m0 onLoadFinished = androidWebViewContainer.webViewClient.getOnLoadFinished();
        c00271.L$0 = androidWebViewContainer;
        c00271.label = 2;
        objQ = onLoadFinished.q(c00271);
        if (objQ == objF) {
            return objF;
        }
        list = (List) objQ;
        if (!list.isEmpty()) {
            return s.a;
        }
        c00271.L$0 = androidWebViewContainer;
        c00271.L$1 = list;
        c00271.label = 3;
        if (androidWebViewContainer.destroy(c00271) == objF) {
            return objF;
        }
        androidWebViewContainer2 = androidWebViewContainer;
        list2 = list;
        androidWebViewContainer2.sendWebViewClientErrorDiagnostics.invoke(list2);
        throw new LoadWebViewError(list2);
    }
}
