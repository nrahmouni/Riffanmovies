package com.applovin.impl;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b0 {
    private final SensorManager a = (SensorManager) com.applovin.impl.sdk.k.o().getSystemService("sensor");
    private Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f83c;

    public Sensor a(int i) {
        return this.a.getDefaultSensor(i);
    }

    public void b(SensorEventListener sensorEventListener, Sensor sensor, int i) {
        if (this.f83c) {
            this.b.post(new o8(this, sensorEventListener, sensor, i));
        } else {
            this.a.registerListener(sensorEventListener, sensor, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(SensorEventListener sensorEventListener, Sensor sensor, int i) {
        this.a.registerListener(sensorEventListener, sensor, i, this.b);
    }

    public b0(com.applovin.impl.sdk.k kVar) {
        boolean zBooleanValue = ((Boolean) kVar.a(l4.Y)).booleanValue();
        this.f83c = zBooleanValue;
        if (zBooleanValue) {
            HandlerThread handlerThread = new HandlerThread("AppLovinSdk:background_sensor_manager");
            handlerThread.start();
            this.b = new Handler(handlerThread.getLooper());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(SensorEventListener sensorEventListener) {
        this.a.unregisterListener(sensorEventListener);
    }

    public void b(SensorEventListener sensorEventListener) {
        if (this.f83c) {
            this.b.post(new n8(this, sensorEventListener));
        } else {
            this.a.unregisterListener(sensorEventListener);
        }
    }
}
