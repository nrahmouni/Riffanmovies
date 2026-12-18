package com.facebook.ads.redexgen.exocustom;

import android.content.Context;
import android.view.View;
import com.facebook.ads.redexgen.X.SM;
import com.facebook.ads.redexgen.X.Vj;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class YU implements Vj {
    public final void AHp(Throwable th, Object obj) {
        if (obj instanceof SM) {
            dL adContext = ((SM) obj).A6e();
            if (adContext != null) {
                adContext.A0Q(th);
                return;
            }
            return;
        }
        if (!(obj instanceof View)) {
            return;
        }
        Context context = ((View) obj).getContext();
        if (!(context instanceof dL)) {
            return;
        }
        ((dL) context).A0Q(th);
    }
}
