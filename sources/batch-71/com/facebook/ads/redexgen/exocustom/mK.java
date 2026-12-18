package com.facebook.ads.redexgen.exocustom;

import android.net.Uri;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.3W;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.51;
import com.facebook.ads.redexgen.X.56;
import com.facebook.ads.redexgen.X.9A;
import com.facebook.ads.redexgen.X.9B;
import com.facebook.ads.redexgen.X.9b;
import com.facebook.ads.redexgen.X.CD;
import com.facebook.ads.redexgen.X.CE;
import com.facebook.ads.redexgen.X.Cb;
import com.facebook.ads.redexgen.X.Ej;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.Gt;
import com.facebook.ads.redexgen.X.H1;
import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class mK implements Ej, CD {
    public static String[] A0E = {"SSDELygzudefytBtRYlDWoyFfpg", "4SEnazR2Nu4dPKZqq", "4H9jqKlT7lQdtxWBQl9xa6akogWkCWsp", "Wknx73gM1GoPE2GN1snRYal1oMjUwY3P", "7txELYcTJwThSLRxJ5dUM1K4qPQ", "gA7GGJKubAjwOro28", "9KdodW4K4GXGszeM7wnefptXiT4TjY3", ""};
    public long A00;
    public 56 A01;
    public H1 A02;
    public boolean A04;
    public final Uri A06;
    public final 3W A07;
    public final 9b A08;
    public final Cb A09;
    public final GY A0A;
    public volatile boolean A0C;
    public final /* synthetic */ 9A A0D;
    public final Gt A0B = new Gt();
    public boolean A03 = true;
    public final long A05 = CE.A00();

    public mK(9A r3, Uri uri, InterfaceC0392nl interfaceC0392nl, Cb cb, GY gy, 3W r8) {
        this.A0D = r3;
        this.A06 = uri;
        this.A08 = new 9b(interfaceC0392nl);
        this.A09 = cb;
        this.A0A = gy;
        this.A07 = r8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(long j, long j2) {
        this.A0B.A00 = j;
        this.A00 = j2;
        this.A03 = true;
        this.A04 = false;
    }

    public final void A4j() {
        this.A0C = true;
    }

    public final void AAi() throws IOException {
        int iAGc = 0;
        while (iAGc == 0 && !this.A0C) {
            try {
                long j = this.A0B.A00;
                this.A01 = new 56(this.A06, j, -1L, 9A.A0C(this.A0D));
                long jAFy = this.A08.AFy(this.A01);
                if (jAFy != -1) {
                    jAFy += j;
                    9A.A0P(this.A0D);
                }
                9A.A09(this.A0D, null);
                InterfaceC0392nl interfaceC0392nl = this.A08;
                if (9A.A08(this.A0D) != null && 9A.A08(this.A0D).A01 != -1) {
                    interfaceC0392nl = new 9B(this.A08, 9A.A08(this.A0D).A01, this);
                    this.A02 = this.A0D.A0Z();
                    this.A02.A6W(9A.A05());
                }
                this.A09.AA3(interfaceC0392nl, this.A06, this.A08.A8l(), j, jAFy, this.A0A);
                if (9A.A08(this.A0D) != null) {
                    this.A09.A5q();
                }
                if (this.A03) {
                    this.A09.AIM(j, this.A00);
                    this.A03 = false;
                }
                while (iAGc == 0 && !this.A0C) {
                    try {
                        this.A07.A00();
                        iAGc = this.A09.AGc(this.A0B);
                        long position = this.A09.A7S();
                        if (position > 9A.A01(this.A0D) + j) {
                            j = position;
                            this.A07.A02();
                            9A.A04(this.A0D).post(9A.A0A(this.A0D));
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (iAGc == 1) {
                    iAGc = 0;
                } else {
                    long jA7S = this.A09.A7S();
                    String[] strArr = A0E;
                    if (strArr[2].charAt(24) != strArr[3].charAt(24)) {
                        throw new RuntimeException();
                    }
                    A0E[6] = "OKjnlHtv3KbBLefZQYMpPe9SdH47QI1";
                    if (jA7S != -1) {
                        this.A0B.A00 = this.A09.A7S();
                    }
                }
                51.A00(this.A08);
            } catch (Throwable th) {
                if (iAGc != 1 && this.A09.A7S() != -1) {
                    this.A0B.A00 = this.A09.A7S();
                }
                51.A00(this.A08);
                throw th;
            }
        }
    }

    public final void ADR(4J r13) {
        long jMax;
        if (!this.A04) {
            jMax = this.A00;
        } else {
            jMax = Math.max(9A.A02(this.A0D, true), this.A00);
        }
        int iA07 = r13.A07();
        H1 h1 = (H1) 3M.A01(this.A02);
        h1.AI7(r13, iA07);
        h1.AIA(jMax, 1, iA07, 0, null);
        this.A04 = true;
    }
}
