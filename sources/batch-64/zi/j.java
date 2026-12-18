package zi;

import android.os.Bundle;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: ApplovinThirdBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class j implements LifeListener {
    public final /* synthetic */ g a;

    public final void onCreate(Bundle bundle) {
    }

    public final void onStart() {
    }

    public final void onStop() {
    }

    public j(g gVar) {
        this.a = gVar;
    }

    public final void onDestroy() {
        g.X(this.a);
    }

    public final void onPause() {
        g gVar = this.a;
        gVar.J = true;
        gVar.Y();
    }

    public final void onResume() {
        g gVar = this.a;
        if (gVar.J) {
            gVar.O();
        }
    }
}
