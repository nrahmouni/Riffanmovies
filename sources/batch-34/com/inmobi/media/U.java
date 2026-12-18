package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class U {
    public final m9 a;
    public final InMobiAdRequestStatus b;

    public U(m9 m9Var) {
        wh.p.g(m9Var, "mResponse");
        this.a = m9Var;
        i9 i9Var = m9Var.c;
        if (i9Var != null) {
            switch (T.a[i9Var.a.ordinal()]) {
                case 1:
                    this.b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
                    break;
                case 2:
                    InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID);
                    this.b = inMobiAdRequestStatus;
                    i9 i9Var2 = m9Var.c;
                    String str = i9Var2 != null ? i9Var2.b : null;
                    if (str != null) {
                        inMobiAdRequestStatus.setCustomMessage(str);
                    }
                    break;
                case 3:
                    this.b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT);
                    break;
                case MBridgeBaitClickView.ANIMATION_TYPE_DOUBLE_CLICK /* 4 */:
                case 5:
                case 6:
                case 7:
                case 8:
                    this.b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.SERVER_ERROR);
                    break;
                case 9:
                    this.b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED);
                    break;
                default:
                    this.b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
                    break;
            }
        }
    }
}
