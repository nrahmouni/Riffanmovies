package f;

import android.os.Bundle;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: AdmobBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h implements LifeListener {
    public final /* synthetic */ i a;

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

    public h(i iVar) {
        this.a = iVar;
    }

    public final void onDestroy() {
        if (this.a.D != null) {
            this.a.D.destroy();
        }
    }
}
