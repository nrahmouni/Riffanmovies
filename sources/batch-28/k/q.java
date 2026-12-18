package k;

import android.os.Bundle;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: MintegralSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class q implements LifeListener {
    public final /* synthetic */ w a;

    public final void onCreate(Bundle bundle) {
    }

    public final void onStart() {
    }

    public final void onStop() {
    }

    public q(w wVar) {
        this.a = wVar;
    }

    public final void onDestroy() {
        if (this.a.J != null) {
            this.a.J.onDestroy();
        }
    }

    public final void onPause() {
        if (this.a.J != null) {
            this.a.J.onPause();
        }
    }

    public final void onResume() {
        if (this.a.J != null) {
            this.a.J.onResume();
        }
    }
}
