package com.facebook.ads.redexgen.exocustom;

import android.util.SparseArray;
import com.facebook.ads.redexgen.X.2D;
import com.facebook.ads.redexgen.X.3U;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.KX;
import com.facebook.ads.redexgen.X.Kb;
import com.facebook.ads.redexgen.X.Kc;
import com.facebook.ads.redexgen.X.Kf;
import com.facebook.ads.redexgen.X.Kh;
import com.facebook.ads.redexgen.X.or;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0306jt implements Kc {
    public static byte[] A02;
    public static String[] A03 = {"H5L2tIFZt", "7T8ctTOgfri2uFWYkrl4fLjFw3zYZmyw", "rpSuNqLmPSNrp8BaktpsZc4frut4njZi", "OS1ujTmztQNXT6hqD6nsoX0kfRSYmmsY", "PkY6KfFeVbpCvwlFdEj", "TmaVkoyYGnCbszGh0vcMc", "p0AihzwiszaEN", "o1l4pHohEGjnpBhSGl6NtukXiQnI0CCo"};
    public final int A00;
    public final List<or> A01;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 72);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=15; index=15
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private List<or> A03(Kb kb) {
        String strA02;
        int i;
        if (A05(32)) {
            return this.A01;
        }
        4J r7 = new 4J(kb.A03);
        List<or> arrayList = this.A01;
        while (r7.A07() > 0) {
            int iA0I = r7.A0I();
            int iA09 = r7.A09() + r7.A0I();
            if (iA0I == 134) {
                arrayList = new ArrayList<>();
                int iA0I2 = r7.A0I() & 31;
                for (int i2 = 0; i2 < iA0I2; i2++) {
                    String strA0W = r7.A0W(3);
                    int iA0I3 = r7.A0I();
                    boolean z = (iA0I3 & 128) != 0;
                    if (z) {
                        strA02 = A02(19, 19, 47);
                        i = iA0I3 & 63;
                    } else {
                        strA02 = A02(0, 19, 57);
                        i = 1;
                    }
                    byte bA0I = (byte) r7.A0I();
                    r7.A0g(1);
                    List listA04 = null;
                    if (z) {
                        boolean z2 = (bA0I & 64) != 0;
                        if (A03[5].length() != 21) {
                            throw new RuntimeException();
                        }
                        String[] strArr = A03;
                        strArr[6] = "Fx9tcNCtSciYr";
                        strArr[4] = "fWuzF8xs7o61BMX22RC";
                        listA04 = 3U.A04(z2);
                    }
                    arrayList.add(new 2D().A11(strA02).A10(strA0W).A0Z(i).A12(listA04).A14());
                }
            }
            r7.A0f(iA09);
        }
        return arrayList;
    }

    public static void A04() {
        A02 = new byte[]{-30, -15, -15, -19, -22, -28, -30, -11, -22, -16, -17, -80, -28, -26, -30, -82, -73, -79, -71, -40, -25, -25, -29, -32, -38, -40, -21, -32, -26, -27, -90, -38, -36, -40, -92, -82, -89, -81, 12, 27, 27, 23, 20, 14, 12, 31, 20, 26, 25, -38, 33, 25, 15, -39, 15, 33, 13, -39, 12, 20, 31, -61, -46, -46, -50, -53, -59, -61, -42, -53, -47, -48, -111, -38, -113, -43, -59, -42, -57, -107, -105};
    }

    static {
        A04();
    }

    public C0306jt() {
        this(0);
    }

    @MetaExoPlayerCustomization("Replaces ImmutableList.of with MetaExoPlayerCustomizedCollections")
    public C0306jt(int i) {
        this(i, MetaExoPlayerCustomizedCollections.A03(new or[0]));
    }

    public C0306jt(int i, List<or> list) {
        this.A00 = i;
        this.A01 = list;
    }

    private KX A00(Kb kb) {
        return new KX(A03(kb));
    }

    private Kh A01(Kb kb) {
        return new Kh(A03(kb));
    }

    private boolean A05(int i) {
        return (this.A00 & i) != 0;
    }

    public final SparseArray<Kf> A5I() {
        return new SparseArray<>();
    }

    public final Kf A5N(int i, Kb kb) {
        switch (i) {
            case 2:
            case 128:
                return new C0296ji(new C0303jq(A01(kb)));
            case 3:
            case 4:
                return new C0296ji(new C0298jk(kb.A01));
            case 15:
                if (A05(2)) {
                    return null;
                }
                return new C0296ji(new C0307ju(false, kb.A01));
            case 16:
                return new C0296ji(new C0302jp(A01(kb)));
            case 17:
                if (A05(2)) {
                    return null;
                }
                return new C0296ji(new jl(kb.A01));
            case 21:
                return new C0296ji(new C0299jm());
            case 27:
                if (A05(4)) {
                    return null;
                }
                return new C0296ji(new C0301jo(A00(kb), A05(1), A05(8)));
            case 36:
                return new C0296ji(new C0300jn(A00(kb)));
            case 89:
                return new C0296ji(new C0304jr(kb.A02));
            case 129:
            case 135:
                return new C0296ji(new k0(kb.A01));
            case 130:
                if (!A05(64)) {
                    return null;
                }
                break;
            case 134:
                if (A05(16)) {
                    return null;
                }
                return new C0291jd(new C0297jj(A02(61, 20, 26)));
            case 138:
                break;
            case 172:
                return new C0296ji(new C0310jx(kb.A01));
            case 257:
                return new C0291jd(new C0297jj(A02(38, 23, 99)));
            default:
                return null;
        }
        return new C0296ji(new C0305js(kb.A01));
    }
}
