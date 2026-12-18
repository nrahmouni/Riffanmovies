package com.ironsource;

import android.content.Context;
import com.unity3d.ironsourceads.InitListener;
import com.unity3d.ironsourceads.InitRequest;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class o20 implements Runnable {
    public final /* synthetic */ InitRequest a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ InitListener c;

    public /* synthetic */ o20(InitRequest initRequest, Context context, InitListener initListener) {
        this.a = initRequest;
        this.b = context;
        this.c = initListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yj.b(this.a, this.b, this.c);
    }
}
