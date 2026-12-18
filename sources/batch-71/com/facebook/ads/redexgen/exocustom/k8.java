package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.J7;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class k8 implements J7 {
    public static String[] A02 = {"HEj97KvUnOVi99GyCemBfj1IlRVMCYKa", "bKpF78P6yplIZiN4oLHJNmT5FnU1SEKu", "7Sc49g8U0pFUCwWrHEqt4gm3cHokAbZL", "cD1aak7SOkYBFQ5WYMuE6fCzYSMr5rzP", "nFSB3U7GisPQJq8UC8oIR6SGnDGaOjWF", "F8IIvOctPHFdHQL4x7ywQ6I9IFbldSVz", "cjwMlxT4uAsHz8zserTiMsrkd8r9G7hR", "hk7t5bmYHUtAqM49rcYSiap2RmT4cwS9"};
    public final List<Long> A00;
    public final List<List<o2>> A01;

    public k8(List<List<o2>> list, List<Long> cueTimesUs) {
        this.A01 = list;
        this.A00 = cueTimesUs;
    }

    public final List<o2> A7P(long j) {
        int iA0H = 4a.A0H(this.A00, Long.valueOf(j), true, false);
        if (iA0H == -1) {
            return Collections.emptyList();
        }
        List<o2> list = this.A01.get(iA0H);
        if (A02[7].charAt(14) == 'Q') {
            throw new RuntimeException();
        }
        A02[7] = "T22AU4Idz2xqABMljk02WspyVqHPQCmG";
        return list;
    }

    public final long A7v(int i) {
        boolean z = true;
        3M.A07(i >= 0);
        if (i >= this.A00.size()) {
            z = false;
        }
        3M.A07(z);
        return this.A00.get(i).longValue();
    }

    public final int A7w() {
        return this.A00.size();
    }

    public final int A8S(long j) {
        int iA0G = 4a.A0G(this.A00, Long.valueOf(j), false, false);
        int index = this.A00.size();
        if (iA0G < index) {
            return iA0G;
        }
        return -1;
    }
}
