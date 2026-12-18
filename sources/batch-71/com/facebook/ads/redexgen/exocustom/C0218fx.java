package com.facebook.ads.redexgen.exocustom;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.AdOptionsViewApi;
import com.facebook.ads.redexgen.X.Qc;
import com.facebook.ads.redexgen.X.Qx;
import com.facebook.ads.redexgen.X.R8;
import com.facebook.ads.redexgen.X.Wl;
import com.facebook.ads.redexgen.X.Wq;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0218fx extends R8 implements AdOptionsViewApi {
    public static byte[] A06;
    public static String[] A07 = {"HVqi6jlpWuJt2YtXNdvGk3FhV0BHl3EV", "MmKJ6DDV7RS65o7dKLAsYGebg3Me5CTe", "1YJN2Qnc4ttaIZRVWQztvMy6euLicnbf", "AdY32lBMWhACAu5OzQBb3WT", "7pW2kqTunwh3p", "By284lxDKeQhXfwWoADF7ASQT9nDXNCZ", "", "3GcamP2dghLgpW6nys2YEXVC3i8y"};
    public static final int A08;
    public static final int A09;
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final ImageView A03;
    public final ImageView A04;
    public final AdOptionsView A05;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 54);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        byte[] bArr = {81, 102, 115, 108, 113, 119, 35, 66, 103};
        String[] strArr = A07;
        if (strArr[3].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A07;
        strArr2[3] = "u5VvbSB0F1Ye86S0UUtiEMk";
        strArr2[7] = "xkynJM0f4daSI4M9ryujsiLCexBq";
        A06 = bArr;
    }

    static {
        A02();
        A08 = (int) (Wl.A02 * 23.0f);
        A09 = (int) (Wl.A02 * 4.0f);
    }

    public C0218fx(Context context, NativeAdBase nativeAdBase, NativeAdLayout nativeAdLayout, AdOptionsView.Orientation orientation, int i, AdOptionsView adOptionsView) {
        this.A02 = false;
        this.A01 = false;
        this.A00 = false;
        this.A05 = adOptionsView;
        LinearLayout linearLayout = new LinearLayout(context);
        this.A05.addView(linearLayout);
        linearLayout.setOrientation(orientation != AdOptionsView.Orientation.HORIZONTAL ? 1 : 0);
        this.A04 = A00(XX.DEFAULT_INFO_ICON);
        this.A03 = A00(XX.AD_CHOICES_ICON);
        this.A03.setContentDescription(A01(0, 9, 53));
        linearLayout.addView(this.A04);
        linearLayout.addView(this.A03);
        setIconSizeDp(i);
        setIconColor(-10459280);
        Qc qcA0L = Qc.A0L(nativeAdBase.getInternalNativeAd());
        qcA0L.A1V(nativeAdLayout);
        qcA0L.A1X(this);
        iN iNVarA0z = qcA0L.A0z();
        if (iNVarA0z != null && iNVarA0z.A0R() && !iNVarA0z.A0P()) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setOnClickListener(new Qx(this, qcA0L, context, linearLayout));
            Wq.A04(this.A05, Wq.A0C);
        }
    }

    public C0218fx(Context context, NativeAdBase nativeAdBase, NativeAdLayout nativeAdLayout, AdOptionsView adOptionsView) {
        this(context, nativeAdBase, nativeAdLayout, AdOptionsView.Orientation.HORIZONTAL, 23, adOptionsView);
    }

    private ImageView A00(XX xx) {
        ImageView imageView = new ImageView(this.A05.getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(A09, A09, A09, A09);
        imageView.setImageBitmap(XY.A01(xx));
        return imageView;
    }

    public final void A03(XX xx) {
        this.A04.setImageBitmap(XY.A01(xx));
    }

    public final boolean A04() {
        return this.A00;
    }

    public final boolean A05() {
        return this.A01;
    }

    public final boolean A06() {
        return this.A02;
    }

    public final AdComponentViewApi getAdComponentViewApi() {
        return this;
    }

    public final void setIconColor(int i) {
        this.A04.setColorFilter(i);
        this.A03.setColorFilter(i);
        this.A00 = true;
    }

    public final void setIconSizeDp(int i) {
        int iconSize = Math.max(A08, (int) (Wl.A02 * i));
        LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(iconSize, iconSize);
        this.A04.setLayoutParams(iconParams);
        this.A03.setLayoutParams(iconParams);
        this.A01 = true;
    }

    public final void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = -2;
        layoutParams.height = -2;
        super.setLayoutParams(layoutParams);
    }

    public final void setSingleIcon(boolean z) {
        XP.A0L(this.A04, z ? 8 : 0);
        this.A02 = true;
    }
}
