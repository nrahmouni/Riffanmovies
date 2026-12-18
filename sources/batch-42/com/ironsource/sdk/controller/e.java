package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.Log;
import com.ironsource.d9;
import com.ironsource.db;
import com.ironsource.ih;
import com.ironsource.ir;
import com.ironsource.jh;
import com.ironsource.kh;
import com.ironsource.l0;
import com.ironsource.lg;
import com.ironsource.n9;
import com.ironsource.p8;
import com.ironsource.ph;
import com.ironsource.q3;
import com.ironsource.qh;
import com.ironsource.qm;
import com.ironsource.rw;
import com.ironsource.s9;
import com.ironsource.sa;
import com.ironsource.sc;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sm;
import com.ironsource.t9;
import com.ironsource.ta;
import com.ironsource.tc;
import com.ironsource.tm;
import com.ironsource.tn;
import com.ironsource.u9;
import com.ironsource.ue;
import com.ironsource.w9;
import com.ironsource.we;
import com.ironsource.x9;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e implements com.ironsource.sdk.controller.c, com.ironsource.sdk.controller.l {
    private com.ironsource.sdk.controller.l b;
    private CountDownTimer d;
    private final lg g;
    private final rw h;
    private final tn k;
    private final String a = e.class.getSimpleName();
    private ih.b c = ih.b.None;
    private final p8 e = new p8("NativeCommandExecutor");
    private final p8 f = new p8("ControllerCommandsExecutor");
    private final Map<String, com.ironsource.sdk.controller.l.a> i = new HashMap();
    private final Map<String, com.ironsource.sdk.controller.l.b> j = new HashMap();

    public class a implements Runnable {
        public final /* synthetic */ JSONObject a;
        public final /* synthetic */ t9 b;

        public a(JSONObject jSONObject, t9 t9Var) {
            this.a = jSONObject;
            this.b = t9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.b != null) {
                e.this.b.a(this.a, this.b);
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ sa a;
        public final /* synthetic */ Map b;
        public final /* synthetic */ t9 c;

        public b(sa saVar, Map map, t9 t9Var) {
            this.a = saVar;
            this.b = map;
            this.c = t9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.b != null) {
                e.this.b.a(this.a, this.b, this.c);
            }
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ sa c;
        public final /* synthetic */ s9 d;

        public c(String str, String str2, sa saVar, s9 s9Var) {
            this.a = str;
            this.b = str2;
            this.c = saVar;
            this.d = s9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.b != null) {
                e.this.b.a(this.a, this.b, this.c, this.d);
            }
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ JSONObject a;
        public final /* synthetic */ s9 b;

        public d(JSONObject jSONObject, s9 s9Var) {
            this.a = jSONObject;
            this.b = s9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.b != null) {
                e.this.b.a(this.a, this.b);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$e, reason: collision with other inner class name */
    public class RunnableC0007e implements Runnable {
        public final /* synthetic */ sa a;

        public RunnableC0007e(sa saVar) {
            this.a = saVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.b != null) {
                e.this.b.a(this.a);
            }
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ sa a;

        public f(sa saVar) {
            this.a = saVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.b != null) {
                e.this.b.b(this.a);
            }
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ sa a;
        public final /* synthetic */ Map b;
        public final /* synthetic */ s9 c;

        public g(sa saVar, Map map, s9 s9Var) {
            this.a = saVar;
            this.b = map;
            this.c = s9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.b != null) {
                e.this.b.a(this.a, this.b, this.c);
            }
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ com.ironsource.sdk.controller.l.a a;
        public final /* synthetic */ com.ironsource.sdk.controller.f.c b;

        public h(com.ironsource.sdk.controller.l.a aVar, com.ironsource.sdk.controller.f.c cVar) {
            this.a = aVar;
            this.b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.b != null) {
                if (this.a != null) {
                    e.this.i.put(this.b.f(), this.a);
                }
                e.this.b.a(this.b, this.a);
            }
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ JSONObject a;

        public i(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.b != null) {
                e.this.b.b(this.a);
            }
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.b != null) {
                e.this.b.destroy();
                e.this.b = null;
            }
        }
    }

    public class k extends CountDownTimer {
        public k(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.i(e.this.a, "Global Controller Timer Finish");
            e.this.d("controller html - download timeout");
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            Logger.i(e.this.a, "Global Controller Timer Tick " + j);
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.c();
        }
    }

    public class m implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public m(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                e eVar = e.this;
                eVar.b = eVar.b(eVar.h.b(), e.this.h.d(), e.this.h.f(), e.this.h.e(), e.this.h.g(), e.this.h.c(), this.a, this.b);
                e.this.b.a();
            } catch (Throwable th) {
                n9.d().a(th);
                e.this.d(Log.getStackTraceString(th));
            }
        }
    }

    public class n extends CountDownTimer {
        public n(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.i(e.this.a, "Recovered Controller | Global Controller Timer Finish");
            e.this.d("controller html - download timeout");
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            Logger.i(e.this.a, "Recovered Controller | Global Controller Timer Tick " + j);
        }
    }

    public class o implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ sa c;
        public final /* synthetic */ u9 d;

        public o(String str, String str2, sa saVar, u9 u9Var) {
            this.a = str;
            this.b = str2;
            this.c = saVar;
            this.d = u9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.b != null) {
                e.this.b.a(this.a, this.b, this.c, this.d);
            }
        }
    }

    public class p implements Runnable {
        public final /* synthetic */ JSONObject a;
        public final /* synthetic */ u9 b;

        public p(JSONObject jSONObject, u9 u9Var) {
            this.a = jSONObject;
            this.b = u9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.b != null) {
                e.this.b.a(this.a, this.b);
            }
        }
    }

    public class q implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ sa c;
        public final /* synthetic */ t9 d;

        public q(String str, String str2, sa saVar, t9 t9Var) {
            this.a = str;
            this.b = str2;
            this.c = saVar;
            this.d = t9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.b != null) {
                e.this.b.a(this.a, this.b, this.c, this.d);
            }
        }
    }

    public class r implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ t9 b;

        public r(String str, t9 t9Var) {
            this.a = str;
            this.b = t9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.b != null) {
                e.this.b.a(this.a, this.b);
            }
        }
    }

    public class s implements Runnable {
        public final /* synthetic */ sa a;
        public final /* synthetic */ Map b;
        public final /* synthetic */ t9 c;

        public s(sa saVar, Map map, t9 t9Var) {
            this.a = saVar;
            this.b = map;
            this.c = t9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            ph.a(ir.j, new kh().a("demandsourcename", this.a.f()).a("producttype", qh.a(this.a, ih.e.Interstitial)).a("isbiddinginstance", Boolean.valueOf(qh.a(this.a))).a("custom_c", Long.valueOf(l0.a.b(this.a.h()))).a());
            if (e.this.b != null) {
                e.this.b.b(this.a, this.b, this.c);
            }
        }
    }

    public e(Context context, d9 d9Var, ta taVar, lg lgVar, int i2, JSONObject jSONObject, String str, String str2, tn tnVar) {
        this.k = tnVar;
        this.g = lgVar;
        String networkStorageDir = IronSourceStorageUtils.getNetworkStorageDir(context);
        db dbVarA = db.a(networkStorageDir, lgVar, jSONObject);
        this.h = new rw(context, d9Var, taVar, i2, dbVarA, networkStorageDir);
        a(context, d9Var, taVar, i2, dbVarA, networkStorageDir, str, str2);
    }

    private void a(Context context, d9 d9Var, ta taVar, int i2, db dbVar, String str, String str2, String str3) {
        int iC = qm.S().d().c();
        if (iC > 0) {
            ph.a(ir.B, new kh().a("generalmessage", String.valueOf(iC)).a());
        }
        a(new x(this, context, d9Var, taVar, i2, dbVar, str, str2, str3), iC);
        this.d = new k(200000L, 1000L).start();
    }

    private void a(ih.e eVar, sa saVar, String str, String str2) {
        Logger.i(this.a, "recoverWebController for product: " + eVar.toString());
        kh khVar = new kh();
        khVar.a("producttype", eVar.toString());
        khVar.a("demandsourcename", saVar.f());
        ph.a(ir.b, khVar.a());
        this.h.n();
        destroy();
        b(new m(str, str2));
        this.d = new n(200000L, 1000L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.ironsource.sdk.controller.f.a aVar) {
        com.ironsource.sdk.controller.l.a aVarRemove = this.i.remove(aVar.c());
        if (aVarRemove != null) {
            aVarRemove.a(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(sm smVar) {
        com.ironsource.sdk.controller.l.b bVar = this.j.get(smVar.d());
        if (bVar != null) {
            bVar.a(smVar);
        }
    }

    private void a(Runnable runnable, long j2) {
        lg lgVar = this.g;
        if (lgVar != null) {
            lgVar.d(runnable, j2);
        } else {
            Logger.e(this.a, "mThreadManager = null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public v b(Context context, d9 d9Var, ta taVar, int i2, db dbVar, String str, String str2, String str3) throws Throwable {
        ph.a(ir.c);
        v vVar = new v(context, taVar, d9Var, this, this.g, i2, dbVar, str, h(), i(), str2, str3);
        tc tcVar = new tc(context, dbVar, new sc(this.g.a()), new tm(dbVar.a()));
        vVar.a(new u(context));
        vVar.a(new com.ironsource.sdk.controller.o(context));
        vVar.a(new com.ironsource.sdk.controller.q(context));
        vVar.a(new com.ironsource.sdk.controller.i(context));
        vVar.a(new com.ironsource.sdk.controller.a(context));
        vVar.a(new com.ironsource.sdk.controller.j(dbVar.a(), tcVar));
        vVar.a(new q3());
        vVar.a(new x9(context, new w9()));
        return vVar;
    }

    private void b(Runnable runnable) {
        a(runnable, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Context context, d9 d9Var, ta taVar, int i2, db dbVar, String str, String str2, String str3) {
        try {
            v vVarB = b(context, d9Var, taVar, i2, dbVar, str, str2, str3);
            this.b = vVarB;
            vVarB.a();
        } catch (Throwable th) {
            n9.d().a(th);
            d(Log.getStackTraceString(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        ph.a(ir.d, new kh().a("callfailreason", str).a());
        this.c = ih.b.Loading;
        this.b = new com.ironsource.sdk.controller.n(str, this.g);
        this.e.c();
        this.e.a();
        lg lgVar = this.g;
        if (lgVar != null) {
            lgVar.c(new l());
        }
    }

    private void e(String str) {
        IronSourceNetwork.updateInitFailed(new jh(1001, str));
    }

    private com.ironsource.sdk.controller.l.a h() {
        return new y(this);
    }

    private com.ironsource.sdk.controller.l.b i() {
        return new w(this);
    }

    private void k() {
        Logger.i(this.a, "handleReadyState");
        this.c = ih.b.Ready;
        CountDownTimer countDownTimer = this.d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        m();
        this.f.c();
        this.f.a();
        com.ironsource.sdk.controller.l lVar = this.b;
        if (lVar != null) {
            lVar.e();
        }
    }

    private boolean l() {
        return ih.b.Ready.equals(this.c);
    }

    private void m() {
        this.h.a(true);
        com.ironsource.sdk.controller.l lVar = this.b;
        if (lVar != null) {
            lVar.a(this.h.i());
        }
    }

    public void a() {
    }

    public void a(Activity activity) {
        this.b.a(activity);
    }

    public void a(Context context) {
        com.ironsource.sdk.controller.l lVar;
        if (!l() || (lVar = this.b) == null) {
            return;
        }
        lVar.a(context);
    }

    public void a(sa saVar) {
        this.f.a(new RunnableC0007e(saVar));
    }

    public void a(sa saVar, Map<String, String> map, s9 s9Var) {
        this.f.a(new g(saVar, map, s9Var));
    }

    public void a(sa saVar, Map<String, String> map, t9 t9Var) {
        this.f.a(new b(saVar, map, t9Var));
    }

    public void a(com.ironsource.sdk.controller.f.c cVar, com.ironsource.sdk.controller.l.a aVar) {
        this.f.a(new h(aVar, cVar));
    }

    public void a(ue ueVar) {
        ir.a aVar;
        kh khVar;
        StringBuilder sb;
        we weVarB = ueVar.b();
        if (weVarB == we.c) {
            aVar = ir.A;
            khVar = new kh();
            sb = new StringBuilder();
        } else {
            if (weVarB != we.d) {
                return;
            }
            com.ironsource.sdk.controller.n nVar = new com.ironsource.sdk.controller.n(ueVar.a(), this.g);
            this.b = nVar;
            this.k.a(nVar.g());
            ph.a(ir.d, new kh().a("callfailreason", ueVar.a() + " : strategy: " + weVarB).a());
            aVar = ir.A;
            khVar = new kh();
            sb = new StringBuilder();
        }
        sb.append(ueVar.a());
        sb.append(" : strategy: ");
        sb.append(weVarB);
        ph.a(aVar, khVar.a("generalmessage", sb.toString()).a());
    }

    public void a(Runnable runnable) {
        this.e.a(runnable);
    }

    public void a(String str, com.ironsource.sdk.controller.l.b bVar) {
        this.j.put(str, bVar);
    }

    public void a(String str, t9 t9Var) {
        Logger.i(this.a, "load interstitial");
        this.f.a(new r(str, t9Var));
    }

    public void a(String str, String str2, sa saVar, s9 s9Var) {
        if (this.h.a(g(), this.c)) {
            a(ih.e.Banner, saVar, str, str2);
        }
        this.f.a(new c(str, str2, saVar, s9Var));
    }

    public void a(String str, String str2, sa saVar, t9 t9Var) {
        if (this.h.a(g(), this.c)) {
            a(ih.e.Interstitial, saVar, str, str2);
        }
        this.f.a(new q(str, str2, saVar, t9Var));
    }

    public void a(String str, String str2, sa saVar, u9 u9Var) {
        if (this.h.a(g(), this.c)) {
            a(ih.e.RewardedVideo, saVar, str, str2);
        }
        this.f.a(new o(str, str2, saVar, u9Var));
    }

    public void a(JSONObject jSONObject) {
    }

    public void a(JSONObject jSONObject, s9 s9Var) {
        this.f.a(new d(jSONObject, s9Var));
    }

    public void a(JSONObject jSONObject, t9 t9Var) {
        this.f.a(new a(jSONObject, t9Var));
    }

    public void a(JSONObject jSONObject, u9 u9Var) {
        this.f.a(new p(jSONObject, u9Var));
    }

    public boolean a(String str) {
        if (this.b == null || !l()) {
            return false;
        }
        return this.b.a(str);
    }

    public void b() {
        Logger.i(this.a, "handleControllerLoaded");
        this.c = ih.b.Loaded;
        this.e.c();
        this.e.a();
    }

    public void b(Context context) {
        com.ironsource.sdk.controller.l lVar;
        if (!l() || (lVar = this.b) == null) {
            return;
        }
        lVar.b(context);
    }

    public void b(sa saVar) {
        this.f.a(new f(saVar));
    }

    public void b(sa saVar, Map<String, String> map, t9 t9Var) {
        this.f.a(new s(saVar, map, t9Var));
    }

    public void b(String str) {
        Logger.i(this.a, "handleControllerFailed ");
        kh khVar = new kh();
        khVar.a("callfailreason", str);
        khVar.a("generalmessage", String.valueOf(this.h.l()));
        ph.a(ir.o, khVar.a());
        this.h.a(false);
        e(str);
        if (this.d != null) {
            Logger.i(this.a, "cancel timer mControllerReadyTimer");
            this.d.cancel();
        }
        d(str);
    }

    public void b(JSONObject jSONObject) {
        this.f.a(new i(jSONObject));
    }

    public void c() {
        Logger.i(this.a, "handleControllerReady ");
        this.k.a(g());
        if (ih.c.Web.equals(g())) {
            ph.a(ir.e, new kh().a("generalmessage", String.valueOf(this.h.l())).a());
            IronSourceNetwork.updateInitSucceeded();
        }
        k();
    }

    public void c(String str) {
        ph.a(ir.y, new kh().a("generalmessage", str).a());
        CountDownTimer countDownTimer = this.d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        d(str);
    }

    public void d() {
        com.ironsource.sdk.controller.l lVar;
        if (!l() || (lVar = this.b) == null) {
            return;
        }
        lVar.d();
    }

    public void destroy() {
        Logger.i(this.a, "destroy controller");
        CountDownTimer countDownTimer = this.d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        p8 p8Var = this.f;
        if (p8Var != null) {
            p8Var.b();
        }
        this.d = null;
        b(new j());
    }

    @Deprecated
    public void e() {
    }

    public void f() {
        com.ironsource.sdk.controller.l lVar;
        if (!l() || (lVar = this.b) == null) {
            return;
        }
        lVar.f();
    }

    public ih.c g() {
        com.ironsource.sdk.controller.l lVar = this.b;
        return lVar != null ? lVar.g() : ih.c.None;
    }

    public com.ironsource.sdk.controller.l j() {
        return this.b;
    }
}
