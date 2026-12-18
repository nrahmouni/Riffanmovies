package com.facebook.video.heroplayer.exocustom;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import com.facebook.ads.redexgen.X.i1;
import com.facebook.ads.redexgen.X.j1;
import com.facebook.ads.redexgen.X.oA;
import com.facebook.ads.redexgen.X.oC;
import com.facebook.ads.redexgen.X.oH;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.35, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class AnonymousClass35 {
    public static byte[] A0R;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public HashMap<oH, oC> A0G;
    public HashSet<Integer> A0H;
    public List<String> A0I;
    public List<String> A0J;
    public List<String> A0K;

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "D56211926, support language flag in video track")
    public List<String> A0L;
    public List<String> A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;

    static {
        A0P();
    }

    public static String A0H(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0R, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 34);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0P() {
        A0R = new byte[]{63, 61, 44, 40, 53, 51, 50, 53, 50, 59};
    }

    @Deprecated
    public AnonymousClass35() {
        this.A06 = Integer.MAX_VALUE;
        this.A05 = Integer.MAX_VALUE;
        this.A04 = Integer.MAX_VALUE;
        this.A03 = Integer.MAX_VALUE;
        this.A0F = Integer.MAX_VALUE;
        this.A0E = Integer.MAX_VALUE;
        this.A0Q = true;
        this.A0M = i1.A01();
        this.A0D = 0;
        this.A0L = i1.A01();
        this.A0I = i1.A01();
        this.A0B = 0;
        this.A02 = Integer.MAX_VALUE;
        this.A01 = Integer.MAX_VALUE;
        this.A0J = i1.A01();
        this.A0K = i1.A01();
        this.A0C = 0;
        this.A00 = 0;
        this.A0P = false;
        this.A0O = false;
        this.A0N = false;
        this.A0G = new HashMap<>();
        this.A0H = new HashSet<>();
    }

    public AnonymousClass35(Context context) {
        this();
        A0n(context);
        A0o(context, true);
    }

    public AnonymousClass35(Bundle bundle) {
        List listA01;
        this.A06 = bundle.getInt(oA.A0Q(), oA.A0U.A06);
        this.A05 = bundle.getInt(oA.A0R(), oA.A0U.A05);
        this.A04 = bundle.getInt(oA.A0c(), oA.A0U.A04);
        this.A03 = bundle.getInt(oA.A0k(), oA.A0U.A03);
        this.A0A = bundle.getInt(oA.A0l(), oA.A0U.A0A);
        this.A09 = bundle.getInt(oA.A0m(), oA.A0U.A09);
        this.A08 = bundle.getInt(oA.A0n(), oA.A0U.A08);
        this.A07 = bundle.getInt(oA.A0o(), oA.A0U.A07);
        this.A0F = bundle.getInt(oA.A0p(), oA.A0U.A0F);
        this.A0E = bundle.getInt(oA.A0q(), oA.A0U.A0E);
        this.A0Q = bundle.getBoolean(oA.A0S(), oA.A0U.A0Q);
        this.A0M = AbstractC0256Am.A07((String[]) j1.A00(bundle.getStringArray(oA.A0T()), new String[0]));
        this.A0D = bundle.getInt(oA.A0U(), oA.A0U.A0D);
        String[] preferredVideoLanguages1 = (String[]) j1.A00(bundle.getStringArray(oA.A0V()), new String[0]);
        this.A0L = A0G(preferredVideoLanguages1);
        String[] preferredVideoLanguages2 = new String[0];
        this.A0I = A0G((String[]) j1.A00(bundle.getStringArray(oA.A0W()), preferredVideoLanguages2));
        this.A0B = bundle.getInt(oA.A0X(), oA.A0U.A0B);
        this.A02 = bundle.getInt(oA.A0Y(), oA.A0U.A02);
        this.A01 = bundle.getInt(oA.A0Z(), oA.A0U.A01);
        String[] preferredVideoLanguages3 = new String[0];
        this.A0J = AbstractC0256Am.A07((String[]) j1.A00(bundle.getStringArray(oA.A0a()), preferredVideoLanguages3));
        String[] preferredVideoLanguages4 = new String[0];
        this.A0K = A0G((String[]) j1.A00(bundle.getStringArray(oA.A0b()), preferredVideoLanguages4));
        this.A0C = bundle.getInt(oA.A0d(), oA.A0U.A0C);
        this.A00 = bundle.getInt(oA.A0e(), oA.A0U.A00);
        this.A0P = bundle.getBoolean(oA.A0f(), oA.A0U.A0P);
        this.A0O = bundle.getBoolean(oA.A0g(), oA.A0U.A0O);
        this.A0N = bundle.getBoolean(oA.A0h(), oA.A0U.A0N);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(oA.A0i());
        if (parcelableArrayList == null) {
            listA01 = i1.A01();
        } else {
            listA01 = C3S.A01(oC.A02, parcelableArrayList);
        }
        this.A0G = new HashMap<>();
        for (int i = 0; i < listA01.size(); i++) {
            oC oCVar = (oC) listA01.get(i);
            this.A0G.put(oCVar.A00, oCVar);
        }
        int[] iArr = (int[]) j1.A00(bundle.getIntArray(oA.A0j()), new int[0]);
        this.A0H = new HashSet<>();
        for (int i2 : iArr) {
            this.A0H.add(Integer.valueOf(i2));
        }
    }

    public AnonymousClass35(oA oAVar) {
        A0R(oAVar);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.1h != com.google.common.collect.ImmutableList$Builder<java.lang.String> */
    public static AbstractC0256Am<String> A0G(String[] strArr) {
        C00321h c00321hA01 = AbstractC0256Am.A01();
        for (String str : (String[]) C3M.A01(strArr)) {
            c00321hA01.A04(AbstractC01014a.A0k((String) C3M.A01(str)));
        }
        return c00321hA01.A05();
    }

    private void A0Q(Context context) {
        CaptioningManager captioningManager;
        if ((AbstractC01014a.A02 < 23 && Looper.myLooper() == null) || (captioningManager = (CaptioningManager) context.getSystemService(A0H(0, 10, 126))) == null || !captioningManager.isEnabled()) {
            return;
        }
        this.A0C = 1088;
        Locale locale = captioningManager.getLocale();
        if (locale != null) {
            this.A0K = AbstractC0256Am.A04(AbstractC01014a.A0o(locale));
        }
    }

    @EnsuresNonNull({"preferredVideoMimeTypes", "preferredAudioLanguages", "preferredAudioMimeTypes", "preferredTextLanguages", "overrides", "disabledTrackTypes"})
    private void A0R(oA oAVar) {
        this.A06 = oAVar.A06;
        this.A05 = oAVar.A05;
        this.A04 = oAVar.A04;
        this.A03 = oAVar.A03;
        this.A0A = oAVar.A0A;
        this.A09 = oAVar.A09;
        this.A08 = oAVar.A08;
        this.A07 = oAVar.A07;
        this.A0F = oAVar.A0F;
        this.A0E = oAVar.A0E;
        this.A0Q = oAVar.A0Q;
        this.A0M = oAVar.A0M;
        this.A0D = oAVar.A0D;
        this.A0L = oAVar.A0L;
        this.A0I = oAVar.A0I;
        this.A0B = oAVar.A0B;
        this.A02 = oAVar.A02;
        this.A01 = oAVar.A01;
        this.A0J = oAVar.A0J;
        this.A0K = oAVar.A0K;
        this.A0C = oAVar.A0C;
        this.A00 = oAVar.A00;
        this.A0P = oAVar.A0P;
        this.A0O = oAVar.A0O;
        this.A0N = oAVar.A0N;
        this.A0H = new HashSet<>(oAVar.A0H);
        this.A0G = new HashMap<>(oAVar.A0G);
    }

    public AnonymousClass35 A0W(oA oAVar) {
        A0R(oAVar);
        return this;
    }

    public AnonymousClass35 A0m(int i, int i2, boolean z) {
        this.A0F = i;
        this.A0E = i2;
        this.A0Q = z;
        return this;
    }

    public AnonymousClass35 A0n(Context context) {
        if (AbstractC01014a.A02 >= 19) {
            A0Q(context);
        }
        return this;
    }

    public AnonymousClass35 A0o(Context context, boolean z) {
        Point viewportSize = AbstractC01014a.A0W(context);
        return A0m(viewportSize.x, viewportSize.y, z);
    }

    public oA A0p() {
        return new oA(this);
    }
}
