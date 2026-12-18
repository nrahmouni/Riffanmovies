package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.LinearLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0146Nr extends Xm {
    public static byte[] A03;
    public dL A00;
    public Xl A01;
    public final YQ A02;

    static {
        A05();
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A03 = new byte[]{-75, -34, -31, -27, -41, -110, -77, -42};
    }

    public C0146Nr(dL dLVar, Xn xn, C0307Ua c0307Ua, int i) {
        super(dLVar);
        this.A00 = dLVar;
        setGravity(16);
        A04();
        this.A02 = new YQ(this.A00, i);
        A03();
    }

    private void A03() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        this.A02.setContentDescription(A02(0, 8, 39));
        this.A02.setActionClickListener(new Xx(this));
        addView(this.A02, layoutParams);
    }

    private void A04() {
        View view = new View(this.A00);
        view.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
        addView(view);
    }

    public final void A06() {
    }

    public final void A07() {
    }

    public final void A08() {
    }

    public final void A09(float f, int i) {
    }

    public final void A0A(C0127My c0127My, boolean z) {
    }

    public final boolean A0B() {
        return false;
    }

    public int getToolbarActionMode() {
        return this.A02.getToolbarActionMode();
    }

    public int getToolbarHeight() {
        return Xm.A01;
    }

    public Xl getToolbarListener() {
        return null;
    }

    public void setAdReportingVisible(boolean z) {
    }

    public void setCTAClickListener(View.OnClickListener onClickListener) {
    }

    public void setCTAClickListener(KE ke) {
    }

    public void setFullscreen(boolean z) {
    }

    public void setInitialUnskippableSeconds(int i) {
        this.A02.setInitialUnskippableSeconds(i);
    }

    public void setPageDetails(N9 n9, String str, int i, NF nf) {
        this.A02.setInitialUnskippableSeconds(i);
    }

    public void setPageDetailsVisible(boolean z) {
    }

    public void setProgress(float f) {
    }

    public void setProgressClickListener(View.OnClickListener onClickListener) {
    }

    public void setProgressImage(XX xx) {
    }

    public void setProgressImmediate(float f) {
    }

    public void setProgressSpinnerInvisible(boolean z) {
    }

    public void setToolbarActionMessage(String str) {
    }

    public void setToolbarActionMode(int i) {
        this.A02.setToolbarActionMode(i);
    }

    public void setToolbarListener(Xl xl) {
        this.A01 = xl;
    }
}
