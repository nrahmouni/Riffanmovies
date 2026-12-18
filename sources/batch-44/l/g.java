package l;

import android.os.Bundle;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: FacebookNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g implements LifeListener {
    public final /* synthetic */ n a;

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

    public g(n nVar) {
        this.a = nVar;
    }

    public final void onDestroy() {
        if (this.a.C != null) {
            this.a.C.destroy();
        }
    }
}
