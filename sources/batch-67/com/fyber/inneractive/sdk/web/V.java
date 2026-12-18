package com.fyber.inneractive.sdk.web;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;
import com.fyber.inneractive.sdk.activities.InternalStoreWebpageActivity;
import com.fyber.inneractive.sdk.util.AbstractC0022o;
import com.fyber.inneractive.sdk.util.IAlog;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W f256a;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.inneractive");
        p0.startActivity(p1);
    }

    public V(W w) {
        this.f256a = w;
    }

    @JavascriptInterface
    public void onBackButtonPressed() {
        WeakReference weakReference = this.f256a.q;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((InternalStoreWebpageActivity) this.f256a.q.get()).finish();
    }

    @JavascriptInterface
    public void onCancelButtonPressed() {
        com.fyber.inneractive.sdk.ignite.m mVar;
        com.fyber.inneractive.sdk.ignite.m mVar2;
        W w = this.f256a;
        w.d = w.B ? com.fyber.inneractive.sdk.ignite.m.TRUE_SINGLE_TAP : com.fyber.inneractive.sdk.ignite.m.SINGLE_TAP;
        String str = w.j;
        if (str != null) {
            w.v.set(true);
            w.u.set(false);
            com.fyber.inneractive.sdk.ignite.h hVar = w.b;
            S s = new S(w);
            if (!hVar.n() || hVar.o()) {
                for (com.fyber.inneractive.sdk.ignite.r rVar : hVar.h) {
                    if (rVar != null) {
                        rVar.c((hVar.o() ? com.fyber.inneractive.sdk.ignite.j.SESSION_EXPIRED : com.fyber.inneractive.sdk.ignite.j.NOT_CONNECTED).a());
                    }
                }
            } else {
                try {
                    IIgniteServiceAPI iIgniteServiceAPI = hVar.b;
                    Bundle bundle = hVar.c;
                    hVar.d.getClass();
                    iIgniteServiceAPI.cancel(str, bundle, new com.fyber.inneractive.sdk.ignite.a(s));
                } catch (Exception unused) {
                    IAlog.a("Failed to cancel task", new Object[0]);
                    s.a(false);
                }
            }
            com.fyber.inneractive.sdk.util.r.b.postDelayed(new T(w), 2500L);
            com.fyber.inneractive.sdk.flow.v vVar = w.h;
            if (vVar != null && !w.r && (mVar2 = w.d) != null) {
                w.r = true;
                vVar.a(com.fyber.inneractive.sdk.network.u.IGNITE_FLOW_CANCEL_INSTALL_CLICKED, mVar2);
            }
        }
        W w2 = this.f256a;
        com.fyber.inneractive.sdk.flow.v vVar2 = w2.h;
        if (vVar2 == null || w2.r || (mVar = w2.d) == null) {
            return;
        }
        w2.r = true;
        vVar2.a(com.fyber.inneractive.sdk.network.u.IGNITE_FLOW_CANCEL_INSTALL_CLICKED, mVar);
    }

    @JavascriptInterface
    public void onInstallButtonPressed() {
        com.fyber.inneractive.sdk.ignite.m mVar;
        W w = this.f256a;
        com.fyber.inneractive.sdk.ignite.m mVar2 = w.B ? com.fyber.inneractive.sdk.ignite.m.TRUE_SINGLE_TAP : com.fyber.inneractive.sdk.ignite.m.SINGLE_TAP;
        w.d = mVar2;
        w.b.a(w.c, new com.fyber.inneractive.sdk.ignite.g(w.f, mVar2, w.h.a));
        W w2 = this.f256a;
        com.fyber.inneractive.sdk.flow.v vVar = w2.h;
        if (vVar == null || w2.s || (mVar = w2.d) == null) {
            return;
        }
        w2.s = true;
        vVar.a(com.fyber.inneractive.sdk.network.u.IGNITE_FLOW_INSTALL_CLICKED, mVar);
    }

    @JavascriptInterface
    public void onNavigatedInsideStorePage() {
        this.f256a.w = true;
    }

    @JavascriptInterface
    public void onNavigatedToMainPage() {
        this.f256a.w = false;
    }

    @JavascriptInterface
    public void onOpenButtonPressed() {
        Intent launchIntentForPackage;
        if (TextUtils.isEmpty(this.f256a.c)) {
            W w = this.f256a;
            w.getClass();
            IAlog.f("%smPackageName is null", new Object[]{IAlog.a(w)});
            return;
        }
        if (TextUtils.isEmpty(this.f256a.g)) {
            launchIntentForPackage = AbstractC0022o.f237a.getPackageManager().getLaunchIntentForPackage(this.f256a.c);
        } else {
            launchIntentForPackage = new Intent("android.intent.action.MAIN");
            W w2 = this.f256a;
            launchIntentForPackage.setClassName(w2.c, w2.g);
        }
        if (launchIntentForPackage == null) {
            W w3 = this.f256a;
            w3.getClass();
            IAlog.f("%sPackage %s not found", new Object[]{IAlog.a(w3), this.f256a.c});
            return;
        }
        launchIntentForPackage.setFlags(268435456);
        try {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(AbstractC0022o.f237a, launchIntentForPackage);
        } catch (Exception e) {
            com.fyber.inneractive.sdk.flow.v vVar = this.f256a.h;
            if (vVar != null) {
                String simpleName = e.getClass().getSimpleName();
                String message = e.getMessage();
                com.fyber.inneractive.sdk.flow.w wVar = vVar.a;
                com.fyber.inneractive.sdk.network.z.a(simpleName, message, ((com.fyber.inneractive.sdk.flow.x) wVar).a, ((com.fyber.inneractive.sdk.flow.x) wVar).b);
            }
        }
    }

    @JavascriptInterface
    public void onTransitionEnded() {
        this.f256a.x = false;
    }

    @JavascriptInterface
    public void onTransitionStarting() {
        this.f256a.x = true;
    }
}
