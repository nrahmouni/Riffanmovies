package e5;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: SystemHandlerWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b0 implements j {
    public final Handler a;

    public Message obtainMessage(int i, @Nullable Object obj) {
        return this.a.obtainMessage(i, obj);
    }

    public Looper getLooper() {
        return this.a.getLooper();
    }

    public Message obtainMessage(int i, int i2, int i3) {
        return this.a.obtainMessage(i, i2, i3);
    }

    public void removeMessages(int i) {
        this.a.removeMessages(i);
    }

    public boolean sendEmptyMessage(int i) {
        return this.a.sendEmptyMessage(i);
    }

    public boolean sendEmptyMessageAtTime(int i, long j) {
        return this.a.sendEmptyMessageAtTime(i, j);
    }

    public b0(Handler handler) {
        this.a = handler;
    }

    public Message obtainMessage(int i, int i2, int i3, @Nullable Object obj) {
        return this.a.obtainMessage(i, i2, i3, obj);
    }
}
