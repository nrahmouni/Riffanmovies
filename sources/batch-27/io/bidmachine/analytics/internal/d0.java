package io.bidmachine.analytics.internal;

import android.content.Context;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.media3.exoplayer.drm.ExoMediaDrm;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Lambda;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class d0 extends i {
    public static final b l = new b(null);
    private final e0 g;
    private final vh.l<Context, o> h;
    private Context i;
    private o j;
    private final String k;

    public static final class a extends Lambda implements vh.l<Context, o> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final o invoke(Context context) {
            return new o(context);
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.service.reader.apur.PurchaseReaderService", f = "PurchaseReaderService.kt", l = {26}, m = "dataHash")
    public static final class c extends ContinuationImpl {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public c(mh.c<? super c> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= ExoMediaDrm.KeyRequest.REQUEST_TYPE_UNKNOWN;
            return d0.this.a(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d0(e0 e0Var, vh.l<? super Context, o> lVar) {
        this.g = e0Var;
        this.h = lVar;
        this.k = "apur";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object a(ReaderConfig.Rule rule, mh.c<? super String> cVar) throws FileNotFoundException {
        c cVar2;
        d0 d0Var;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i = cVar2.d;
            if ((i & ExoMediaDrm.KeyRequest.REQUEST_TYPE_UNKNOWN) != 0) {
                cVar2.d = i - ExoMediaDrm.KeyRequest.REQUEST_TYPE_UNKNOWN;
            } else {
                cVar2 = new c(cVar);
            }
        } else {
            cVar2 = new c(cVar);
        }
        Object objA = cVar2.b;
        Object objF = nh.a.f();
        int i2 = cVar2.d;
        if (i2 == 0) {
            kotlin.c.b(objA);
            o oVar = this.j;
            if (oVar == null) {
                throw new IllegalArgumentException("Not configured".toString());
            }
            gi.b.a aVar = gi.b.b;
            long jQ = gi.b.q(gi.d.s(10, DurationUnit.SECONDS));
            cVar2.a = this;
            cVar2.d = 1;
            objA = oVar.a(jQ, cVar2);
            if (objA == objF) {
                return objF;
            }
            d0Var = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d0Var = (d0) cVar2.a;
            kotlin.c.b(objA);
        }
        n nVar = (n) objA;
        d0Var.g.a(nVar);
        if (nVar == null) {
            throw new FileNotFoundException("Data not received yet");
        }
        if (nVar.e()) {
            throw new FileNotFoundException("Data is empty");
        }
        return nVar.a();
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(wh.i iVar) {
            this();
        }
    }

    public /* synthetic */ d0(e0 e0Var, vh.l lVar, int i, wh.i iVar) {
        this(e0Var, (i & 2) != 0 ? a.a : lVar);
    }

    public String a() {
        return this.k;
    }

    public void d(Context context) {
        this.i = context;
    }

    public void f(Context context) {
        o oVar = this.j;
        if (oVar != null) {
            oVar.i();
        }
        super.f(context);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public void b(i.a aVar) {
        super.a(aVar);
        Context context = this.i;
        if (context == null) {
            throw new IllegalArgumentException("Context is null".toString());
        }
        if (aVar.c().size() != 1) {
            throw new IllegalStateException(("Reader " + a() + " should contains only one rule, received " + aVar.c().size()).toString());
        }
        List listK0 = fi.b0.K0(s0.b(((ReaderConfig.Rule) jh.b0.W(aVar.c())).getPath()), new String[]{"-"}, false, 0, 6, null);
        if (listK0.size() != 2) {
            throw new IllegalStateException("Path should contains min and max value".toString());
        }
        t0.a aVar2 = t0.d;
        t0 t0VarA = aVar2.a(fi.b0.e1((String) listK0.get(0)).toString());
        if (t0VarA == null) {
            throw new IllegalStateException("Min version not found".toString());
        }
        t0 t0VarA2 = aVar2.a(fi.b0.e1((String) listK0.get(1)).toString());
        if (t0VarA2 == null) {
            throw new IllegalStateException("Max version not found".toString());
        }
        o oVar = this.j;
        if (oVar == null) {
            oVar = (o) this.h.invoke(context);
        }
        this.j = oVar;
        t0 t0VarL = oVar.l();
        if (t0VarL == null) {
            throw new IllegalStateException("Version not found".toString());
        }
        if (t0VarL.compareTo(t0VarA) < 0 || t0VarL.compareTo(t0VarA2) > 0) {
            throw new IllegalStateException(("Version " + t0VarL + " not supported by config").toString());
        }
        if (!oVar.t()) {
            throw new IllegalStateException("No host found".toString());
        }
        if (!oVar.s()) {
            throw new IllegalStateException("No permission".toString());
        }
    }

    public void e(Context context) {
        super.e(context);
        o oVar = this.j;
        if (oVar != null) {
            oVar.j();
        }
    }
}
