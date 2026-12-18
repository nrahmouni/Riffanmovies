package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class KE extends aB implements View.OnClickListener {
    public static byte[] A0D;
    public static String[] A0E = {"zJy5N3L509NIqOAGCBmq2SY7W4xK8HwT", "H2", "E", "vMyDxD7xbIgTd", "0bWjMiKAxESivC84rSJqWsF4vTTr4zpm", "NIsgbM1VoVKu1UXdUm6ipB03AExBFzGo", "hF", "2iAtRdiONhZPMieR3MSLVzPYox5YjbDW"};
    public static final int A0F;
    public int A00;
    public int A01;
    public Bitmap A02;
    public Paint A03;
    public Rect A04;
    public dL A05;
    public C0361Wd A06;
    public KG A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public final a5 A0B;
    public final Map<String, String> A0C;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 121);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0D = new byte[]{-30, -21, -24, -30, -22, -34, -14, -18, -12, -15, -30, -28, -23, -27, -80, -16, -24, -10, -10, -24, -15, -22, -24, -11, 40, 38, 24, 37, 22, 31, 28, 22, 30};
    }

    static {
        A04();
        A0F = (int) (AbstractC0367Wl.A02 * 24.0f);
    }

    public KE(dL dLVar, hy hyVar, C0127My c0127My, US us, Xn xn, eX eXVar, XH xh, InterfaceC0377Wv interfaceC0377Wv) {
        this(dLVar, hyVar.A0r(), c0127My, hyVar.A20().A0J().A06(), us, xn, eXVar, xh, hyVar.A21(), interfaceC0377Wv);
        this.A0B.A08(hyVar);
    }

    public KE(dL dLVar, String str, C0127My c0127My, US us, Xn xn, eX eXVar, XH xh, N3 n3) {
        this(dLVar, str, c0127My, false, us, xn, eXVar, xh, n3);
    }

    public KE(dL dLVar, String str, C0127My c0127My, boolean z, US us, Xn xn, eX eXVar, XH xh, N3 n3) {
        super(dLVar, c0127My);
        this.A0C = new HashMap();
        this.A05 = dLVar;
        this.A0A = z;
        this.A0B = new a5(dLVar, str, eXVar, xh, us, n3, xn);
        setOnClickListener(this);
        XP.A0E(1001, this);
    }

    public KE(dL dLVar, String str, C0127My c0127My, boolean z, US us, Xn xn, eX eXVar, XH xh, N3 n3, InterfaceC0377Wv interfaceC0377Wv) {
        super(dLVar, c0127My);
        this.A0C = new HashMap();
        this.A05 = dLVar;
        this.A0A = z;
        this.A0B = new a5(dLVar, str, eXVar, xh, us, n3, xn, interfaceC0377Wv);
        setOnClickListener(this);
        XP.A0E(1001, this);
    }

    public static Bitmap A00(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private void A02() {
        if (this.A0A && this.A09 != null) {
            this.A02 = A00(XY.A03(this.A05, this.A09.contains(A01(12, 12, 10)) ? XX.A0d : XX.A11));
            this.A03 = new Paint();
            setPadding(A0F, 0, A0F, 0);
        }
    }

    private void A03() {
        if (this.A06 != null) {
            C0361Wd c0361Wd = this.A06;
            if (A0E[0].charAt(27) != 'K') {
                throw new RuntimeException();
            }
            String[] strArr = A0E;
            strArr[6] = "Jn";
            strArr[1] = "nM";
            c0361Wd.A06();
        }
        if (this.A07 != null) {
            this.A07.A04();
        }
    }

    public static boolean A05(hy hyVar) {
        return ((long) hyVar.A1w()) > 0 && hyVar.A1u() >= 0;
    }

    public final ME A0E(String str) {
        if (TextUtils.isEmpty(this.A08) || TextUtils.isEmpty(this.A09)) {
            return ME.A09;
        }
        A03();
        this.A0C.put(A01(0, 12, 6), str);
        return this.A0B.A05(this.A08, this.A09, this.A0C);
    }

    public final boolean A0F(hy hyVar, Xm xm) {
        if (this.A06 != null || !A05(hyVar) || hyVar.A24().A01() == null || hyVar.A24().A00() == null) {
            return false;
        }
        this.A07 = new KG(hyVar.A1u(), hyVar.A1w(), hyVar.A1v(), hyVar.A24().A01(), hyVar.A24().A00(), xm, this);
        this.A06 = new C0361Wd(hyVar.A1w(), this.A07);
        this.A06.A07();
        return true;
    }

    public a5 getCtaActionHelper() {
        return this.A0B;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC0343Vl.A02(this)) {
            return;
        }
        try {
            A0E(A01(24, 9, 58));
        } catch (Throwable th) {
            AbstractC0343Vl.A00(th, this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        A03();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.A02 != null) {
            this.A04 = new Rect(0, 0, this.A02.getWidth(), this.A02.getHeight());
            this.A01 = this.A02.getWidth();
            this.A00 = 12;
            int shift = (this.A01 + this.A00) / 2;
            canvas.save();
            canvas.translate(shift, 0.0f);
        }
        super.onDraw(canvas);
        if (this.A02 != null) {
            float width = (getWidth() / 2.0f) - ((getPaint().measureText((String) getText()) + 10.0f) / 2.0f);
            float textWidth = this.A01;
            float f = width - textWidth;
            float textWidth2 = this.A00;
            int i = (int) (f - textWidth2);
            int top = (getHeight() / 2) - (this.A01 / 2);
            int left = this.A01;
            Rect destRect = new Rect(i, top, left + i, this.A01 + top);
            canvas.drawBitmap(this.A02, this.A04, destRect, this.A03);
            canvas.restore();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            A03();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!z) {
            A03();
        }
    }

    public void setCreativeAsCtaLoggingHelper(C0363Wh c0363Wh) {
        this.A0B.A09(c0363Wh);
    }

    public void setCta(C0128Mz c0128Mz, String str, Map<String, String> extraData) {
        setCta(c0128Mz, str, extraData, null);
    }

    public void setCta(C0128Mz c0128Mz, String str, Map<String, String> extraData, InterfaceC0377Wv interfaceC0377Wv, a4 a4Var) {
        setCta(c0128Mz, str, extraData, a4Var);
        this.A0B.A0A(interfaceC0377Wv);
    }

    public void setCta(C0128Mz c0128Mz, String str, Map<String, String> extraData, a4 a4Var) {
        this.A08 = str;
        this.A09 = c0128Mz.A05();
        this.A0C.putAll(extraData);
        this.A0B.A0B(a4Var);
        String strA04 = c0128Mz.A04();
        if (!TextUtils.isEmpty(strA04)) {
            String buttonText = this.A09;
            if (!TextUtils.isEmpty(buttonText)) {
                setText(strA04);
                A02();
                return;
            }
        }
        setVisibility(8);
    }

    public void setIsInAppBrowser(boolean z) {
        this.A0B.A0C(z);
    }
}
