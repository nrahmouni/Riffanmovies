package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class RunnableC0204Pz implements Runnable {
    public static Comparator<C0203Py> A04;
    public static byte[] A05;
    public static String[] A06 = {"ZWObiMwNkhaZGfEgqHenCxQvRQCezgXM", "iKaB5ntiNbaiz6tgW", "JplxjEE1IYbCInXXNCkbxZV0", "UEoPOy6vCmPnpiXEMXmcZKvRtDoHf0nN", "JvUlYJe7lgtJoJN1gtwvhyIs", "RcG3r4ysor4dcgCWVGn8CFYsdgQ7jZkt", "cxmAjzJ", "EyohaYHYoMvb6y9gFGiucolIeU60NsdM"};
    public static final ThreadLocal<RunnableC0204Pz> A07;
    public long A00;
    public long A01;
    public ArrayList<6g> A02 = new ArrayList<>();
    public ArrayList<C0203Py> A03 = new ArrayList<>();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 104);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{105, 109, 27, 117, 94, 72, 79, 94, 95, 27, 107, 73, 94, 93, 94, 79, 88, 83, 100, 96, 22, 102, 68, 83, 80, 83, 66, 85, 94};
    }

    static {
        A03();
        A07 = new ThreadLocal<>();
        A04 = new C0202Px();
    }

    private AbstractC0211Qg A00(6g r5, int i, long j) {
        if (A08(r5, i)) {
            return null;
        }
        QW qw = r5.A0r;
        try {
            r5.A1M();
            AbstractC0211Qg abstractC0211QgA0I = qw.A0I(i, false, j);
            if (abstractC0211QgA0I != null) {
                if (abstractC0211QgA0I.A0e() && !abstractC0211QgA0I.A0f()) {
                    qw.A0T(abstractC0211QgA0I.A0H);
                } else {
                    qw.A0Z(abstractC0211QgA0I, false);
                }
            }
            return abstractC0211QgA0I;
        } finally {
            r5.A1o(false);
        }
    }

    private void A02() {
        C0203Py c0203Py;
        int size = this.A02.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            6g r1 = this.A02.get(i2);
            int viewCount = r1.getWindowVisibility();
            if (viewCount == 0) {
                r1.A02.A04(r1, false);
                int viewCount2 = r1.A02.A00;
                i += viewCount2;
            }
        }
        this.A03.ensureCapacity(i);
        int j = 0;
        for (int i3 = 0; i3 < size; i3++) {
            6g r6 = this.A02.get(i3);
            int viewCount3 = r6.getWindowVisibility();
            if (viewCount3 == 0) {
                gJ gJVar = r6.A02;
                int viewCount4 = gJVar.A01;
                int i4 = Math.abs(viewCount4);
                int viewCount5 = gJVar.A02;
                int i5 = i4 + Math.abs(viewCount5);
                for (int i6 = 0; i6 < viewCount * 2; i6 += 2) {
                    int viewCount6 = this.A03.size();
                    if (j >= viewCount6) {
                        c0203Py = new C0203Py();
                        this.A03.add(c0203Py);
                    } else {
                        c0203Py = this.A03.get(j);
                    }
                    int totalTaskCount = i6 + 1;
                    int totalTaskIndex = gJVar.A03[totalTaskCount];
                    c0203Py.A04 = totalTaskIndex <= i5;
                    c0203Py.A02 = i5;
                    c0203Py.A00 = totalTaskIndex;
                    c0203Py.A03 = r6;
                    int totalTaskCount2 = gJVar.A03[i6];
                    c0203Py.A01 = totalTaskCount2;
                    j++;
                }
            }
        }
        Collections.sort(this.A03, A04);
    }

    private void A04(long j) {
        for (int i = 0; i < i; i++) {
            C0203Py c0203Py = this.A03.get(i);
            if (A06[7].charAt(15) != 'g') {
                throw new RuntimeException();
            }
            A06[6] = "gpZ2KV2";
            C0203Py c0203Py2 = c0203Py;
            if (c0203Py2.A03 == null) {
                return;
            }
            A06(c0203Py2, j);
            c0203Py2.A00();
        }
    }

    private final void A05(long j) {
        A02();
        A04(j);
    }

    private void A06(C0203Py c0203Py, long j) {
        AbstractC0211Qg abstractC0211QgA00 = A00(c0203Py.A03, c0203Py.A01, c0203Py.A04 ? Long.MAX_VALUE : j);
        if (abstractC0211QgA00 != null && abstractC0211QgA00.A09 != null && abstractC0211QgA00.A0e() && !abstractC0211QgA00.A0f()) {
            6g r3 = abstractC0211QgA00.A09.get();
            if (A06[3].charAt(4) != 'O') {
                throw new RuntimeException();
            }
            String[] strArr = A06;
            strArr[0] = "y01bdO2VJYUoPT1JEr7HCeGbjhjinZRt";
            strArr[5] = "ogbTL45N3M3fzw26YptkCantwmvhDLLM";
            A07(r3, j);
        }
    }

    private void A07(6g r5, long j) {
        if (r5 == null) {
            return;
        }
        if (r5.A0C && r5.A01.A06() != 0) {
            r5.A1P();
        }
        gJ gJVar = r5.A02;
        gJVar.A04(r5, true);
        if (gJVar.A00 != 0) {
            try {
                OQ.A01(A01(0, 18, 83));
                r5.A0s.A05(r5.A04);
                for (int i = 0; i < gJVar.A00 * 2; i += 2) {
                    A00(r5, gJVar.A03[i], j);
                }
                OQ.A00();
            } catch (Throwable th) {
                OQ.A00();
                throw th;
            }
        }
    }

    public static boolean A08(6g r4, int i) {
        int iA06 = r4.A01.A06();
        for (int i2 = 0; i2 < iA06; i2++) {
            AbstractC0211Qg abstractC0211QgA0F = 6g.A0F(r4.A01.A0A(i2));
            int childCount = abstractC0211QgA0F.A03;
            if (childCount == i && !abstractC0211QgA0F.A0f()) {
                return true;
            }
        }
        return false;
    }

    public final void A09(6g r2) {
        this.A02.add(r2);
    }

    public final void A0A(6g r2) {
        this.A02.remove(r2);
    }

    public final void A0B(6g r8, int i, int i2) {
        if (r8.isAttachedToWindow()) {
            long j = this.A01;
            String[] strArr = A06;
            if (strArr[0].charAt(20) != strArr[5].charAt(20)) {
                throw new RuntimeException();
            }
            A06[6] = "T8Y6UBY";
            if (j == 0) {
                this.A01 = r8.getNanoTime();
                r8.post(this);
            }
        }
        r8.A02.A03(i, i2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            OQ.A01(A01(18, 11, 94));
            if (this.A02.isEmpty()) {
                this.A01 = 0L;
                if (A06[6].length() != 7) {
                    throw new RuntimeException();
                }
                A06[7] = "jOxF3Mzmcdx8L8GgZmI4I6pGAsyGGZV3";
                OQ.A00();
                return;
            }
            int size = this.A02.size();
            long jMax = 0;
            for (int i = 0; i < size; i++) {
                6g r3 = this.A02.get(i);
                if (r3.getWindowVisibility() == 0) {
                    jMax = Math.max(r3.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.A01 = 0L;
                OQ.A00();
            } else {
                A05(TimeUnit.MILLISECONDS.toNanos(jMax) + this.A00);
                this.A01 = 0L;
                OQ.A00();
            }
        } catch (Throwable th) {
            this.A01 = 0L;
            OQ.A00();
            throw th;
        }
    }
}
