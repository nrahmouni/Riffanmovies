package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class QK {
    public static byte[] A06;
    public static String[] A07 = {"7", "BOchn05cOqPQPKgaZhD7MWqYHqoCKx7o", "EPTevQXo6AzOyuxFlfcAvx5eJdnVP8", "v", "6fNY9lNhy7nUhuOGP7YDUX6WqdzgNzMN", "SLjIMlZrt8LApw5SyAUFDc4ipDag7tTu", "zXvx6U5xIRhnU3fWG5rnYTWUnq20aSrc", "c4GOdlXhzm3270NA43EFNLoVECdVoF38"};
    public QI A04 = null;
    public ArrayList<RecyclerView.ItemAnimator.ItemAnimatorFinishedListener> A05 = new ArrayList<>();
    public long A00 = 120L;
    public long A03 = 120L;
    public long A02 = 250L;
    public long A01 = 250L;

    public static String A08(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = (byte) ((bArrCopyOfRange[i4] - i3) - 109);
            String[] strArr = A07;
            if (strArr[6].charAt(25) == strArr[5].charAt(25)) {
                throw new RuntimeException();
            }
            A07[2] = "awpTB9u15TkHVvPjjOCd09Fy8dol99E";
            bArrCopyOfRange[i4] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A06 = new byte[]{76, 75, 30, 75, 70, 74, 62, 81, 70, 76, 75, 80, 35, 70, 75, 70, 80, 69, 66, 65};
    }

    public abstract void A0H();

    public abstract void A0I();

    public abstract void A0L(AbstractC0211Qg abstractC0211Qg);

    public abstract boolean A0M();

    public abstract boolean A0N(AbstractC0211Qg abstractC0211Qg);

    public abstract boolean A0O(AbstractC0211Qg abstractC0211Qg, QJ qj, QJ qj2);

    public abstract boolean A0P(AbstractC0211Qg abstractC0211Qg, QJ qj, QJ qj2);

    public abstract boolean A0Q(AbstractC0211Qg abstractC0211Qg, QJ qj, QJ qj2);

    public abstract boolean A0R(AbstractC0211Qg abstractC0211Qg, AbstractC0211Qg abstractC0211Qg2, QJ qj, QJ qj2);

    static {
        A09();
    }

    public static int A06(AbstractC0211Qg abstractC0211Qg) {
        int i = abstractC0211Qg.A0C & 14;
        if (abstractC0211Qg.A0f()) {
            return 4;
        }
        int flags = i & 4;
        if (flags == 0) {
            int pos = abstractC0211Qg.A0P();
            int oldPos = abstractC0211Qg.A0M();
            if (pos != -1 && oldPos != -1 && pos != oldPos) {
                return i | 2048;
            }
            return i;
        }
        return i;
    }

    private final QJ A07() {
        return new QJ();
    }

    public final long A0A() {
        return this.A00;
    }

    public final long A0B() {
        return this.A01;
    }

    public final long A0C() {
        return this.A02;
    }

    public final long A0D() {
        return this.A03;
    }

    public final QJ A0E(C0208Qd c0208Qd, AbstractC0211Qg abstractC0211Qg) {
        return A07().A01(abstractC0211Qg);
    }

    public final QJ A0F(C0208Qd c0208Qd, AbstractC0211Qg abstractC0211Qg, int i, List<Object> payloads) {
        return A07().A01(abstractC0211Qg);
    }

    public final void A0G() {
        int count = this.A05.size();
        if (0 < count) {
            this.A05.get(0);
            throw new NullPointerException(A08(0, 20, 112));
        }
        this.A05.clear();
    }

    public final void A0J(QI qi) {
        this.A04 = qi;
    }

    public final void A0K(AbstractC0211Qg abstractC0211Qg) {
        if (this.A04 != null) {
            this.A04.ACK(abstractC0211Qg);
        }
    }

    public boolean A0S(AbstractC0211Qg abstractC0211Qg, List<Object> payloads) {
        return A0N(abstractC0211Qg);
    }
}
