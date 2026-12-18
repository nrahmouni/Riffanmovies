package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class k4 implements SensorEventListener, AppLovinBroadcastManager.Receiver {
    private final int a;
    private final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b0 f46c;
    private final Sensor d;
    private final Sensor e;
    private final com.applovin.impl.sdk.k f;
    private float[] g;
    private float h;

    private void a(Sensor sensor) {
        try {
            this.f46c.b(this, sensor, (int) TimeUnit.MILLISECONDS.toMicros(this.a));
        } catch (Throwable th) {
            this.f.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f.O().a("SensorDataManager", "Unable to register sensor listener", th);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public float b() {
        return this.h;
    }

    public void c() {
        if (Boolean.parseBoolean((String) this.f.n0().getExtraParameters().get("disable_sensor_data_collection"))) {
            return;
        }
        this.f46c.b(this);
        if (((Boolean) this.f.o0().a(l4.U3)).booleanValue()) {
            a(this.d);
        }
        if (((Boolean) this.f.o0().a(l4.V3)).booleanValue()) {
            a(this.e);
        }
        AppLovinBroadcastManager.unregisterReceiver(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 9) {
            this.g = sensorEvent.values;
        } else if (sensorEvent.sensor.getType() == 4) {
            float f = this.h * this.b;
            this.h = f;
            this.h = f + Math.abs(sensorEvent.values[0]) + Math.abs(sensorEvent.values[1]) + Math.abs(sensorEvent.values[2]);
        }
    }

    public k4(com.applovin.impl.sdk.k kVar) {
        this.f = kVar;
        b0 b0Var = new b0(kVar);
        this.f46c = b0Var;
        this.d = b0Var.a(9);
        this.e = b0Var.a(4);
        this.a = ((Integer) kVar.a(l4.X3)).intValue();
        this.b = ((Float) kVar.a(l4.W3)).floatValue();
    }

    public float a() {
        float[] fArr = this.g;
        if (fArr == null) {
            return 0.0f;
        }
        return (float) Math.toDegrees(Math.acos(fArr[2] / 9.81f));
    }

    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if ("com.applovin.application_paused".equals(action)) {
            this.f46c.b(this);
        } else if ("com.applovin.application_resumed".equals(action)) {
            c();
        }
    }
}
