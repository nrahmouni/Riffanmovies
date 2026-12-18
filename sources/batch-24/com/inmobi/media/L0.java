package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class L0 extends Lambda implements vh.l {
    public final /* synthetic */ Q0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L0(Q0 q0) {
        super(1);
        this.a = q0;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035 */
    public final Object invoke(Object obj) {
        short s;
        c4 c4Var = (c4) obj;
        wh.p.g(c4Var, "it");
        Q0 q0 = this.a;
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
        wh.p.g(c4Var, "errorCode");
        int iOrdinal = c4Var.ordinal();
        if (iOrdinal == 0) {
            s = 2100;
        } else if (iOrdinal != 18) {
            switch (iOrdinal) {
                case 12:
                    s = 2101;
                    break;
                case 13:
                    s = 2102;
                    break;
                case 14:
                    s = 2103;
                    break;
                case 15:
                    s = 2104;
                    break;
                case 16:
                    s = 2105;
                    break;
                default:
                    s = 2100;
                    break;
            }
        } else {
            s = 2228;
        }
        q0.a(inMobiAdRequestStatus, true, s);
        return ih.s.a;
    }
}
