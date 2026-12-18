package f;

import android.os.Bundle;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: FacebookBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a implements LifeListener {
    public final /* synthetic */ r a;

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

    public a(r rVar) {
        this.a = rVar;
    }

    public final void onDestroy() {
        if (this.a.E != null) {
            this.a.E.destroy();
        }
    }
}
