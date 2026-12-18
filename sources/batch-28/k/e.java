package k;

import android.os.Bundle;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: FacebookSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class e implements LifeListener {
    public final /* synthetic */ o a;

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

    public e(o oVar) {
        this.a = oVar;
    }

    public final void onDestroy() {
        if (this.a.D != null) {
            this.a.D.destroy();
        }
    }
}
