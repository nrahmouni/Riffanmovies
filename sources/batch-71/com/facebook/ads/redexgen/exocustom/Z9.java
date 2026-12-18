package com.facebook.ads.redexgen.exocustom;

import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.facebook.ads.redexgen.X.N9;
import com.facebook.ads.redexgen.X.O3;
import com.facebook.ads.redexgen.X.UZ;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.WN;
import com.facebook.ads.redexgen.X.WQ;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class Z9 {
    public static ImageView A00(final dL dLVar, final Ua ua, final AbstractC0263hy abstractC0263hy, final InterfaceC0002Xn interfaceC0002Xn, final Z5 z5, Handler handler, Z6 z6) {
        dLVar.A0F().AAv(z5.name().toLowerCase(Locale.US));
        return abstractC0263hy.A2F() ? new Z4(dLVar, handler, z6, abstractC0263hy.A1y(), new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.Z7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dL dLVar2 = dLVar;
                Ua ua2 = ua;
                InterfaceC0002Xn interfaceC0002Xn2 = interfaceC0002Xn;
                Z5 z7 = z5;
                AbstractC0263hy abstractC0263hy2 = abstractC0263hy;
                Z9.A04(dLVar2, ua2, interfaceC0002Xn2, z7, abstractC0263hy2.A25(), abstractC0263hy2.A23());
            }
        }) : new ZA(dLVar, new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.Z8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dL dLVar2 = dLVar;
                Ua ua2 = ua;
                InterfaceC0002Xn interfaceC0002Xn2 = interfaceC0002Xn;
                Z5 z7 = z5;
                AbstractC0263hy abstractC0263hy2 = abstractC0263hy;
                Z9.A04(dLVar2, ua2, interfaceC0002Xn2, z7, abstractC0263hy2.A25(), abstractC0263hy2.A23());
            }
        });
    }

    public static ImageView A01(dL dLVar, Ua ua, AbstractC0263hy abstractC0263hy, Z5 z5, InterfaceC0002Xn interfaceC0002Xn, Handler handler) {
        return A00(dLVar, ua, abstractC0263hy, interfaceC0002Xn, z5, handler, Z6.A03);
    }

    public static void A04(dL dLVar, Ua ua, InterfaceC0002Xn interfaceC0002Xn, Z5 z5, String str, N9 n9) {
        if (ua != null) {
            ua.A04(UZ.A0A, null);
        }
        dLVar.A0F().AAu(z5.name().toLowerCase(Locale.US));
        if (O3.A00(dLVar.A02()).A0O(dLVar.A02(), true)) {
            interfaceC0002Xn.AAf(str, n9);
        } else {
            if (TextUtils.isEmpty(n9.A00())) {
                return;
            }
            WN.A0O(new WN(), dLVar, WQ.A00(n9.A00()), str);
        }
    }
}
