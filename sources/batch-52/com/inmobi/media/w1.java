package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class w1 extends Ic {
    public final JSONObject d;
    public final f5 e;
    public final WeakReference f;

    public final void a(Object obj) {
        E0 e0R;
        InMobiAdRequestStatus inMobiAdRequestStatus = (InMobiAdRequestStatus) obj;
        Q0 q0 = (Q0) this.f.get();
        if (q0 == null || (e0R = q0.r()) == null) {
            return;
        }
        if (inMobiAdRequestStatus != null) {
            q0.b(inMobiAdRequestStatus, true, (short) 2182);
            return;
        }
        q0.d((byte) 2);
        f5 f5Var = this.e;
        if (f5Var != null) {
            ((g5) f5Var).d("AuctionCloseWorker", "AdUnit " + q0 + " state - AVAILABLE");
        }
        q0.e(e0R);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(Q0 q0, JSONObject jSONObject, f5 f5Var) {
        super(q0, (byte) 4);
        wh.p.g(q0, ImpressionData.IMPRESSION_DATA_KEY_AD_UNIT);
        wh.p.g(jSONObject, "response");
        this.d = jSONObject;
        this.e = f5Var;
        this.f = new WeakReference(q0);
    }

    public final void c() {
        super.c();
        Q0 q0 = (Q0) this.f.get();
        if (q0 == null) {
            return;
        }
        q0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), true, (short) 2181);
    }

    public final void a() {
        x0 x0VarY;
        Q0 q0 = (Q0) this.f.get();
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        if ((q0 != null ? q0.y() : null) == null) {
            b(inMobiAdRequestStatus);
            return;
        }
        try {
            AdConfig adConfigJ = q0.j();
            if (adConfigJ != null && (x0VarY = q0.y()) != null) {
                x0VarY.a(this.d, adConfigJ, this.e);
            }
            b(null);
        } catch (Exception unused) {
            Q0.e();
            b(inMobiAdRequestStatus);
        }
    }
}
