package com.facebook.video.heroplayer.exocustom;

import android.graphics.Rect;
import androidx.core.util.Preconditions;
import com.facebook.ads.redexgen.X.pf;
import com.facebook.ads.redexgen.X.ph;
import com.facebook.ads.redexgen.X.pi;
import com.facebook.ads.redexgen.X.pl;
import com.facebook.ads.redexgen.X.pq;
import com.facebook.ads.redexgen.X.pr;
import com.facebook.ads.redexgen.X.pu;
import com.facebook.ads.redexgen.X.pv;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1H, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C1H implements A6 {
    public static byte[] A09;
    public static String[] A0A = {"5g", "bfnfjiUri9kvxuLEKnZU3kJc1ieY23zz", "NIX", "B1MUzprhDDigVQ4p3NlPN3VyWdkPEAJB", "UzK", "rOCmuOM4l5uJjn2akKGm2JxYL79BUlOr", "kAulvLpzcmVynuK8kNGYEaaJbNqcwElD", "7ScKsdjGN77oK2tO1d"};
    public static final String A0B;
    public long A00;
    public pr A01;
    public final pq A02;
    public final pi A03;
    public final pi A04;
    public final List<Rect> A05;
    public final Map<String, ph> A06;
    public final boolean A07;
    public final boolean A08;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0A;
            if (strArr[3].charAt(2) == strArr[1].charAt(2)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0A;
            strArr2[5] = "GBjOApmdB9meVYu3h8dWYwSrfWPE5QmB";
            strArr2[6] = "rSzbUr5mB5cqWCHa6t40U5C3uIAdU8ry";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 73);
            i4++;
        }
    }

    public static void A03() {
        A09 = new byte[]{20, 40, 41, 51, 96, 54, 41, 37, 55, 48, 47, 41, 46, 52, 96, 40, 33, 51, 96, 46, 47, 52, 96, 34, 37, 37, 46, 96, 45, 37, 33, 51, 53, 50, 37, 36, 96, 47, 50, 96, 41, 51, 96, 33, 96, 39, 50, 47, 53, 48, 96, 55, 40, 41, 35, 40, 96, 55, 41, 44, 44, 96, 46, 37, 54, 37, 50, 96, 50, 37, 52, 53, 50, 46, 96, 33, 96, 45, 37, 33, 51, 53, 50, 37, 45, 37, 46, 52, 96, 51, 41, 46, 35, 37, 96, 41, 52, 103, 51, 96, 45, 33, 36, 37, 96, 53, 48, 96, 47, 38, 96, 51, 53, 34, 54, 41, 37, 55, 51, 96, 52, 40, 33, 52, 96, 35, 47, 53, 44, 36, 96, 34, 37, 96, 47, 38, 38, 51, 35, 50, 37, 37, 46, 16, 27, 9, 45, 29, 31, 16, 61, 38, 63, 63, 115, 37, 58, 54, 36, 115, 35, 33, 60, 35, 54, 33, 39, 42, 115, 53, 60, 33, 115, 33, 54, 62, 60, 37, 54, 55, 115, 58, 39, 54, 62, 115, 30, 2, 11, 25, 63, 8, 29, 2, 31, 25};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=9; index=9
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    @Override // com.facebook.video.heroplayer.exocustom.A6
    public final void A6H(List<pu<?, ?>> list) {
        if (list != null && !list.isEmpty()) {
            A06(list);
        }
        A05(this.A04);
        A04(this.A04);
        A05(this.A03);
        A04(this.A03);
        if (0 != 0) {
            new pf(toString(), this, this.A05, pi.A03(this.A04), pi.A03(this.A03));
            throw new NullPointerException(A02(143, 7, 55));
        }
    }

    static {
        A03();
        A0B = C1H.class.getSimpleName();
    }

    public C1H(pq pqVar) {
        this(pqVar, false, false);
    }

    public C1H(pq pqVar, boolean z, boolean z2) {
        this.A06 = new HashMap();
        this.A04 = new pi(null);
        this.A03 = new pi(null);
        this.A05 = new ArrayList(1);
        this.A02 = pqVar;
        this.A08 = z;
        this.A07 = z2;
    }

    public static Rect A00(ph phVar) {
        if (phVar != null && ph.A00(phVar).top != Integer.MIN_VALUE && ph.A00(phVar).left != Integer.MIN_VALUE && ph.A00(phVar).right != Integer.MIN_VALUE && ph.A00(phVar).bottom != Integer.MIN_VALUE) {
            return ph.A00(phVar);
        }
        throw new IllegalStateException(A02(0, 143, 9));
    }

    private ph A01(pu puVar, Rect rect, Rect rect2) {
        ph phVarA04 = this.A06.get(puVar.A02);
        if (pi.A07(this.A04, puVar)) {
            if (phVarA04 == null) {
                phVarA04 = ph.A04(this.A00);
                this.A06.put(puVar.A02, phVarA04);
            } else {
                ph.A02(phVarA04, pl.A04);
            }
        }
        ph viewProperties = (ph) Preconditions.checkNotNull(phVarA04);
        ph.A00(viewProperties).set(rect2);
        ph.A05(phVarA04).add(new Rect(rect));
        return phVarA04;
    }

    private void A04(pi piVar) {
        for (pu puVar : pi.A02(piVar)) {
            ph phVar = this.A06.get(puVar.A02);
            if (phVar != null) {
                ph.A02(phVar, pl.A03);
                ph.A05(phVar).clear();
                if (A07(puVar)) {
                    puVar.A03(this);
                }
                if (this.A08) {
                    this.A06.remove(phVar);
                }
            } else if (0 != 0) {
                String str = A02(150, 36, 26) + puVar.A02;
                throw new NullPointerException(A02(186, 10, 36));
            }
        }
    }

    private void A05(pi piVar) {
        for (pu visible : pi.A03(piVar)) {
            if (A07(visible)) {
                visible.A03(this);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005c */
    /* JADX WARN: Code duplicated, block: B:37:0x0004 */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<?, ?> */
    private void A06(List<pu<?, ?>> list) {
        for (pu<?, ?> puVar : list) {
            if (this.A06.get(puVar.A02) != null) {
                boolean z = puVar.A04;
                if (A0A[0].length() != 2) {
                    throw new RuntimeException();
                }
                A0A[7] = "nPwsVC";
                if (z) {
                    pl plVar = puVar.A01;
                    String[] strArr = A0A;
                    if (strArr[5].length() != strArr[6].length()) {
                        A0A[0] = "zj";
                        if (plVar != null) {
                            if (puVar.A01 != pl.A03) {
                                puVar.A03(this);
                            }
                        }
                    } else {
                        String[] strArr2 = A0A;
                        strArr2[4] = "4Gl";
                        strArr2[2] = "t26";
                        if (plVar != null) {
                            if (puVar.A01 != pl.A03) {
                                puVar.A03(this);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<?, ?> */
    public static boolean A07(pu<?, ?> puVar) {
        if (puVar.A04) {
            pv pvVar = puVar.A00;
            pv pvVar2 = pv.A04;
            String[] strArr = A0A;
            if (strArr[5].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            A0A[7] = "iICfc1p4CYNR1vFaz";
            if (pvVar == pvVar2) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:22:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:27:0x00e6 */
    @Override // com.facebook.video.heroplayer.exocustom.A6
    public final void A3y(pu puVar, Rect rect, Rect rect2, boolean z) {
        pl plVar;
        A01(puVar, rect, rect2);
        pu puVar2 = puVar.A05;
        pu parentViewpointData = pu.A0B;
        if (puVar2 != parentViewpointData && puVar2 != null) {
            boolean zA07 = pi.A07(this.A03, puVar2);
            ph phVarA04 = this.A06.get(puVar2.A02);
            if (zA07) {
                if (phVarA04 != null) {
                    ph.A05(phVarA04).clear();
                    if (this.A07) {
                        boolean zA04 = puVar2.A04();
                        if (A0A[0].length() != 2) {
                            throw new RuntimeException();
                        }
                        String[] strArr = A0A;
                        strArr[5] = "H54AceamXdthsYm78mtSydojeY2Fx6Sn";
                        strArr[6] = "PVfiJKIqQ6L9JP1UYx1CLIU2NiQOo1Yq";
                        if (zA04) {
                            plVar = pl.A04;
                            if (A0A[7].length() != 26) {
                                throw new RuntimeException();
                            }
                            String[] strArr2 = A0A;
                            strArr2[5] = "tsuWg7tiHeCbTZ79GKvfVJLQxaexBCGH";
                            strArr2[6] = "f1Y9d3aTAam6AIKjxx39fqUFlMtOCeIE";
                            ph.A02(phVarA04, plVar);
                        }
                    } else {
                        plVar = pl.A04;
                        if (A0A[7].length() != 26) {
                            throw new RuntimeException();
                        }
                        String[] strArr3 = A0A;
                        strArr3[5] = "tsuWg7tiHeCbTZ79GKvfVJLQxaexBCGH";
                        strArr3[6] = "f1Y9d3aTAam6AIKjxx39fqUFlMtOCeIE";
                        ph.A02(phVarA04, plVar);
                    }
                } else {
                    phVarA04 = ph.A04(this.A00);
                    ph.A00(phVarA04).set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
                    this.A06.put(puVar2.A02, phVarA04);
                }
                if (z) {
                    ph.A00(phVarA04).set(rect2.left, rect2.top, rect2.right, rect2.bottom);
                }
            } else if (z && phVarA04 != null) {
                ph.A00(phVarA04).set(Math.min(rect2.left, ph.A00(phVarA04).left), Math.min(rect2.top, ph.A00(phVarA04).top), Math.max(rect2.right, ph.A00(phVarA04).right), Math.max(rect2.bottom, ph.A00(phVarA04).bottom));
            }
            Preconditions.checkNotNull(phVarA04);
            ((List) Preconditions.checkNotNull(ph.A05(phVarA04))).add(new Rect(rect));
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.A6
    public final void A4Z(long j, List<Rect> list) {
        this.A00 = j;
        this.A05.clear();
        Iterator<Rect> it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A0A;
            if (strArr[3].charAt(2) == strArr[1].charAt(2)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0A;
            strArr2[4] = "xWg";
            strArr2[2] = "l5f";
            if (zHasNext) {
                this.A05.add(new Rect(it.next()));
            } else {
                Iterator it2 = pi.A02(this.A04).iterator();
                while (true) {
                    boolean zHasNext2 = it2.hasNext();
                    if (A0A[0].length() == 2) {
                        String[] strArr3 = A0A;
                        strArr3[3] = "KXc0LwnJCEJYYpq44EYPYXvj71LHxLBt";
                        strArr3[1] = "SZ9db6jeJg1WeryC8zmRUBHGUrGxU8hd";
                        if (!zHasNext2) {
                            break;
                        }
                        this.A06.remove(((pu) it2.next()).A02);
                    } else {
                        if (!zHasNext2) {
                            break;
                        }
                        this.A06.remove(((pu) it2.next()).A02);
                    }
                }
                Collection<pu> collectionA02 = pi.A02(this.A03);
                if (A0A[0].length() != 2) {
                    throw new RuntimeException();
                }
                A0A[0] = "Au";
                for (pu viewpointData : collectionA02) {
                    this.A06.remove(viewpointData.A02);
                }
                Iterator<ph> it3 = this.A06.values().iterator();
                while (it3.hasNext()) {
                    ph.A05(it3.next()).clear();
                }
                pi.A05(this.A04);
                pi.A05(this.A03);
                return;
            }
        }
    }

    public final void A85(pu puVar, Rect rect) {
        rect.setEmpty();
        Iterator it = ph.A05((ph) Preconditions.checkNotNull(this.A06.get(puVar.A02))).iterator();
        while (it.hasNext()) {
            rect.union((Rect) it.next());
        }
    }

    public final pl A9M(pu puVar) {
        pl plVarA01 = ph.A01((ph) Preconditions.checkNotNull(this.A06.get(puVar.A02)));
        if (puVar.A04) {
            if (puVar.A00 == pv.A04) {
                pl viewState = pl.A03;
                return viewState;
            }
            pl viewState2 = pl.A04;
            if (plVarA01 == viewState2 && !puVar.A04()) {
                pl viewState3 = pl.A02;
                return viewState3;
            }
        }
        return plVarA01;
    }

    public final void A9O(Rect rect) {
        rect.setEmpty();
        Iterator<Rect> it = this.A05.iterator();
        while (it.hasNext()) {
            rect.union(it.next());
        }
    }

    public final float A9P(pu puVar) {
        ph phVar = this.A06.get(puVar.A02);
        if (phVar != null) {
            Rect rectA00 = A00(phVar);
            int iHeight = rectA00.height() * rectA00.width();
            int totalVisibleArea = 0;
            for (Rect rect : ph.A05(phVar)) {
                totalVisibleArea += rect.height() * rect.width();
            }
            return totalVisibleArea / iHeight;
        }
        return 0.0f;
    }

    @Override // com.facebook.video.heroplayer.exocustom.A6
    public final void AJA(pr prVar) {
        this.A01 = prVar;
    }
}
