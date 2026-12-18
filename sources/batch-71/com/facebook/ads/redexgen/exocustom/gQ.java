package com.facebook.ads.redexgen.exocustom;

import android.os.Bundle;
import com.facebook.ads.redexgen.X.6k;
import com.facebook.ads.redexgen.X.PS;
import com.facebook.ads.redexgen.X.PU;
import com.facebook.ads.redexgen.X.PZ;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class gQ implements PZ {
    public final /* synthetic */ 6k A00;
    public final /* synthetic */ PU A01;

    public gQ(6k r1, PU pu) {
        this.A00 = r1;
        this.A01 = pu;
    }

    public final Object A58(int i) {
        PS compatInfo = this.A01.A00(i);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    public final List<Object> A6Q(String str, int i) {
        List listA03 = this.A01.A03(str, i);
        if (listA03 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int infoCount = listA03.size();
        for (int i2 = 0; i2 < infoCount; i2++) {
            arrayList.add(((PS) listA03.get(i2)).A0M());
        }
        return arrayList;
    }

    public final Object A6R(int i) {
        PS compatInfo = this.A01.A01(i);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    public final boolean AGB(int i, int i2, Bundle bundle) {
        return this.A01.A04(i, i2, bundle);
    }
}
