package com.facebook.ads.redexgen.exocustom;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.ads.redexgen.X.KE;
import com.facebook.ads.redexgen.X.My;
import com.facebook.ads.redexgen.X.N9;
import com.facebook.ads.redexgen.X.NF;
import com.facebook.ads.redexgen.X.Wl;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0001Xm extends LinearLayout {
    public static int A00 = (int) (Wl.A02 * 56.0f);
    public static int A01 = (int) (Wl.A02 * 56.0f);

    public abstract void A06();

    public abstract void A07();

    public abstract void A08();

    public abstract void A09(float f, int i);

    public abstract void A0A(My my, boolean z);

    public abstract boolean A0B();

    public abstract int getToolbarActionMode();

    public abstract int getToolbarHeight();

    public abstract InterfaceC0000Xl getToolbarListener();

    public abstract void setAdReportingVisible(boolean z);

    public abstract void setCTAClickListener(View.OnClickListener onClickListener);

    public abstract void setCTAClickListener(KE ke);

    public abstract void setFullscreen(boolean z);

    public abstract void setPageDetails(N9 n9, String str, int i, NF nf);

    public abstract void setPageDetailsVisible(boolean z);

    public abstract void setProgress(float f);

    public abstract void setProgressClickListener(View.OnClickListener onClickListener);

    public abstract void setProgressImage(XX xx);

    public abstract void setProgressImmediate(float f);

    public abstract void setProgressSpinnerInvisible(boolean z);

    public abstract void setToolbarActionMessage(String str);

    public abstract void setToolbarActionMode(int i);

    public abstract void setToolbarListener(InterfaceC0000Xl interfaceC0000Xl);

    public AbstractC0001Xm(Context context) {
        super(context);
    }
}
