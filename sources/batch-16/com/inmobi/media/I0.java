package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class I0 extends E1 {
    public final /* synthetic */ Q0 d;

    public final void a() {
        HashMap mapA;
        Q0 q0 = (Q0) ((E1) this).b.get();
        if (q0 != null) {
            try {
                byte bJ = q0.J();
                JSONObject jSONObject = new JSONObject(q0.L());
                AdConfig adConfigJ = q0.j();
                wh.p.d(adConfigJ);
                if (q0.y() == null) {
                    mapA = null;
                } else {
                    boolean z = p9.a;
                    x0 x0VarY = q0.y();
                    mapA = p9.a(x0VarY != null ? x0VarY.h() : null);
                }
                f5 f5Var = this.d.j;
                wh.p.g(jSONObject, "pubContent");
                wh.p.g(adConfigJ, "adConfig");
                P7 p7 = new P7(bJ, jSONObject, null, false, adConfigJ, mapA, null, f5Var);
                Handler handlerD = this.d.D();
                if (handlerD != null) {
                    handlerD.post(new z6.e0(p7, this.d));
                }
            } catch (Exception e) {
                f5 f5Var2 = this.d.j;
                if (f5Var2 != null) {
                    String strE = Q0.e();
                    wh.p.f(strE, "<get-TAG>(...)");
                    ((g5) f5Var2).a(strE, "Exception for handleInterActive ", e);
                }
                q0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 76);
                w5 w5Var = w5.a;
                w5.d.a(c5.a(e, "event"));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I0(Q0 q0) {
        super(q0);
        this.d = q0;
    }

    public final void c() {
        super.c();
        Q0 q0 = (Q0) ((E1) this).b.get();
        if (q0 != null) {
            q0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), true, (short) 40);
        }
    }

    public static final void a(P7 p7, Q0 q0) {
        wh.p.g(p7, "$dataModel");
        wh.p.g(q0, "this$0");
        try {
            f9 f9Var = p7.r;
            h hVarM = q0.m();
            if (f9Var == null || q0.t() == null || hVarM == null) {
                return;
            }
            Context contextT = q0.t();
            wh.p.d(contextT);
            Q0.a(q0, new Ya(contextT, q0.J(), Q0.b(q0, 0), q0.n(), false, null, 0L, null, null, 240));
            Ya yaX = q0.x();
            if (yaX != null) {
                yaX.setAdType(q0.I().b());
            }
            Ya yaX2 = q0.x();
            if (yaX2 != null) {
                ab abVarA = Q0.a(q0);
                AdConfig adConfigJ = q0.j();
                wh.p.d(adConfigJ);
                yaX2.a(abVarA, adConfigJ);
            }
            Ya yaX3 = q0.x();
            if (yaX3 != null) {
                f5 f5Var = yaX3.i;
                if (f5Var != null) {
                    String str = Ya.P0;
                    wh.p.f(str, "TAG");
                    ((g5) f5Var).a(str, "disableUrlsToOpenInExternalApp " + yaX3);
                }
                yaX3.s = true;
            }
            Ya yaX4 = q0.x();
            if (yaX4 != null) {
                yaX4.setBlobProvider(q0);
            }
            Ya yaX5 = q0.x();
            if (yaX5 != null) {
                yaX5.setPreloadView(true);
            }
            Ya yaX6 = q0.x();
            if (yaX6 != null) {
                yaX6.setPlacementId(q0.I().l());
            }
            Ya yaX7 = q0.x();
            if (yaX7 != null) {
                yaX7.setCreativeId(hVarM.o());
            }
            Ya yaX8 = q0.x();
            if (yaX8 != null) {
                yaX8.setAllowAutoRedirection(Q0.a(q0, 0));
            }
            Q0.a(q0, hVarM, q0.x());
            if (q0.T() == 0) {
                q0.a(true, q0.x());
            }
            if (wh.p.b("URL", f9Var.y)) {
                Ya yaX9 = q0.x();
                if (yaX9 != null) {
                    Object obj = f9Var.e;
                    wh.p.e(obj, "null cannot be cast to non-null type kotlin.String");
                    yaX9.d((String) obj);
                    return;
                }
                return;
            }
            Ya yaX10 = q0.x();
            if (yaX10 != null) {
                Object obj2 = f9Var.e;
                wh.p.e(obj2, "null cannot be cast to non-null type kotlin.String");
                yaX10.c((String) obj2);
            }
        } catch (Exception e) {
            f5 f5Var2 = q0.j;
            if (f5Var2 != null) {
                String strE = Q0.e();
                wh.p.f(strE, "<get-TAG>(...)");
                ((g5) f5Var2).a(strE, "Exception for handleInterActive ", e);
            }
            q0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 76);
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }
}
