package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class PG implements Comparator<View> {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final int compare(View view, View view2) {
        PA pa = (PA) view.getLayoutParams();
        PA pa2 = (PA) view2.getLayoutParams();
        if (pa.A05 != pa2.A05) {
            return pa.A05 ? 1 : -1;
        }
        return pa.A02 - pa2.A02;
    }
}
