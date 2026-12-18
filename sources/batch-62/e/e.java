package e;

import android.os.Bundle;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: FacebookWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e implements LifeListener {
    public final /* synthetic */ m a;

    public final void onCreate(Bundle bundle) {
    }

    public final void onPause() {
    }

    public final void onResume() {
    }

    public final void onStart() {
    }

    public final void onStop() {
    }

    public e(m mVar) {
        this.a = mVar;
    }

    public final void onDestroy() {
        if (m.X(this.a) != null) {
            m.X(this.a).destroy();
        }
    }
}
