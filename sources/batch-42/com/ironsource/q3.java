package com.ironsource;

import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.concurrent.Executors;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class q3 {
    public static final b a = new b(null);
    private static final String b;

    public static final class a {
        private final String a;
        private final ih.e b;
        private final String c;
        private final JSONObject d;

        public a(String str, ih.e eVar, String str2, JSONObject jSONObject) {
            wh.p.g(str, sh.a);
            wh.p.g(eVar, "productType");
            wh.p.g(str2, "demandSourceName");
            wh.p.g(jSONObject, com.ironsource.sdk.controller.f.b.d);
            this.a = str;
            this.b = eVar;
            this.c = str2;
            this.d = jSONObject;
        }

        public static /* synthetic */ a a(a aVar, String str, ih.e eVar, String str2, JSONObject jSONObject, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.a;
            }
            if ((i & 2) != 0) {
                eVar = aVar.b;
            }
            if ((i & 4) != 0) {
                str2 = aVar.c;
            }
            if ((i & 8) != 0) {
                jSONObject = aVar.d;
            }
            return aVar.a(str, eVar, str2, jSONObject);
        }

        public final a a(String str, ih.e eVar, String str2, JSONObject jSONObject) {
            wh.p.g(str, sh.a);
            wh.p.g(eVar, "productType");
            wh.p.g(str2, "demandSourceName");
            wh.p.g(jSONObject, com.ironsource.sdk.controller.f.b.d);
            return new a(str, eVar, str2, jSONObject);
        }

        public final String a() {
            return this.a;
        }

        public final ih.e b() {
            return this.b;
        }

        public final String c() {
            return this.c;
        }

        public final JSONObject d() {
            return this.d;
        }

        public final String e() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            a aVar = (a) obj;
            return wh.p.b(this.a, aVar.a) && this.b == aVar.b && wh.p.b(this.c, aVar.c) && wh.p.b(this.d.toString(), aVar.d.toString());
        }

        public final String f() {
            return this.a;
        }

        public final JSONObject g() {
            return this.d;
        }

        public final ih.e h() {
            return this.b;
        }

        public int hashCode() {
            return super.hashCode();
        }

        public final JSONObject i() throws JSONException {
            JSONObject jSONObjectPut = IronSourceVideoBridge.jsonObjectInit(this.d.toString()).put("productType", this.b).put("demandSourceName", this.c);
            wh.p.f(jSONObjectPut, "JSONObject(params.toStri…eName\", demandSourceName)");
            return jSONObjectPut;
        }

        public String toString() {
            return "CallbackResult(name=" + this.a + ", productType=" + this.b + ", demandSourceName=" + this.c + ", params=" + this.d + ')';
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(wh.i iVar) {
            this();
        }
    }

    @oh.d(c = "com.ironsource.sdk.controller.androidSandbox.AndroidSandboxJSHandler$handleAttributionClick$1", f = "AndroidSandboxJSHandler.kt", l = {80}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements vh.p<hi.i0, mh.c<? super ih.s>, Object> {
        public int a;
        public final /* synthetic */ MeasurementManager c;
        public final /* synthetic */ Uri d;
        public final /* synthetic */ MotionEvent e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MeasurementManager measurementManager, Uri uri, MotionEvent motionEvent, mh.c<? super c> cVar) {
            super(2, cVar);
            this.c = measurementManager;
            this.d = uri;
            this.e = motionEvent;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(hi.i0 i0Var, mh.c<? super ih.s> cVar) {
            return ((c) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
            return q3.this.new c(this.c, this.d, this.e, cVar);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.a;
            if (i == 0) {
                kotlin.c.b(obj);
                q3 q3Var = q3.this;
                MeasurementManager measurementManager = this.c;
                Uri uri = this.d;
                wh.p.f(uri, "uri");
                MotionEvent motionEvent = this.e;
                this.a = 1;
                if (q3Var.a(measurementManager, uri, motionEvent, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return ih.s.a;
        }
    }

    @oh.d(c = "com.ironsource.sdk.controller.androidSandbox.AndroidSandboxJSHandler$handleAttributionImpression$1", f = "AndroidSandboxJSHandler.kt", l = {60}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements vh.p<hi.i0, mh.c<? super ih.s>, Object> {
        public int a;
        public final /* synthetic */ MeasurementManager c;
        public final /* synthetic */ Uri d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(MeasurementManager measurementManager, Uri uri, mh.c<? super d> cVar) {
            super(2, cVar);
            this.c = measurementManager;
            this.d = uri;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(hi.i0 i0Var, mh.c<? super ih.s> cVar) {
            return ((d) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
            return q3.this.new d(this.c, this.d, cVar);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.a;
            if (i == 0) {
                kotlin.c.b(obj);
                q3 q3Var = q3.this;
                MeasurementManager measurementManager = this.c;
                Uri uri = this.d;
                wh.p.f(uri, "uri");
                this.a = 1;
                if (q3Var.a(measurementManager, uri, null, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return ih.s.a;
        }
    }

    static {
        String name = b.class.getName();
        wh.p.f(name, "this::class.java.name");
        b = name;
    }

    private final a a(Context context, s3.a aVar) {
        MeasurementManager measurementManagerA = i1.a(context);
        if (measurementManagerA == null) {
            Logger.i(b, "could not obtain measurement manager");
            return a(aVar, "could not obtain measurement manager");
        }
        try {
            if (aVar instanceof s3.a.b) {
                return a(aVar, measurementManagerA);
            }
            if (aVar instanceof s3.a.a) {
                return a((s3.a.a) aVar, measurementManagerA);
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            n9.d().a(e);
            return a(aVar, "failed to handle attribution, message: " + e.getMessage());
        }
    }

    private final a a(s3.a.a aVar, MeasurementManager measurementManager) {
        Uri uri = Uri.parse(aVar.getUrl());
        long jUptimeMillis = SystemClock.uptimeMillis();
        hi.h.f(null, new c(measurementManager, uri, MotionEvent.obtain(jUptimeMillis, jUptimeMillis, aVar.m(), aVar.n().c(), aVar.n().d(), aVar.o()), null), 1, null);
        return a(aVar);
    }

    private final a a(s3.a aVar) throws JSONException {
        JSONObject jSONObjectPut = IronSourceVideoBridge.jsonObjectInit().put(com.ironsource.sdk.controller.f.b.d, IronSourceVideoBridge.jsonObjectInit().put("type", aVar instanceof s3.a.a ? "click" : "impression"));
        String strC = aVar.c();
        ih.e eVarB = aVar.b();
        String strD = aVar.d();
        wh.p.f(jSONObjectPut, com.ironsource.sdk.controller.f.b.d);
        return new a(strC, eVarB, strD, jSONObjectPut);
    }

    private final a a(s3.a aVar, MeasurementManager measurementManager) {
        hi.h.f(null, new d(measurementManager, Uri.parse(aVar.getUrl()), null), 1, null);
        return a(aVar);
    }

    private final a a(s3 s3Var, String str) throws JSONException {
        JSONObject jSONObjectPut = IronSourceVideoBridge.jsonObjectInit().put(com.ironsource.sdk.controller.f.b.f, str).put("type", s3Var instanceof s3.a.a ? "click" : "impression");
        String strA = s3Var.a();
        ih.e eVarB = s3Var.b();
        String strD = s3Var.d();
        JSONObject jSONObjectPut2 = IronSourceVideoBridge.jsonObjectInit().put(com.ironsource.sdk.controller.f.b.d, jSONObjectPut);
        wh.p.f(jSONObjectPut2, "JSONObject().put(\"params\", payload)");
        return new a(strA, eVarB, strD, jSONObjectPut2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public final Object a(MeasurementManager measurementManager, Uri uri, MotionEvent motionEvent, mh.c<? super ih.s> cVar) {
        mh.f fVar = new mh.f(IntrinsicsKt__IntrinsicsJvmKt.d(cVar));
        measurementManager.registerSource(uri, motionEvent, Executors.newSingleThreadExecutor(), r3.a(fVar));
        Object objA = fVar.a();
        if (objA == nh.a.f()) {
            oh.f.c(cVar);
        }
        return objA == nh.a.f() ? objA : ih.s.a;
    }

    public final a a(Context context, s3 s3Var) {
        wh.p.g(context, "context");
        wh.p.g(s3Var, "message");
        if (s3Var instanceof s3.a) {
            return a(context, (s3.a) s3Var);
        }
        throw new NoWhenBranchMatchedException();
    }
}
