package com.facebook.ads.redexgen.exocustom;

import android.text.TextUtils;
import com.facebook.ads.redexgen.X.1h;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.76;
import com.facebook.ads.redexgen.X.92;
import com.facebook.ads.redexgen.X.93;
import com.facebook.ads.redexgen.X.Am;
import com.facebook.ads.redexgen.X.E5;
import com.facebook.ads.redexgen.X.oA;
import com.facebook.ads.redexgen.X.oH;
import com.facebook.ads.redexgen.X.oV;
import com.facebook.ads.redexgen.X.or;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0355lz extends E5<C0355lz> implements Comparable<C0355lz> {
    public static String[] A0I = {"kuPF6Ds61I7lkNvdz9bcVPsTInik8V3M", "Qk0zKRkYsaxRz9XBLHG1rmY7ne3qL", "U5xl3sY91uvZaW", "4oEkNGaUX02G9U6MTdWApFSB5pjWlUNx", "CFtCC3eFdvC", "EnNVjubCw6rdwWEp5vRTdV2Ipxq1ST06", "834ujo2VifTXBI2K", "5tr2zEJniV6LNy5ijK5ku"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final 93 A0A;
    public final String A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=16; index=22
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public C0355lz(int i, oH oHVar, int i2, 93 r12, int i3, boolean z, jB<or> jBVar) {
        super(i, oHVar, i2);
        this.A0A = r12;
        this.A0B = 92.A0K(((E5) this).A02.A0V);
        this.A0F = 92.A0S(i3, false);
        int i4 = 0;
        int i5 = Integer.MAX_VALUE;
        for (int i6 = 0; i6 < ((oA) r12).A0I.size(); i6++) {
            int iA02 = 92.A02(((E5) this).A02, (String) ((oA) r12).A0I.get(i6), false);
            if (iA02 > 0) {
                i5 = i6;
                i4 = iA02;
                break;
            }
        }
        this.A04 = i5;
        this.A05 = i4;
        this.A07 = 92.A01(((E5) this).A02.A0E, ((oA) r12).A0B);
        this.A0C = ((E5) this).A02.A0E == 0 || (((E5) this).A02.A0E & 1) != 0;
        this.A0D = (((E5) this).A02.A0H & 1) != 0;
        this.A01 = ((E5) this).A02.A06;
        this.A08 = ((E5) this).A02.A0G;
        this.A00 = ((E5) this).A02.A05;
        this.A0E = (((E5) this).A02.A05 == -1 || ((E5) this).A02.A05 <= ((oA) r12).A01) && (((E5) this).A02.A06 == -1 || ((E5) this).A02.A06 <= ((oA) r12).A02) && jBVar.A44(((E5) this).A02);
        String[] strArrA1L = 4a.A1L();
        int i7 = Integer.MAX_VALUE;
        int i8 = 0;
        for (int i9 = 0; i9 < strArrA1L.length; i9++) {
            int iA03 = 92.A02(((E5) this).A02, strArrA1L[i9], false);
            if (iA03 > 0) {
                i7 = i9;
                i8 = iA03;
                break;
            }
        }
        this.A02 = i7;
        this.A03 = i8;
        int i10 = Integer.MAX_VALUE;
        for (int i11 = 0; i11 < ((oA) r12).A0J.size(); i11++) {
            if (((E5) this).A02.A0W != null && ((E5) this).A02.A0W.equals(((oA) r12).A0J.get(i11))) {
                i10 = i11;
                break;
            }
        }
        this.A06 = i10;
        this.A0H = 76.A02(i3) == 128;
        this.A0G = 76.A04(i3) == 64;
        this.A09 = A00(i3, z);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=3; index=3
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static int A02(List<C0355lz> list, List<C0355lz> list2) {
        return ((C0355lz) Collections.max(list)).compareTo((C0355lz) Collections.max(list2));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=16; index=17
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static Am<C0355lz> A03(int i, oH oHVar, 93 r12, int[] iArr, boolean z, jB<or> jBVar) {
        1h r1 = Am.A01();
        for (int i2 = 0; i2 < oHVar.A01; i2++) {
            r1.A04(new C0355lz(i, oHVar, i2, r12, iArr[i2], z, jBVar));
        }
        return r1.A05();
    }

    private int A00(int i, boolean z) {
        if (!92.A0S(i, this.A0A.A0B)) {
            return 0;
        }
        if (!this.A0E && !this.A0A.A09) {
            return 0;
        }
        if (92.A0S(i, false) && this.A0E && ((E5) this).A02.A05 != -1 && !((oA) this.A0A).A0N && !((oA) this.A0A).A0O && (this.A0A.A04 || !z)) {
            return 2;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.oV != com.google.common.collect.Ordering<java.lang.Integer> */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A01, reason: from bridge method before code generation */
    public final int compareTo(C0355lz c0355lz) {
        oV oVVarA06;
        if (this.A0E && this.A0F) {
            oVVarA06 = 92.A0H();
        } else {
            oVVarA06 = 92.A0H().A06();
        }
        m4 m4VarA08 = m4.A01().A09(this.A0F, c0355lz.A0F).A08(Integer.valueOf(this.A04), Integer.valueOf(c0355lz.A04), oV.A03().A06()).A06(this.A05, c0355lz.A05).A06(this.A07, c0355lz.A07).A09(this.A0D, c0355lz.A0D).A09(this.A0C, c0355lz.A0C).A08(Integer.valueOf(this.A02), Integer.valueOf(c0355lz.A02), oV.A03().A06()).A06(this.A03, c0355lz.A03).A09(this.A0E, c0355lz.A0E).A08(Integer.valueOf(this.A06), Integer.valueOf(c0355lz.A06), oV.A03().A06()).A08(Integer.valueOf(this.A00), Integer.valueOf(c0355lz.A00), ((oA) this.A0A).A0O ? 92.A0H().A06() : 92.A0I()).A09(this.A0H, c0355lz.A0H).A09(this.A0G, c0355lz.A0G).A08(Integer.valueOf(this.A01), Integer.valueOf(c0355lz.A01), oVVarA06).A08(Integer.valueOf(this.A08), Integer.valueOf(c0355lz.A08), oVVarA06);
        Integer numValueOf = Integer.valueOf(this.A00);
        Integer numValueOf2 = Integer.valueOf(c0355lz.A00);
        if (!4a.A1E(this.A0B, c0355lz.A0B)) {
            oVVarA06 = 92.A0I();
        }
        return m4VarA08.A08(numValueOf, numValueOf2, oVVarA06).A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0036 */
    /* JADX INFO: renamed from: A04, reason: from bridge method before code generation */
    public final boolean A09(C0355lz c0355lz) {
        if (this.A0A.A00) {
            if ((!this.A0A.A02 || (((E5) this).A02.A0W != null && TextUtils.equals(((E5) this).A02.A0W, ((E5) c0355lz).A02.A0W))) && ((this.A0A.A03 || (((E5) this).A02.A0G != -1 && ((E5) this).A02.A0G == ((E5) c0355lz).A02.A0G)) && (this.A0A.A01 || (this.A0H == c0355lz.A0H && this.A0G == c0355lz.A0G)))) {
            }
        } else if (((E5) this).A02.A06 != -1) {
            int i = ((E5) this).A02.A06;
            String[] strArr = A0I;
            if (strArr[5].charAt(5) == strArr[0].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0I;
            strArr2[5] = "4j0Ebeo7wJOJZxGoc5hIgJQJaA3nIP6d";
            strArr2[0] = "7JU6hRyIHJ6Xx4Pnq3EsCWmSiYve8JpD";
            if (i == ((E5) c0355lz).A02.A06) {
                return !this.A0A.A02 ? true : true;
            }
        }
        return false;
    }

    public final int A08() {
        return this.A09;
    }
}
