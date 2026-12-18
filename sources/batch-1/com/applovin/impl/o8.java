package com.applovin.impl;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class o8 implements Runnable {
    public final /* synthetic */ b0 a;
    public final /* synthetic */ SensorEventListener b;
    public final /* synthetic */ Sensor c;
    public final /* synthetic */ int d;

    public /* synthetic */ o8(b0 b0Var, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        this.a = b0Var;
        this.b = sensorEventListener;
        this.c = sensor;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0.b(this.a, this.b, this.c, this.d);
    }
}
