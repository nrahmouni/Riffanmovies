package com.ironsource.mediationsdk;

import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class a0 implements Runnable {
    public final /* synthetic */ AbstractAdapter a;
    public final /* synthetic */ String b;
    public final /* synthetic */ List c;

    public /* synthetic */ a0(AbstractAdapter abstractAdapter, String str, List list) {
        this.a = abstractAdapter;
        this.b = str;
        this.c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c.c(this.a, this.b, this.c);
    }
}
