package com.facebook.ads.redexgen.exocustom;

import android.graphics.Rect;
import android.view.View;
import com.facebook.ads.redexgen.X.On;
import com.facebook.ads.redexgen.X.P3;
import com.facebook.ads.redexgen.X.PH;
import com.facebook.ads.redexgen.X.PK;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class gW implements On {
    public static String[] A02 = {"gru2Lda4S7GCbNBLtOIdQEnlbYeRFwfL", "XnGCgKT7Pg2", "mKUX8sgZfunspLF5wjmFH8sDBtb3K48d", "jKk7kH4cQGBiDg5TKe33YqGV3AsPygQR", "TZdQK9usf81OKXIWMb61JsmxOZFMnA3k", "eyC2dzaRwXiJKVGsgdgz1meLL5sRgImY", "S4mkNNYHIh7xNNZ0OEskqLhCY0hDyySt", "ZXfiglEYlIOoTIuj216uQxYNuz12aQjw"};
    public final Rect A00 = new Rect();
    public final /* synthetic */ PH A01;

    public gW(PH ph) {
        this.A01 = ph;
    }

    public final PK ACL(View view, PK pk) {
        PK pkA06 = P3.A06(view, pk);
        if (pkA06.A07()) {
            return pkA06;
        }
        Rect rect = this.A00;
        rect.left = pkA06.A03();
        rect.top = pkA06.A05();
        rect.right = pkA06.A04();
        rect.bottom = pkA06.A02();
        int count = this.A01.getChildCount();
        for (int i = 0; i < count; i++) {
            PK pkA05 = P3.A05(this.A01.getChildAt(i), pkA06);
            rect.left = Math.min(pkA05.A03(), rect.left);
            rect.top = Math.min(pkA05.A05(), rect.top);
            rect.right = Math.min(pkA05.A04(), rect.right);
            rect.bottom = Math.min(pkA05.A02(), rect.bottom);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom;
        if (A02[1].length() != 11) {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[6] = "4mRHs0uPE72ppwyI9I2NgTpzqE63n9j5";
        strArr[2] = "Zp0DshFYJF7gm0rY227qRNMYobzVhEjB";
        PK applied = pkA06.A06(i2, i3, i4, i5);
        return applied;
    }
}
