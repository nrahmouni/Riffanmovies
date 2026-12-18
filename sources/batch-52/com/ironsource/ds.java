package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ds implements io {
    public static final ds a = new ds();
    private static final gs b = new gs();

    public static final class a implements ur {
        public final /* synthetic */ ur a;

        public a(ur urVar) {
            this.a = urVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(or orVar, ur urVar) {
            wh.p.g(orVar, "$sdkConfig");
            wh.p.g(urVar, "$listener");
            ds.a.a(orVar, urVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(ur urVar, qr qrVar) {
            wh.p.g(urVar, "$listener");
            wh.p.g(qrVar, "$error");
            urVar.a(qrVar);
        }

        public void a(or orVar) {
            wh.p.g(orVar, "sdkConfig");
            ds.b.a(new yx(orVar, this.a));
        }

        public void a(qr qrVar) {
            wh.p.g(qrVar, "error");
            ds.b.d(new xx(this.a, qrVar));
        }
    }

    private ds() {
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0014 */
    private final void a(Context context, wr wrVar, ur urVar, boolean z) {
        boolean z2;
        String strF = wrVar.f();
        if (strF != null) {
            z2 = strF.length() > 0;
        }
        if (z2) {
            com.ironsource.mediationsdk.p.j().p(wrVar.f());
        } else {
            wrVar = new wr(wrVar.d(), com.ironsource.mediationsdk.p.j().l(), jh.b0.D0(wrVar.e()));
        }
        com.ironsource.mediationsdk.p pVarJ = com.ironsource.mediationsdk.p.j();
        String strD = wrVar.d();
        IronSource.AD_UNIT[] ad_unitArr = (IronSource.AD_UNIT[]) wrVar.e().toArray(new IronSource.AD_UNIT[0]);
        IronSourceError ironSourceErrorA = pVarJ.a(context, strD, z, null, this, (IronSource.AD_UNIT[]) Arrays.copyOf(ad_unitArr, ad_unitArr.length));
        if (ironSourceErrorA == null || ironSourceErrorA.getErrorCode() == 2020) {
            cs.a.a(context, wrVar, new a(urVar));
            return;
        }
        if (ironSourceErrorA.getErrorCode() == 2040) {
            qs qsVarE = com.ironsource.mediationsdk.p.j().e();
            if (qsVarE != null) {
                a(new or(new xr(qsVarE)), urVar);
                return;
            }
        } else if (ironSourceErrorA.getErrorCode() == 2030) {
            cs.a.e();
            return;
        }
        b.d(new vx(urVar, ironSourceErrorA));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(IronSourceError ironSourceError) {
        wh.p.g(ironSourceError, "$error");
        cs.a.b(new qr(ironSourceError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(or orVar, ur urVar) {
        if (com.ironsource.mediationsdk.p.j().a(false, orVar.d())) {
            b.d(new rx(urVar, orVar));
        } else {
            b.d(new qx(urVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ur urVar) {
        wh.p.g(urVar, "$listener");
        urVar.a(new qr(2050, "An unknown error has occurred"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ur urVar, IronSourceError ironSourceError) {
        wh.p.g(urVar, "$listener");
        wh.p.f(ironSourceError, "error");
        urVar.a(new qr(ironSourceError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ur urVar, or orVar) {
        wh.p.g(urVar, "$listener");
        wh.p.g(orVar, "$sdkInitResponse");
        urVar.a(orVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Context context, wr wrVar, ur urVar) {
        wh.p.g(context, "$context");
        wh.p.g(wrVar, "$initRequest");
        wh.p.g(urVar, "$listener");
        new dk().a(vr.b);
        a.a(context, wrVar, urVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(qs qsVar) {
        wh.p.g(qsVar, "$serverResponse");
        cs.a.a(new xr(qsVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Context context, wr wrVar, ur urVar) {
        wh.p.g(context, "$context");
        wh.p.g(wrVar, "$initRequest");
        wh.p.g(urVar, "$listener");
        com.ironsource.mediationsdk.p pVarJ = com.ironsource.mediationsdk.p.j();
        String strD = wrVar.d();
        IronSource.AD_UNIT[] ad_unitArr = (IronSource.AD_UNIT[]) wrVar.e().toArray(new IronSource.AD_UNIT[0]);
        List listA = pVarJ.a(context, strD, false, (IronSource.AD_UNIT[]) Arrays.copyOf(ad_unitArr, ad_unitArr.length));
        wh.p.f(listA, "validAdUnitsList");
        wrVar.a(listA);
        new dk().a(vr.c);
        a.a(context, wrVar, urVar, true);
    }

    public final void a(Context context, wr wrVar, ur urVar) {
        wh.p.g(context, "context");
        wh.p.g(wrVar, "initRequest");
        wh.p.g(urVar, "listener");
        b.c(new wx(context, wrVar, urVar));
    }

    public void a(qs qsVar) {
        wh.p.g(qsVar, "serverResponse");
        b.a(new sx(qsVar));
    }

    public final void c(Context context, wr wrVar, ur urVar) {
        wh.p.g(context, "context");
        wh.p.g(wrVar, "initRequest");
        wh.p.g(urVar, "listener");
        b.c(new ux(context, wrVar, urVar));
    }

    public void onInitFailed(IronSourceError ironSourceError) {
        wh.p.g(ironSourceError, "error");
        b.a(new tx(ironSourceError));
    }
}
