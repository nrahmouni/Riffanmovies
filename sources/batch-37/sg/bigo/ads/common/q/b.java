package sg.bigo.ads.common.q;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b {
    public final WeakReference<Context> a;
    public a b;
    public SensorManager c;

    @NonNull
    public final List<Integer> f;
    public long d = 0L;
    public final float[] e = new float[3];
    private final float h = 1.0E-9f;
    public SensorEventListener g = new SensorEventListener() { // from class: sg.bigo.ads.common.q.b.1
        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            Sensor sensor;
            if (sensorEvent == null || (sensor = sensorEvent.sensor) == null || sensorEvent.values.length < 3) {
                return;
            }
            int type = sensor.getType();
            if (type != 4) {
                if (type == 9 || type == 1) {
                    b.this.b.a(type, sensorEvent.values, new float[3]);
                    return;
                }
                return;
            }
            float[] fArr = new float[3];
            b bVar = b.this;
            long j = bVar.d;
            if (j != 0) {
                float f = (sensorEvent.timestamp - j) * 1.0E-9f;
                float[] fArr2 = bVar.e;
                float f2 = fArr2[0];
                float[] fArr3 = sensorEvent.values;
                float f3 = f2 + (fArr3[0] * f);
                fArr2[0] = f3;
                fArr2[1] = fArr2[1] + (fArr3[1] * f);
                fArr2[2] = fArr2[2] + (fArr3[2] * f);
                float fAbs = Math.abs((float) Math.toDegrees(f3));
                float fAbs2 = Math.abs((float) Math.toDegrees(b.this.e[1]));
                float fAbs3 = Math.abs((float) Math.toDegrees(b.this.e[2]));
                fArr[0] = fAbs;
                fArr[1] = fAbs2;
                fArr[2] = fAbs3;
            }
            b bVar2 = b.this;
            bVar2.d = sensorEvent.timestamp;
            bVar2.b.a(type, sensorEvent.values, fArr);
        }
    };

    public b(@NonNull Context context, @NonNull List<Integer> list, @NonNull a aVar) {
        this.a = new WeakReference<>(context);
        this.f = list;
        this.b = aVar;
    }
}
