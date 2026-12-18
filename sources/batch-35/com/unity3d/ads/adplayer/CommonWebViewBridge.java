package com.unity3d.ads.adplayer;

import com.unity3d.ads.adplayer.model.WebViewEvent;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.JSONArrayExtensionsKt;
import com.unity3d.services.core.log.DeviceLog;
import hi.i0;
import hi.j0;
import hi.m0;
import hi.w;
import hi.y;
import ih.i;
import ih.s;
import java.util.Iterator;
import java.util.Set;
import jh.p0;
import jh.q0;
import ki.g;
import ki.h;
import ki.l;
import ki.m;
import ki.r;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import mh.c;
import oh.d;
import org.json.JSONArray;
import org.json.JSONException;
import vh.p;

/* JADX INFO: compiled from: CommonWebViewBridge.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class CommonWebViewBridge implements WebViewBridge {
    private final g<Invocation> _onInvocation;
    private final h<Set<Pair<String, w<Object[]>>>> callbacks;
    private final l<Invocation> onInvocation;
    private final i0 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final WebViewContainer webViewContainer;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocation$7, reason: invalid class name */
    /* JADX INFO: compiled from: CommonWebViewBridge.kt */
    @d(c = "com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocation$7", f = "CommonWebViewBridge.kt", l = {127, 129, 130, 131, 132, 139}, m = "invokeSuspend")
    public static final class AnonymousClass7 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ String $callback;
        public final /* synthetic */ String $location;
        public final /* synthetic */ JSONArray $parameters;
        public Object L$0;
        public int label;
        public final /* synthetic */ CommonWebViewBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(String str, JSONArray jSONArray, CommonWebViewBridge commonWebViewBridge, String str2, c<? super AnonymousClass7> cVar) {
            super(2, cVar);
            this.$location = str;
            this.$parameters = jSONArray;
            this.this$0 = commonWebViewBridge;
            this.$callback = str2;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass7(this.$location, this.$parameters, this.this$0, this.$callback, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass7) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocation$7$1, reason: invalid class name */
        /* JADX INFO: compiled from: CommonWebViewBridge.kt */
        @d(c = "com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocation$7$1", f = "CommonWebViewBridge.kt", l = {129}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
            public final /* synthetic */ Invocation $invocation;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Invocation invocation, c<? super AnonymousClass1> cVar) {
                super(2, cVar);
                this.$invocation = invocation;
            }

            public final c<s> create(Object obj, c<?> cVar) {
                return new AnonymousClass1(this.$invocation, cVar);
            }

            public final Object invoke(i0 i0Var, c<? super s> cVar) {
                return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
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
                    m0<s> m0VarIsHandled = this.$invocation.isHandled();
                    this.label = 1;
                    if (m0VarIsHandled.q(this) == objF) {
                        return objF;
                    }
                }
                return s.a;
            }
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0069 */
        /* JADX WARN: Code duplicated, block: B:26:0x0075 */
        /* JADX WARN: Code duplicated, block: B:29:0x007a */
        /* JADX WARN: Code duplicated, block: B:31:0x0087 */
        /* JADX WARN: Code duplicated, block: B:32:0x0088 */
        /* JADX WARN: Code duplicated, block: B:34:0x009b */
        public final Object invokeSuspend(Object obj) {
            String simpleName;
            Invocation invocation;
            AnonymousClass1 anonymousClass1;
            CommonWebViewBridge commonWebViewBridge;
            String str;
            Object[] objArr;
            Object objF = nh.a.f();
            try {
                switch (this.label) {
                    case 0:
                        kotlin.c.b(obj);
                        Invocation invocation2 = new Invocation(this.$location, JSONArrayExtensionsKt.toTypedArray(this.$parameters));
                        g gVar = this.this$0._onInvocation;
                        this.L$0 = invocation2;
                        this.label = 1;
                        if (gVar.emit(invocation2, this) == objF) {
                            return objF;
                        }
                        invocation = invocation2;
                        anonymousClass1 = new AnonymousClass1(invocation, null);
                        this.L$0 = invocation;
                        this.label = 2;
                        if (TimeoutKt.c(5000L, anonymousClass1, this) == objF) {
                            return objF;
                        }
                        this.L$0 = null;
                        this.label = 3;
                        obj = invocation.getResult(this);
                        if (obj == objF) {
                            return objF;
                        }
                        if (obj instanceof WebViewEvent) {
                            this.label = 4;
                            if (this.this$0.sendEvent((WebViewEvent) obj, this) == objF) {
                                return objF;
                            }
                        } else {
                            commonWebViewBridge = this.this$0;
                            str = this.$callback;
                            objArr = new Object[]{obj};
                            this.label = 5;
                            if (commonWebViewBridge.respond(str, "OK", objArr, this) == objF) {
                                return objF;
                            }
                        }
                        return s.a;
                    case 1:
                        invocation = (Invocation) this.L$0;
                        kotlin.c.b(obj);
                        anonymousClass1 = new AnonymousClass1(invocation, null);
                        this.L$0 = invocation;
                        this.label = 2;
                        if (TimeoutKt.c(5000L, anonymousClass1, this) == objF) {
                            return objF;
                        }
                        this.L$0 = null;
                        this.label = 3;
                        obj = invocation.getResult(this);
                        if (obj == objF) {
                            return objF;
                        }
                        if (obj instanceof WebViewEvent) {
                            this.label = 4;
                            if (this.this$0.sendEvent((WebViewEvent) obj, this) == objF) {
                                return objF;
                            }
                        } else {
                            commonWebViewBridge = this.this$0;
                            str = this.$callback;
                            objArr = new Object[]{obj};
                            this.label = 5;
                            if (commonWebViewBridge.respond(str, "OK", objArr, this) == objF) {
                                return objF;
                            }
                        }
                        return s.a;
                    case 2:
                        invocation = (Invocation) this.L$0;
                        kotlin.c.b(obj);
                        this.L$0 = null;
                        this.label = 3;
                        obj = invocation.getResult(this);
                        if (obj == objF) {
                            return objF;
                        }
                        if (obj instanceof WebViewEvent) {
                            this.label = 4;
                            if (this.this$0.sendEvent((WebViewEvent) obj, this) == objF) {
                                return objF;
                            }
                        } else {
                            commonWebViewBridge = this.this$0;
                            str = this.$callback;
                            objArr = new Object[]{obj};
                            this.label = 5;
                            if (commonWebViewBridge.respond(str, "OK", objArr, this) == objF) {
                                return objF;
                            }
                        }
                        return s.a;
                    case 3:
                        kotlin.c.b(obj);
                        if (obj instanceof WebViewEvent) {
                            this.label = 4;
                            if (this.this$0.sendEvent((WebViewEvent) obj, this) == objF) {
                                return objF;
                            }
                        } else {
                            commonWebViewBridge = this.this$0;
                            str = this.$callback;
                            objArr = new Object[]{obj};
                            this.label = 5;
                            if (commonWebViewBridge.respond(str, "OK", objArr, this) == objF) {
                                return objF;
                            }
                        }
                        return s.a;
                    case 4:
                    case 5:
                        kotlin.c.b(obj);
                        return s.a;
                    case 6:
                        kotlin.c.b(obj);
                        return s.a;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e) {
                if (e instanceof TimeoutCancellationException) {
                    simpleName = "Invocation(" + this.$location + ") is not handled";
                } else {
                    String message = e.getMessage();
                    if (message == null) {
                        simpleName = e.getClass().getSimpleName();
                    } else {
                        simpleName = message;
                    }
                }
                CommonWebViewBridge commonWebViewBridge2 = this.this$0;
                String str2 = this.$callback;
                wh.p.f(simpleName, "reason");
                Object[] objArr2 = {simpleName};
                this.L$0 = null;
                this.label = 6;
                if (commonWebViewBridge2.respond(str2, "ERROR", objArr2, this) == objF) {
                    return objF;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$request$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CommonWebViewBridge.kt */
    @d(c = "com.unity3d.ads.adplayer.CommonWebViewBridge", f = "CommonWebViewBridge.kt", l = {66, 68}, m = "request")
    public static final class C00161 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C00161(c<? super C00161> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonWebViewBridge.this.request(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$1, reason: invalid class name */
    /* JADX INFO: compiled from: CommonWebViewBridge.kt */
    @d(c = "com.unity3d.ads.adplayer.CommonWebViewBridge$1", f = "CommonWebViewBridge.kt", l = {33}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public int label;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return CommonWebViewBridge.this.new AnonymousClass1(cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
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
                WebViewContainer webViewContainer = CommonWebViewBridge.this.webViewContainer;
                CommonWebViewBridge commonWebViewBridge = CommonWebViewBridge.this;
                this.label = 1;
                if (webViewContainer.addJavascriptInterface(commonWebViewBridge, "webviewbridge", this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    public CommonWebViewBridge(CoroutineDispatcher coroutineDispatcher, WebViewContainer webViewContainer, i0 i0Var, SendDiagnosticEvent sendDiagnosticEvent) {
        wh.p.g(coroutineDispatcher, "dispatcher");
        wh.p.g(webViewContainer, "webViewContainer");
        wh.p.g(i0Var, "adPlayerScope");
        wh.p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.webViewContainer = webViewContainer;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        i0 i0VarH = j0.h(j0.h(i0Var, coroutineDispatcher), new kotlinx.coroutines.b("CommonWebViewBridge"));
        this.scope = i0VarH;
        this.callbacks = r.a(p0.b());
        g<Invocation> gVarB = m.b(0, 64, null, 5, null);
        this._onInvocation = gVarB;
        this.onInvocation = ki.d.a(gVarB);
        hi.h.d(i0VarH, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object execute(HandlerType handlerType, String str, c<? super s> cVar) {
        Object objEvaluateJavascript = this.webViewContainer.evaluateJavascript("window.nativebridge." + handlerType.getJsPath() + '(' + str + ");", cVar);
        return objEvaluateJavascript == nh.a.f() ? objEvaluateJavascript : s.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object respond(String str, String str2, Object[] objArr, c<? super s> cVar) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONArray.put(str2);
        jSONArray.put(new JSONArray(objArr));
        HandlerType handlerType = HandlerType.CALLBACK;
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        sb.append(jSONArray);
        sb.append(']');
        Object objExecute = execute(handlerType, sb.toString(), cVar);
        return objExecute == nh.a.f() ? objExecute : s.a;
    }

    public l<Invocation> getOnInvocation() {
        return this.onInvocation;
    }

    public final i0 getScope() {
        return this.scope;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00bf */
    public void handleCallback(String str, String str2, String str3) {
        Object next;
        Object value;
        wh.p.g(str, "callbackId");
        wh.p.g(str2, "callbackStatus");
        wh.p.g(str3, "rawParameters");
        Object[] typedArray = JSONArrayExtensionsKt.toTypedArray(new JSONArray(str3));
        Iterator it = ((Iterable) this.callbacks.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!wh.p.b((String) ((Pair) next).component1(), str));
        Pair pair = (Pair) next;
        if (pair == null) {
            return;
        }
        w wVar = (w) pair.component2();
        if (p0.f(new String[]{"success", "error"}).contains(str2)) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "old_callback_status", null, null, null, null, null, 62, null);
        }
        int iHashCode = str2.hashCode();
        if (iHashCode != -1867169789) {
            if (iHashCode != 2524) {
                if (iHashCode == 66247144 ? str2.equals("ERROR") : iHashCode == 96784904 && str2.equals("error")) {
                    Object obj = typedArray[0];
                    wh.p.e(obj, "null cannot be cast to non-null type kotlin.String");
                    wVar.i(new Exception((String) obj));
                }
            } else if (str2.equals("OK")) {
                wVar.m(typedArray);
            }
        } else if (str2.equals("success")) {
            wVar.m(typedArray);
        }
        h<Set<Pair<String, w<Object[]>>>> hVar = this.callbacks;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, q0.g((Set) value, pair)));
    }

    public void handleInvocation(String str) {
        wh.p.g(str, "message");
        try {
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object obj = jSONArray.get(i);
                    JSONArray jSONArray2 = obj instanceof JSONArray ? (JSONArray) obj : null;
                    if (jSONArray2 == null) {
                        throw new IllegalArgumentException(("Invalid invocation passed to CommonWebViewBridge: " + str).toString());
                    }
                    if (!(jSONArray2.length() == 4)) {
                        throw new IllegalArgumentException(("Invocation must have 4 elements: " + jSONArray2).toString());
                    }
                    Object obj2 = jSONArray2.get(0);
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 == null) {
                        throw new IllegalArgumentException(("Invalid class name passed to CommonWebViewBridge: " + str).toString());
                    }
                    Object obj3 = jSONArray2.get(1);
                    String str3 = obj3 instanceof String ? (String) obj3 : null;
                    if (str3 == null) {
                        throw new IllegalArgumentException(("Invalid method name passed to CommonWebViewBridge: " + str).toString());
                    }
                    Object obj4 = jSONArray2.get(2);
                    JSONArray jSONArray3 = obj4 instanceof JSONArray ? (JSONArray) obj4 : null;
                    if (jSONArray3 == null) {
                        throw new IllegalArgumentException(("Invalid parameters passed to CommonWebViewBridge: " + str).toString());
                    }
                    Object obj5 = jSONArray2.get(3);
                    String str4 = obj5 instanceof String ? (String) obj5 : null;
                    if (str4 == null) {
                        throw new IllegalArgumentException(("Invalid callback id passed to CommonWebViewBridge: " + str).toString());
                    }
                    String str5 = str2 + '.' + str3;
                    DeviceLog.debug("Unity Ads WebView calling for: " + str5 + '(' + jSONArray3 + ')');
                    hi.h.d(this.scope, null, null, new AnonymousClass7(str5, jSONArray3, this, str4, null), 3, null);
                }
            } catch (JSONException e) {
                throw new IllegalArgumentException("Invalid JSON array passed to CommonWebViewBridge: " + str, e);
            }
        } catch (Exception e2) {
            DeviceLog.error("Error handling invocation from webview (" + str + ')');
            SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
            Pair[] pairArr = new Pair[2];
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            pairArr[0] = i.a("reason_debug", message);
            pairArr[1] = i.a("webview_invocation", str);
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_webview_invocation_error", null, kotlin.collections.a.k(pairArr), null, null, null, 58, null);
            throw new IllegalArgumentException("Invalid message passed to CommonWebViewBridge: " + str, e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object request(String str, String str2, Object[] objArr, c<? super Object[]> cVar) {
        C00161 c00161;
        Object value;
        w wVar;
        if (cVar instanceof C00161) {
            c00161 = (C00161) cVar;
            int i = c00161.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00161.label = i - Integer.MIN_VALUE;
            } else {
                c00161 = new C00161(cVar);
            }
        } else {
            c00161 = new C00161(cVar);
        }
        Object objQ = c00161.result;
        Object objF = nh.a.f();
        int i2 = c00161.label;
        if (i2 != 0) {
            if (i2 == 1) {
                wVar = (w) c00161.L$0;
                kotlin.c.b(objQ);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(objQ);
            }
            return objQ;
        }
        kotlin.c.b(objQ);
        w wVarB = y.b(null, 1, null);
        String strValueOf = String.valueOf(wVarB.hashCode());
        h<Set<Pair<String, w<Object[]>>>> hVar = this.callbacks;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, q0.i((Set) value, i.a(strValueOf, wVarB))));
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONArray.put(str2);
        jSONArray.put(strValueOf);
        for (Object obj : objArr) {
            jSONArray.put(obj);
        }
        HandlerType handlerType = HandlerType.INVOCATION;
        String string = jSONArray.toString();
        wh.p.f(string, "arguments.toString()");
        c00161.L$0 = wVarB;
        c00161.label = 1;
        if (execute(handlerType, string, c00161) == objF) {
            return objF;
        }
        wVar = wVarB;
        c00161.L$0 = null;
        c00161.label = 2;
        objQ = wVar.q(c00161);
        if (objQ == objF) {
            return objF;
        }
        return objQ;
    }

    public Object sendEvent(WebViewEvent webViewEvent, c<? super s> cVar) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(webViewEvent.getCategory());
        jSONArray.put(webViewEvent.getName());
        for (Object obj : webViewEvent.getParameters()) {
            jSONArray.put(obj);
        }
        HandlerType handlerType = HandlerType.EVENT;
        String string = jSONArray.toString();
        wh.p.f(string, "arguments.toString()");
        Object objExecute = execute(handlerType, string, cVar);
        return objExecute == nh.a.f() ? objExecute : s.a;
    }
}
