package com.ironsource;

import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.OutcomeReceiver;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class iq {
    private final vf a;
    private final vh.a<Long> b;
    private final bg c;
    private final Executor d;

    public /* synthetic */ class a extends FunctionReferenceImpl implements vh.a<Long> {
        public static final a a = new a();

        public a() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public static final class b implements OutcomeReceiver {
        public b() {
        }

        @Override // android.os.OutcomeReceiver
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onError(Exception exc) {
            wh.p.g(exc, "error");
            iq.this.a(exc.getMessage());
        }

        @Override // android.os.OutcomeReceiver
        public void onResult(Object obj) {
            iq.this.c();
        }
    }

    public iq() {
        this(null, null, null, null, 15, null);
    }

    public iq(vf vfVar, vh.a<Long> aVar, bg bgVar, Executor executor) {
        wh.p.g(vfVar, "eventManager");
        wh.p.g(aVar, "getTimeFunction");
        wh.p.g(bgVar, "serviceProvider");
        wh.p.g(executor, "executor");
        this.a = vfVar;
        this.b = aVar;
        this.c = bgVar;
        this.d = executor;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ iq(vf vfVar, vh.a aVar, bg bgVar, Executor executor, int i, wh.i iVar) {
        if ((i & 1) != 0) {
            vfVar = er.i();
            wh.p.f(vfVar, "getInstance()");
        }
        aVar = (i & 2) != 0 ? a.a : aVar;
        bgVar = (i & 4) != 0 ? qm.r.d() : bgVar;
        if ((i & 8) != 0) {
            executor = Executors.newSingleThreadExecutor();
            wh.p.f(executor, "newSingleThreadExecutor()");
        }
        this(vfVar, aVar, bgVar, executor);
    }

    private final Uri a(Context context) {
        rf rfVarF = this.c.f();
        String connectionType = IronSourceUtils.getConnectionType(context);
        Uri uriBuild = new Uri.Builder().scheme("https").authority("android-att.ironsrc.mobi").path("register_trigger").appendQueryParameter("osVersion", Build.VERSION.RELEASE).appendQueryParameter("apiLevel", String.valueOf(Build.VERSION.SDK_INT)).appendQueryParameter(og.B, Build.MODEL).appendQueryParameter("sdkVersion", IronSourceUtils.getSDKVersion()).appendQueryParameter("bundleID", context.getPackageName()).appendQueryParameter("gaid", rfVarF.p(context)).appendQueryParameter(je.J0, rfVarF.G(context)).appendQueryParameter(je.L0, rfVarF.t(context)).appendQueryParameter("isFirstSession", String.valueOf(b(context))).appendQueryParameter("coppa", b()).appendQueryParameter(je.h0, String.valueOf(i1.a())).appendQueryParameter("origin", "1").appendQueryParameter("timestamp", String.valueOf(((Number) this.b.invoke()).longValue())).appendQueryParameter(og.H, rfVarF.b(context)).appendQueryParameter("deviceCarrier", rfVarF.j(context)).appendQueryParameter(og.G, connectionType).appendQueryParameter("wifi", String.valueOf(fi.y.B(connectionType, "wifi", true))).build();
        wh.p.f(uriBuild, "Builder()\n        .schem…arameter\n        .build()");
        return uriBuild;
    }

    @SuppressLint({"NewApi"})
    private final OutcomeReceiver a() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        this.a.a(new wb(56, IronSourceVideoBridge.jsonObjectInit().put(com.ironsource.sdk.controller.f.b.f, str)));
    }

    private final String b() {
        ConcurrentHashMap<String, List<String>> concurrentHashMapC = tk.b().c();
        List<String> list = concurrentHashMapC != null ? concurrentHashMapC.get(com.ironsource.mediationsdk.metadata.a.b) : null;
        String str = list != null ? (String) jh.b0.W(list) : null;
        return str == null ? VersionInfo.MAVEN_GROUP : str;
    }

    private final boolean b(Context context) {
        return IronSourceUtils.getFirstSession(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        this.a.a(new wb(55, null));
    }

    private final void d() {
        this.a.a(new wb(54, null));
    }

    @SuppressLint({"NewApi"})
    public final void c(Context context) {
        wh.p.g(context, "context");
        d();
        try {
            MeasurementManager measurementManagerA = i1.a(context);
            if (measurementManagerA == null) {
                a("could not obtain measurement manager");
            } else {
                measurementManagerA.registerTrigger(a(context), this.d, a());
            }
        } catch (Exception e) {
            a(e.getMessage());
            n9.d().a(e);
        }
    }
}
