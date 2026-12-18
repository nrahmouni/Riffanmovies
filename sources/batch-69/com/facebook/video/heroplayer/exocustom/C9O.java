package com.facebook.video.heroplayer.exocustom;

import android.os.Looper;
import android.util.SparseArray;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.ads.redexgen.X.mL;
import com.facebook.ads.redexgen.X.mz;
import com.facebook.ads.redexgen.X.n0;
import com.facebook.ads.redexgen.X.n1;
import com.facebook.ads.redexgen.X.n2;
import com.facebook.ads.redexgen.X.n3;
import com.facebook.ads.redexgen.X.n4;
import com.facebook.ads.redexgen.X.n5;
import com.facebook.ads.redexgen.X.n6;
import com.facebook.ads.redexgen.X.n7;
import com.facebook.ads.redexgen.X.n8;
import com.facebook.ads.redexgen.X.n9;
import com.facebook.ads.redexgen.X.nA;
import com.facebook.ads.redexgen.X.nB;
import com.facebook.ads.redexgen.X.nC;
import com.facebook.ads.redexgen.X.nD;
import com.facebook.ads.redexgen.X.nF;
import com.facebook.ads.redexgen.X.o0;
import com.facebook.ads.redexgen.X.o2;
import com.facebook.ads.redexgen.X.o6;
import com.facebook.ads.redexgen.X.oL;
import com.facebook.ads.redexgen.X.oN;
import com.facebook.ads.redexgen.X.ob;
import com.facebook.ads.redexgen.X.od;
import java.io.IOException;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9O, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C9O implements nF {
    public static String[] A09 = {"4o0rkz4sfHeK33SO99B05QXsoRhyQzGZ", "K0gAeF3eD9ckm8sSKGrLnlGwgDvg6cGZ", "7dDhReETm", "uWDgAo3QhNS2SDAVWxvGGUxEzkeXCi8E", "iTLUe92lN", "exEbYNMUNVYj7aZkfWzuIWQ7Xih8easj", "xOp2qsvLijFTZdD02NXuZsLwHYitQrqs", "G4m8GVqXoTOlF678hGe6mWsbCNLG0"};
    public InterfaceC00742z A00;
    public InterfaceC00963v A01;
    public AnonymousClass41<C7W> A02;
    public boolean A03;
    public final C3T A07;
    public final oN A05 = new oN();
    public final oL A06 = new oL();
    public final C7Y A08 = new C7Y(this.A05);
    public final SparseArray<C7U> A04 = new SparseArray<>();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=22; index=31
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.facebook.ads.redexgen.X.7U] */
    @RequiresNonNull({"player"})
    private final C7U A03(final Timeline timeline, final int i, mL mLVar) {
        final mL mLVar2 = mLVar;
        if (timeline.A0N()) {
            mLVar2 = null;
        }
        final long jA6B = this.A07.A6B();
        boolean z = timeline.equals(this.A00.A7Y()) && i == this.A00.A7T();
        final long jA04 = 0;
        if (mLVar2 != null && mLVar2.A00()) {
            if (z && this.A00.A7Q() == mLVar2.A00 && this.A00.A7R() == mLVar2.A01) {
                jA04 = this.A00.A7W();
            }
        } else if (z) {
            jA04 = this.A00.A7L();
            String[] strArr = A09;
            if (strArr[3].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A09[6] = "ZwCTxmE9kC93SnFyqUzyIs0NB6ZXsqqf";
        } else {
            jA04 = timeline.A0N() ? 0L : timeline.A0K(i, this.A06).A04();
            String[] strArr2 = A09;
            if (strArr2[3].length() == strArr2[1].length()) {
                A09[6] = "IrjjFtfbEX9d6APA3g1gQ2wngpNkMZh7";
            }
        }
        final mL mLVarA06 = this.A08.A06();
        final Timeline timelineA7Y = this.A00.A7Y();
        final int iA7T = this.A00.A7T();
        final long jA7W = this.A00.A7W();
        final long jA9B = this.A00.A9B();
        return new Object(jA6B, timeline, i, mLVar2, jA04, timelineA7Y, iA7T, mLVarA06, jA7W, jA9B) { // from class: com.facebook.ads.redexgen.X.7U
            public final int A00;
            public final int A01;
            public final long A02;
            public final long A03;
            public final long A04;
            public final long A05;
            public final Timeline A06;
            public final Timeline A07;
            public final mL A08;
            public final mL A09;

            {
                this.A04 = jA6B;
                this.A07 = timeline;
                this.A01 = i;
                this.A09 = mLVar2;
                this.A03 = jA04;
                this.A06 = timelineA7Y;
                this.A00 = iA7T;
                this.A08 = mLVarA06;
                this.A02 = jA7W;
                this.A05 = jA9B;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || getClass() != obj.getClass()) {
                    return false;
                }
                C7U c7u = (C7U) obj;
                if (this.A04 == c7u.A04 && this.A01 == c7u.A01 && this.A03 == c7u.A03 && this.A00 == c7u.A00 && this.A02 == c7u.A02 && this.A05 == c7u.A05 && BX.A01(this.A07, c7u.A07) && BX.A01(this.A09, c7u.A09) && BX.A01(this.A06, c7u.A06) && BX.A01(this.A08, c7u.A08)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return BX.A00(Long.valueOf(this.A04), this.A07, Integer.valueOf(this.A01), this.A09, Long.valueOf(this.A03), this.A06, Integer.valueOf(this.A00), this.A08, Long.valueOf(this.A02), Long.valueOf(this.A05));
            }
        };
    }

    public C9O(C3T c3t) {
        this.A07 = (C3T) C3M.A01(c3t);
        this.A02 = new AnonymousClass41<>(AbstractC01014a.A0d(), c3t, new nB());
    }

    private final C7U A00() {
        return A04(this.A08.A06());
    }

    private C7U A01(int i, mL mLVar) {
        C3M.A01(this.A00);
        boolean z = true;
        if (mLVar != null) {
            if (this.A08.A05(mLVar) == null) {
                z = false;
            }
            if (z) {
                return A04(mLVar);
            }
            return A03(Timeline.A02, i, mLVar);
        }
        Timeline timelineA7Y = this.A00.A7Y();
        if (i >= timelineA7Y.A07()) {
            z = false;
        }
        if (!z) {
            timelineA7Y = Timeline.A02;
        }
        return A03(timelineA7Y, i, null);
    }

    private C7U A02(od odVar) {
        if (odVar instanceof C9Y) {
            C9Y c9y = (C9Y) odVar;
            if (c9y.A05 != null) {
                return A04(new mL(c9y.A05));
            }
        }
        return A00();
    }

    private C7U A04(mL mLVar) {
        Timeline timelineA05;
        C3M.A01(this.A00);
        if (mLVar == null) {
            timelineA05 = null;
        } else {
            timelineA05 = this.A08.A05(mLVar);
        }
        if (mLVar == null || timelineA05 == null) {
            int windowIndex = this.A00.A7T();
            Timeline knownTimeline = this.A00.A7Y();
            if (!(windowIndex < knownTimeline.A07())) {
                knownTimeline = Timeline.A02;
            }
            return A03(knownTimeline, windowIndex, null);
        }
        return A03(timelineA05, timelineA05.A0J(mLVar.A04, this.A05).A00, mLVar);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.3y != com.facebook.ads.androidx.media3.common.util.ListenerSet$Event<com.facebook.ads.androidx.media3.exoplayer.analytics.AnalyticsListener> */
    private final void A05(C7U c7u, int i, InterfaceC00993y<C7W> interfaceC00993y) {
        this.A04.put(i, c7u);
        this.A02.A0A(i, interfaceC00993y);
    }

    public final void AC5() {
        if (!this.A03) {
            C7U c7uA00 = A00();
            this.A03 = true;
            A05(c7uA00, -1, new n9(c7uA00));
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00672s
    public final void ACv(o0 o0Var) {
        C7U c7uA00 = A00();
        A05(c7uA00, 27, new n7(c7uA00, o0Var));
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00672s
    public final void ACw(List<o2> list) {
        C7U c7uA00 = A00();
        A05(c7uA00, 27, new mz(c7uA00, list));
    }

    @Override // com.facebook.video.heroplayer.exocustom.CX
    public final void AD6(int i, mL mLVar, CG cg) {
        C7U c7uA01 = A01(i, mLVar);
        A05(c7uA01, 1004, new nC(c7uA01, cg));
    }

    @Override // com.facebook.video.heroplayer.exocustom.CX
    public final void ADw(int i, mL mLVar, CE ce, CG cg) {
        C7U c7uA01 = A01(i, mLVar);
        A05(c7uA01, 1002, new n8(c7uA01, ce, cg));
    }

    @Override // com.facebook.video.heroplayer.exocustom.CX
    public final void ADy(@MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) int i, @MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) mL mLVar, CE ce, CG cg, Object obj, Object obj2) {
        C7U c7uA01 = A01(i, mLVar);
        A05(c7uA01, 1001, new n1(c7uA01, ce, cg));
    }

    @Override // com.facebook.video.heroplayer.exocustom.CX
    public final void AE1(int i, mL mLVar, CE ce, CG cg, IOException iOException, boolean z) {
        C7U c7uA01 = A01(i, mLVar);
        A05(c7uA01, 1003, new nD(c7uA01, ce, cg, iOException, z));
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00672s
    public final void AEb(ob obVar) {
        C7U c7uA00 = A00();
        A05(c7uA00, 12, new n6(c7uA00, obVar));
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00672s
    public final void AEd(od odVar) {
        C7U c7uA02 = A02(odVar);
        A05(c7uA02, 10, new nA(c7uA02, odVar));
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00672s
    public final void AEf(boolean z, int i) {
        C7U c7uA00 = A00();
        A05(c7uA00, -1, new n5(c7uA00, z, i));
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00672s
    public final void AFB() {
        C7U c7uA00 = A00();
        A05(c7uA00, -1, new n0(c7uA00));
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00672s
    public final void AFQ(Timeline timeline, int i) {
        this.A08.A07((InterfaceC00742z) C3M.A01(this.A00));
        C7U c7uA00 = A00();
        A05(c7uA00, 0, new n3(c7uA00, i));
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00672s
    public final void AFU(o6 o6Var) {
        C7U c7uA00 = A00();
        A05(c7uA00, 2, new n2(c7uA00, o6Var));
    }

    public final void AIv(InterfaceC00742z interfaceC00742z, Looper looper) {
        C3M.A08(this.A00 == null || this.A08.A03.isEmpty());
        this.A00 = (InterfaceC00742z) C3M.A01(interfaceC00742z);
        this.A01 = this.A07.A5H(looper, null);
        this.A02 = this.A02.A07(looper, new n4(this, interfaceC00742z));
    }
}
