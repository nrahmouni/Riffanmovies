package l;

import android.os.Bundle;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: AdmobNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h implements LifeListener {
    public final /* synthetic */ c a;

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

    public h(c cVar) {
        this.a = cVar;
    }

    public final void onDestroy() {
        if (this.a.B != null) {
            this.a.B.destroy();
        }
    }
}
