package j3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: WakeLockManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class v0 {

    @Nullable
    public final PowerManager a;

    @Nullable
    public PowerManager.WakeLock b;
    public boolean c;
    public boolean d;

    public void a(boolean z) {
        this.d = z;
        b();
    }

    @SuppressLint({"WakelockTimeout"})
    public final void b() {
        PowerManager.WakeLock wakeLock = this.b;
        if (wakeLock == null) {
            return;
        }
        if (this.c && this.d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public v0(Context context) {
        this.a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
