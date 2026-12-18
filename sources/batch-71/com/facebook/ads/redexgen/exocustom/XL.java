package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.VideoStartReason;
import com.facebook.ads.redexgen.X.XK;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class XL {
    public static String[] A00 = {"AGgEj", "LH3rgKkNmktwVHG5nPeK3WsWN7516Jzs", "CK3U371aKg", "MTDWSiS44OE4PV9OKyjdrXQDz2py4IOF", "ej0x21azMZ2lcGnVvFT8lesJnsiudKto", "2BAFbYQr8kMnD6mhXZkfB", "qOS", "n1iHeVYqIlmDLMhT9hH5ssiOIOX1l9w9"};

    public static EnumC0146db A00(VideoStartReason videoStartReason) {
        switch (XK.A00[videoStartReason.ordinal()]) {
            case 1:
                EnumC0146db enumC0146db = EnumC0146db.A02;
                if (A00[2].length() != 10) {
                    throw new RuntimeException();
                }
                String[] strArr = A00;
                strArr[5] = "lDchC145wsMmgVMbBHFb3";
                strArr[0] = "IYy0G";
                return enumC0146db;
            case 2:
                return EnumC0146db.A03;
            case 3:
                return EnumC0146db.A04;
            default:
                return EnumC0146db.A03;
        }
    }
}
