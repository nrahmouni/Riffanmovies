package com.fyber.inneractive.sdk.util;

import android.os.Handler;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.web.AbstractC0041i;
import com.fyber.inneractive.sdk.web.C0037e;
import com.fyber.inneractive.sdk.web.C0045m;
import com.fyber.inneractive.sdk.web.InterfaceC0039g;
import com.safedk.android.internal.partials.DTExchangeNetworkBridge;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.util.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class RunnableC0012e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f231a;
    public final /* synthetic */ C0037e b;

    public RunnableC0012e(C0037e c0037e, String str) {
        this.b = c0037e;
        this.f231a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0037e c0037e = this.b;
        Object obj = this.f231a;
        c0037e.getClass();
        String str = (String) obj;
        String str2 = AbstractC0025s.a() ? "http://" : "https://";
        if (!TextUtils.isEmpty(str) && !c0037e.f263a.isTerminated() && !c0037e.f263a.isShutdown()) {
            if (TextUtils.isEmpty(c0037e.k)) {
                c0037e.l.p = str2.concat("wv.inner-active.mobi/");
            } else {
                c0037e.l.p = str2 + c0037e.k;
            }
            if (c0037e.f) {
                return;
            }
            AbstractC0041i abstractC0041i = c0037e.l;
            C0045m c0045m = abstractC0041i.b;
            if (c0045m != null) {
                DTExchangeNetworkBridge.webviewLoadDataWithBaseURL(c0045m, abstractC0041i.p, str, "text/html", "utf-8", null);
                c0037e.l.q = str;
            } else {
                InneractiveInfrastructureError inneractiveInfrastructureError = new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.i.COULD_NOT_LOAD_TO_WEBVIEW);
                InterfaceC0039g interfaceC0039g = abstractC0041i.f;
                if (interfaceC0039g != null) {
                    interfaceC0039g.a(inneractiveInfrastructureError);
                }
                abstractC0041i.b(true);
            }
        } else if (!c0037e.f263a.isTerminated() && !c0037e.f263a.isShutdown()) {
            AbstractC0041i abstractC0041i2 = c0037e.l;
            InneractiveInfrastructureError inneractiveInfrastructureError2 = new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.i.EMPTY_FINAL_HTML);
            InterfaceC0039g interfaceC0039g2 = abstractC0041i2.f;
            if (interfaceC0039g2 != null) {
                interfaceC0039g2.a(inneractiveInfrastructureError2);
            }
            abstractC0041i2.b(true);
        }
        c0037e.f = true;
        c0037e.f263a.shutdownNow();
        Handler handler = c0037e.b;
        if (handler != null) {
            RunnableC0011d runnableC0011d = c0037e.d;
            if (runnableC0011d != null) {
                handler.removeCallbacks(runnableC0011d);
            }
            RunnableC0012e runnableC0012e = c0037e.c;
            if (runnableC0012e != null) {
                c0037e.b.removeCallbacks(runnableC0012e);
            }
            c0037e.b = null;
        }
        c0037e.l.o = null;
    }
}
