package com.ironsource;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class s4 implements b2 {
    private final i5 a;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[z1.values().length];
            try {
                iArr[z1.e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[z1.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[z1.i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[z1.j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[z1.P.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[z1.N.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[z1.O.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[z1.l.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[z1.v.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[z1.x.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[z1.n.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[z1.q.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[z1.w.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[z1.C.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[z1.k.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[z1.h.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[z1.z.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            a = iArr;
        }
    }

    public s4(i5 i5Var) {
        wh.p.g(i5Var, "auctionData");
        this.a = i5Var;
    }

    private final boolean b(z1 z1Var) {
        switch (a.a[z1Var.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case MBridgeConstans.NOTIFY_CLICK_CLOSE_BUTTON /* 7 */:
            case MBridgeConstans.NOTIFY_CLICK_CLOSE_ALERT /* 8 */:
            case MBridgeConstans.NOTIFY_CLICK_LINK /* 9 */:
            case MBridgeConstans.WEBVIEW_RENDER_TYPE_BIG_TEMPLATE /* 10 */:
            case MBridgeConstans.WEBVIEW_RENDER_TYPE_TEMPLATE /* 11 */:
            case MBridgeConstans.WEBVIEW_RENDER_TYPE_END_CARD /* 12 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case MBridgeConstans.TEMPLATE_TYPE_WEB_RENDER_FAIL_PLAY /* 17 */:
                return true;
            default:
                return false;
        }
    }

    public Map<String, Object> a(z1 z1Var) {
        wh.p.g(z1Var, "event");
        HashMap map = new HashMap();
        JSONObject jSONObjectH = this.a.h();
        if (jSONObjectH != null && jSONObjectH.length() > 0) {
            map.put(com.ironsource.mediationsdk.d.i, jSONObjectH);
        }
        if (b(z1Var)) {
            map.put("auctionTrials", Integer.valueOf(this.a.i()));
            if (!TextUtils.isEmpty(this.a.f())) {
                map.put("auctionFallback", this.a.f());
            }
        }
        if (!TextUtils.isEmpty(this.a.g())) {
            map.put(com.ironsource.mediationsdk.d.c, this.a.g());
        }
        return map;
    }
}
