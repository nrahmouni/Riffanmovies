package f;

import android.os.Bundle;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: MintegralBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w implements LifeListener {
    public final /* synthetic */ q a;

    public final void onCreate(Bundle bundle) {
    }

    public final void onStart() {
    }

    public final void onStop() {
    }

    public w(q qVar) {
        this.a = qVar;
    }

    public final void onDestroy() {
        if (this.a.E != null) {
            this.a.E.release();
        }
    }

    public final void onPause() {
        if (this.a.E != null) {
            this.a.E.onPause();
        }
    }

    public final void onResume() {
        if (this.a.E != null) {
            this.a.E.onResume();
        }
    }
}
