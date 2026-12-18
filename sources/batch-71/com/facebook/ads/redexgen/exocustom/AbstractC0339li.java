package com.facebook.ads.redexgen.exocustom;

import android.util.Pair;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.76;
import com.facebook.ads.redexgen.X.7D;
import com.facebook.ads.redexgen.X.7G;
import com.facebook.ads.redexgen.X.9Y;
import com.facebook.ads.redexgen.X.EC;
import com.facebook.ads.redexgen.X.EE;
import com.facebook.ads.redexgen.X.EH;
import com.facebook.ads.redexgen.X.EK;
import com.facebook.ads.redexgen.X.EL;
import com.facebook.ads.redexgen.X.oH;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.li, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0339li extends EK {
    public static String[] A01 = {"LN1kZ6lR3vZBqqrviA4uTSOzBGS9o2bO", "mUQPITaRnEXTrG2Wr7xIAnPzPHhU6DS3", "avW0I4bwWNzzQZleeOInYpLZY9PTle7", "LGUT8ZIo3joumZn9NybI7JCchk0DSCTG", "S4WFRdtC0lcE2afHWARgiwpUU5tNPmtd", "SbOYlLigHNVPkFHrMvYK7wwtNeL", "2fmBOvz22OTh8nUuYBKjoVDFU", "lR30iWlIbuozJgbVtB9O9DOed4NJenPq"};
    public EC A00;

    public abstract Pair<7G[], InterfaceC0340lj[]> A0d(EC ec, int[][][] iArr, int[] iArr2, mL mLVar, Timeline timeline) throws 9Y;

    public static int A0Y(7D[] r8, oH oHVar, int[] iArr, boolean z) throws 9Y {
        int length = r8.length;
        int formatSupportLevel = 0;
        int i = 1;
        for (int i2 = 0; i2 < bestRendererIndex; i2++) {
            7D r3 = r8[i2];
            int iMax = 0;
            for (int bestFormatSupportLevel = 0; bestFormatSupportLevel < bestRendererIndex; bestFormatSupportLevel++) {
                int bestRendererIndex = r3.AJb(oHVar.A08(bestFormatSupportLevel));
                iMax = Math.max(iMax, 76.A03(bestRendererIndex));
            }
            int bestRendererIndex2 = iArr[i2];
            int bestRendererIndex3 = bestRendererIndex2 == 0 ? 1 : 0;
            if (iMax > formatSupportLevel || (iMax == formatSupportLevel && z && i == 0 && bestRendererIndex3 != 0)) {
                length = i2;
                formatSupportLevel = iMax;
                i = bestRendererIndex3;
            }
        }
        return length;
    }

    public static int[] A0Z(7D r3, oH oHVar) throws 9Y {
        int[] iArr = new int[oHVar.A01];
        for (int i = 0; i < oHVar.A01; i++) {
            iArr[i] = r3.AJb(oHVar.A08(i));
        }
        return iArr;
    }

    public static int[] A0a(7D[] r6) throws 9Y {
        int[] iArr = new int[r6.length];
        for (int i = 0; i < iArr.length; i++) {
            int iAJd = r6[i].AJd();
            String[] strArr = A01;
            String str = strArr[4];
            String str2 = strArr[1];
            int i2 = str.charAt(23);
            if (i2 == str2.charAt(23)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "1ViYEGUZxGRCVXLKV1NACncyCaxKGcLE";
            strArr2[1] = "WZkUCc71MckdncxFpAml539B1oxWjr0A";
            iArr[i] = iAJd;
        }
        return iArr;
    }

    public final EL A0b(7D[] r15, mA mAVar, mL mLVar, Timeline timeline) throws 9Y {
        int[] rendererTrackGroupCounts;
        int[] iArr = new int[r15.length + 1];
        oH[][] oHVarArr = new oH[r15.length + 1][];
        int[][][] iArr2 = new int[r15.length + 1][][];
        for (int i = 0; i < oHVarArr.length; i++) {
            oHVarArr[i] = new oH[mAVar.A01];
            iArr2[i] = new int[mAVar.A01][];
        }
        int[] iArrA0a = A0a(r15);
        for (int i2 = 0; i2 < mAVar.A01; i2++) {
            oH oHVarA05 = mAVar.A05(i2);
            int groupIndex = A0Y(r15, oHVarA05, iArr, oHVarA05.A02 == 5);
            if (groupIndex == r15.length) {
                rendererTrackGroupCounts = new int[oHVarA05.A01];
            } else {
                rendererTrackGroupCounts = A0Z(r15[groupIndex], oHVarA05);
            }
            int i3 = iArr[groupIndex];
            oHVarArr[groupIndex][i3] = oHVarA05;
            iArr2[groupIndex][i3] = rendererTrackGroupCounts;
            iArr[groupIndex] = iArr[groupIndex] + 1;
        }
        mA[] mAVarArr = new mA[r15.length];
        String[] strArr = new String[r15.length];
        int[] iArr3 = new int[r15.length];
        int i4 = 0;
        while (true) {
            int length = r15.length;
            String[] strArr2 = A01;
            if (strArr2[4].charAt(23) == strArr2[1].charAt(23)) {
                throw new RuntimeException();
            }
            String[] strArr3 = A01;
            strArr3[4] = "hppY0P6sht5kF7is4RCKyMBKsFUVAoRB";
            strArr3[1] = "XeHPWbHBeoBDFVDQc4DbmKa9NYqMdrJh";
            if (i4 < length) {
                int i5 = iArr[i4];
                mAVarArr[i4] = new mA((oH[]) 4a.A1I(oHVarArr[i4], i5));
                iArr2[i4] = (int[][]) 4a.A1I(iArr2[i4], i5);
                strArr[i4] = r15[i4].getName();
                iArr3[i4] = r15[i4].A9F();
                i4++;
            } else {
                EC ec = new EC(strArr, iArr3, mAVarArr, iArrA0a, iArr2, new mA((oH[]) 4a.A1I(oHVarArr[r15.length], iArr[r15.length])));
                Pair<7G[], InterfaceC0340lj[]> pairA0d = A0d(ec, iArr2, iArrA0a, mLVar, timeline);
                return new EL((7G[]) pairA0d.first, (InterfaceC0340lj[]) pairA0d.second, EH.A00(ec, (EE[]) pairA0d.second), ec);
            }
        }
    }

    public final void A0c(Object obj) {
        this.A00 = (EC) obj;
    }
}
