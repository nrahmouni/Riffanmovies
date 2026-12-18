package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class b0 implements Runnable {
    public final /* synthetic */ AdapterBaseInterface a;
    public final /* synthetic */ String b;
    public final /* synthetic */ List c;

    public /* synthetic */ b0(AdapterBaseInterface adapterBaseInterface, String str, List list) {
        this.a = adapterBaseInterface;
        this.b = str;
        this.c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c.d(this.a, this.b, this.c);
    }
}
