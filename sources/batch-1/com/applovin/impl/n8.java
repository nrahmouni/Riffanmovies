package com.applovin.impl;

import android.hardware.SensorEventListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class n8 implements Runnable {
    public final /* synthetic */ b0 a;
    public final /* synthetic */ SensorEventListener b;

    public /* synthetic */ n8(b0 b0Var, SensorEventListener sensorEventListener) {
        this.a = b0Var;
        this.b = sensorEventListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0.a(this.a, this.b);
    }
}
