package bn;

import android.os.Bundle;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: MintegralPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b implements LifeListener {
    public final /* synthetic */ y a;

    public final void onCreate(Bundle bundle) {
    }

    public final void onStart() {
    }

    public final void onStop() {
    }

    public b(y yVar) {
        this.a = yVar;
    }

    public final void onDestroy() {
        if (y.S(this.a) != null) {
            y.S(this.a).release();
        }
    }

    public final void onPause() {
        if (y.S(this.a) != null) {
            y.S(this.a).onPause();
        }
    }

    public final void onResume() {
        if (y.S(this.a) != null) {
            y.S(this.a).onResume();
        }
    }
}
