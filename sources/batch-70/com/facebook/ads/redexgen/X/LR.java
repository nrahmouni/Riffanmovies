package com.facebook.ads.redexgen.X;

import android.widget.ImageView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class LR implements ZZ {
    public static String[] A01 = {"YJvayVN4kVOLxlDJWGwOCabHg1Fqt8we", "dXRRKrs9Ij7YmQRV4DOVJ1oKXH0uRxvN", "n5YXMgelgzgI9ER8zULhKnxSUvKWD7FQ", "MjcTDZ9vVz9cB8bZ6OPiFlfIoErQXBVk", "8uXe0M8gsMoVnVy8oufardLoqnsq8OG9", "SOq47sVgQRT9DF7sN8qUq9bi0IFpLSH7", "zaXV1JxsQyTBZsc16bKnJvrmUTnQXACV", "RKyyTAGKUR4fF8w9wvyslT4CD7IDkjm1"};
    public final /* synthetic */ ZH A00;

    public LR(ZH zh) {
        this.A00 = zh;
    }

    public final void ACa(boolean z) {
        ZH.A0B(this.A00, z);
        if (ZH.A0E(this.A00) && ZH.A02(this.A00) != null) {
            ImageView imageViewA02 = ZH.A02(this.A00);
            if (A01[1].charAt(7) != '9') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[0] = "1z8fFmuPWvqo0Almmab7pMFz1UcwKmNW";
            strArr[3] = "wk5V7hrE3V1AjvcaWXTFKexyEZN6L03E";
            imageViewA02.setEnabled(z);
            ZH.A02(this.A00).setAlpha(z ? 1.0f : 0.3f);
        }
    }

    public final void ADJ(boolean z) {
        ZH.A0B(this.A00, z);
        if (ZH.A0E(this.A00) && ZH.A03(this.A00) != null) {
            ZH.A03(this.A00).setEnabled(z);
            ZH.A03(this.A00).setAlpha(z ? 1.0f : 0.3f);
        }
    }
}
