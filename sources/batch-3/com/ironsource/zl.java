package com.ironsource;

import android.content.Context;
import android.os.Handler;
import android.view.Choreographer;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.integration.IntegrationHelper;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import com.unity3d.mediation.LevelPlay;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class zl {
    private final bj a = new bj(null, 1, null);

    public static final class a extends lr {
        public final /* synthetic */ Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        public void a() {
            this.a.run();
        }
    }

    public static final class b extends lr {
        public final /* synthetic */ vh.a<ih.s> a;

        public b(vh.a<ih.s> aVar) {
            this.a = aVar;
        }

        public void a() {
            this.a.invoke();
        }
    }

    private final String a(String str, long j) {
        return "responseOrigin=" + str + ";delayTimeAfterInitProcess=" + j;
    }

    public static /* synthetic */ void a(zl zlVar, lr lrVar, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postTask");
        }
        if ((i & 2) != 0) {
            j = 0;
        }
        zlVar.a(lrVar, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(zl zlVar, Runnable runnable) {
        wh.p.g(zlVar, "this$0");
        wh.p.g(runnable, "$runnable");
        zlVar.a.b(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(zl zlVar, Runnable runnable, long j) {
        wh.p.g(zlVar, "this$0");
        wh.p.g(runnable, "$runnable");
        zlVar.b(runnable);
    }

    public static /* synthetic */ void a(zl zlVar, Runnable runnable, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postOnUIThread");
        }
        if ((i & 2) != 0) {
            j = 0;
        }
        zlVar.a(runnable, j);
    }

    public static /* synthetic */ void a(zl zlVar, vh.a aVar, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postTask");
        }
        if ((i & 2) != 0) {
            j = 0;
        }
        zlVar.a((vh.a<ih.s>) aVar, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(zl zlVar, Runnable runnable) {
        wh.p.g(zlVar, "this$0");
        wh.p.g(runnable, "$runnable");
        Choreographer.getInstance().postFrameCallback(new k30(zlVar, runnable));
    }

    public final Handler a() {
        return this.a.a();
    }

    public final IronSource.AD_UNIT a(LevelPlay.AdFormat adFormat) {
        wh.p.g(adFormat, "adFormat");
        return com.unity3d.mediation.a.a(adFormat);
    }

    public final void a(long j, qs.a aVar, long j2) throws JSONException {
        wh.p.g(aVar, "responseOrigin");
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        jSONObjectJsonObjectInit.put("isMultipleAdUnits", 1);
        jSONObjectJsonObjectInit.put("duration", j);
        String strA = aVar.a();
        wh.p.f(strA, "responseOrigin.value");
        jSONObjectJsonObjectInit.put("ext1", a(strA, j2));
        au.a(516, jSONObjectJsonObjectInit);
    }

    public final void a(Context context) {
        wh.p.g(context, "context");
        IntegrationHelper.validateIntegration(context.getApplicationContext());
    }

    public final void a(lr lrVar) {
        wh.p.g(lrVar, "safeRunnable");
        a(this, lrVar, 0L, 2, (Object) null);
    }

    public final void a(lr lrVar, long j) {
        wh.p.g(lrVar, "safeRunnable");
        this.a.a(lrVar, j);
    }

    public final void a(qr qrVar, long j) throws JSONException {
        wh.p.g(qrVar, "error");
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        jSONObjectJsonObjectInit.put("errorCode", qrVar.c());
        jSONObjectJsonObjectInit.put("reason", qrVar.d());
        jSONObjectJsonObjectInit.put("isMultipleAdUnits", 1);
        jSONObjectJsonObjectInit.put("duration", j);
        au.a(515, jSONObjectJsonObjectInit);
    }

    public final void a(Runnable runnable) {
        wh.p.g(runnable, "callback");
        this.a.a(runnable);
    }

    public final void a(Runnable runnable, long j) {
        wh.p.g(runnable, "runnable");
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(runnable), j);
    }

    public final void a(String str, int i, String str2) throws JSONException {
        wh.p.g(str, "adUnitId");
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        jSONObjectJsonObjectInit.put("errorCode", i);
        jSONObjectJsonObjectInit.putOpt("reason", str2);
        jSONObjectJsonObjectInit.put("mediationAdUnitId", str);
        jSONObjectJsonObjectInit.put("isMultipleAdUnits", 1);
        au.a(88007, jSONObjectJsonObjectInit);
    }

    public final void a(String str, LevelPlay.AdFormat adFormat, int i, String str2) throws JSONException {
        wh.p.g(str, "placementName");
        wh.p.g(adFormat, "adFormat");
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        jSONObjectJsonObjectInit.put("errorCode", i);
        jSONObjectJsonObjectInit.putOpt("reason", str2);
        jSONObjectJsonObjectInit.put("placement", str);
        jSONObjectJsonObjectInit.put("adfName", adFormat.getValue());
        jSONObjectJsonObjectInit.put("adf", au.b(com.unity3d.mediation.a.a(adFormat)));
        jSONObjectJsonObjectInit.put("isMultipleAdUnits", 1);
        au.a(88006, jSONObjectJsonObjectInit);
    }

    public final void a(vh.a<ih.s> aVar, long j) {
        wh.p.g(aVar, "action");
        a((lr) new b(aVar), j);
    }

    public final boolean a(AdapterBaseInterface adapterBaseInterface, IronSource.AD_UNIT ad_unit, String str) {
        wh.p.g(adapterBaseInterface, "networkAdapter");
        wh.p.g(ad_unit, "adFormat");
        wh.p.g(str, "providerName");
        return au.a(adapterBaseInterface, ad_unit, str);
    }

    public final IronSource.AD_UNIT[] a(LevelPlay.AdFormat... adFormatArr) {
        wh.p.g(adFormatArr, "adFormats");
        ArrayList arrayList = new ArrayList();
        for (LevelPlay.AdFormat adFormat : adFormatArr) {
            arrayList.add(a(adFormat));
        }
        return (IronSource.AD_UNIT[]) arrayList.toArray(new IronSource.AD_UNIT[0]);
    }

    public final void b(lr lrVar) {
        wh.p.g(lrVar, "safeRunnable");
        this.a.a(lrVar);
    }

    public final void b(Runnable runnable) {
        wh.p.g(runnable, "runnable");
        a(this, new l30(this, runnable), 0L, 2, (Object) null);
    }

    public final void b(String str, int i, String str2) throws JSONException {
        wh.p.g(str, "adUnitId");
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        jSONObjectJsonObjectInit.put("errorCode", i);
        jSONObjectJsonObjectInit.putOpt("reason", str2);
        jSONObjectJsonObjectInit.put("mediationAdUnitId", str);
        jSONObjectJsonObjectInit.put("isMultipleAdUnits", 1);
        au.a(88008, jSONObjectJsonObjectInit);
    }

    public final void c(Runnable runnable) {
        wh.p.g(runnable, "runnable");
        a(this, new m30(this, runnable), 0L, 2, (Object) null);
    }

    public final void d(Runnable runnable) {
        wh.p.g(runnable, "runnable");
        this.a.b(runnable);
    }

    public final void e(Runnable runnable) {
        wh.p.g(runnable, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, runnable, 0L, 2, null);
    }
}
