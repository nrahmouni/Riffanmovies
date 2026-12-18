package io.bidmachine;

import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class e1 implements Runnable {
    public final /* synthetic */ BidTokenCallback a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ AdPlacementConfig c;

    public /* synthetic */ e1(BidTokenCallback bidTokenCallback, Context context, AdPlacementConfig adPlacementConfig) {
        this.a = bidTokenCallback;
        this.b = context;
        this.c = adPlacementConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BidMachine.c(this.a, this.b, this.c);
    }
}
