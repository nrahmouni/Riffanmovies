package r1;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import wh.p;

/* JADX INFO: compiled from: ViewIndexingTrigger.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class m implements SensorEventListener {
    public static final a b = new a(null);
    public b a;

    /* JADX INFO: compiled from: ViewIndexingTrigger.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ViewIndexingTrigger.kt */
    public interface b {
        void a();
    }

    public final void a(b bVar) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            this.a = bVar;
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            p.g(sensor, "sensor");
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            p.g(sensorEvent, "event");
            b bVar = this.a;
            if (bVar != null) {
                float[] fArr = sensorEvent.values;
                double d = fArr[0] / 9.80665f;
                double d2 = fArr[1] / 9.80665f;
                double d3 = fArr[2] / 9.80665f;
                if (Math.sqrt((d * d) + (d2 * d2) + (d3 * d3)) > 2.3d) {
                    bVar.a();
                }
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
