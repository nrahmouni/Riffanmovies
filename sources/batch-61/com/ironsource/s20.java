package com.ironsource;

import android.content.Context;
import com.unity3d.mediation.LevelPlayInitListener;
import com.unity3d.mediation.LevelPlayInitRequest;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class s20 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ LevelPlayInitRequest b;
    public final /* synthetic */ LevelPlayInitListener c;

    public /* synthetic */ s20(Context context, LevelPlayInitRequest levelPlayInitRequest, LevelPlayInitListener levelPlayInitListener) {
        this.a = context;
        this.b = levelPlayInitRequest;
        this.c = levelPlayInitListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yl.d(this.a, this.b, this.c);
    }
}
