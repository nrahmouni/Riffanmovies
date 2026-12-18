package com.ironsource;

import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class ex implements Runnable {
    public final /* synthetic */ c5 a;
    public final /* synthetic */ ImpressionDataListener b;
    public final /* synthetic */ ImpressionData c;

    public /* synthetic */ ex(c5 c5Var, ImpressionDataListener impressionDataListener, ImpressionData impressionData) {
        this.a = c5Var;
        this.b = impressionDataListener;
        this.c = impressionData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c5.b(this.a, this.b, this.c);
    }
}
