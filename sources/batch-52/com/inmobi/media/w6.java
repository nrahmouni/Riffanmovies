package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.RendererCapabilities;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Pair;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class w6 extends Ic {
    public final byte[] d;
    public final long e;
    public final f5 f;
    public final WeakReference g;
    public short h;
    public String i;

    public final void a(Object obj) {
        x0 x0Var = (x0) obj;
        f5 f5Var = this.f;
        if (f5Var != null) {
            ((g5) f5Var).c("LoadWithResponseWorker", "onComplete");
        }
        w9 w9Var = (w9) this.g.get();
        if (w9Var == null) {
            f5 f5Var2 = this.f;
            if (f5Var2 != null) {
                ((g5) f5Var2).b("LoadWithResponseWorker", "oAManager is null");
                return;
            }
            return;
        }
        if (x0Var != null) {
            f5 f5Var3 = this.f;
            if (f5Var3 != null) {
                ((g5) f5Var3).c("LoadWithResponseWorker", "loading response");
            }
            w9Var.a.b(x0Var);
            return;
        }
        short s = this.h;
        if (s != 0) {
            HashMap mapJ = kotlin.collections.a.j(new Pair[]{ih.i.a("errorCode", Short.valueOf(s))});
            String str = this.i;
            if (str != null) {
                mapJ.put("reason", str);
            }
            w9Var.a.b(mapJ);
        }
        w9Var.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
        f5 f5Var4 = this.f;
        if (f5Var4 != null) {
            ((g5) f5Var4).b("LoadWithResponseWorker", "adSet null. fail with error code - " + ((int) this.h));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(Q0 q0, w9 w9Var, byte[] bArr, long j, f5 f5Var) {
        super(q0, (byte) 3);
        wh.p.g(q0, ImpressionData.IMPRESSION_DATA_KEY_AD_UNIT);
        wh.p.g(w9Var, "oAManager");
        wh.p.g(bArr, "response");
        this.d = bArr;
        this.e = j;
        this.f = f5Var;
        this.g = new WeakReference(w9Var);
    }

    public final void c() {
        Q0 q0;
        super.c();
        f5 f5Var = this.f;
        if (f5Var != null) {
            ((g5) f5Var).b("LoadWithResponseWorker", "Encountered OOM");
        }
        w9 w9Var = (w9) this.g.get();
        if (w9Var != null && (q0 = w9Var.a) != null) {
            q0.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), (short) 2146);
        }
    }

    public final void a() {
        f5 f5Var = this.f;
        if (f5Var != null) {
            ((g5) f5Var).c("LoadWithResponseWorker", "execute task start");
        }
        w9 w9Var = (w9) this.g.get();
        if (w9Var == null) {
            f5 f5Var2 = this.f;
            if (f5Var2 != null) {
                ((g5) f5Var2).b("LoadWithResponseWorker", "OAManager null. failing.");
            }
            this.h = (short) 2142;
            b(null);
            return;
        }
        f5 f5Var3 = this.f;
        if (f5Var3 != null) {
            ((g5) f5Var3).a("LoadWithResponseWorker", "getting network response from byte array");
        }
        byte[] bArr = this.d;
        wh.p.g(bArr, "response");
        m9 m9Var = new m9();
        wh.p.g(bArr, "value");
        if (bArr.length == 0) {
            m9Var.b = new byte[0];
        } else {
            byte[] bArr2 = new byte[bArr.length];
            m9Var.b = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        wh.p.g(m9Var, "mResponse");
        i9 i9Var = m9Var.c;
        if (i9Var != null) {
            switch (T.a[i9Var.a.ordinal()]) {
                case 1:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
                    break;
                case 2:
                    InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID);
                    i9 i9Var2 = m9Var.c;
                    String str = i9Var2 != null ? i9Var2.b : null;
                    if (str != null) {
                        inMobiAdRequestStatus.setCustomMessage(str);
                    }
                    break;
                case 3:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT);
                    break;
                case 4:
                case 5:
                case com.ironsource.mediationsdk.l.o /* 6 */:
                case RendererCapabilities.FORMAT_SUPPORT_MASK /* 7 */:
                case 8:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.SERVER_ERROR);
                    break;
                case CampaignEx.LINK_TYPE_9 /* 9 */:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED);
                    break;
                default:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
                    break;
            }
        }
        try {
            f5 f5Var4 = this.f;
            if (f5Var4 != null) {
                ((g5) f5Var4).a("LoadWithResponseWorker", "start parsing response");
            }
            JSONObject jSONObject = new JSONObject(m9Var.a());
            long j = jSONObject.getLong("placementId");
            if (this.e == j) {
                f5 f5Var5 = this.f;
                if (f5Var5 != null) {
                    ((g5) f5Var5).e("placementID", String.valueOf(j));
                }
                f5 f5Var6 = this.f;
                if (f5Var6 != null) {
                    ((g5) f5Var6).a("LoadWithResponseWorker", "placement id match - success");
                }
                A0 a0P = w9Var.a.p();
                a0P.getClass();
                wh.p.g(jSONObject, "jsonResponse");
                b(a0P.a(jSONObject));
                return;
            }
            f5 f5Var7 = this.f;
            if (f5Var7 != null) {
                ((g5) f5Var7).b("LoadWithResponseWorker", "Placement Id of Request and response doesn't match");
            }
            this.h = (short) 2144;
            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), this.h);
        } catch (K e) {
            this.h = e.b;
            f5 f5Var8 = this.f;
            if (f5Var8 != null) {
                String strE = Q0.e();
                wh.p.f(strE, "<get-TAG>(...)");
                ((g5) f5Var8).a(strE, "Exception while parsing OAResponse", e);
            }
            b(null);
        } catch (JSONException e2) {
            this.h = (short) 2145;
            this.i = e2.getMessage();
            f5 f5Var9 = this.f;
            if (f5Var9 != null) {
                String strE2 = Q0.e();
                wh.p.f(strE2, "<get-TAG>(...)");
                ((g5) f5Var9).a(strE2, "Exception while parsing OAResponse", e2);
            }
            b(null);
        }
    }
}
