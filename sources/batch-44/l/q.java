package l;

import android.os.Bundle;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: MintegralNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class q implements LifeListener {
    public final /* synthetic */ b a;

    public final void onCreate(Bundle bundle) {
    }

    public final void onStart() {
    }

    public final void onStop() {
    }

    public q(b bVar) {
        this.a = bVar;
    }

    public final void onDestroy() {
        if (b.N(this.a) != null) {
            b.N(this.a).release();
        }
    }

    public final void onPause() {
        if (b.N(this.a) != null) {
            b.N(this.a).onPause();
        }
    }

    public final void onResume() {
        if (b.N(this.a) != null) {
            b.N(this.a).onResume();
        }
    }
}
