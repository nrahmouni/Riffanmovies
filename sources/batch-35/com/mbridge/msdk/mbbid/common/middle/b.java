package com.mbridge.msdk.mbbid.common.middle;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.utils.d;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.mbbid.out.BidListennning;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: RequesManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b {
    private String a;
    private String b;
    private String c;
    private BidListennning e;
    private BidResponsedEx f;
    private int g;
    private long i;
    private long j;
    private boolean k;
    private int l;
    private boolean h = false;
    private Context d = com.mbridge.msdk.foundation.controller.c.m().d();

    /* JADX INFO: compiled from: RequesManager.java */
    public class a extends com.mbridge.msdk.mbbid.common.middle.a {
        public final /* synthetic */ String b;

        public void a(BidResponsedEx bidResponsedEx) {
            b.this.h = false;
            b.this.f = bidResponsedEx;
            com.mbridge.msdk.mbbid.common.report.a.a(b.this.d, b.this.b, bidResponsedEx.getBidId(), this.b, bidResponsedEx.getBidToken());
            b.this.a(bidResponsedEx);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3) {
            super(str, str2);
            this.b = str3;
        }

        public void a(int i, String str) {
            b.this.h = false;
            com.mbridge.msdk.mbbid.common.report.a.a(b.this.d, b.this.b, str, this.b);
            b.this.a(str);
        }
    }

    public void b(boolean z) {
        this.k = z;
    }

    public b(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public void b(int i) {
        this.l = i;
    }

    public void b(long j) {
        this.j = j;
    }

    public void a(int i) {
        this.g = i;
    }

    public void a(long j) {
        this.i = j;
    }

    public void a(boolean z) {
        try {
            if (!this.h) {
                this.h = true;
                if (this.d == null) {
                    a("context is null");
                }
                com.mbridge.msdk.mbbid.common.net.a aVar = new com.mbridge.msdk.mbbid.common.net.a(this.d);
                e eVar = new e();
                String strB = com.mbridge.msdk.foundation.controller.c.m().b();
                eVar.a("app_id", strB);
                eVar.a("sign", SameMD5.getMD5(strB + com.mbridge.msdk.foundation.controller.c.m().c()));
                eVar.a("unit_id", this.b);
                if (TextUtils.isEmpty(this.a)) {
                    this.a = "";
                }
                eVar.a("placement_id", this.a);
                if (com.mbridge.msdk.util.b.a()) {
                    eVar.a("install_ids", c.a());
                }
                eVar.a("bid_floor", this.c);
                eVar.a(e.h, t0.a(this.d, this.b));
                eVar.a(e.g, com.mbridge.msdk.foundation.same.buffer.b.a(this.b, ""));
                boolean z2 = this.k;
                String str = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
                eVar.a("req_type", z2 ? UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION : "2");
                eVar.a("orientation", k0.F(this.d) + "");
                int i = this.g;
                if (i == 296) {
                    if (this.i > 0 && this.j > 0) {
                        eVar.a("unit_size", this.j + "x" + this.i);
                        try {
                            int i2 = BannerUtils.a;
                            Method method = BannerUtils.class.getMethod("getCloseIds", String.class);
                            if (method.invoke(null, this.b) instanceof String) {
                                eVar.a("close_id", method.invoke(null, this.b).toString());
                            }
                        } catch (Exception unused) {
                            a("banner module is miss");
                            return;
                        }
                    } else {
                        a("bid required param is missing or error");
                        return;
                    }
                } else if (i == 297) {
                    if (this.i > 0 && this.j > 0) {
                        eVar.a("unit_size", this.j + "x" + this.i);
                        StringBuilder sb = new StringBuilder();
                        sb.append(this.l);
                        sb.append("");
                        eVar.a("orientation", sb.toString());
                    } else {
                        a("ad display area is too small");
                        return;
                    }
                } else if (i != 298) {
                    if (!z) {
                        str = "0";
                    }
                    eVar.a("rw_plus", str);
                } else if (this.i > 0 && this.j > 0) {
                    eVar.a("unit_size", this.j + "x" + this.i);
                } else {
                    a("bid required param is missing or error");
                    return;
                }
                String md5 = SameMD5.getMD5(t0.d());
                eVar.a("local_rid", md5);
                a aVar2 = new a(this.a, this.b, md5);
                aVar2.setUnitId(this.b);
                aVar2.setPlacementId(this.a);
                aVar.get(1, d.h().a(false, ""), eVar, aVar2, "bid_request", 30000L);
                return;
            }
            a("current unit is biding");
        } catch (Throwable th) {
            a(th.getMessage());
        }
    }

    public void a(BidListennning bidListennning) {
        this.e = bidListennning;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        BidListennning bidListennning = this.e;
        if (bidListennning != null) {
            bidListennning.onFailed(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BidResponsed bidResponsed) {
        BidListennning bidListennning = this.e;
        if (bidListennning != null) {
            bidListennning.onSuccessed(bidResponsed);
        }
    }
}
