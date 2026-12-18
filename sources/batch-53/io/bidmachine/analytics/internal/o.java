package io.bidmachine.analytics.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import io.bidmachine.media3.extractor.ts.TsExtractor;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class o {
    public static final i k = new i(null);
    private static final ih.h<String> l = kotlin.b.b(d.a);
    private static final ih.h<String> m = kotlin.b.b(e.a);
    private static final ih.h<String> n = kotlin.b.b(f.a);
    private static final ih.h<String> o = kotlin.b.b(b.a);
    private static final ih.h<String> p = kotlin.b.b(h.a);
    private static final ih.h<String> q = kotlin.b.b(c.a);
    private static final ih.h<String> r = kotlin.b.b(g.a);
    private static final ih.h<String> s = kotlin.b.b(a.a);
    private final Context a;
    private volatile io.bidmachine.analytics.internal.p b;
    private volatile boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ih.h f170e = kotlin.b.b(new l());
    private final ih.h f = kotlin.b.b(new m());
    private final ih.h g = kotlin.b.b(new n());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ih.h f171h = kotlin.b.b(new C0009o());
    private final ih.h i = kotlin.b.b(new j());
    private final ServiceConnection j = new p();

    public static final class a extends Lambda implements vh.a<String> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final String invoke() {
            return s0.a("cGxheUJpbGxpbmdMaWJyYXJ5VmVyc2lvbg==");
        }
    }

    public static final class b extends Lambda implements vh.a<String> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final String invoke() {
            return s0.a("VkVSU0lPTl9OQU1F");
        }
    }

    public static final class c extends Lambda implements vh.a<String> {
        public static final c a = new c();

        public c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final String invoke() {
            return s0.a("Y29tLmFuZHJvaWQudmVuZGluZy5iaWxsaW5nLkluQXBwQmlsbGluZ1NlcnZpY2UuQklORA==");
        }
    }

    public static final class d extends Lambda implements vh.a<String> {
        public static final d a = new d();

        public d() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final String invoke() {
            return s0.a("Y29tLmFuZHJvaWQuYmlsbGluZ2NsaWVudC5CdWlsZENvbmZpZw==");
        }
    }

    public static final class e extends Lambda implements vh.a<String> {
        public static final e a = new e();

        public e() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final String invoke() {
            return s0.a("Y29tLmFuZHJvaWQuYmlsbGluZ2NsaWVudC5rdHguQnVpbGRDb25maWc=");
        }
    }

    public static final class f extends Lambda implements vh.a<String> {
        public static final f a = new f();

        public f() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final String invoke() {
            return s0.a("Y29tLmdvb2dsZS5hbmRyb2lkLnBsYXkuYmlsbGluZ2NsaWVudC52ZXJzaW9u");
        }
    }

    public static final class g extends Lambda implements vh.a<String> {
        public static final g a = new g();

        public g() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final String invoke() {
            return s0.a("Y29tLmFuZHJvaWQudmVuZGluZw==");
        }
    }

    public static final class h extends Lambda implements vh.a<String> {
        public static final h a = new h();

        public h() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final String invoke() {
            return s0.a("Y29tLmFuZHJvaWQudmVuZGluZy5CSUxMSU5H");
        }
    }

    public static final class j extends Lambda implements vh.a<t0> {
        public j() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final t0 invoke() {
            Object obj;
            t0 t0VarA;
            o oVar = o.this;
            try {
                Result.a aVar = Result.Companion;
                String strP = oVar.p();
                if (strP == null || (t0VarA = t0.d.a(strP)) == null) {
                    String strN = oVar.n();
                    t0VarA = strN != null ? t0.d.a(strN) : null;
                }
                obj = Result.constructor-impl(t0VarA);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th));
            }
            return (t0) (Result.isFailure-impl(obj) ? null : obj);
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.service.reader.apur.BillingManager$getBillingData$2", f = "BillingManager.kt", l = {92}, m = "invokeSuspend")
    public static final class k extends SuspendLambda implements vh.p<hi.i0, mh.c<? super io.bidmachine.analytics.internal.n>, Object> {
        public int a;

        public k(mh.c<? super k> cVar) {
            super(2, cVar);
        }

        public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
            return o.this.new k(cVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(hi.i0 i0Var, mh.c<? super io.bidmachine.analytics.internal.n> cVar) {
            return ((k) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.a;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            while (o.this.b == null) {
                this.a = 1;
                if (hi.o0.a(100L, this) == objF) {
                    return objF;
                }
            }
            io.bidmachine.analytics.internal.p pVar = o.this.b;
            if (pVar != null) {
                return pVar.n();
            }
            return null;
        }
    }

    public static final class l extends Lambda implements vh.a<String> {
        public l() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final String invoke() {
            return o.this.a(o.k.d());
        }
    }

    public static final class m extends Lambda implements vh.a<String> {
        public m() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final String invoke() {
            return o.this.a(o.k.e());
        }
    }

    public static final class n extends Lambda implements vh.a<String> {
        public n() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final String invoke() {
            return o.this.m();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o$o, reason: collision with other inner class name */
    public static final class C0009o extends Lambda implements vh.a<String> {
        public C0009o() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final String invoke() {
            String strO = o.this.o();
            if (strO != null) {
                return strO;
            }
            String strN = o.this.n();
            return strN == null ? o.this.p() : strN;
        }
    }

    public static final class p implements ServiceConnection {
        public p() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            io.bidmachine.analytics.internal.p pVar;
            t0 t0VarL = o.this.l();
            if (t0VarL == null) {
                throw new IllegalArgumentException("Version not found in connected callback".toString());
            }
            o oVar = o.this;
            String strQ = oVar.q();
            if (strQ != null) {
                pVar = new io.bidmachine.analytics.internal.p(new x.a(iBinder, x.a.d.a(t0VarL), null, 4, null), o.this.a.getPackageName(), strQ);
            } else {
                pVar = null;
            }
            oVar.b = pVar;
            o oVar2 = o.this;
            oVar2.c = oVar2.b != null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            o.this.c = false;
            o.this.b = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String m() {
        Object obj;
        try {
            Result.a aVar = Result.Companion;
            Bundle bundle = this.a.getPackageManager().getApplicationInfo(this.a.getPackageName(), TsExtractor.TS_STREAM_TYPE_DC2_H262).metaData;
            obj = Result.constructor-impl(bundle != null ? bundle.getString(k.f()) : null);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    public static final class i {
        private i() {
        }

        public /* synthetic */ i(wh.i iVar) {
            this();
        }

        public final String a() {
            return (String) o.s.getValue();
        }

        public final String b() {
            return (String) o.o.getValue();
        }

        public final String c() {
            return (String) o.q.getValue();
        }

        public final String d() {
            return (String) o.l.getValue();
        }

        public final String e() {
            return (String) o.m.getValue();
        }

        public final String f() {
            return (String) o.n.getValue();
        }

        public final String g() {
            return (String) o.r.getValue();
        }

        public final String h() {
            return (String) o.p.getValue();
        }
    }

    private final Intent k() {
        i iVar = k;
        Intent intent = new Intent(iVar.c());
        intent.setPackage(iVar.g());
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String n() {
        return (String) this.f170e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String o() {
        return (String) this.f.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String p() {
        return (String) this.g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String q() {
        return (String) this.f171h.getValue();
    }

    public final void j() {
        if (this.f169d) {
            this.a.unbindService(this.j);
        }
        this.f169d = false;
    }

    public final t0 l() {
        return (t0) this.i.getValue();
    }

    public final boolean s() {
        return this.a.getPackageManager().checkPermission(k.h(), this.a.getPackageName()) == 0;
    }

    public o(Context context) {
        this.a = context;
    }

    private final ComponentName r() {
        ServiceInfo serviceInfo;
        List<ResolveInfo> listQueryIntentServices = this.a.getPackageManager().queryIntentServices(k(), 0);
        if (listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            return null;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if (!wh.p.b(k.g(), str) || str2 == null) {
            return null;
        }
        return new ComponentName(str, str2);
    }

    public final void i() {
        ComponentName componentNameR = r();
        if (componentNameR != null) {
            String strQ = q();
            if (strQ != null) {
                Context context = this.a;
                Intent intentK = k();
                intentK.setComponent(componentNameR);
                intentK.putExtra(k.a(), strQ);
                if (context.bindService(intentK, this.j, 1)) {
                    this.f169d = true;
                    return;
                }
                throw new IllegalStateException("Can't connect".toString());
            }
            throw new IllegalArgumentException("Library version not found".toString());
        }
        throw new IllegalArgumentException("Component name not found".toString());
    }

    public final boolean t() {
        if (r() != null) {
            return true;
        }
        return false;
    }

    public final Object a(long j2, mh.c<? super io.bidmachine.analytics.internal.n> cVar) {
        return TimeoutKt.d(j2, new k(null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(String str) {
        Object obj;
        try {
            Result.a aVar = Result.Companion;
            Object obj2 = Class.forName(str).getField(k.b()).get(null);
            wh.p.e(obj2, "null cannot be cast to non-null type kotlin.String");
            obj = Result.constructor-impl((String) obj2);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }
}
