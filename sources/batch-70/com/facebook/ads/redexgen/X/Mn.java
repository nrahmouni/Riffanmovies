package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class Mn extends Zv {
    public final TextView A00;
    public final TextView A01;
    public static final int A02 = (int) (AbstractC0367Wl.A02 * 36.0f);
    public static final int A05 = (int) (AbstractC0367Wl.A02 * 4.0f);
    public static final int A03 = (int) (AbstractC0367Wl.A02 * 8.0f);
    public static final int A04 = (int) (AbstractC0367Wl.A02 * 4.0f);

    public Mn(dL dLVar, int i, C0127My c0127My, boolean z, String str, US us, Xn xn, eX eXVar, XH xh, N3 n3) {
        super(dLVar, null, i, c0127My, z, str, us, xn, eXVar, xh, n3, false, "");
        setOrientation(0);
        setPadding(A05, A05, A05, A05);
        this.A01 = A01(-16448251, 13, true);
        this.A00 = A01(-10131605, 12, false);
        ((Zv) this).A06.addView(A00(i), new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        addView(((Zv) this).A06, layoutParams);
        ((Zv) this).A08.setPadding(A03, 0, A03, 0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, A02);
        layoutParams2.gravity = 17;
        addView(((Zv) this).A08, layoutParams2);
    }

    private LinearLayout A00(int i) {
        LinearLayout linearLayout = new LinearLayout(((Zv) this).A07);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(A04, 0, A04, 0);
        linearLayout.addView(this.A01, Zv.A0B);
        linearLayout.addView(this.A00, Zv.A0B);
        LinearLayout linearLayout2 = new LinearLayout(((Zv) this).A07);
        linearLayout2.setOrientation(0);
        linearLayout2.addView(((Zv) this).A09, new LinearLayout.LayoutParams(i, i));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 16;
        linearLayout2.addView(linearLayout, layoutParams);
        return linearLayout2;
    }

    private TextView A01(int i, int i2, boolean z) {
        TextView textView = new TextView(((Zv) this).A07);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        XP.A0W(textView, z, i2);
        return textView;
    }

    public final void A0g() {
        super.A0g();
        setOnClickListener(((Zv) this).A05);
    }

    public final void A0h(int i) {
    }

    public void setInfo(C0125Mw c0125Mw, C0128Mz c0128Mz, String str, String str2, InterfaceC0377Wv interfaceC0377Wv, a4 a4Var) {
        super.setInfo(c0125Mw, c0128Mz, str, str2, interfaceC0377Wv, a4Var);
        this.A01.setText(c0125Mw.A0F());
        this.A00.setText(c0125Mw.A0E());
        if (TextUtils.isEmpty(c0128Mz.A04())) {
            XP.A0F(((Zv) this).A08);
        }
    }
}
