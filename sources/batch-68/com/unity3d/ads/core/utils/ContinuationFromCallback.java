package com.unity3d.ads.core.utils;

import com.unity3d.ads.core.data.model.exception.ExposureException;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import kotlin.Result;
import mh.c;
import wh.p;

/* JADX INFO: compiled from: ContinuationFromCallback.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class ContinuationFromCallback extends WebViewCallback {
    private final c<Object> continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContinuationFromCallback(c<Object> cVar) {
        super("", 0);
        p.g(cVar, "continuation");
        this.continuation = cVar;
    }

    public void error(Enum<?> r5, Object... objArr) {
        p.g(objArr, "params");
        c<Object> cVar = this.continuation;
        Result.a aVar = Result.Companion;
        cVar.resumeWith(Result.constructor-impl(kotlin.c.a(new ExposureException("Invocation failed with: " + r5, objArr))));
    }

    public void invoke(Object... objArr) {
        p.g(objArr, "params");
        this.continuation.resumeWith(Result.constructor-impl(objArr));
    }
}
