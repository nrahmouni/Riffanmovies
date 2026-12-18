package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.1h;
import com.facebook.ads.redexgen.X.92;
import com.facebook.ads.redexgen.X.93;
import com.facebook.ads.redexgen.X.Am;
import com.facebook.ads.redexgen.X.E5;
import com.facebook.ads.redexgen.X.oA;
import com.facebook.ads.redexgen.X.oH;
import com.facebook.ads.redexgen.X.oV;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ln, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0344ln extends E5<C0344ln> implements Comparable<C0344ln> {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=3; index=3
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static int A01(List<C0344ln> list, List<C0344ln> list2) {
        return list.get(0).compareTo(list2.get(0));
    }

    public C0344ln(int i, oH oHVar, int i2, 93 r13, int i3, String str) {
        List listA03;
        super(i, oHVar, i2);
        int i4 = 0;
        this.A08 = 92.A0S(i3, false);
        int i5 = ((E5) this).A02.A0H & (~((oA) r13).A00);
        this.A06 = (i5 & 1) != 0;
        this.A07 = (i5 & 2) != 0;
        int i6 = Integer.MAX_VALUE;
        int bestLanguageScore = 0;
        if (((oA) r13).A0K.isEmpty()) {
            listA03 = MetaExoPlayerCustomizedCollections.A03("");
        } else {
            listA03 = ((oA) r13).A0K;
        }
        for (int bestLanguageIndex = 0; bestLanguageIndex < listA03.size(); bestLanguageIndex++) {
            int iA02 = 92.A02(((E5) this).A02, (String) listA03.get(bestLanguageIndex), ((oA) r13).A0P);
            if (iA02 > 0) {
                i6 = bestLanguageIndex;
                bestLanguageScore = iA02;
                break;
            }
        }
        this.A00 = i6;
        this.A01 = bestLanguageScore;
        this.A02 = 92.A01(((E5) this).A02.A0E, ((oA) r13).A0C);
        this.A05 = (((E5) this).A02.A0E & 1088) != 0;
        this.A03 = 92.A02(((E5) this).A02, str, 92.A0K(str) == null);
        boolean z = this.A01 > 0 || (((oA) r13).A0K.isEmpty() && this.A02 > 0) || this.A06 || (this.A07 && this.A03 > 0);
        if (92.A0S(i3, r13.A0B) && z) {
            i4 = 1;
        }
        this.A04 = i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final int compareTo(C0344ln c0344ln) {
        m4 m4VarA06 = m4.A01().A09(this.A08, c0344ln.A08).A08(Integer.valueOf(this.A00), Integer.valueOf(c0344ln.A00), oV.A03().A06()).A06(this.A01, c0344ln.A01).A06(this.A02, c0344ln.A02).A09(this.A06, c0344ln.A06).A08(Boolean.valueOf(this.A07), Boolean.valueOf(c0344ln.A07), this.A01 == 0 ? oV.A03() : oV.A03().A06()).A06(this.A03, c0344ln.A03);
        if (this.A02 == 0) {
            m4VarA06 = m4VarA06.A0A(this.A05, c0344ln.A05);
        }
        return m4VarA06.A05();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.1h != com.google.common.collect.ImmutableList$Builder<com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$TextTrackInfo> */
    public static Am<C0344ln> A02(int i, oH oHVar, 93 r11, int[] iArr, String str) {
        1h r1 = Am.A01();
        for (int i2 = 0; i2 < oHVar.A01; i2++) {
            r1.A04(new C0344ln(i, oHVar, i2, r11, iArr[i2], str));
        }
        return r1.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A03, reason: from bridge method before code generation */
    public final boolean A09(C0344ln c0344ln) {
        return false;
    }

    public final int A08() {
        return this.A04;
    }
}
