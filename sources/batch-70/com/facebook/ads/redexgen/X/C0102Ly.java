package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ly, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0102Ly extends eW {
    public static String[] A01 = {"M3Te92XvVv4q3bfKEkaCq6oPQP87x4vv", "LzmiiHhJsyKuUkJv7K1Ir2o", "KopJ75", "b4r1pmUHtrvrrbICXjY", "ceBgm8EiRhrot5ffXZtZ35omPt2ZFFf0", "0EayevzsZQe4lRY4RLfa4MEWre", "N9h8Vj", "K1Ob6mZ8MwS9WZtXZ80XEzEALvtTcRJ2"};
    public final /* synthetic */ Y9 A00;

    public C0102Ly(Y9 y9) {
        this.A00 = y9;
    }

    public final void A03() {
        if (Y9.A05(this.A00) != null && !Y9.A05(this.A00).A0D()) {
            Y9.A08(this.A00).A0T();
            return;
        }
        Y9.A08(this.A00).A0V();
        if (!Y9.A01(this.A00).A07()) {
            Y9.A01(this.A00).A05();
        }
        Y8 listener = (Y8) Y9.A0B(this.A00).get();
        if (listener != null) {
            listener.ADW();
        }
        Y9 y9 = this.A00;
        String[] strArr = A01;
        if (strArr[1].length() == strArr[3].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[1] = "2rS8p9kEkH8XxeBlGl7RSlB";
        strArr2[3] = "nqXy6qNf0NylKakjBUJ";
        Y9.A08(y9).A0V();
    }
}
