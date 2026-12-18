package com.facebook.video.heroplayer.exocustom;

import android.os.Build;
import com.facebook.ads.redexgen.X.OC;
import com.facebook.ads.redexgen.X.QO;
import com.facebook.ads.redexgen.X.QT;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.gI;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0h, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C00070h extends C01596g {
    public static String[] A00 = {"4mrgyhu5NuMSfoRJ7wvth", "0QrbVGKHuGc2eSGsbm7N10peHve4GVgP", "Meba3O6SWeMBrZzPyfP10SBJe7jX", "3Oa5wanHMWuCrkjHvXNfwyLB0ZtCKHr4", "YOQh7xYBrfW2123ECT3lDkRgUFpenV07", "JuO7BKBrPjkMVs4", "5m", "UWhmaXdvjdchgK72Wd2HML9QO634NCpp"};

    public C00070h(dL dLVar) {
        super(dLVar);
        setCarouselLayoutManager(dLVar);
    }

    public FG getFullscreenCarouselRecyclerViewAdapter() {
        getAdapter();
        if (0 != 0) {
            getAdapter();
            return null;
        }
        if (A00[6].length() != 2) {
            throw new RuntimeException();
        }
        A00[2] = "XAsjP5XwQSgGjSaOGRXjEIyXW47w";
        return null;
    }

    @Override // com.facebook.video.heroplayer.exocustom.C01596g
    public gI getLayoutManager() {
        return (gI) super.getLayoutManager();
    }

    public QT getOnScrollListener() {
        return new OC(this);
    }

    private void setCarouselLayoutManager(dL dLVar) {
        gI gIVar = new gI(dLVar, 0, false);
        if (Build.VERSION.SDK_INT >= 24) {
            gIVar.A1T(true);
        }
        super.setLayoutManager(gIVar);
    }

    @Override // com.facebook.video.heroplayer.exocustom.C01596g
    public void setLayoutManager(QO qo) {
    }
}
