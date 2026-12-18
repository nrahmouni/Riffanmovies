package e;

import android.os.Bundle;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: MintegralWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class p implements LifeListener {
    public final /* synthetic */ b a;

    public final void onCreate(Bundle bundle) {
    }

    public final void onStart() {
    }

    public final void onStop() {
    }

    public p(b bVar) {
        this.a = bVar;
    }

    public final void onDestroy() {
        if (b.X(this.a) != null) {
            b.X(this.a).release();
        }
    }

    public final void onPause() {
        if (b.X(this.a) != null) {
            b.X(this.a).onPause();
        }
    }

    public final void onResume() {
        if (b.X(this.a) != null) {
            b.X(this.a).onResume();
        }
    }
}
