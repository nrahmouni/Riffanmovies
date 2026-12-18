package com.facebook.ads.redexgen.exocustom;

import android.os.Handler;
import com.facebook.ads.redexgen.X.6w;
import com.facebook.ads.redexgen.X.Me;
import com.facebook.ads.redexgen.X.TC;
import com.facebook.ads.redexgen.X.TG;
import com.facebook.ads.redexgen.X.V1;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class hM implements Me {
    public static byte[] A07;
    public static String[] A08 = {"HqViDmZKE9gqowyTLi9oGTmraxBLxdfb", "ZDhLRf5Uu21mhR1h1Q7a0O5z7jEhSu9k", "2GbaqYyT8OuzZpNttfxCN9qv1cIIYzBc", "fbbf2hOViPWoQMO0MuifN9tE3LO9hSeI", "DwEg34XuIOHddfNq0Duo86gfWbmgRcX4", "GcZc2s8wIoPvhyGTdTaWZVIVIYLPtEuL", "AIVK7lVsrhvQj", "0MZsasdmKrVN6CPRKwrl3lR9QzLAtIP"};
    public final /* synthetic */ long A03;
    public final /* synthetic */ 6w A04;
    public final /* synthetic */ TC A05;
    public final /* synthetic */ Runnable A06;
    public boolean A02 = false;
    public boolean A01 = false;
    public boolean A00 = false;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 16);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{-125, -112, -112, -115, -112, -59, -53, -65};
    }

    static {
        A01();
    }

    public hM(6w r2, Runnable runnable, long j, TC tc) {
        this.A04 = r2;
        this.A06 = runnable;
        this.A03 = j;
        this.A05 = tc;
    }

    public final void AEG(iN iNVar) {
        if (!this.A00) {
            this.A00 = true;
            String[] strArr = A08;
            if (strArr[1].charAt(12) != strArr[5].charAt(12)) {
                throw new RuntimeException();
            }
            A08[0] = "A302cEzPVYQXumyZNbB7zeSxM9mEDz6J";
            6w.A04(this.A04, this.A05.A03(TG.A02), null);
        }
        if (this.A04.A07 != null) {
            this.A04.A07.A0C();
        }
    }

    public final void AEH(iN iNVar) {
        if (iNVar != this.A04.A00) {
            return;
        }
        Handler handlerA0H = this.A04.A0H();
        Runnable runnable = this.A06;
        if (A08[7].length() != 31) {
            throw new RuntimeException();
        }
        A08[0] = "XfIEhebH8X778eyni9LsSDQR6QKL4f9o";
        handlerA0H.removeCallbacks(runnable);
        this.A04.A01 = iNVar;
        this.A04.A07.A0F(iNVar);
        if (!this.A02) {
            this.A02 = true;
            Map mapA02 = 6w.A02(this.A04, this.A03);
            if (A08[3].charAt(7) == 'h') {
                throw new RuntimeException();
            }
            String[] strArr = A08;
            strArr[1] = "6CdPuG9VNNO8hZ7pQWbBuknU9qSrspmw";
            strArr[5] = "JYrF77GwPBrAhOPn8MtwFVV4pu279MHz";
            6w.A04(this.A04, this.A05.A03(TG.A04), mapA02);
        }
    }

    public final void AEI(iN iNVar) {
        if (!this.A01) {
            this.A01 = true;
            6w.A04(this.A04, this.A05.A03(TG.A03), null);
        }
        this.A04.A0O();
    }

    public final void AEK(iN iNVar, V1 v1) {
        if (iNVar != this.A04.A00) {
            return;
        }
        this.A04.A0H().removeCallbacks(this.A06);
        this.A04.A0Q(iNVar);
        if (!this.A02) {
            this.A02 = true;
            Map mapA02 = 6w.A02(this.A04, this.A03);
            mapA02.put(A00(0, 5, 14), String.valueOf(v1.A03().getErrorCode()));
            mapA02.put(A00(5, 3, 72), String.valueOf(v1.A04()));
            6w.A04(this.A04, this.A05.A03(TG.A04), mapA02);
        }
        this.A04.ADB(v1);
    }
}
