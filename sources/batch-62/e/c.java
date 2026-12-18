package e;

import android.os.Bundle;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: AdmobWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c implements LifeListener {
    public final /* synthetic */ d a;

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

    public c(d dVar) {
        this.a = dVar;
    }

    public final void onDestroy() {
        if (d.d0(this.a) != null) {
            d.d0(this.a).destroy();
        }
    }
}
