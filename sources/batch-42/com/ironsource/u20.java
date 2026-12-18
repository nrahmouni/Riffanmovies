package com.ironsource;

import android.content.Context;
import com.unity3d.mediation.LevelPlayInitListener;
import com.unity3d.mediation.LevelPlayInitRequest;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class u20 implements Runnable {
    public final /* synthetic */ LevelPlayInitRequest a;
    public final /* synthetic */ or b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ fb d;
    public final /* synthetic */ LevelPlayInitListener e;

    public /* synthetic */ u20(LevelPlayInitRequest levelPlayInitRequest, or orVar, Context context, fb fbVar, LevelPlayInitListener levelPlayInitListener) {
        this.a = levelPlayInitRequest;
        this.b = orVar;
        this.c = context;
        this.d = fbVar;
        this.e = levelPlayInitListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yl.a.c(this.a, this.b, this.c, this.d, this.e);
    }
}
