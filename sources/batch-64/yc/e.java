package yc;

import android.os.Bundle;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: FacebookInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e implements LifeListener {
    public final /* synthetic */ p a;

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

    public e(p pVar) {
        this.a = pVar;
    }

    public final void onDestroy() {
        if (p.P(this.a) != null) {
            p.P(this.a).destroy();
        }
    }
}
