package com.facebook.ads.redexgen.exocustom;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.facebook.ads.redexgen.X.1R;
import com.facebook.ads.redexgen.X.35;
import com.facebook.ads.redexgen.X.3S;
import com.facebook.ads.redexgen.X.93;
import com.facebook.ads.redexgen.X.Am;
import com.facebook.ads.redexgen.X.Dz;
import com.facebook.ads.redexgen.X.oA;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0352lw extends 35 {
    public static String[] A0G = {"svIlLfjydeGBu6G0UjrHSopJ4Ky0wypW", "Eix0ooWKKyHx1hOwK", "jEg8xHvrvI0NXBTEehRxqQQjEYaTbIQI", "2fo", "JdZ", "dfBQZRQYRFpeihXeeCDcyjRnxunK4YCt", "ZC", "go43CHW4mwtjJCZZxmpd9eXXAUtGDH29"};
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    @MetaExoPlayerCustomization("D25277746 - If all qualities are filtered out, do not use a fixed selection but differ to adaptive track selection in hero.")
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public final SparseArray<Map<mA, C0345lo>> A0E;
    public final SparseBooleanArray A0F;

    @Deprecated
    public C0352lw() {
        this.A0E = new SparseArray<>();
        this.A0F = new SparseBooleanArray();
        A0W();
    }

    public C0352lw(Context context) {
        super(context);
        this.A0E = new SparseArray<>();
        this.A0F = new SparseBooleanArray();
        A0W();
    }

    @MetaExoPlayerCustomization("Modified to support setExceedRendererCapabilitiesIfAllFilteredOut")
    public C0352lw(Bundle bundle) {
        super(bundle);
        A0W();
        93 r2 = 93.A0J;
        A17(bundle.getBoolean(93.A0D(), r2.A0C));
        A11(bundle.getBoolean(93.A0F(), r2.A06));
        A12(bundle.getBoolean(93.A0G(), r2.A07));
        A10(bundle.getBoolean(93.A0H(), r2.A05));
        A14(bundle.getBoolean(93.A0I(), r2.A09));
        A0x(bundle.getBoolean(93.A0J(), r2.A02));
        A0y(bundle.getBoolean(93.A0K(), r2.A03));
        A0v(bundle.getBoolean(93.A0L(), r2.A00));
        A0w(bundle.getBoolean(93.A04(), r2.A01));
        A13(bundle.getBoolean(93.A05(), r2.A08));
        A16(bundle.getBoolean(93.A06(), r2.A0B));
        A18(bundle.getBoolean(93.A07(), r2.A0D));
        A0z(bundle.getBoolean(93.A08(), r2.A04));
        A15(bundle.getBoolean(93.A09(), r2.A0A));
        this.A0E = new SparseArray<>();
        A0X(bundle);
        this.A0F = A0R(bundle.getIntArray(93.A0A()));
    }

    public /* synthetic */ C0352lw(Bundle bundle, Dz dz) {
        this(bundle);
    }

    @MetaExoPlayerCustomization("To support exceedRendererCapabilitiesIfAllFilteredOut")
    public C0352lw(93 r2) {
        super(r2);
        this.A0C = r2.A0C;
        this.A06 = r2.A06;
        this.A07 = r2.A07;
        this.A05 = r2.A05;
        this.A09 = r2.A09;
        this.A02 = r2.A02;
        this.A03 = r2.A03;
        this.A00 = r2.A00;
        this.A01 = r2.A01;
        this.A08 = r2.A08;
        this.A0B = r2.A0B;
        this.A0D = r2.A0D;
        this.A04 = r2.A04;
        this.A0A = r2.A0A;
        this.A0E = A0G(93.A00(r2));
        this.A0F = 93.A01(r2).clone();
    }

    public /* synthetic */ C0352lw(93 r1, Dz dz) {
        this(r1);
    }

    public static SparseArray<Map<mA, C0345lo>> A0G(SparseArray<Map<mA, C0345lo>> sparseArray) {
        SparseArray<Map<mA, C0345lo>> sparseArray2 = new SparseArray<>();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap(sparseArray.valueAt(i)));
        }
        return sparseArray2;
    }

    private SparseBooleanArray A0R(int[] iArr) {
        if (iArr == null) {
            return new SparseBooleanArray();
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(iArr.length);
        for (int i : iArr) {
            sparseBooleanArray.append(i, true);
        }
        return sparseBooleanArray;
    }

    @MetaExoPlayerCustomization("To support setting exceedRendererCapabilitiesIfAllFilteredOut")
    private void A0W() {
        this.A0C = true;
        this.A06 = false;
        this.A07 = true;
        this.A05 = false;
        this.A09 = true;
        this.A02 = false;
        this.A03 = false;
        this.A00 = false;
        this.A01 = false;
        this.A08 = true;
        this.A0B = true;
        this.A0D = false;
        this.A04 = true;
        this.A0A = false;
    }

    private void A0X(Bundle bundle) {
        Am amA01;
        SparseArray sparseArrayA00;
        int[] intArray = bundle.getIntArray(93.A0B());
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(93.A0C());
        if (parcelableArrayList == null) {
            amA01 = Am.A03();
        } else {
            1R<mA> r3 = mA.A05;
            String[] strArr = A0G;
            if (strArr[1].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0G;
            strArr2[2] = "KlsLVpZXOsku5rL5eePguYtdE3UqynPn";
            strArr2[5] = "qpearOu2I9fJNwBbehSRgczBWJlsPwpY";
            amA01 = 3S.A01(r3, parcelableArrayList);
        }
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(93.A0E());
        if (sparseParcelableArray == null) {
            sparseArrayA00 = new SparseArray();
        } else {
            sparseArrayA00 = 3S.A00(C0345lo.A05, sparseParcelableArray);
        }
        if (intArray == null || intArray.length != amA01.size()) {
            return;
        }
        for (int i = 0; i < intArray.length; i++) {
            A0r(intArray[i], (mA) amA01.get(i), (C0345lo) sparseArrayA00.get(i));
        }
    }

    /* JADX INFO: renamed from: A0q, reason: from bridge method before code generation */
    public final C0352lw A0m(int i, int i2, boolean z) {
        super.A0m(i, i2, z);
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0066, code lost:
    
        if (com.facebook.ads.redexgen.X.4a.A1E(r4, r8) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0068, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0079, code lost:
    
        if (com.facebook.ads.redexgen.X.4a.A1E(r4, r8) != false) goto L15;
     */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.facebook.ads.redexgen.exocustom.C0352lw A0r(int r6, com.facebook.ads.redexgen.exocustom.mA r7, com.facebook.ads.redexgen.exocustom.C0345lo r8) {
        /*
            r5 = this;
            android.util.SparseArray<java.util.Map<com.facebook.ads.redexgen.X.mA, com.facebook.ads.redexgen.X.lo>> r0 = r5.A0E
            java.lang.Object r3 = r0.get(r6)
            java.util.Map r3 = (java.util.Map) r3
            if (r3 != 0) goto L14
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            android.util.SparseArray<java.util.Map<com.facebook.ads.redexgen.X.mA, com.facebook.ads.redexgen.X.lo>> r0 = r5.A0E
            r0.put(r6, r3)
        L14:
            boolean r4 = r3.containsKey(r7)
            java.lang.String[] r2 = com.facebook.ads.redexgen.exocustom.C0352lw.A0G
            r0 = 4
            r1 = r2[r0]
            r0 = 3
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L30
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L30:
            java.lang.String[] r2 = com.facebook.ads.redexgen.exocustom.C0352lw.A0G
            java.lang.String r1 = "Tjk1w46Zsfr3yClteaW3dwU9W0N7TL6X"
            r0 = 2
            r2[r0] = r1
            java.lang.String r1 = "KoERYkShSHV4ud9Re9JlKSMcCXAYN5Cn"
            r0 = 5
            r2[r0] = r1
            if (r4 == 0) goto L7c
            java.lang.Object r4 = r3.get(r7)
            java.lang.String[] r2 = com.facebook.ads.redexgen.exocustom.C0352lw.A0G
            r0 = 0
            r1 = r2[r0]
            r0 = 7
            r2 = r2[r0]
            r0 = 28
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto L69
            java.lang.String[] r2 = com.facebook.ads.redexgen.exocustom.C0352lw.A0G
            java.lang.String r1 = "d9Fp2lxah88hbF8VY"
            r0 = 1
            r2[r0] = r1
            java.lang.String r1 = "He"
            r0 = 6
            r2[r0] = r1
            boolean r0 = com.facebook.ads.redexgen.X.4a.A1E(r4, r8)
            if (r0 == 0) goto L7c
        L68:
            return r5
        L69:
            java.lang.String[] r2 = com.facebook.ads.redexgen.exocustom.C0352lw.A0G
            java.lang.String r1 = "6G3DmRjovsWEEopHgL7H9VeUKDmRIoIA"
            r0 = 0
            r2[r0] = r1
            java.lang.String r1 = "heYp32NvS9S7pouisOnfj6NnH9zTXJMv"
            r0 = 7
            r2[r0] = r1
            boolean r0 = com.facebook.ads.redexgen.X.4a.A1E(r4, r8)
            if (r0 == 0) goto L7c
            goto L68
        L7c:
            r3.put(r7, r8)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.exocustom.C0352lw.A0r(int, com.facebook.ads.redexgen.X.mA, com.facebook.ads.redexgen.X.lo):com.facebook.ads.redexgen.X.lw");
    }

    /* JADX INFO: renamed from: A0s, reason: from bridge method before code generation */
    public final C0352lw A0n(Context context) {
        super.A0n(context);
        return this;
    }

    /* JADX INFO: renamed from: A0t, reason: from bridge method before code generation */
    public final C0352lw A0o(Context context, boolean z) {
        super.A0o(context, z);
        return this;
    }

    public final C0352lw A0u(oA oAVar) {
        super.A0W(oAVar);
        return this;
    }

    public final C0352lw A0v(boolean z) {
        this.A00 = z;
        return this;
    }

    public final C0352lw A0w(boolean z) {
        this.A01 = z;
        return this;
    }

    public final C0352lw A0x(boolean z) {
        this.A02 = z;
        return this;
    }

    public final C0352lw A0y(boolean z) {
        this.A03 = z;
        return this;
    }

    public final C0352lw A0z(boolean z) {
        this.A04 = z;
        return this;
    }

    public final C0352lw A10(boolean z) {
        this.A05 = z;
        return this;
    }

    public final C0352lw A11(boolean z) {
        this.A06 = z;
        return this;
    }

    public final C0352lw A12(boolean z) {
        this.A07 = z;
        return this;
    }

    public final C0352lw A13(boolean z) {
        this.A08 = z;
        return this;
    }

    public final C0352lw A14(boolean z) {
        this.A09 = z;
        return this;
    }

    @MetaExoPlayerCustomization("D25277746")
    public final C0352lw A15(boolean z) {
        this.A0A = z;
        return this;
    }

    public final C0352lw A16(boolean z) {
        this.A0B = z;
        return this;
    }

    public final C0352lw A17(boolean z) {
        this.A0C = z;
        return this;
    }

    public final C0352lw A18(boolean z) {
        this.A0D = z;
        return this;
    }

    /* JADX INFO: renamed from: A19, reason: from bridge method before code generation */
    public final 93 A0p() {
        return new 93(this, null);
    }
}
