package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.NativeAd;
import com.facebook.ads.redexgen.X.Qc;
import com.facebook.ads.redexgen.X.S7;
import com.facebook.ads.redexgen.X.Vk;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0196fb implements S7 {
    public static String[] A02 = {"XqTxzibSN1zAjaiM9LtVSqsxSG", "xqN5bEwB0Nihon7KSuA", "FVkOY26I4teb9ftOLmk9A45ZS3TS2DIY", "wzTDEcMKt7VvW9W8eKeIWksTnJ0tE", "iGRCr9OHUARnshCNCmKS3XNzEIA09VDm", "MJLgHxMJm3Fw", "S", "m77T1m6dtAhGTcgbhkAg"};
    public final List<iN> A00;
    public final /* synthetic */ C0195fa A01;

    public C0196fb(C0195fa c0195fa, List<iN> list) {
        this.A01 = c0195fa;
        this.A00 = list;
    }

    private void A00() {
        this.A01.A00.A05(true);
        this.A01.A00.A02();
        this.A01.A00.A03(0);
        Iterator<iN> it = this.A00.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A02[4].charAt(3) == 'E') {
                throw new RuntimeException();
            }
            A02[0] = "GKxyFdZ7ADxfGJ";
            if (zHasNext) {
                Qc qc = new Qc(this.A01.A01, it.next(), null, Qc.A0K(), this.A01.A00.A01());
                if (qc.A0z() != null && qc.A0z().A0F() != null) {
                    ((hL) qc.A0z().A0F()).A00(qc);
                }
                this.A01.A00.A04(new NativeAd(this.A01.A01, qc));
            } else {
                Vk.A00(new C0197fc(this));
                return;
            }
        }
    }

    public final void ACh() {
        A00();
    }

    public final void ACq() {
        A00();
    }
}
