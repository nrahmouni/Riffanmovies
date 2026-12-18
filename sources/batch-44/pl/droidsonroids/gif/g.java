package pl.droidsonroids.gif;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: compiled from: InvalidationHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class g extends Handler {
    public final WeakReference<c> a;

    @Override // android.os.Handler
    public void handleMessage(@NonNull Message message) {
        c cVar = this.a.get();
        if (cVar == null) {
            return;
        }
        if (message.what == -1) {
            cVar.invalidateSelf();
            return;
        }
        Iterator<a> it = cVar.h.iterator();
        while (it.hasNext()) {
            it.next().a(message.what);
        }
    }

    public g(c cVar) {
        super(Looper.getMainLooper());
        this.a = new WeakReference<>(cVar);
    }
}
