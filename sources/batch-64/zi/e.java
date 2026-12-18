package zi;

import android.os.Bundle;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: AdmobThirdBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e implements LifeListener {
    public final /* synthetic */ a a;

    public final void onCreate(Bundle bundle) {
    }

    public final void onStart() {
    }

    public final void onStop() {
    }

    public e(a aVar) {
        this.a = aVar;
    }

    public final void onDestroy() {
        if (a.T(this.a) != null) {
            a.T(this.a).destroy();
        }
    }

    public final void onPause() {
        if (a.T(this.a) != null) {
            a.T(this.a).pause();
        }
    }

    public final void onResume() {
        if (a.T(this.a) != null) {
            a.T(this.a).resume();
        }
    }
}
